package com.example.tablayoutviewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.tablayoutviewpager.R;
import com.example.tablayoutviewpager.databinding.FragmentLayoutBinding; // Import
import java.util.ArrayList;
import java.util.List;
import androidx.recyclerview.widget.GridLayoutManager;


public class GridFragment extends Fragment {
    private FragmentLayoutBinding binding;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLayoutBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<ItemData> data = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            data.add(new ItemData("Item " + i, R.mipmap.ic_launcher));
        }

        // Setup RecyclerView với GridLayoutManager
        binding.recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2)); // 2 cột
        binding.recyclerView.setAdapter(new MyRecyclerAdapter(data));
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


}
