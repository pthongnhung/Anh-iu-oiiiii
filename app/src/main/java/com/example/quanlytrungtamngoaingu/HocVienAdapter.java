package com.example.quanlytrungtamngoaingu;

import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HocVienAdapter extends RecyclerView.Adapter<HocVienAdapter.HVViewHolder> {
    private ArrayList<HocVien> list;
    public HocVienAdapter(ArrayList<HocVien> list) { this.list = list; }

    @NonNull @Override
    public HVViewHolder onCreateViewHolder(@NonNull ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_hoc_vien, p, false);
        return new HVViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HVViewHolder h, int pos) {
        HocVien hv = list.get(pos);
        h.tvTen.setText(hv.hoTen);
        h.tvInfo.setText("Mã: " + hv.maHV + " | SĐT: " + hv.sdt + " | Trình độ: " + hv.trinhDoDauVao + " | Khóa: " + hv.maKH);
    }

    @Override public int getItemCount() { return list.size(); }

    class HVViewHolder extends RecyclerView.ViewHolder {
        TextView tvTen, tvInfo;
        public HVViewHolder(View v) {
            super(v);
            tvTen = v.findViewById(R.id.tvTenHV); // Đảm bảo ID này có trong item_hoc_vien.xml
            tvInfo = v.findViewById(R.id.tvChiTietHV);
        }
    }
}