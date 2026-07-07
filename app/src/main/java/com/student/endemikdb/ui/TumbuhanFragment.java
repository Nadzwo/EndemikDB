package com.student.endemikdb.ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.student.endemikdb.R;
import com.student.endemikdb.adapter.EndemikAdapter;
import com.student.endemikdb.data.local.EndemikEntity;
import com.student.endemikdb.repository.EndemikRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TumbuhanFragment extends Fragment {

    private RecyclerView rvEndemik;
    private EndemikAdapter adapter;
    private EndemikRepository repository;
    private LinearLayout layoutEmpty;
    private TextView tvEmptyIcon, tvEmptyMessage;
    private ExecutorService executorService;
    private Handler handler;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        executorService = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        rvEndemik = view.findViewById(R.id.rvEndemik);
        layoutEmpty = view.findViewById(R.id.layoutEmpty);
        tvEmptyIcon = view.findViewById(R.id.tvEmptyIcon);
        tvEmptyMessage = view.findViewById(R.id.tvEmptyMessage);

        repository = new EndemikRepository(requireContext());

        adapter = new EndemikAdapter(requireContext());
        adapter.setOnItemClickCallback(endemik -> {
            DetailActivity.start(requireContext(), endemik.getId());
        });

        rvEndemik.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvEndemik.setAdapter(adapter);

        loadData("");

        return view;
    }

    public void filterData(String query) {
        loadData(query);
    }

    private void loadData(String query) {
        if (executorService == null || executorService.isShutdown()) {
            executorService = Executors.newSingleThreadExecutor();
        }
        executorService.execute(() -> {
            if (getContext() == null) return; // Screen is closing or not ready

            if (repository == null) {
                repository = new EndemikRepository(getContext());
            }

            List<EndemikEntity> list;
            if (query.isEmpty()) {
                list = repository.getByTipe("Tumbuhan");
            } else {
                list = repository.searchByTipeAndNama("Tumbuhan", query);
            }

            handler.post(() -> {
                if (!isAdded()) return;

                if (list.isEmpty()) {
                    layoutEmpty.setVisibility(View.VISIBLE);
                    rvEndemik.setVisibility(View.GONE);
                    tvEmptyIcon.setText("🔍");
                    tvEmptyMessage.setText(R.string.no_data);
                } else {
                    layoutEmpty.setVisibility(View.GONE);
                    rvEndemik.setVisibility(View.VISIBLE);
                    adapter.setListEndemik(list);
                }
            });
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
        if (repository != null) {
            repository.shutdown();
        }
    }
}