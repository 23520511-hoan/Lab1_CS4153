package com.example.lab1_hw2_cs4153;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Khai báo các biến UI
    private EditText edtInput;
    private Button btnSubmit;
    private ImageView imgResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các widget từ XML sang Java (tìm theo ID)
        edtInput = findViewById(R.id.edtInput);
        btnSubmit = findViewById(R.id.btnSubmit);
        imgResult = findViewById(R.id.imgResult);

        // Bắt sự kiện khi người dùng click vào nút Submit
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lấy chữ người dùng nhập vào
                String sentence = edtInput.getText().toString().toLowerCase();

                // Kiểm tra nếu người dùng chưa nhập gì
                if (sentence.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a sentence!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // LOGIC PHÂN TÍCH CẢM XÚC (Mock API)
                // Nếu có chứa các từ tiêu cực -> Hiện mặt mếu
                if (sentence.contains("don't") || sentence.contains("no") || sentence.contains("bad")) {
                    imgResult.setImageResource(R.drawable.sad_face);
                }
                // Ngược lại -> Hiện mặt cười
                else {
                    imgResult.setImageResource(R.drawable.happy_face);
                }
            }
        });
    }
}