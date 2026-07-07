package com.student.endemikdb.ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.student.endemikdb.R;
import com.student.endemikdb.adapter.SectionPagerAdapter;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private EditText etSearch;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private HewanFragment hewanFragment;
    private TumbuhanFragment tumbuhanFragment;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        etSearch = view.findViewById(R.id.etSearch);
        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);

        // Handle recreation: reuse existing fragments if they exist
        if (savedInstanceState != null) {
            hewanFragment = (HewanFragment) getChildFragmentManager().findFragmentByTag("f0");
            tumbuhanFragment = (TumbuhanFragment) getChildFragmentManager().findFragmentByTag("f1");
        }

        if (hewanFragment == null) hewanFragment = new HewanFragment();
        if (tumbuhanFragment == null) tumbuhanFragment = new TumbuhanFragment();

        setupViewPager();
        setupSearch();

        return view;
    }

    private Handler handler;

    private void setupViewPager() {
        List<Fragment> fragments = new ArrayList<>();
        fragments.add(hewanFragment);
        fragments.add(tumbuhanFragment);

        SectionPagerAdapter adapter = new SectionPagerAdapter(this, fragments);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            if (position == 0) tab.setText(R.string.tab_hewan);
            else tab.setText(R.string.tab_tumbuhan);
        }).attach();
    }

    private void setupSearch() {
        handler = new Handler(Looper.getMainLooper());
        etSearch.addTextChangedListener(new TextWatcher() {
            private Runnable searchRunnable;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (searchRunnable != null) {
                    handler.removeCallbacks(searchRunnable);
                }

                searchRunnable = () -> {
                    String query = s.toString().trim();
                    if (viewPager.getCurrentItem() == 0) {
                        hewanFragment.filterData(query);
                    } else {
                        tumbuhanFragment.filterData(query);
                    }
                };

                handler.postDelayed(searchRunnable, 300); // Debounce delay 300ms
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}