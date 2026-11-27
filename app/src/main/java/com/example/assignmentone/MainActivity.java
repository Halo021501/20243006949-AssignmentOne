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
        openTopic(view, 0);
    }

    public void showEvents(View view) {
        openTopic(view, 1);
    }

    public void showClubs(View view) {
        openTopic(view, 2);
    }

    public void showSupport(View view) {
        openTopic(view, 3);
    }

    /**
     * The detail screen uses the topic number to find the text and icon.
     * @param button the button that was tapped
     * @param topic which topic to show (0 to 3)
     */
    private void openTopic(View button, int topic) {
        String message = getString(R.string.topic_clicked, button.getContentDescription());
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC, topic);
        startActivity(intent);
    }
}
