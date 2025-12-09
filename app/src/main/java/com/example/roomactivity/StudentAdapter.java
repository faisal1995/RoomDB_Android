package com.example.roomactivity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> studentList;

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        if (studentList != null) {
            Student student = studentList.get(position);
            holder.textName.setText(student.name);
            holder.textId.setText("ID: " + student.studentId);
            holder.textQuiz.setText("Quiz: " + student.quiz1);
            holder.textMidterm.setText("Mid: " + student.midterm);
            holder.textFinal.setText("Final: " + student.finalExam);

            int total = student.quiz1 + student.midterm + student.finalExam;
            holder.textTotal.setText("Total: " + total + "%");
        }
    }

    @Override
    public int getItemCount() {
        return studentList == null ? 0 : studentList.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView textName, textId, textQuiz, textMidterm, textFinal, textTotal;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.textName);
            textId = itemView.findViewById(R.id.textId);
            textQuiz = itemView.findViewById(R.id.textQuiz);
            textMidterm = itemView.findViewById(R.id.textMidterm);
            textFinal = itemView.findViewById(R.id.textFinal);
            textTotal = itemView.findViewById(R.id.textTotal);
        }
    }
}
