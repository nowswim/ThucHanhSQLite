package com.example.bai1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class TodoAdapter extends ArrayAdapter<String> {

    private MainActivity mainActivity;

    public TodoAdapter(Context context, List<String> tasks) {
        super(context, 0, tasks);
        this.mainActivity = (MainActivity) context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        String task = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.todo_item, parent, false);
        }

        TextView taskTitle = convertView.findViewById(R.id.task_title);
        ImageView editTask = convertView.findViewById(R.id.edit_task);
        ImageView deleteTask = convertView.findViewById(R.id.delete_task);

        taskTitle.setText(task);

        editTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainActivity.updateTask(task);
            }
        });

        deleteTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainActivity.deleteTask(task);
            }
        });

        return convertView;
    }
}
