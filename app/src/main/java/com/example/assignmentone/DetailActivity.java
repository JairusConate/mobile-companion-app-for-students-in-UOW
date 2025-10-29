package com.example.assignmentone;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ================= Load Data from Intent + Arrays =================
        int index = getIntent().getIntExtra("TOPIC_INDEX", 0);

        // Load arrays from resources (using your array.xml)
        String[] topic = getResources().getStringArray(R.array.topic_titles);
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);

        // ================= Find views =================
        TextView bannerTitleView = findViewById(R.id.detailTitle);
        TextView contentTitleView = findViewById(R.id.contentTitle);
        TextView contentBodyView = findViewById(R.id.contentBody);
        ImageView iconView = findViewById(R.id.detailIcon);

        // ================= Apply values dynamically =================
        bannerTitleView.setText(topic[index]);
        contentTitleView.setText(titles[index]);
        contentBodyView.setText(contents[index]);

        // Set image dynamically
        @SuppressLint("DiscouragedApi") int imageResId = getResources().getIdentifier(
                images[index].trim(),
                "drawable",
                getPackageName()
        );
        iconView.setImageResource(imageResId);
    }
}