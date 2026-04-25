package com.example.quanlytrungtamngoaingu;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1. KHAI BÁO BIẾN TOÀN CỤC & DỮ LIỆU NGUỒN

    ArrayList<KhoaHoc> dsKH = new ArrayList<>(); // Danh sách lưu trữ các khóa học
    ArrayList<HocVien> dsHV = new ArrayList<>(); // Danh sách lưu trữ các học viên

    KhoaHocAdapter adapterKH; // Adapter điều khiển hiển thị Khóa học
    HocVienAdapter adapterHV; // Adapter điều khiển hiển thị Học viên
    RecyclerView rvHV;        // RecyclerView hiển thị danh sách Học viên

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. KHỞI TẠO DỮ LIỆU MẪU (DÙNG CHO DEMO)
        dsKH.add(new KhoaHoc("KH01", "IELTS Cấp tốc", "7.5", 12000000));
        dsKH.add(new KhoaHoc("KH02", "Giao tiếp cơ bản", "5.0", 4500000));
        dsHV.add(new HocVien("HV01", "Nguyễn Văn An", "6.0", "0912345678", "KH01"));

        // 3. THIẾT LẬP GIAO DIỆN HIỂN THỊ (RECYCLERVIEW)
        // Cấu hình danh sách Khóa học
        RecyclerView rvKH = findViewById(R.id.rvKhoaHoc);
        adapterKH = new KhoaHocAdapter(dsKH);
        rvKH.setAdapter(adapterKH);
        rvKH.setLayoutManager(new LinearLayoutManager(this));

        // Cấu hình danh sách Học viên
        rvHV = findViewById(R.id.rvHocVien);
        adapterHV = new HocVienAdapter(dsHV);
        rvHV.setAdapter(adapterHV);
        rvHV.setLayoutManager(new LinearLayoutManager(this));

        // 4. XỬ LÝ SỰ KIỆN NHÓM CHỨC NĂNG KHÓA HỌC
        // Thêm khóa học mới
        findViewById(R.id.btnThemKH).setOnClickListener(v -> showKHDialog(null));

        // Sửa thông tin khóa học
        findViewById(R.id.btnSuaKH).setOnClickListener(v -> {
            if (dsKH.isEmpty()) return;
            new AlertDialog.Builder(this).setTitle("Chọn khóa học để sửa")
                    .setItems(getKHNames(), (d, i) -> showKHDialog(dsKH.get(i))).show();
        });

        // Xóa khóa học
        findViewById(R.id.btnXoaKH).setOnClickListener(v -> {
            if (dsKH.isEmpty()) return;
            new AlertDialog.Builder(this).setTitle("Chọn khóa học để xóa")
                    .setItems(getKHNames(), (d, i) -> {
                        dsKH.remove(i);
                        adapterKH.notifyDataSetChanged();
                    }).show();
        });

        // 5. XỬ LÝ SỰ KIỆN NHÓM CHỨC NĂNG HỌC VIÊN
        // Thêm học viên mới
        findViewById(R.id.btnThemHV).setOnClickListener(v -> showHVDialog(null));

        // Sửa thông tin học viên
        findViewById(R.id.btnSuaHV).setOnClickListener(v -> {
            if (dsHV.isEmpty()) return;
            new AlertDialog.Builder(this).setTitle("Chọn học viên để sửa")
                    .setItems(getHVNames(), (d, i) -> showHVDialog(dsHV.get(i))).show();
        });

        // Xóa học viên
        findViewById(R.id.btnXoaHV).setOnClickListener(v -> {
            if (dsHV.isEmpty()) return;
            new AlertDialog.Builder(this).setTitle("Chọn học viên để xóa")
                    .setItems(getHVNames(), (d, i) -> {
                        dsHV.remove(i);
                        adapterHV.notifyDataSetChanged();
                    }).show();
        });

        // 6. XỬ LÝ NGHIỆP VỤ LIÊN KẾT (GÁN KHÓA HỌC)
        findViewById(R.id.btnGanKhoa).setOnClickListener(v -> {
            if (dsHV.isEmpty() || dsKH.isEmpty()) {
                Toast.makeText(this, "Phải có cả HV và KH", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this).setTitle("Chọn học viên")
                    .setItems(getHVNames(), (d1, hvIdx) -> {
                        new AlertDialog.Builder(this).setTitle("Chọn khóa để gán")
                                .setItems(getKHNames(), (d2, khIdx) -> {
                                    dsHV.get(hvIdx).maKH = dsKH.get(khIdx).maKH;
                                    adapterHV.notifyDataSetChanged();
                                    Toast.makeText(this, "Gán thành công!", Toast.LENGTH_SHORT).show();
                                }).show();
                    }).show();
        });

        // 7. XỬ LÝ TRUY VẤN & LỌC DỮ LIỆU CAO CẤP
        // Chức năng lọc học viên có cấp độ khóa học >= 7.0
        findViewById(R.id.btnLocIELTS).setOnClickListener(v -> {
            ArrayList<HocVien> ketQuaLoc = new ArrayList<>();
            for (HocVien hv : dsHV) {
                for (KhoaHoc kh : dsKH) {
                    if (kh.maKH.equals(hv.maKH)) {
                        try {
                            // Xử lý tách số từ chuỗi cấp độ để so sánh toán học
                            String cleanCapDo = kh.capDo.replaceAll("[^0-9.]", "");
                            if (!cleanCapDo.isEmpty()) {
                                double level = Double.parseDouble(cleanCapDo);
                                if (level >= 7.0) {
                                    ketQuaLoc.add(hv);
                                }
                            }
                        } catch (Exception e) { }
                    }
                }
            }
            if (ketQuaLoc.isEmpty()) Toast.makeText(this, "Không có HV nào học khóa >= 7.0", Toast.LENGTH_SHORT).show();
            // Cập nhật lại RecyclerView bằng danh sách kết quả lọc
            rvHV.setAdapter(new HocVienAdapter(ketQuaLoc));
        });

        // Chức năng quay lại danh sách đầy đủ ban đầu
        findViewById(R.id.btnLietKe).setOnClickListener(v -> rvHV.setAdapter(adapterHV));
    }

    // 8. CÁC HÀM TRỢ GIÚP (HELPER METHODS) - TRÍCH XUẤT TÊN HIỂN THỊ
    private String[] getKHNames() {
        String[] s = new String[dsKH.size()];
        for (int i = 0; i < dsKH.size(); i++) s[i] = dsKH.get(i).tenKhoa + " (" + dsKH.get(i).maKH + ")";
        return s;
    }

    private String[] getHVNames() {
        String[] s = new String[dsHV.size()];
        for (int i = 0; i < dsHV.size(); i++) s[i] = dsHV.get(i).hoTen + " (" + dsHV.get(i).maHV + ")";
        return s;
    }

    // 9. CÁC HÀM XỬ LÝ GIAO DIỆN HỘP THOẠI (DIALOGS)
    // Dialog Thêm/Sửa Khóa học
    private void showKHDialog(KhoaHoc kh) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(kh == null ? "Thêm Khóa Học" : "Sửa Khóa Học");
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(40, 20, 40, 20);

        final EditText eMa = new EditText(this); eMa.setHint("Mã Khóa học");
        final EditText eTen = new EditText(this); eTen.setHint("Tên Khóa học");
        final EditText eCap = new EditText(this); eCap.setHint("Cấp độ (Số thực, VD: 7.5)");
        final EditText ePhi = new EditText(this); ePhi.setHint("Học phí");
        ePhi.setInputType(InputType.TYPE_CLASS_NUMBER);

        l.addView(eMa); l.addView(eTen); l.addView(eCap); l.addView(ePhi);
        b.setView(l);

        if (kh != null) {
            eMa.setText(kh.maKH); eMa.setEnabled(false);
            eTen.setText(kh.tenKhoa); eCap.setText(kh.capDo); ePhi.setText(String.valueOf(kh.hocPhi));
        }

        b.setPositiveButton("Lưu", (d, w) -> {
            try {
                String ma = eMa.getText().toString();
                String ten = eTen.getText().toString();
                String cap = eCap.getText().toString();
                double phi = Double.parseDouble(ePhi.getText().toString());

                if (kh == null) dsKH.add(new KhoaHoc(ma, ten, cap, phi));
                else { kh.tenKhoa = ten; kh.capDo = cap; kh.hocPhi = phi; }
                adapterKH.notifyDataSetChanged();
            } catch (Exception e) {
                Toast.makeText(this, "Vui lòng nhập số hợp lệ!", Toast.LENGTH_SHORT).show();
            }
        });
        b.show();
    }

    // Dialog Thêm/Sửa Học viên
    private void showHVDialog(HocVien hv) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(hv == null ? "Thêm Học Viên" : "Sửa Học Viên");
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(40, 20, 40, 20);

        final EditText eMa = new EditText(this); eMa.setHint("Mã Học viên");
        final EditText eTen = new EditText(this); eTen.setHint("Họ và Tên");
        final EditText eTrinhDo = new EditText(this); eTrinhDo.setHint("Trình độ đầu vào");
        final EditText eSDT = new EditText(this); eSDT.setHint("Số điện thoại");

        l.addView(eMa); l.addView(eTen); l.addView(eTrinhDo); l.addView(eSDT);
        b.setView(l);

        if (hv != null) {
            eMa.setText(hv.maHV); eMa.setEnabled(false);
            eTen.setText(hv.hoTen); eTrinhDo.setText(hv.trinhDoDauVao); eSDT.setText(hv.sdt);
        }

        b.setPositiveButton("Lưu", (d, w) -> {
            String ma = eMa.getText().toString();
            String ten = eTen.getText().toString();
            String trinh = eTrinhDo.getText().toString();
            String sdt = eSDT.getText().toString();

            if (hv == null) dsHV.add(new HocVien(ma, ten, trinh, sdt, "Chưa gán"));
            else { hv.hoTen = ten; hv.trinhDoDauVao = trinh; hv.sdt = sdt; }
            adapterHV.notifyDataSetChanged();
        });
        b.show();
    }
}