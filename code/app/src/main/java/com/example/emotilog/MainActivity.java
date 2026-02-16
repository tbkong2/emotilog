package com.example.emotilog;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Emoticon> dataList; /** declares main activity arraylist*/
    private TabPagerAdapter adapter; /** declare tab page adapter to make tab function */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        dataList = new ArrayList<Emoticon>(); /** create new object*/
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager2 viewPager = findViewById(R.id.viewPager); /** assign tab structure*/
        adapter = new TabPagerAdapter(this);
        viewPager.setAdapter(adapter);
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) ->{
            switch (position) {
                case 0: tab.setText("Home"); break;
                case 1: tab.setText("History"); break;
                case 2: tab.setText("Summary"); break;
            }
        }).attach(); /** Create 3 tabs, a home history log and summary*/

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void AddEmoji(Emoticon e) {
        dataList.add(e);
    }/** Add it to datalist array function*/
    public ArrayList<Emoticon> getEmoticonLog(){
        return dataList;
    } /** Getter for the datalist*/
    public void notifyHistorytab() { /** History tab updater*/
        HistoryFragment hf = adapter.getHistoryFragment();
        if (hf != null) hf.refreshList();
    }
}