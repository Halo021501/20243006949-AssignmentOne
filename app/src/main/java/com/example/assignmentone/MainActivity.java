package com.example.assignmentone;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void showFacilities(View view) {
        showClicked(R.string.facilities);
    }

    public void showEvents(View view) {
        showClicked(R.string.events);
    }

    public void showClubs(View view) {
        showClicked(R.string.clubs);
    }

    public void showSupport(View view) {
        showClicked(R.string.support);
    }

    private void showClicked(int label) {
        String message = getString(R.string.topic_clicked, getString(label));
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
