package com.example.emotilog;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.emotilog.HistoryFragment;
import com.example.emotilog.HomeFragment;
import com.example.emotilog.SummaryFragment;

public class TabPagerAdapter extends FragmentStateAdapter {

    private final HomeFragment homeFragment = new HomeFragment();
    private final HistoryFragment historyFragment = new HistoryFragment();
    private final SummaryFragment summaryFragment = new SummaryFragment();
    /** Definition of all the tabs*/
    public TabPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    } /** Constructor for the tabpageradapter*/

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return homeFragment;
            case 1: return historyFragment;
            case 2: return summaryFragment;
            default: return homeFragment;
        }
    } /** assigning the position of all the tabs default will be the home tab*/

    @Override
    public int getItemCount() {
        return 3;  /** 3 tabs only*/
    }

    public HistoryFragment getHistoryFragment() {
        return historyFragment;
    }  /** getter for just the history tab*/
}
