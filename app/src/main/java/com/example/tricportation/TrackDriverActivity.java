package com.example.tricportation;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.MapsInitializer;

public class TrackDriverActivity extends AppCompatActivity implements OnMapReadyCallback {

    private MapView mapView;
    private GoogleMap googleMapInstance;

    int position = 0;
    Handler handler = new Handler();
    private static final String MAPVIEW_BUNDLE_KEY = "MapViewBundleKey";

    // Fake coordinates to simulate movement
    LatLng[] route = new LatLng[]{
            new LatLng(14.5995, 120.9842),   // Manila
            new LatLng(14.6000, 120.9850),
            new LatLng(14.6005, 120.9860),
            new LatLng(14.6010, 120.9870),
            new LatLng(14.6020, 120.9880),
            new LatLng(14.6030, 120.9890),
            new LatLng(14.6040, 120.9900),
            new LatLng(14.6050, 120.9920),  // toward Quezon Blvd
    };

    Marker driverMarker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_driver);

        TextView txtDriver = findViewById(R.id.txtDriver);

        // Animate the text
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                position++;
                txtDriver.setText("Driver distance: " + (10 - position) + " mins away");

                if (position < 10) {
                    handler.postDelayed(this, 1000);
                }
            }
        }, 1000);

        // MapView setup
        Bundle mapBundle = null;
        if (savedInstanceState != null) {
            mapBundle = savedInstanceState.getBundle(MAPVIEW_BUNDLE_KEY);
        }

        mapView = findViewById(R.id.mapView);
        mapView.onCreate(mapBundle);
        mapView.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        MapsInitializer.initialize(this);
        googleMapInstance = googleMap;

        googleMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        googleMap.getUiSettings().setZoomControlsEnabled(true);

        // Start marker at first point
        driverMarker = googleMap.addMarker(new MarkerOptions()
                .position(route[0])
                .title("Driver"));

        // Move camera to first point
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(route[0], 16));

        // Start driver movement animation
        startDriverMovement();
    }

    private void startDriverMovement() {
        Handler moveHandler = new Handler();

        moveHandler.postDelayed(new Runnable() {
            int i = 0;

            @Override
            public void run() {
                if (i < route.length) {
                    driverMarker.setPosition(route[i]);
                    googleMapInstance.animateCamera(CameraUpdateFactory.newLatLng(route[i]));
                    i++;
                    moveHandler.postDelayed(this, 2000); // moves every 2 seconds
                }
            }
        }, 2000);
    }

    // MapView lifecycle
    @Override public void onResume() { super.onResume(); mapView.onResume(); }
    @Override public void onStart() { super.onStart(); mapView.onStart(); }
    @Override public void onStop() { super.onStop(); mapView.onStop(); }
    @Override public void onPause() { mapView.onPause(); super.onPause(); }
    @Override public void onDestroy() { mapView.onDestroy(); super.onDestroy(); }
    @Override public void onLowMemory() { super.onLowMemory(); mapView.onLowMemory(); }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        Bundle mapBundle = outState.getBundle(MAPVIEW_BUNDLE_KEY);
        if (mapBundle == null) {
            mapBundle = new Bundle();
            outState.putBundle(MAPVIEW_BUNDLE_KEY, mapBundle);
        }

        mapView.onSaveInstanceState(mapBundle);
    }
}
