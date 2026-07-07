package com.student.endemikdb.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.student.endemikdb.R;
import com.student.endemikdb.data.local.EndemikEntity;

import java.util.List;

public class EndemikAdapter extends RecyclerView.Adapter<EndemikAdapter.ViewHolder> {

    private List<EndemikEntity> listEndemik;
    private Context context;
    private OnItemClickCallback onItemClickCallback;

    public void setOnItemClickCallback(OnItemClickCallback onItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback;
    }

    public interface OnItemClickCallback {
        void onItemClicked(EndemikEntity endemik);
    }

    public EndemikAdapter(Context context) {
        this.context = context;
    }

    public void setListEndemik(List<EndemikEntity> list) {
        this.listEndemik = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_card_endemik, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EndemikEntity endemik = listEndemik.get(position);

        Glide.with(context)
                .load(endemik.getFoto())
                .placeholder(R.color.green_light)
                .into(holder.ivFoto);

        holder.tvNama.setText(endemik.getNama());
        holder.tvNamaLatin.setText(endemik.getNamaLatin());
        holder.tvAsal.setText(endemik.getAsal());
        holder.tvStatus.setText(endemik.getStatus());

        // Logic warna status badge (agar sudutnya tetap rounded)
        String status = endemik.getStatus();
        if (status != null) {
            int color;
            if (status.equalsIgnoreCase("Terancam")) {
                color = context.getResources().getColor(R.color.status_terancam);
            } else if (status.equalsIgnoreCase("Vulnerabel") || status.equalsIgnoreCase("Rentan")) {
                color = context.getResources().getColor(R.color.status_vulnerabel);
            } else {
                color = context.getResources().getColor(R.color.status_aman);
            }

            GradientDrawable drawable = new GradientDrawable();
            drawable.setCornerRadius(12f);
            drawable.setColor(color);
            holder.tvStatus.setBackground(drawable);
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.white));
            holder.tvStatus.setPadding(24, 4, 24, 4); // padding dalam pixel
        }

        holder.itemView.setOnClickListener(v -> {
            if (onItemClickCallback != null) {
                onItemClickCallback.onItemClicked(endemik);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listEndemik != null ? listEndemik.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFoto;
        TextView tvNama, tvNamaLatin, tvAsal, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFoto = itemView.findViewById(R.id.ivFoto);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvNamaLatin = itemView.findViewById(R.id.tvNamaLatin);
            tvAsal = itemView.findViewById(R.id.tvAsal);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}