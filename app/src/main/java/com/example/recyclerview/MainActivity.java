package com.example.recyclerview;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<ItemData> itemValues;
    private RecyclerView recyclerView;
    private ItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        itemValues = new ArrayList<>();

        for (int i=1; i <=10; i++) {
            ItemData item = new ItemData();
            item.itemTitle = "Title Data -" + i;
            item.itemSubtitle = "subtitle data -" + i;
            itemValues.add(item);
        }
        adapter = new ItemAdapter(this, itemValues);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

    }
    public void addData(View view){
        ItemData item = new ItemData();
        item.itemTitle = "title data - Update";
        item.itemSubtitle = "Subtitle data - update";
        itemValues.add(item);
        adapter.notifyDataSetChanged();
    }
}