package com.student.endemikdb.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.student.endemikdb.R;
import com.student.endemikdb.util.ThemeHelper;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private HomeFragment homeFragment;
    private FavoriteFragment favoriteFragment;
    private CreditsFragment creditsFragment;
    private SettingsFragment settingsFragment;
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.initTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        if (savedInstanceState == null) {
            homeFragment = new HomeFragment();
            favoriteFragment = new FavoriteFragment();
            creditsFragment = new CreditsFragment();
            settingsFragment = new SettingsFragment();

            activeFragment = homeFragment;
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragmentContainer, homeFragment, "home")
                    .add(R.id.fragmentContainer, favoriteFragment, "favorite").hide(favoriteFragment)
                    .add(R.id.fragmentContainer, creditsFragment, "credits").hide(creditsFragment)
                    .add(R.id.fragmentContainer, settingsFragment, "settings").hide(settingsFragment)
                    .commit();
        } else {
            homeFragment = (HomeFragment) getSupportFragmentManager().findFragmentByTag("home");
            favoriteFragment = (FavoriteFragment) getSupportFragmentManager().findFragmentByTag("favorite");
            creditsFragment = (CreditsFragment) getSupportFragmentManager().findFragmentByTag("credits");
            settingsFragment = (SettingsFragment) getSupportFragmentManager().findFragmentByTag("settings");

            // Restore active fragment or default to home
            activeFragment = homeFragment;
            if (favoriteFragment != null && !favoriteFragment.isHidden()) activeFragment = favoriteFragment;
            else if (creditsFragment != null && !creditsFragment.isHidden()) activeFragment = creditsFragment;
            else if (settingsFragment != null && !settingsFragment.isHidden()) activeFragment = settingsFragment;
        }

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                selectedFragment = homeFragment;
            } else if (itemId == R.id.nav_favorite) {
                selectedFragment = favoriteFragment;
                if (favoriteFragment != null && favoriteFragment.isAdded()) {
                    favoriteFragment.refreshData();
                }
            } else if (itemId == R.id.nav_credits) {
                selectedFragment = creditsFragment;
            } else if (itemId == R.id.nav_settings) {
                selectedFragment = settingsFragment;
            }

            if (selectedFragment != null && selectedFragment != activeFragment) {
                getSupportFragmentManager().beginTransaction()
                        .hide(activeFragment)
                        .show(selectedFragment)
                        .commit();
                activeFragment = selectedFragment;
            }
            return true;
        });
    }
}