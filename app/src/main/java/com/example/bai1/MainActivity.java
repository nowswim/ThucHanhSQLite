package com.example.bai1;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private ListView taskListView;
    private TodoAdapter taskAdapter;
    private List<String> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        db = new DatabaseHelper(this);
        taskListView = findViewById(R.id.list_todo);

        loadTaskList();
    }

    private void loadTaskList() {
        taskList = db.getAllTasks();
        if (taskAdapter == null) {
            taskAdapter = new TodoAdapter(this, taskList);
            taskListView.setAdapter(taskAdapter);
        } else {
            taskAdapter.clear();
            taskAdapter.addAll(taskList);
            taskAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add_task) {
            final EditText taskEditText = new EditText(this);
            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle(R.string.add_task_title)
                    .setMessage(R.string.add_task_message)
                    .setView(taskEditText)
                    .setPositiveButton(R.string.add_button, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            String task = String.valueOf(taskEditText.getText());
                            db.addTodo(task);
                            loadTaskList();
                        }
                    })
                    .setNegativeButton(R.string.cancel_button, null)
                    .create();
            dialog.show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void deleteTask(String task) {
        db.deleteTask(task);
        loadTaskList();
    }

    public void updateTask(String oldTask) {
        final EditText taskEditText = new EditText(this);
        taskEditText.setText(oldTask);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(R.string.update_task_title)
                .setView(taskEditText)
                .setPositiveButton(R.string.update_button, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String newTask = String.valueOf(taskEditText.getText());
                        db.updateTask(oldTask, newTask);
                        loadTaskList();
                    }
                })
                .setNegativeButton(R.string.cancel_button, null)
                .create();
        dialog.show();
    }
}
