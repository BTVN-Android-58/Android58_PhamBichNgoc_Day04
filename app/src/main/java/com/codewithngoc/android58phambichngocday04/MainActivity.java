package com.codewithngoc.android58phambichngocday04;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtContent;
    private TextView btnReadMore;
    private boolean isExpanded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Xử lý System Bars (Padding cho tai thỏ, thanh điều hướng)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ View
        txtContent = findViewById(R.id.txtContent);
        btnReadMore = findViewById(R.id.btnReadMore);

        // Xử lý sự kiện Click Read More / Collapse
        btnReadMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleDescription();
            }
        });
    }

    private void toggleDescription() {
        if (isExpanded) {
            // Nếu đang mở -> Thu nhỏ lại
            txtContent.setMaxLines(3); // Giới hạn 3 dòng
            btnReadMore.setText("Read More");
            isExpanded = false;
        } else {
            // Nếu đang đóng -> Mở rộng hết cỡ
            txtContent.setMaxLines(Integer.MAX_VALUE);
            btnReadMore.setText("Collapse");
            isExpanded = true;
        }
    }
}