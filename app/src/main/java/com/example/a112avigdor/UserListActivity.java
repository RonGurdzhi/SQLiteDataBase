package com.example.a112avigdor;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class UserListActivity extends AppCompatActivity {

    DBHelper myDb;
    ListView listView;
    ArrayList<String> listItem;
    ArrayAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        myDb = new DBHelper(this);
        listView = findViewById(R.id.listView);
        listItem = new ArrayList<>();

        viewData();
    }

    private void viewData() {
        Cursor cursor = myDb.getAllData();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                String data = "Name: " + cursor.getString(1) + " " + cursor.getString(2) + "\n" +
                        "Phone: " + cursor.getString(3) + "\n" +
                        "City: " + cursor.getString(4);

                listItem.add(data);
            }

            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem);
            listView.setAdapter(adapter);
        }
    }
}