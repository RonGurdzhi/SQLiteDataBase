package com.example.a112avigdor;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DBHelper myDb;
    EditText editName, editSurname, editPhone, editCity;
    Button btnAddData, btnViewData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDb = new DBHelper(this);

        editName = findViewById(R.id.etName);
        editSurname = findViewById(R.id.etSurname);
        editPhone = findViewById(R.id.etPhone);
        editCity = findViewById(R.id.etCity);
        btnAddData = findViewById(R.id.btnAdd);
        btnViewData = findViewById(R.id.btnView);

        AddData();
        ViewData();
    }

    public void AddData() {
        btnAddData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editName.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter name", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isInserted = myDb.insertData(
                        editName.getText().toString(),
                        editSurname.getText().toString(),
                        editPhone.getText().toString(),
                        editCity.getText().toString()
                );

                if (isInserted) {
                    Toast.makeText(MainActivity.this, "Saved", Toast.LENGTH_LONG).show();
                    editName.setText("");
                    editSurname.setText("");
                    editPhone.setText("");
                    editCity.setText("");
                } else {
                    Toast.makeText(MainActivity.this, "\\False", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    public void ViewData() {
        btnViewData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, UserListActivity.class);
                startActivity(intent);
            }
        });
    }
}