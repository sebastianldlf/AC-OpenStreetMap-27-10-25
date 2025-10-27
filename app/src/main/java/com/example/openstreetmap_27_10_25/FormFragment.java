package com.example.openstreetmap_27_10_25;

import android.content.Context;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

/**
 * Fragment que contiene el formulario de búsqueda de direcciones
 * Maneja la geocodificación y comunica los resultados al MapFragment
 */
public class FormFragment extends Fragment {

    private EditText editTextAddress;
    private Button buttonSearch;
    private Button buttonSaveMarker;
    private Button buttonShowSavedMarkers;
    private MapInterface mapInterface;
    private Geocoder geocoder;
    private MarkerStorage markerStorage;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        // Verificar que la Activity implementa la interfaz MapInterface
        if (context instanceof MapInterface) {
            mapInterface = (MapInterface) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " debe implementar MapInterface");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_form, container, false);
        
        // Inicializar componentes
        editTextAddress = view.findViewById(R.id.editTextAddress);
        buttonSearch = view.findViewById(R.id.buttonSearch);
        buttonSaveMarker = view.findViewById(R.id.buttonSaveMarker);
        buttonShowSavedMarkers = view.findViewById(R.id.buttonShowSavedMarkers);
        
        // Inicializar Geocoder y MarkerStorage
        geocoder = new Geocoder(getContext(), Locale.getDefault());
        markerStorage = new MarkerStorage(getContext());
        
        // Configurar listeners de los botones
        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchAddress();
            }
        });
        
        buttonSaveMarker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCurrentMarker();
            }
        });
        
        buttonShowSavedMarkers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSavedMarkersList();
            }
        });
        
        return view;
    }

    /**
     * Método para buscar una dirección y geocodificarla
     */
    private void searchAddress() {
        String address = editTextAddress.getText().toString().trim();
        
        if (address.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingrese una dirección", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Verificar si Geocoder está disponible
        if (!Geocoder.isPresent()) {
            Toast.makeText(getContext(), "El servicio de geocodificación no está disponible", Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            // Realizar geocodificación
            List<android.location.Address> addresses = geocoder.getFromLocationName(address, 1);
            
            if (addresses != null && !addresses.isEmpty()) {
                android.location.Address location = addresses.get(0);
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                String fullAddress = location.getAddressLine(0);
                
                // Validar coordenadas
                if (latitude != 0.0 && longitude != 0.0) {
                    // Comunicar las coordenadas al MapFragment
                    if (mapInterface != null) {
                        mapInterface.addMarkerToMap(latitude, longitude, fullAddress);
                        mapInterface.centerMapOnLocation(latitude, longitude);
                    }
                    
                    Toast.makeText(getContext(), "Dirección encontrada: " + fullAddress, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getContext(), "No se pudieron obtener coordenadas válidas", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getContext(), "No se encontró la dirección especificada", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            Toast.makeText(getContext(), "Error al buscar la dirección: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error inesperado: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mapInterface = null;
    }

    /**
     * Método para mostrar una dirección encontrada en el EditText
     * @param address Dirección encontrada mediante geocodificación inversa
     */
    public void showAddressInForm(String address) {
        if (editTextAddress != null && address != null) {
            editTextAddress.setText(address);
            Toast.makeText(getContext(), "Dirección cargada en el formulario", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Método para guardar el marcador actual
     */
    private void saveCurrentMarker() {
        String address = editTextAddress.getText().toString().trim();
        
        if (address.isEmpty()) {
            Toast.makeText(getContext(), "No hay dirección para guardar", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Solicitar al MapFragment que guarde el marcador actual
        if (mapInterface != null) {
            mapInterface.saveCurrentMarker(0, 0, address); // Las coordenadas se obtendrán del marcador actual
        }
    }

    /**
     * Método para mostrar la lista de marcadores guardados
     */
    private void showSavedMarkersList() {
        if (mapInterface != null) {
            mapInterface.showSavedMarkersList();
        }
    }

    /**
     * Método público para guardar un marcador con coordenadas específicas
     * @param latitude Latitud del marcador
     * @param longitude Longitud del marcador
     * @param address Dirección del marcador
     */
    public void saveMarkerWithCoordinates(double latitude, double longitude, String address) {
        if (markerStorage != null) {
            SavedMarker marker = new SavedMarker(null, address, latitude, longitude, "Marcador guardado");
            markerStorage.saveMarker(marker);
        }
    }
}
