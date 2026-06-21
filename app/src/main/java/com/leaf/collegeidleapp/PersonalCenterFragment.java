package com.leaf.collegeidleapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class PersonalCenterFragment extends Fragment {

    private TextView tvStuNumber;
    private String stuNum;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_personal_center, container, false);

        if (getArguments() != null) {
            stuNum = getArguments().getString("username");
        }

        tvStuNumber = view.findViewById(R.id.tv_student_number);
        tvStuNumber.setText(stuNum);

        // 个人信息
        Button btnUserInfo = view.findViewById(R.id.btn_user_info);
        btnUserInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), MyInfoActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("stu_number1", stuNum);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        // 我的发布
        Button btnMyGoods = view.findViewById(R.id.btn_my_goods);
        btnMyGoods.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), MyCommodityActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("stu_id", stuNum);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        // 我的收藏
        Button btnMyCollection = view.findViewById(R.id.btn_my_collection);
        btnMyCollection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), MyCollectionActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("stuId", stuNum);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        // 修改密码
        Button btnModifyPwd = view.findViewById(R.id.btn_modify_password);
        btnModifyPwd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ModifyPwdActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("stu_number", stuNum);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        // 关于系统
        Button btnAboutApp = view.findViewById(R.id.btn_about_app);
        btnAboutApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), AboutAppActivity.class);
                startActivity(intent);
            }
        });

        // 退出登录
        Button btnLogout = view.findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(getActivity())
                        .setTitle("提示:")
                        .setMessage("确认退出系统吗?")
                        .setIcon(R.drawable.baseline_account_circle_24)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                                Intent intent = new Intent(getActivity(), LoginActivity.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                                getActivity().finish();
                            }
                        })
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        })
                        .show();
            }
        });

        return view;
    }
}