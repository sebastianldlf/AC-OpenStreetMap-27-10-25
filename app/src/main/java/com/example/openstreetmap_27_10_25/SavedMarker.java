package com.example.openstreetmap_27_10_25;

/**
 * Modelo de datos para representar un marcador guardado
 * Contiene toda la información necesaria para recrear un marcador
 */
public class SavedMarker {
    private String id;
    private String address;
    private double latitude;
    private double longitude;
    private long timestamp;
    private String description;

    // Constructor por defecto
    public SavedMarker() {}

    // Constructor completo
    public SavedMarker(String id, String address, double latitude, double longitude, String description) {
        this.id = id;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.description = description;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Convierte el objeto a una representación de string para almacenamiento
     */
    public String toStorageString() {
        return id + "|" + address + "|" + latitude + "|" + longitude + "|" + timestamp + "|" + description;
    }

    /**
     * Crea un objeto SavedMarker desde una representación de string
     */
    public static SavedMarker fromStorageString(String data) {
        String[] parts = data.split("\\|");
        if (parts.length >= 6) {
            SavedMarker marker = new SavedMarker();
            marker.setId(parts[0]);
            marker.setAddress(parts[1]);
            marker.setLatitude(Double.parseDouble(parts[2]));
            marker.setLongitude(Double.parseDouble(parts[3]));
            marker.setTimestamp(Long.parseLong(parts[4]));
            marker.setDescription(parts[5]);
            return marker;
        }
        return null;
    }

    @Override
    public String toString() {
        return address != null ? address : "Marcador sin dirección";
    }
}
