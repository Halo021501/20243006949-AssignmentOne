package com.example.assignmentone;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends Activity {
    static final String EXTRA_TOPIC = "com.example.assignmentone.TOPIC";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // The four arrays have to line up. No topic number? Fall back to Facilities at 0.
        int topic = getIntent().getIntExtra(EXTRA_TOPIC, 0);
        Resources resources = getResources();
        String[] names = resources.getStringArray(R.array.topic_names);
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] content = resources.getStringArray(R.array.string_array_content);
        String[] images = resources.getStringArray(R.array.string_array_images);

        TextView nameView = findViewById(R.id.topic_name);
        TextView titleView = findViewById(R.id.detail_title);
        TextView contentView = findViewById(R.id.detail_content);
        ImageView iconView = findViewById(R.id.topic_icon);

        nameView.setText(names[topic]);
        titleView.setText(titles[topic]);
        contentView.setText(content[topic]);
        // The icon names in arrays.xml look like " img_btn_clubs ", spaces and all.
        int imageId = resources.getIdentifier(images[topic].trim(), "drawable", getPackageName());
        iconView.setImageResource(imageId);
    }
}
