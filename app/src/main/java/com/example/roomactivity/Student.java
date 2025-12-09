package com.example.roomactivity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "students")
public class Student {
    @PrimaryKey
    @NonNull
    public String studentId;

    public String name;
    public int quiz1;
    public int midterm;
    public int finalExam;

    public Student(@NonNull String studentId, String name, int quiz1, int midterm, int finalExam) {
        this.studentId = studentId;
        this.name = name;
        this.quiz1 = quiz1;
        this.midterm = midterm;
        this.finalExam = finalExam;
    }

    public int getTotalScore() {
        // Assuming max score is 100.
        return quiz1 + midterm + finalExam;
    }
}
