package com.example.implicitintents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText websiteInput;
    private EditText locationInput;
    private EditText textInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        websiteInput = findViewById(R.id.editTextText);
        locationInput = findViewById(R.id.editTextText2);
        textInput = findViewById(R.id.editTextText3);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ce aplikacijo odpre povezava, prikazemo prejeti URI.
        Uri receivedUri = getIntent().getData();
        if (receivedUri != null) {
            TextView receivedLink = findViewById(R.id.receivedLink);
            receivedLink.setText(getString(R.string.received_link, receivedUri.toString()));
            receivedLink.setVisibility(View.VISIBLE);
        }
    }

    public void openWebsite(View view) {
        String website = websiteInput.getText().toString().trim();

        if (website.isEmpty()) {
            Toast.makeText(this, R.string.enter_website, Toast.LENGTH_SHORT).show();
            return;
        }

        // Ce uporabnik izpusti zacetek naslova, dodamo https://.
        if (!website.startsWith("https://") && !website.startsWith("http://")) {
            website = "https://" + website;
        }

        Uri websiteUri = Uri.parse(website);
        Intent intent = new Intent(Intent.ACTION_VIEW, websiteUri);

        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.no_browser, Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, R.string.no_browser, Toast.LENGTH_SHORT).show();
        }
    }

    public void openLocation(View view) {
        String location = locationInput.getText().toString().trim();

        if (location.isEmpty()) {
            Toast.makeText(this, R.string.enter_location, Toast.LENGTH_SHORT).show();
            return;
        }

        // Uri.encode poskrbi tudi za presledke in posebne znake v imenu.
        Uri locationUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent intent = new Intent(Intent.ACTION_VIEW, locationUri);

        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.no_maps, Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, R.string.no_maps, Toast.LENGTH_SHORT).show();
        }
    }

    public void shareText(View view) {
        String text = textInput.getText().toString();

        if (text.trim().isEmpty()) {
            Toast.makeText(this, R.string.enter_text, Toast.LENGTH_SHORT).show();
            return;
        }

        ShareCompat.IntentBuilder builder = new ShareCompat.IntentBuilder(this);
        builder.setType("text/plain");
        builder.setText(text);
        builder.setChooserTitle(R.string.share_title);

        try {
            builder.startChooser();
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.no_share_app, Toast.LENGTH_SHORT).show();
        }
    }
}

