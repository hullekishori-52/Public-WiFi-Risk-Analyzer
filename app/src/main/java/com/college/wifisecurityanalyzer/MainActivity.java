package com.college.wifisecurityanalyzer;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvWifi;
    private TextView tvTotal, tvSafe, tvRisk;
    private Button btnScan;
    private RecyclerView listWifi;
    private ProgressBar progressScan;

    private List<ScanResult> scanResults;   // Holds scan results

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ----- initialise UI -------------------------------------------------
        tvWifi   = findViewById(R.id.tvWifi);
        tvTotal  = findViewById(R.id.tvTotal);
        tvSafe   = findViewById(R.id.tvSafe);
        tvRisk   = findViewById(R.id.tvRisk);
        btnScan  = findViewById(R.id.btnScan);
        listWifi = findViewById(R.id.listWifi);
        progressScan = findViewById(R.id.progressScan);

        listWifi.setLayoutManager(new LinearLayoutManager(this));

        // ----- scan button ----------------------------------------------------
        btnScan.setOnClickListener(v -> {
            progressScan.setVisibility(View.VISIBLE);
            tvWifi.setText("🔍 Scanning Wi‑Fi...");
            tvTotal.setText("-");
            tvSafe.setText("-");
            tvRisk.setText("-");
            checkPermissionAndScan();
        });
    }

    // ------------------------------------------------------------------------
    // Permission handling
    // ------------------------------------------------------------------------
    private void checkPermissionAndScan() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        } else {
            scanWifiList();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1 && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            scanWifiList();
        } else {
            progressScan.setVisibility(View.GONE);
            tvWifi.setText("Permission required to scan Wi‑Fi");
        }
    }

    // ------------------------------------------------------------------------
    // Scan & display Wi‑Fi networks
    // ------------------------------------------------------------------------
    private void scanWifiList() {
        WifiManager wifiManager = (WifiManager) getApplicationContext()
                .getSystemService(Context.WIFI_SERVICE);

        if (!wifiManager.isWifiEnabled()) {
            tvWifi.setText("⚠ Please turn ON Wi‑Fi");
            progressScan.setVisibility(View.GONE);
            return;
        }

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            progressScan.setVisibility(View.GONE);
            return;
        }

        scanResults = wifiManager.getScanResults();

        if (scanResults == null || scanResults.isEmpty()) {
            tvWifi.setText("No Wi‑Fi networks found");
            progressScan.setVisibility(View.GONE);
            tvTotal.setText("0");
            tvSafe.setText("0");
            tvRisk.setText("0");
            return;
        }

        int safeCount = 0;
        int riskCount = 0;

        for (ScanResult result : scanResults) {
            String cap = result.capabilities.toUpperCase();
            if (cap.contains("WPA") || cap.contains("RSN")) {
                safeCount++;
            } else {
                riskCount++; // Open or WEP networks are risky
            }
        }

        tvTotal.setText(String.valueOf(scanResults.size()));
        tvSafe.setText(String.valueOf(safeCount));
        tvRisk.setText(String.valueOf(riskCount));

        // Use the new RecyclerView adapter with a click callback
        WifiAdapter adapter = new WifiAdapter(this, scanResults, result -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("ssid", result.SSID);
            intent.putExtra("capabilities", result.capabilities);
            intent.putExtra("signal", result.level);
            startActivity(intent);
        });

        listWifi.setAdapter(adapter);
        tvWifi.setText("Select a Wi‑Fi network");
        progressScan.setVisibility(View.GONE);
    }
}
