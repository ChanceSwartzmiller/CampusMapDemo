package com.example.campusmapdemo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions


class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the map fragment in the XML and initialize it
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    // This function automatically runs the second the map is fully loaded
    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Define Augusta Tech Coordinates
        val augustaTech = LatLng(33.4354, -82.0223)

        // Add the marker
        mMap.addMarker(
            MarkerOptions()
                .position(augustaTech)
                .title("Augusta Technical College")
                .snippet("Campus Location")
        )

        /
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(augustaTech, 15f))
    }
}