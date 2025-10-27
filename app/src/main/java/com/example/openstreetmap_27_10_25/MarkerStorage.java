package com.example.openstreetmap_27_10_25;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Clase para manejar la persistencia de marcadores guardados
 * Utiliza SharedPreferences para almacenar los marcadores
 */
public class MarkerStorage {
    private static final String PREFS_NAME = "saved_markers";
    private static final String MARKERS_KEY = "markers_list";
    private static final String MARKER_COUNT_KEY = "marker_count";
    
    private Context context;
    private SharedPreferences preferences;

    public MarkerStorage(Context context) {
        this.context = context;
        this.preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Guarda un marcador en el almacenamiento
     * @param marker Marcador a guardar
     * @return true si se guardó correctamente
     */
    public boolean saveMarker(SavedMarker marker) {
        try {
            List<SavedMarker> markers = loadAllMarkers();
            
            // Generar ID único si no tiene uno
            if (marker.getId() == null || marker.getId().isEmpty()) {
                marker.setId(UUID.randomUUID().toString());
            }
            
            // Verificar si ya existe un marcador con el mismo ID
            boolean exists = false;
            for (int i = 0; i < markers.size(); i++) {
                if (markers.get(i).getId().equals(marker.getId())) {
                    markers.set(i, marker);
                    exists = true;
                    break;
                }
            }
            
            // Si no existe, agregarlo
            if (!exists) {
                markers.add(marker);
            }
            
            // Guardar la lista actualizada
            saveMarkersList(markers);
            
            Toast.makeText(context, "Marcador guardado correctamente", Toast.LENGTH_SHORT).show();
            return true;
        } catch (Exception e) {
            Toast.makeText(context, "Error al guardar marcador: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    /**
     * Carga todos los marcadores guardados
     * @return Lista de marcadores guardados
     */
    public List<SavedMarker> loadAllMarkers() {
        List<SavedMarker> markers = new ArrayList<>();
        
        try {
            int count = preferences.getInt(MARKER_COUNT_KEY, 0);
            
            for (int i = 0; i < count; i++) {
                String markerData = preferences.getString(MARKERS_KEY + "_" + i, null);
                if (markerData != null) {
                    SavedMarker marker = SavedMarker.fromStorageString(markerData);
                    if (marker != null) {
                        markers.add(marker);
                    }
                }
            }
        } catch (Exception e) {
            Toast.makeText(context, "Error al cargar marcadores: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        
        return markers;
    }

    /**
     * Elimina un marcador por su ID
     * @param markerId ID del marcador a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean deleteMarker(String markerId) {
        try {
            List<SavedMarker> markers = loadAllMarkers();
            
            // Buscar y eliminar el marcador
            boolean removed = false;
            for (int i = markers.size() - 1; i >= 0; i--) {
                if (markers.get(i).getId().equals(markerId)) {
                    markers.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                saveMarkersList(markers);
                Toast.makeText(context, "Marcador eliminado", Toast.LENGTH_SHORT).show();
                return true;
            } else {
                Toast.makeText(context, "Marcador no encontrado", Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (Exception e) {
            Toast.makeText(context, "Error al eliminar marcador: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    /**
     * Guarda la lista completa de marcadores
     * @param markers Lista de marcadores a guardar
     */
    private void saveMarkersList(List<SavedMarker> markers) {
        SharedPreferences.Editor editor = preferences.edit();
        
        // Limpiar marcadores anteriores
        int oldCount = preferences.getInt(MARKER_COUNT_KEY, 0);
        for (int i = 0; i < oldCount; i++) {
            editor.remove(MARKERS_KEY + "_" + i);
        }
        
        // Guardar nuevos marcadores
        editor.putInt(MARKER_COUNT_KEY, markers.size());
        
        for (int i = 0; i < markers.size(); i++) {
            editor.putString(MARKERS_KEY + "_" + i, markers.get(i).toStorageString());
        }
        
        editor.apply();
    }

    /**
     * Obtiene el número de marcadores guardados
     * @return Cantidad de marcadores guardados
     */
    public int getMarkerCount() {
        return preferences.getInt(MARKER_COUNT_KEY, 0);
    }

    /**
     * Verifica si hay marcadores guardados
     * @return true si hay marcadores guardados
     */
    public boolean hasMarkers() {
        return getMarkerCount() > 0;
    }

    /**
     * Elimina todos los marcadores guardados
     */
    public void clearAllMarkers() {
        try {
            SharedPreferences.Editor editor = preferences.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(context, "Todos los marcadores han sido eliminados", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(context, "Error al eliminar marcadores: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
