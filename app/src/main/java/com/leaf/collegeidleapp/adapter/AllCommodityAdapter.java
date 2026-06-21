package com.leaf.collegeidleapp.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leaf.collegeidleapp.R;
import com.leaf.collegeidleapp.bean.Commodity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AllCommodityAdapter extends BaseAdapter {

    private Context context;
    private LayoutInflater layoutInflater;
    private List<Commodity> commodities = new ArrayList<>();
    HashMap<Integer, View> location = new HashMap<>();

    public AllCommodityAdapter(Context context) {
        this.context = context;
        layoutInflater = LayoutInflater.from(context);
    }

    public void setData(List<Commodity> commodities) {
        this.commodities = commodities;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return commodities.size();
    }

    @Override
    public Object getItem(int position) {
        return commodities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (location.get(position) == null) {
            convertView = layoutInflater.inflate(R.layout.layout_all_commodity, null);
            Commodity commodity = (Commodity) getItem(position);
            holder = new ViewHolder(convertView, commodity);
            location.put(position, convertView);
            convertView.setTag(holder);
        } else {
            convertView = location.get(position);
            holder = (ViewHolder) convertView.getTag();
        }
        return convertView;
    }

    static class ViewHolder {
        ImageView ivCommodity;
        TextView tvTitle, tvType, tvDescription, tvPrice;

        public ViewHolder(View itemView, Commodity commodity) {
            tvTitle = itemView.findViewById(R.id.tv_name);
            tvType = itemView.findViewById(R.id.tv_type);
            tvPrice = itemView.findViewById(R.id.tv_price);
            tvDescription = itemView.findViewById(R.id.tv_description);
            ivCommodity = itemView.findViewById(R.id.iv_commodity);

            tvTitle.setText(commodity.getTitle());
            tvDescription.setText(commodity.getDescription());
            tvPrice.setText(String.valueOf(commodity.getPrice()) + "元");
            tvType.setText(commodity.getCategory());

            // 安全处理图片
            byte[] picture = commodity.getPicture();
            if (picture != null && picture.length > 0) {
                Bitmap img = BitmapFactory.decodeByteArray(picture, 0, picture.length);
                ivCommodity.setImageBitmap(img);
            } else {
                // 设置默认占位图，防止崩溃
                ivCommodity.setImageResource(R.drawable.icon_logo);
            }
        }
    }
}