package com.example.roomactivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private AppDatabase db;
    private ExecutorService executorService;
    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StudentAdapter();
        recyclerView.setAdapter(adapter);

        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "student-database").build();

        executorService = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());

        loadData();
    }

    private void loadData() {
        executorService.execute(() -> {
            List<Student> students = db.studentDao().getAllStudents();

            if (students == null || students.isEmpty()) {
                // Read from JSON and insert
                String json = loadJSONFromAsset();
                if (json != null) {
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<Student>>() {}.getType();
                    List<Student> studentList = gson.fromJson(json, listType);
                    if (studentList != null && !studentList.isEmpty()) {
                        db.studentDao().insertAll(studentList);
                        students = studentList;
                    }
                }
            }

            final List<Student> finalStudents = students;
            handler.post(() -> {
                if (finalStudents != null) {
                    adapter.setStudentList(finalStudents);
                }
            });
        });
    }

    private String loadJSONFromAsset() {
        String json = null;
        try {
            InputStream is = getAssets().open("students.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }
}