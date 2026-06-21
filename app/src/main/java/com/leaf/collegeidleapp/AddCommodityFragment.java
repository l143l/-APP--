package com.leaf.collegeidleapp;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.leaf.collegeidleapp.bean.Commodity;
import com.leaf.collegeidleapp.util.CommodityDbHelper;

import java.io.ByteArrayOutputStream;

public class AddCommodityFragment extends Fragment {

    private TextView tvStuId;
    private ImageButton ivPhoto;
    private EditText etTitle, etPrice, etPhone, etDescription;
    private Spinner spType;
    private String stuNum;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_commodity, container, false);

        if (getArguments() != null) {
            stuNum = getArguments().getString("username");
        }

        tvStuId = view.findViewById(R.id.tv_student_id);
        tvStuId.setText(stuNum);

        ivPhoto = view.findViewById(R.id.iv_photo);
        ivPhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK, null);
                intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
                startActivityForResult(intent, 1);
            }
        });

        etTitle = view.findViewById(R.id.et_title);
        etPrice = view.findViewById(R.id.et_price);
        etPhone = view.findViewById(R.id.et_phone);
        etDescription = view.findViewById(R.id.et_description);
        spType = view.findViewById(R.id.spn_type);

        Button btnPublish = view.findViewById(R.id.btn_publish);
        btnPublish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (CheckInput()) {
                    Drawable drawable = ivPhoto.getDrawable();
                    if (!(drawable instanceof BitmapDrawable)) {
                        Toast.makeText(getContext(), "请先选择商品图片", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    CommodityDbHelper dbHelper = new CommodityDbHelper(getContext(), CommodityDbHelper.DB_NAME, null, 1);
                    Commodity commodity = new Commodity();

                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    // 缩放图片
                    int maxSize = 800;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > maxSize || height > maxSize) {
                        float scale = Math.min((float) maxSize / width, (float) maxSize / height);
                        int newWidth = Math.round(width * scale);
                        int newHeight = Math.round(height * scale);
                        bitmap = Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);
                    }
                    ByteArrayOutputStream byStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byStream);
                    commodity.setPicture(byStream.toByteArray());

                    commodity.setTitle(etTitle.getText().toString());
                    commodity.setCategory(spType.getSelectedItem().toString());
                    commodity.setPrice(Float.parseFloat(etPrice.getText().toString()));
                    commodity.setPhone(etPhone.getText().toString());
                    commodity.setDescription(etDescription.getText().toString());
                    commodity.setStuId(tvStuId.getText().toString());

                    if (dbHelper.AddCommodity(commodity)) {
                        Toast.makeText(getContext(), "商品信息发布成功!", Toast.LENGTH_SHORT).show();
                        if (getActivity() instanceof MainContainerActivity) {
                            ((MainContainerActivity) getActivity()).switchToHome();
                        }
                    } else {
                        Toast.makeText(getContext(), "商品信息发布失败!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 1 && resultCode == getActivity().RESULT_OK && data != null) {
            Uri uri = data.getData();
            ivPhoto.setImageURI(uri);
        }
    }

    private boolean CheckInput() {
        String title = etTitle.getText().toString();
        String price = etPrice.getText().toString();
        String type = spType.getSelectedItem().toString();
        String phone = etPhone.getText().toString();
        String description = etDescription.getText().toString();

        if (title.trim().isEmpty()) {
            Toast.makeText(getContext(), "商品标题不能为空!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (price.trim().isEmpty()) {
            Toast.makeText(getContext(), "商品价格不能为空!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (type.trim().equals("请选择类别")) {
            Toast.makeText(getContext(), "商品类别未选择!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (phone.trim().isEmpty()) {
            Toast.makeText(getContext(), "手机号码不能为空!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (description.trim().isEmpty()) {
            Toast.makeText(getContext(), "商品描述不能为空!", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}