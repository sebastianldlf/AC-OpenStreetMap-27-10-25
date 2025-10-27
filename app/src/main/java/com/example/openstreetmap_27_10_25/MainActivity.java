package com.example.openstreetmap_27_10_25;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

/**
 * MainActivity que controla ambos fragments: FormFragment y MapFragment
 * Implementa MapInterface para actuar como intermediario entre fragments
 */
public class MainActivity extends AppCompatActivity implements MapInterface {

    private MapFragment mapFragment;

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
        
        // Configurar fragments solo si no existen ya
        if (savedInstanceState == null) {
            setupFragments();
        } else {
            // Recuperar referencia al MapFragment existente
            mapFragment = (MapFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentMapContainer);
        }
    }

    /**
     * Método para configurar y agregar los fragments al layout
     */
    private void setupFragments() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        
        // Agregar FormFragment en la parte superior
        FormFragment formFragment = new FormFragment();
        transaction.add(R.id.fragmentFormContainer, formFragment);
        
        // Agregar MapFragment en la parte inferior
        mapFragment = new MapFragment();
        transaction.add(R.id.fragmentMapContainer, mapFragment);
        
        transaction.commit();
    }

    /**
     * Implementación del método de MapInterface para agregar marcador
     * Delega la responsabilidad al MapFragment
     */
    @Override
    public void addMarkerToMap(double latitude, double longitude, String address) {
        if (mapFragment != null) {
            mapFragment.addMarkerToMap(latitude, longitude, address);
        }
    }

    /**
     * Implementación del método de MapInterface para centrar el mapa
     * Delega la responsabilidad al MapFragment
     */
    @Override
    public void centerMapOnLocation(double latitude, double longitude) {
        if (mapFragment != null) {
            mapFragment.centerMapOnLocation(latitude, longitude);
        }
    }

    /**
     * Implementación del método de MapInterface para mostrar dirección en el formulario
     * Delega la responsabilidad al FormFragment
     */
    @Override
    public void showAddressInForm(String address) {
        FormFragment formFragment = (FormFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentFormContainer);
        if (formFragment != null) {
            formFragment.showAddressInForm(address);
        }
    }

    /**
     * Implementación del método de MapInterface para guardar marcador actual
     * Delega la responsabilidad al MapFragment
     */
    @Override
    public void saveCurrentMarker(double latitude, double longitude, String address) {
        if (mapFragment != null) {
            mapFragment.saveCurrentMarker(latitude, longitude, address);
        }
    }

    /**
     * Implementación del método de MapInterface para cargar marcadores guardados
     * Delega la responsabilidad al MapFragment
     */
    @Override
    public void loadSavedMarkers() {
        if (mapFragment != null) {
            mapFragment.loadSavedMarkers();
        }
    }

    /**
     * Implementación del método de MapInterface para mostrar lista de marcadores guardados
     * Delega la responsabilidad al MapFragment
     */
    @Override
    public void showSavedMarkersList() {
        if (mapFragment != null) {
            mapFragment.showSavedMarkersList();
        }
    }
}