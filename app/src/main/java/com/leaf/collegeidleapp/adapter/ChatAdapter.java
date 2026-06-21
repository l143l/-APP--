package com.leaf.collegeidleapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leaf.collegeidleapp.R;
import com.leaf.collegeidleapp.ChatFragment;

import java.util.List;

public class ChatAdapter extends BaseAdapter {

    private Context context;
    private List<ChatFragment.ChatUser> users;
    private LayoutInflater inflater;

    public ChatAdapter(Context context, List<ChatFragment.ChatUser> users) {
        this.context = context;
        this.users = users;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() { return users.size(); }

    @Override
    public Object getItem(int position) { return users.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.layout_chat_item, parent, false);
        }
        ChatFragment.ChatUser user = users.get(position);
        TextView tvName = convertView.findViewById(R.id.tv_name);
        TextView tvLast = convertView.findViewById(R.id.tv_last_message);
        ImageView ivAvatar = convertView.findViewById(R.id.iv_avatar);  // 获取头像控件

        tvName.setText(user.getName());
        tvLast.setText(user.getLastMessage());

        // 根据用户名设置头像
        String name = user.getName();
        if ("Whisper_lx".equals(name)) {
            ivAvatar.setImageResource(R.drawable.avatar_whisper_lx); // 替换为您的图片资源
        } else if ("Echo".equals(name)) {
            ivAvatar.setImageResource(R.drawable.avatar_echo);
        } else {
            ivAvatar.setImageResource(R.drawable.baseline_person_24); // 默认图标
        }

        return convertView;
    }
}