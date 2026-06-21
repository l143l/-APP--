package com.leaf.collegeidleapp;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MainContainerActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_container);

        viewPager = findViewById(R.id.viewPager);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // 获取用户名
        String username = getIntent().getStringExtra("username");
        Bundle bundle = new Bundle();
        bundle.putString("username", username);

        // 准备 Fragment 列表
        final List<Fragment> fragmentList = new ArrayList<>();
        HomeFragment homeFragment = new HomeFragment();
        homeFragment.setArguments(bundle);
        CartFragment cartFragment = new CartFragment();
        cartFragment.setArguments(bundle);
        AddCommodityFragment addFragment = new AddCommodityFragment();
        addFragment.setArguments(bundle);
        ChatFragment chatFragment = new ChatFragment();
        chatFragment.setArguments(bundle);
        PersonalCenterFragment personalFragment = new PersonalCenterFragment();
        personalFragment.setArguments(bundle);

        fragmentList.add(homeFragment);
        fragmentList.add(cartFragment);
        fragmentList.add(addFragment);
        fragmentList.add(chatFragment);
        fragmentList.add(personalFragment);

        // 适配器
        viewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                return fragmentList.get(position);
            }

            @Override
            public int getCount() {
                return fragmentList.size();
            }
        });

        // 默认显示首页（索引0）
        viewPager.setCurrentItem(0);
        bottomNavigation.setSelectedItemId(R.id.navigation_home);

        // BottomNavigation 点击事件
        bottomNavigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.navigation_home: viewPager.setCurrentItem(0); return true;
                    case R.id.navigation_cart: viewPager.setCurrentItem(1); return true;
                    case R.id.navigation_add: viewPager.setCurrentItem(2); return true;
                    case R.id.navigation_chat: viewPager.setCurrentItem(3); return true;
                    case R.id.navigation_personal: viewPager.setCurrentItem(4); return true;
                }
                return false;
            }
        });

        // ViewPager 滑动时同步 BottomNavigation 选中状态
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {}

            @Override
            public void onPageSelected(int position) {
                switch (position) {
                    case 0: bottomNavigation.setSelectedItemId(R.id.navigation_home); break;
                    case 1: bottomNavigation.setSelectedItemId(R.id.navigation_cart); break;
                    case 2: bottomNavigation.setSelectedItemId(R.id.navigation_add); break;
                    case 3: bottomNavigation.setSelectedItemId(R.id.navigation_chat); break;
                    case 4: bottomNavigation.setSelectedItemId(R.id.navigation_personal); break;
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {}
        });
    }

    // 供 AddCommodityFragment 调用，发布成功后切换到首页
    public void switchToHome() {
        viewPager.setCurrentItem(0);
    }
}