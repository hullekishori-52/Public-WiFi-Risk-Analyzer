package com.college.wifisecurityanalyzer;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView tvWifi, tvAdvice;
    Button btnDisconnect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvWifi   = findViewById(R.id.tvWifi);
        tvAdvice = findViewById(R.id.tvAdvice);
        btnDisconnect = findViewById(R.id.btnDisconnect);

        // Retrieve data from intent
        String ssid = getIntent().getStringExtra("ssid");
        String cap  = getIntent().getStringExtra("capabilities");
        int signal = getIntent().getIntExtra("signal", 0);

        // Basic security detection
        String securityType;
        if (cap.contains("WPA3"))       securityType = "WPA3 (Secure)";
        else if (cap.contains("WPA2")) securityType = "WPA2 (Medium)";
        else if (cap.contains("WPA"))  securityType = "WPA (Weak)";
        else                            securityType = "OPEN (Danger)";

        // Determine risk level
        String riskLevel;
        if (securityType.contains("OPEN")) {
            riskLevel = "HIGH RISK";
            tvAdvice.setText("⚠ Avoid passwords\nAvoid banking\nUse mobile data");
        } else if (securityType.contains("WPA3")) {
            riskLevel = "SAFE";
            tvAdvice.setText("✅ Network is safe");
        } else {
            riskLevel = "MEDIUM RISK";
            tvAdvice.setText("⚠ Use carefully\nAvoid sensitive data");
        }

        // Show details
        tvWifi.setText("WiFi: " + ssid +
                "\nSignal: " + signal + " dBm" +
                "\nSecurity: " + securityType +
                "\nRisk: " + riskLevel);
    }
}
