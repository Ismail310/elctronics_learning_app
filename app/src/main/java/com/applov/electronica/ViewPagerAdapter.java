package com.applov.electronica;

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
                return new CalculatorsFragment();
            case 1:
                return new DatasheetsFragment();
            case 2:
                return new PinoutsFragment();
            case 3:
                return new ResourcesFragment();
            case 4:
                return new PremiumFragment();
            default:
                return new CalculatorsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}