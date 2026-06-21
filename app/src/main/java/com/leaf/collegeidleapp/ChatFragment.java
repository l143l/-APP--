package com.leaf.collegeidleapp;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import com.leaf.collegeidleapp.adapter.ChatAdapter;

import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {

    private ListView lvChat;
    private ChatAdapter adapter;
    private List<ChatUser> chatUsers = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);
        lvChat = view.findViewById(R.id.lv_chat);

        // 仅当列表为空时才添加数据，避免重复
        if (chatUsers.isEmpty()) {
            chatUsers.add(new ChatUser("Whisper_lx", "很新鲜的。"));
            chatUsers.add(new ChatUser("Echo", "你好学姐，安卓开发资料可以商量吗？"));
        }

        adapter = new ChatAdapter(getContext(), chatUsers);
        lvChat.setAdapter(adapter);

        lvChat.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ChatUser user = chatUsers.get(position);
                Intent intent = new Intent(getActivity(), ChatDetailActivity.class);
                intent.putExtra("username", user.getName());
                startActivity(intent);
            }
        });

        return view;
    }

    // 内部类（用于数据传递）
    public static class ChatUser {
        private String name;
        private String lastMessage;

        public ChatUser(String name, String lastMessage) {
            this.name = name;
            this.lastMessage = lastMessage;
        }

        public String getName() { return name; }
        public String getLastMessage() { return lastMessage; }
    }
}