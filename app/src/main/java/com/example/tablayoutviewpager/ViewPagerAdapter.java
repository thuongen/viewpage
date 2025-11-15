package com.example.tablayoutviewpager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new ListFragment();
            case 1:
                return new GridFragment();
            case 2:
                return new StaggeredFragment();
            default:
                return new ListFragment();
        }
    }

    @Override
    public int getItemCount() {
        // Chúng ta có 3 tab
        return 3;
    }
}
