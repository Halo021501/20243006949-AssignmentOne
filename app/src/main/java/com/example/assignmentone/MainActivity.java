package com.example.assignmentone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // If you rename one of these handlers, update its name in both home layouts too.
    public void showFacilities(View view) {
        showClicked(R.string.facilities);
        openTopic(0);
    }

    public void showEvents(View view) {
        showClicked(R.string.events);
        openTopic(1);
    }

    public void showClubs(View view) {
        showClicked(R.string.clubs);
        openTopic(2);
    }

    public void showSupport(View view) {
        showClicked(R.string.support);
        openTopic(3);
    }

    private void showClicked(int label) {
        String message = getString(R.string.topic_clicked, getString(label));
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    /**
     * The detail screen can use the topic number to find the text and icon.
     * @param topic which topic to show (0 to 3)
     */
    private void openTopic(int topic) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC, topic);
        startActivity(intent);
    }
}
