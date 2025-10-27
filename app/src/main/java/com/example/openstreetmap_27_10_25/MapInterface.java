package com.example.openstreetmap_27_10_25;

/**
 * Interfaz para comunicación entre FormFragment y MapFragment
 * Permite que el FormFragment comunique coordenadas al MapFragment
 * y que el MapFragment comunique direcciones encontradas al FormFragment
 */
public interface MapInterface {
    /**
     * Método para agregar un marcador en el mapa con las coordenadas especificadas
     * @param latitude Latitud de la ubicación
     * @param longitude Longitud de la ubicación
     * @param address Dirección encontrada para mostrar en el marcador
     */
    void addMarkerToMap(double latitude, double longitude, String address);
    
    /**
     * Método para centrar el mapa en las coordenadas especificadas
     * @param latitude Latitud de la ubicación
     * @param longitude Longitud de la ubicación
     */
    void centerMapOnLocation(double latitude, double longitude);
    
    /**
     * Método para mostrar una dirección encontrada en el FormFragment
     * @param address Dirección encontrada mediante geocodificación inversa
     */
    void showAddressInForm(String address);
    
    /**
     * Método para guardar el marcador actual
     * @param latitude Latitud del marcador
     * @param longitude Longitud del marcador
     * @param address Dirección del marcador
     */
    void saveCurrentMarker(double latitude, double longitude, String address);
    
    /**
     * Método para cargar marcadores guardados en el mapa
     */
    void loadSavedMarkers();
    
    /**
     * Método para mostrar la lista de marcadores guardados
     */
    void showSavedMarkersList();
}
