package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.MenuInflater;
import android.view.View;
import android.widget.ListView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Contact> ContactList;
    private Adapter ListAdapter;
    private ListView listView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Khởi tạo ListView
        listView = findViewById(R.id.listView);

        // Khởi tạo ArrayList
        ContactList = new ArrayList<>();

        // Thêm dữ liệu mẫu vào ContactList
        ContactList.add(new Contact(1, "avatar1", "Nguyễn Văn A", "0123456789"));
        ContactList.add(new Contact(2, "avatar2", "Trần Thị B", "0987654321"));
        ContactList.add(new Contact(3, "avatar3", "Lê Văn C", "0912345678"));
        ContactList.add(new Contact(4, "avatar4", "Phạm Thị D", "0909090909"));
        ContactList.add(new Contact(5, "avatar5", "Hoàng Văn E", "0888888888"));

        // Khởi tạo Adapter và gán vào ListView
        ListAdapter = new Adapter(ContactList, this);
        listView.setAdapter(ListAdapter);
    }

    public void add(View view) {
        Intent intent = new Intent(MainActivity.this , AddContact.class);
        startActivityForResult(intent, 100);
    }
}