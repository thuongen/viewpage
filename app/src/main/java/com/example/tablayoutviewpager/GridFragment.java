package com.example.tablayoutviewpager;

import android.annotation.SuppressLint;
import android.media.RouteListingPreference;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class GridFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) RecyclerView recyclerView = view.findViewById(R.id.recycler_view);

        // Sử dụng GridLayoutManager với 2 cột
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        List<Item> items = new ArrayList<>();
        items.add(new Item("Dòng sông thơ mộng", R.drawable.m3)); // Giả sử bạn có image_1.png
        items.add(new Item("Ngọn núi hùng vĩ", R.drawable.m1));
        items.add(new Item("Bãi biển xanh", R.drawable.ic_launcher_background));
        items.add(new Item("Thành phố về đêm", R.drawable.m1));
        items.add(new Item("Khu rừng bí ẩn", R.drawable.m2));


        int[] imageIds = {R.drawable.m1, R.drawable.m2, R.drawable.m3, R.drawable.m2, R.drawable.m1};

        for (int i = 6; i <= 20; i++) {
            items.add(new Item("List Item #" + i, imageIds[(i - 1) % imageIds.length])); // Lấy ảnh xoay vòng
        }

        ItemAdapter adapter = new ItemAdapter(items);
        recyclerView.setAdapter(adapter);
        return view;
    }
}
