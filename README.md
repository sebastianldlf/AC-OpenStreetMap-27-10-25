# Aplicación Android con OpenStreetMap

Esta aplicación Android desarrollada en Java utiliza la librería **osmdroid** para mostrar mapas de OpenStreetMap y permite buscar direcciones mediante geocodificación.

## Características

✅ **Arquitectura con Fragments**: La pantalla se divide en dos secciones usando fragments
✅ **Formulario de búsqueda**: EditText y botón para buscar direcciones
✅ **Mapa interactivo**: Mapa de OpenStreetMap con gestos de zoom y movimiento
✅ **Geocodificación**: Convierte direcciones en coordenadas latitud/longitud
✅ **Geocodificación inversa**: Convierte coordenadas en direcciones mediante doble click
✅ **Marcadores**: Agrega marcadores en el mapa con la ubicación encontrada
✅ **Marcadores guardados**: Sistema completo para guardar, cargar y gestionar marcadores
✅ **Persistencia**: Almacenamiento permanente usando SharedPreferences
✅ **Comunicación bidireccional**: Interfaz Java para comunicación entre componentes
✅ **Doble click en mapa**: Busca dirección del punto tocado y la muestra en el formulario

## Estructura del Proyecto

```
app/src/main/java/com/example/openstreetmap_27_10_25/
├── MainActivity.java          # Activity principal que controla ambos fragments
├── FormFragment.java          # Fragment con formulario de búsqueda
├── MapFragment.java          # Fragment con mapa osmdroid
├── MapInterface.java         # Interfaz para comunicación entre fragments
├── SavedMarker.java          # Modelo de datos para marcadores guardados
└── MarkerStorage.java        # Clase para persistencia de marcadores

app/src/main/res/layout/
├── activity_main.xml         # Layout principal con contenedores para fragments
├── fragment_form.xml         # Layout del formulario de búsqueda
└── fragment_map.xml          # Layout del mapa
```

## Funcionalidades Implementadas

### 1. FormFragment
- **EditText**: Para ingresar direcciones
- **Botón "Buscar"**: Procesa la dirección ingresada
- **Botón "Guardar"**: Guarda el marcador actual
- **Botón "Ver Guardados"**: Muestra lista de marcadores guardados
- **Geocodificación**: Convierte texto a coordenadas usando Geocoder
- **Comunicación**: Envía coordenadas al MapFragment mediante MapInterface

### 2. MapFragment
- **Mapa osmdroid**: Muestra mapas de OpenStreetMap
- **Gestos**: Zoom y movimiento habilitados
- **Marcadores**: Agrega marcadores en ubicaciones encontradas
- **Marcadores guardados**: Carga y muestra marcadores guardados automáticamente
- **Centrado automático**: Mueve el mapa hacia la ubicación encontrada
- **Doble click**: Detecta doble click para geocodificación inversa
- **Geocodificación inversa**: Convierte coordenadas en direcciones
- **Persistencia**: Guarda y carga marcadores usando SharedPreferences

### 3. MainActivity
- **Coordinador**: Maneja ambos fragments
- **Intermediario**: Implementa MapInterface para comunicación
- **Configuración**: Inicializa y configura los fragments

## Dependencias Utilizadas

```kotlin
// Fragment dependencies
implementation("androidx.fragment:fragment:1.6.2")

// OSMDroid dependencies
implementation("org.osmdroid:osmdroid-android:6.1.18")

// Geocoding dependencies
implementation("com.google.android.gms:play-services-location:21.0.1")
implementation("com.google.android.gms:play-services-maps:18.2.0")
```

## Permisos Requeridos

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

## Cómo Usar la Aplicación

### Búsqueda por Dirección:
1. **Ejecutar la app**: La aplicación mostrará el formulario en la parte superior y el mapa en la parte inferior
2. **Ingresar dirección**: Escribir una dirección en el EditText (ej: "Madrid, España")
3. **Buscar**: Presionar el botón "Buscar"
4. **Ver resultado**: El mapa se centrará en la ubicación y mostrará un marcador

### Búsqueda por Coordenadas (Doble Click):
1. **Hacer doble click**: Tocar dos veces rápidamente en cualquier punto del mapa
2. **Ver resultado**: Se agregará un marcador en ese punto y se mostrará la dirección en el formulario
3. **Interactuar**: Usar gestos para hacer zoom y mover el mapa

### Gestión de Marcadores Guardados:
1. **Guardar marcador**: Después de buscar una dirección, presionar "Guardar"
2. **Ver marcadores guardados**: Presionar "Ver Guardados" para ver la lista
3. **Marcadores automáticos**: Los marcadores guardados se cargan automáticamente al iniciar la app
4. **Persistencia**: Los marcadores se guardan permanentemente en el dispositivo

## Ejemplos de Direcciones para Probar

- "Madrid, España"
- "París, Francia"
- "Londres, Reino Unido"
- "Nueva York, Estados Unidos"
- "Tokyo, Japón"

## Notas Técnicas

- **Ubicación inicial**: El mapa inicia centrado en Madrid, España
- **Zoom inicial**: Nivel 10 para vista general
- **Zoom de búsqueda**: Nivel 15 para vista detallada de ubicaciones encontradas
- **Gestos**: Zoom con pellizco y movimiento con arrastre habilitados
- **Marcadores**: Se reemplaza el marcador anterior al buscar una nueva ubicación
- **Doble click**: Detecta toques dobles para geocodificación inversa
- **Comunicación bidireccional**: FormFragment ↔ MapFragment mediante MapInterface
- **Geocodificación inversa**: Convierte coordenadas (lat/lng) en direcciones legibles

## Requisitos del Sistema

- **Android API**: Mínimo 24 (Android 7.0)
- **Target SDK**: 36
- **Java**: Versión 11
- **Conexión a Internet**: Requerida para cargar mapas y geocodificación
