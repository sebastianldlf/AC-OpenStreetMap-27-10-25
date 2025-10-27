package com.example.openstreetmap_27_10_25;

import android.content.Context;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Overlay;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Fragment que contiene y controla el mapa de OpenStreetMap usando osmdroid
 * Implementa MapInterface para recibir coordenadas del FormFragment
 * Maneja doble click para geocodificación inversa
 */
public class MapFragment extends Fragment implements MapInterface {

    private MapView mapView;
    private Marker currentMarker;
    private MapInterface mapInterface;
    private Geocoder geocoder;
    private MarkerStorage markerStorage;
    private List<SavedMarker> savedMarkers;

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
        View view = inflater.inflate(R.layout.fragment_map, container, false);
        
        // Configurar osmdroid
        Configuration.getInstance().load(getContext(), getActivity().getPreferences(getContext().MODE_PRIVATE));
        
        // Inicializar Geocoder y MarkerStorage
        geocoder = new Geocoder(getContext(), Locale.getDefault());
        markerStorage = new MarkerStorage(getContext());
        savedMarkers = new ArrayList<>();
        
        // Inicializar el mapa
        mapView = view.findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setBuiltInZoomControls(true);
        mapView.setMultiTouchControls(true);
        
        // Configurar ubicación inicial (Madrid, España)
        GeoPoint madrid = new GeoPoint(40.4168, -3.7038);
        mapView.getController().setCenter(madrid);
        mapView.getController().setZoom(10);
        
        // Agregar listener de doble click
        setupDoubleClickListener();
        
        // Cargar marcadores guardados automáticamente
        loadSavedMarkers();
        
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) {
            mapView.onDetach();
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mapInterface = null;
    }

    /**
     * Configura el listener de doble click en el mapa
     */
    private void setupDoubleClickListener() {
        mapView.getOverlays().add(new Overlay() {
            @Override
            public boolean onSingleTapConfirmed(android.view.MotionEvent e, MapView mapView) {
                return false;
            }

            @Override
            public boolean onDoubleTap(android.view.MotionEvent e, MapView mapView) {
                // Obtener las coordenadas del punto tocado
                GeoPoint point = (GeoPoint) mapView.getProjection().fromPixels(
                        (int) e.getX(), (int) e.getY());
                
                // Realizar geocodificación inversa
                performReverseGeocoding(point.getLatitude(), point.getLongitude());
                
                return true;
            }
        });
    }

    /**
     * Realiza geocodificación inversa para obtener la dirección de las coordenadas
     * @param latitude Latitud del punto
     * @param longitude Longitud del punto
     */
    private void performReverseGeocoding(double latitude, double longitude) {
        if (!Geocoder.isPresent()) {
            Toast.makeText(getContext(), "El servicio de geocodificación no está disponible", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            List<android.location.Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
            
            if (addresses != null && !addresses.isEmpty()) {
                android.location.Address address = addresses.get(0);
                String fullAddress = address.getAddressLine(0);
                
                if (fullAddress != null && !fullAddress.isEmpty()) {
                    // Agregar marcador en el punto tocado
                    addMarkerToMap(latitude, longitude, fullAddress);
                    
                    // Mostrar la dirección en el FormFragment
                    if (mapInterface != null) {
                        mapInterface.showAddressInForm(fullAddress);
                    }
                    
                    Toast.makeText(getContext(), "Dirección encontrada: " + fullAddress, Toast.LENGTH_LONG).show();
                } else {
                    String coordinates = String.format(Locale.getDefault(), "%.6f, %.6f", latitude, longitude);
                    addMarkerToMap(latitude, longitude, "Coordenadas: " + coordinates);
                    Toast.makeText(getContext(), "No se encontró dirección para estas coordenadas", Toast.LENGTH_SHORT).show();
                }
            } else {
                String coordinates = String.format(Locale.getDefault(), "%.6f, %.6f", latitude, longitude);
                addMarkerToMap(latitude, longitude, "Coordenadas: " + coordinates);
                Toast.makeText(getContext(), "No se encontró dirección para estas coordenadas", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            Toast.makeText(getContext(), "Error al obtener la dirección: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error inesperado: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    /**
     * Implementación del método de MapInterface para agregar un marcador
     * @param latitude Latitud de la ubicación
     * @param longitude Longitud de la ubicación
     * @param address Dirección encontrada
     */
    @Override
    public void addMarkerToMap(double latitude, double longitude, String address) {
        if (mapView == null) return;
        
        // Remover marcador anterior si existe
        if (currentMarker != null) {
            mapView.getOverlays().remove(currentMarker);
        }
        
        // Crear nuevo marcador
        GeoPoint point = new GeoPoint(latitude, longitude);
        currentMarker = new Marker(mapView);
        currentMarker.setPosition(point);
        currentMarker.setTitle("Ubicación encontrada");
        currentMarker.setSnippet(address != null ? address : "Dirección no disponible");
        
        // Agregar marcador al mapa
        mapView.getOverlays().add(currentMarker);
        mapView.invalidate(); // Refrescar el mapa
    }

    /**
     * Implementación del método de MapInterface para centrar el mapa
     * @param latitude Latitud de la ubicación
     * @param longitude Longitud de la ubicación
     */
    @Override
    public void centerMapOnLocation(double latitude, double longitude) {
        if (mapView == null) return;
        
        GeoPoint point = new GeoPoint(latitude, longitude);
        mapView.getController().animateTo(point);
        mapView.getController().setZoom(15); // Zoom más cercano para ver mejor la ubicación
    }

    /**
     * Implementación del método de MapInterface para mostrar dirección en el formulario
     * Este método no se usa en MapFragment, pero es requerido por la interfaz
     * @param address Dirección a mostrar en el formulario
     */
    @Override
    public void showAddressInForm(String address) {
        // Este método no se implementa en MapFragment
        // La funcionalidad se maneja a través de la comunicación con FormFragment
        // mediante el mapInterface en performReverseGeocoding()
    }

    /**
     * Implementación del método de MapInterface para guardar el marcador actual
     * @param latitude Latitud del marcador
     * @param longitude Longitud del marcador
     * @param address Dirección del marcador
     */
    @Override
    public void saveCurrentMarker(double latitude, double longitude, String address) {
        if (currentMarker != null) {
            // Usar las coordenadas del marcador actual si no se proporcionan
            GeoPoint position = currentMarker.getPosition();
            double lat = (latitude != 0) ? latitude : position.getLatitude();
            double lng = (longitude != 0) ? longitude : position.getLongitude();
            String addr = (address != null && !address.isEmpty()) ? address : currentMarker.getSnippet();
            
            SavedMarker marker = new SavedMarker(null, addr, lat, lng, "Marcador guardado");
            if (markerStorage != null) {
                markerStorage.saveMarker(marker);
                savedMarkers.add(marker);
            }
        } else {
            Toast.makeText(getContext(), "No hay marcador actual para guardar", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Implementación del método de MapInterface para cargar marcadores guardados
     */
    @Override
    public void loadSavedMarkers() {
        if (markerStorage != null) {
            savedMarkers = markerStorage.loadAllMarkers();
            
            // Limpiar marcadores guardados anteriores del mapa
            clearSavedMarkersFromMap();
            
            // Agregar marcadores guardados al mapa
            for (SavedMarker savedMarker : savedMarkers) {
                addSavedMarkerToMap(savedMarker);
            }
            
            Toast.makeText(getContext(), "Marcadores guardados cargados: " + savedMarkers.size(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Implementación del método de MapInterface para mostrar la lista de marcadores guardados
     */
    @Override
    public void showSavedMarkersList() {
        if (markerStorage != null) {
            List<SavedMarker> markers = markerStorage.loadAllMarkers();
            
            if (markers.isEmpty()) {
                Toast.makeText(getContext(), "No hay marcadores guardados", Toast.LENGTH_SHORT).show();
            } else {
                // Crear mensaje con la lista de marcadores
                StringBuilder message = new StringBuilder("Marcadores guardados:\n");
                for (int i = 0; i < markers.size(); i++) {
                    SavedMarker marker = markers.get(i);
                    message.append((i + 1)).append(". ").append(marker.getAddress()).append("\n");
                }
                
                Toast.makeText(getContext(), message.toString(), Toast.LENGTH_LONG).show();
            }
        }
    }

    /**
     * Agrega un marcador guardado al mapa
     * @param savedMarker Marcador guardado a agregar
     */
    private void addSavedMarkerToMap(SavedMarker savedMarker) {
        if (mapView == null) return;
        
        GeoPoint point = new GeoPoint(savedMarker.getLatitude(), savedMarker.getLongitude());
        Marker marker = new Marker(mapView);
        marker.setPosition(point);
        marker.setTitle("Marcador Guardado");
        marker.setSnippet(savedMarker.getAddress());
        
        // Agregar marcador al mapa
        mapView.getOverlays().add(marker);
    }

    /**
     * Limpia los marcadores guardados del mapa (mantiene el marcador actual)
     */
    private void clearSavedMarkersFromMap() {
        if (mapView == null) return;
        
        // Obtener todos los overlays
        List<Overlay> overlays = mapView.getOverlays();
        
        // Crear nueva lista sin los marcadores guardados
        List<Overlay> newOverlays = new ArrayList<>();
        
        for (Overlay overlay : overlays) {
            // Mantener el marcador actual y otros overlays que no sean marcadores guardados
            if (overlay == currentMarker || !(overlay instanceof Marker)) {
                newOverlays.add(overlay);
            }
        }
        
        // Reemplazar overlays
        mapView.getOverlays().clear();
        mapView.getOverlays().addAll(newOverlays);
        
        // Agregar de nuevo el marcador actual si existe
        if (currentMarker != null) {
            mapView.getOverlays().add(currentMarker);
        }
    }
}
