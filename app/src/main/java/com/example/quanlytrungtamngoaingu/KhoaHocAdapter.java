package com.example.quanlytrungtamngoaingu;

import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class KhoaHocAdapter extends RecyclerView.Adapter<KhoaHocAdapter.KHViewHolder> {
    private ArrayList<KhoaHoc> list;
    public KhoaHocAdapter(ArrayList<KhoaHoc> list) { this.list = list; }

    @NonNull @Override
    public KHViewHolder onCreateViewHolder(@NonNull ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(android.R.layout.simple_list_item_2, p, false);
        return new KHViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull KHViewHolder h, int pos) {
        KhoaHoc kh = list.get(pos);
        h.t1.setText(kh.tenKhoa + " (" + kh.maKH + ")");
        h.t2.setText("Cấp độ: " + kh.capDo + " - Học phí: " + kh.hocPhi);
    }

    @Override public int getItemCount() { return list.size(); }
    class KHViewHolder extends RecyclerView.ViewHolder {
        TextView t1, t2;
        public KHViewHolder(View v) { super(v); t1 = v.findViewById(android.R.id.text1); t2 = v.findViewById(android.R.id.text2); }
    }
}