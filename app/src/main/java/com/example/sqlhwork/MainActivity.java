package com.example.sqlhwork;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText addUserName, addUserPhone;
    Button addUserButton;
    ListView UserListView;
    ArrayList<User> userList;
    UserAdapter userAdapter;
    database db;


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

        addUserName = findViewById(R.id.addUserName);
        addUserPhone = findViewById(R.id.addUserPhone);
        addUserButton = findViewById(R.id.addUserButton);
        UserListView = findViewById(R.id.UserListView);

        db = new database(getApplicationContext(), "UserDB", null, 1);

        userList = db.getAllUsers();
        userAdapter = new UserAdapter(this, userList);
        UserListView.setAdapter(userAdapter);

        addUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                long id = db.addUser(addUserName.getText().toString(), addUserPhone.getText().toString());
                Toast.makeText(MainActivity.this, "Added new user with ID " + id, Toast.LENGTH_SHORT).show();
                addUserName.setText("");
                addUserPhone.setText("");
                userList.clear();
                userList.addAll(db.getAllUsers());
                userAdapter.notifyDataSetChanged();
            }
        });

        UserListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + String.valueOf(userList.get(position).getPhoneNumber())));
                startActivity(intent);
            }
        });

        UserListView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                db.deleteUser(userList.get(position).getID());
                Toast.makeText(MainActivity.this, "Deleted user with ID " + userList.get(position).getID(), Toast.LENGTH_SHORT).show();
                userList.clear();
                userList.addAll(db.getAllUsers());
                userAdapter.notifyDataSetChanged();
                return true;
            }
        });

    }
}