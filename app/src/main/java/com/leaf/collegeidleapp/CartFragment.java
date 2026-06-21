package com.leaf.collegeidleapp;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.leaf.collegeidleapp.adapter.MyCollectionAdapter;
import com.leaf.collegeidleapp.bean.Collection;
import com.leaf.collegeidleapp.util.MyCollectionDbHelper;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    private ListView lvCart;
    private MyCollectionAdapter adapter;
    private List<Collection> cartItems = new ArrayList<>();
    private MyCollectionDbHelper dbHelper;
    private String stuId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        lvCart = view.findViewById(R.id.lv_cart);

        // 获取学号（从 Arguments 传入）
        if (getArguments() != null) {
            stuId = getArguments().getString("username");
        }

        dbHelper = new MyCollectionDbHelper(getContext(), MyCollectionDbHelper.DB_NAME, null, 1);
        cartItems = dbHelper.readMyCollections(stuId);
        adapter = new MyCollectionAdapter(getContext());
        adapter.setData(cartItems);
        lvCart.setAdapter(adapter);

        // 长按删除（使用匿名内部类，避免 lambda final 限制）
        lvCart.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Collection collection = (Collection) adapter.getItem(position);
                if (collection != null) {
                    // 从数据库删除
                    dbHelper.deleteMyCollection(collection.getTitle(), collection.getDescription(), collection.getPrice());
                    // 刷新列表
                    cartItems = dbHelper.readMyCollections(stuId);
                    adapter.setData(cartItems);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getContext(), "已从购物车中移除", Toast.LENGTH_SHORT).show();
                }
                return true;
            }
        });

        return view;
    }
}