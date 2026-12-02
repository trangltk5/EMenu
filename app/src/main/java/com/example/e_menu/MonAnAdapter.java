package com.example.e_menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class MonAnAdapter
        extends RecyclerView.Adapter<MonAnAdapter.MonAnViewHolder> {

    private ArrayList<MonAn> danhSachMonAn;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MonAn monAn);
    }

    public MonAnAdapter(ArrayList<MonAn> danhSachMonAn,
                        OnItemClickListener listener) {

        this.danhSachMonAn = danhSachMonAn;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MonAnViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mon_an, parent, false);

        return new MonAnViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull MonAnViewHolder holder,
            int position) {

        MonAn monAn = danhSachMonAn.get(position);

        holder.tvTenMon.setText(monAn.getTenMon());
        holder.tvMoTa.setText(monAn.getMoTa());

        holder.tvGiaTien.setText(
                String.format("%.0f VND", monAn.getGiaTien())
        );

        if (monAn.getImgUrl() != null && !monAn.getImgUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(monAn.getImgUrl())
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(holder.imgMonAn);
        } else {
            Glide.with(holder.itemView.getContext())
                    .load(R.drawable.ic_launcher_background)
                    .into(holder.imgMonAn);
        }

        holder.btnThemVaoGio.setOnClickListener(v -> {
            listener.onItemClick(monAn);
        });
    }

    @Override
    public int getItemCount() {
        return danhSachMonAn.size();
    }

    public static class MonAnViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgMonAn;
        TextView tvTenMon;
        TextView tvMoTa;
        TextView tvGiaTien;
        Button btnThemVaoGio;

        public MonAnViewHolder(@NonNull View itemView) {
            super(itemView);

            imgMonAn = itemView.findViewById(R.id.imgMonAn);
            tvTenMon = itemView.findViewById(R.id.tvTenMon);
            tvMoTa = itemView.findViewById(R.id.tvMoTa);
            tvGiaTien = itemView.findViewById(R.id.tvGiaTien);
            btnThemVaoGio = itemView.findViewById(R.id.btnThemVaoGio);
        }
    }
}