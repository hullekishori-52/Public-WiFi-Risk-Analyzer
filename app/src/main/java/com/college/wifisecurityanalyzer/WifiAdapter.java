<?xml version="1.0" encoding="utf-8"?>

<LinearLayout
xmlns:android="http://schemas.android.com/apk/res/android"

android:id="@+id/mainLayout"

android:layout_width="match_parent"
android:layout_height="wrap_content"

android:orientation="horizontal"

android:padding="16dp"

android:layout_margin="8dp"

android:background="#1E293B"

android:gravity="center_vertical">

    <!-- WiFi Icon -->

    <TextView
android:id="@+id/tvIcon"

android:layout_width="wrap_content"
android:layout_height="wrap_content"

android:text="📶"

android:textSize="28sp"

android:layout_marginEnd="14dp"/>

    <!-- CENTER CONTENT -->

    <LinearLayout
android:layout_width="0dp"
android:layout_height="wrap_content"

android:layout_weight="1"

android:orientation="vertical">

        <!-- WiFi Name -->

        <TextView
android:id="@+id/tvName"

android:layout_width="wrap_content"
android:layout_height="wrap_content"

android:text="JioFiber"

android:textColor="#FFFFFF"

android:textStyle="bold"

android:textSize="18sp"/>

        <!-- Security -->

        <TextView
android:id="@+id/tvSecurity"

android:layout_width="wrap_content"
android:layout_height="wrap_content"

android:text="WPA2 Security"

android:textColor="#CBD5E1"

android:textSize="14sp"

android:layout_marginTop="2dp"/>

        <!-- Signal -->

        <TextView
android:id="@+id/tvSignal"

android:layout_width="wrap_content"
android:layout_height="wrap_content"

android:text="Strong Signal"

android:textColor="#93C5FD"

android:textSize="13sp"

android:layout_marginTop="2dp"/>
    </LinearLayout>

    <!-- Risk Badge -->

    <TextView
android:id="@+id/tvRisk"

android:layout_width="wrap_content"
android:layout_height="wrap_content"

android:text="SAFE"

android:textStyle="bold"

android:textColor="#FFFFFF"

android:textSize="12sp"

android:paddingHorizontal="10dp"
android:paddingVertical="6dp"

android:background="#2563EB"/>
</LinearLayout>