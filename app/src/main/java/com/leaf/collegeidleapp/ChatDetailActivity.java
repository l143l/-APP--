package com.leaf.collegeidleapp;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leaf.collegeidleapp.adapter.ChatMessageAdapter;

import java.util.ArrayList;
import java.util.List;

public class ChatDetailActivity extends AppCompatActivity {

    private ListView lvMessages;
    private EditText etInput;
    private Button btnSend;
    private ChatMessageAdapter adapter;
    private List<ChatMessage> messages = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_detail);

        String username = getIntent().getStringExtra("username");
        TextView tvTitle = findViewById(R.id.tv_title);
        tvTitle.setText(username);

        // 返回
        TextView tvBack = findViewById(R.id.tv_back);
        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        lvMessages = findViewById(R.id.lv_messages);
        etInput = findViewById(R.id.et_input);
        btnSend = findViewById(R.id.btn_send);

        // 模拟消息数据
        if ("Whisper_lx".equals(username)) {
            messages.add(new ChatMessage("你好同学，请问樱桃新鲜吗？", false));
            messages.add(new ChatMessage("很新鲜的", true));
        } else if ("Echo".equals(username)) {
            messages.add(new ChatMessage("你好学姐，安卓开发资料可以商量吗？", false));
            messages.add(new ChatMessage("当然可以，加我QQ详聊吧", true));
        }

        adapter = new ChatMessageAdapter(this, messages, username);
        lvMessages.setAdapter(adapter);

        // 发送消息（仅模拟，不存储）
        // 发送消息（仅模拟，不存储）
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = etInput.getText().toString().trim();
                if (!text.isEmpty()) {
                    messages.add(new ChatMessage(text, true));
                    adapter.notifyDataSetChanged();
                    lvMessages.setSelection(adapter.getCount() - 1);
                    etInput.setText("");
                    // 模拟对方自动回复
                    if (text.contains("价格") || text.contains("多少钱")) {
                        messages.add(new ChatMessage("价格很实惠，可以见面谈", false));
                        adapter.notifyDataSetChanged();
                        lvMessages.setSelection(adapter.getCount() - 1);
                    }
                }
            }
        });
    }

    // 消息类
    public static class ChatMessage {
        private String text;
        private boolean isMine; // true=自己，false=对方

        private String username; // 新增：消息所属用户的名称

        public ChatMessage(String text, boolean isMine) {
            this.text = text;
            this.isMine = isMine;
        }

        public String getText() { return text; }
        public boolean isMine() { return isMine; }
    }
}