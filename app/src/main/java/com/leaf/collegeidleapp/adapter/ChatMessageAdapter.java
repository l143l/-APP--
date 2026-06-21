package com.leaf.collegeidleapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leaf.collegeidleapp.ChatDetailActivity;
import com.leaf.collegeidleapp.R;

import java.util.List;

public class ChatMessageAdapter extends BaseAdapter {

    private Context context;
    private List<ChatDetailActivity.ChatMessage> messages;
    private LayoutInflater inflater;
    private String opponentName;

    public ChatMessageAdapter(Context context, List<ChatDetailActivity.ChatMessage> messages, String opponentName) {
        this.context = context;
        this.messages = messages;
        this.opponentName = opponentName;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() { return messages.size(); }

    @Override
    public Object getItem(int position) { return messages.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.layout_chat_message, parent, false);
        }
        ChatDetailActivity.ChatMessage msg = messages.get(position);

//        // 获取根布局并设置 margin
//        LinearLayout root = (LinearLayout) convertView;
//        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) root.getLayoutParams();
//        // 将 dp 转换为 px
//        int marginPx = (int) (20 * context.getResources().getDisplayMetrics().density);
//        params.topMargin = marginPx;
//        params.bottomMargin = marginPx;
//        root.setLayoutParams(params);

        LinearLayout leftContainer = convertView.findViewById(R.id.left_container);
        LinearLayout rightContainer = convertView.findViewById(R.id.right_container);
        TextView tvLeft = convertView.findViewById(R.id.tv_left_text);
        TextView tvRight = convertView.findViewById(R.id.tv_right_text);
        ImageView ivLeftAvatar = convertView.findViewById(R.id.iv_left_avatar);
        ImageView ivRightAvatar = convertView.findViewById(R.id.iv_right_avatar);

        if (msg.isMine()) {
            // 自己消息：右侧显示头像
            leftContainer.setVisibility(View.GONE);
            rightContainer.setVisibility(View.VISIBLE);
            tvRight.setText(msg.getText());
            // 自己的头像使用 avatar_user
            ivRightAvatar.setImageResource(R.drawable.avatar_user);
        } else {
            // 对方消息：左侧显示头像
            leftContainer.setVisibility(View.VISIBLE);
            rightContainer.setVisibility(View.GONE);
            tvLeft.setText(msg.getText());
            // 根据对方用户名设置头像
            if ("Whisper_lx".equals(opponentName)) {
                ivLeftAvatar.setImageResource(R.drawable.avatar_whisper_lx);
            } else if ("Echo".equals(opponentName)) {
                ivLeftAvatar.setImageResource(R.drawable.avatar_echo);
            } else {
                // 默认头像（可选）
                ivLeftAvatar.setImageResource(R.drawable.baseline_account_circle_24);
            }
        }
        return convertView;
    }
}