package com.example.ac_google_maps_30102025;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
        Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        return insets;
    });

    SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
        .findFragmentById(R.id.map);
    if (mapFragment != null) {
        mapFragment.getMapAsync(this);
    }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
    LatLng padres1 = new LatLng(-17.748051911525057, -63.16871228966162);
    LatLng padres2 = new LatLng(-17.615412580303065, -62.30233766024657);

    LatLng tios1 = new LatLng(-17.659919471025905, -62.72056282660393);
    LatLng tios2 = new LatLng(-21.169050111642218, -47.82405783112446);

    LatLng abuelos1 = new LatLng(-16.45297884091641, -54.62553180517327);
    LatLng abuelos2 = new LatLng(-16.45719728874455, -54.6297793581527);

    LatLng primos1 = new LatLng(-16.485797326170502, -54.59562318785233);
    LatLng primos2 = new LatLng(-16.46063175592142, -54.63047297739893);

    googleMap.addMarker(new MarkerOptions().position(padres1).title("Padres/Hermana 1")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
    googleMap.addMarker(new MarkerOptions().position(padres2).title("Padres/Hermana 2")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

    googleMap.addMarker(new MarkerOptions().position(tios1).title("Tíos 1")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    googleMap.addMarker(new MarkerOptions().position(tios2).title("Tíos 2")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));

    googleMap.addMarker(new MarkerOptions().position(abuelos1).title("Abuelos 1")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_MAGENTA)));
    googleMap.addMarker(new MarkerOptions().position(abuelos2).title("Abuelos 2")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_MAGENTA)));

    googleMap.addMarker(new MarkerOptions().position(primos1).title("Primos 1")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW)));
    googleMap.addMarker(new MarkerOptions().position(primos2).title("Primos 2")
        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW)));

    LatLngBounds.Builder builder = new LatLngBounds.Builder();
    builder.include(padres1);
    builder.include(padres2);
    builder.include(tios1);
    builder.include(tios2);
    builder.include(abuelos1);
    builder.include(abuelos2);
    builder.include(primos1);
    builder.include(primos2);

    LatLngBounds bounds = builder.build();
    int padding = 200;
    googleMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, padding));
    }
}