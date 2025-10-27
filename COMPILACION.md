# Instrucciones de Compilación y Solución de Problemas

## 🔧 Pasos para Compilar la Aplicación

### 1. Sincronizar el Proyecto
```bash
# En Android Studio, hacer clic en "Sync Project with Gradle Files"
# O desde terminal:
./gradlew clean
./gradlew build
```

### 2. Verificar Dependencias
Asegúrate de que todas las dependencias estén correctamente descargadas:
- osmdroid-android:6.1.18
- androidx.fragment:fragment:1.6.2
- play-services-location:21.0.1
- play-services-maps:18.2.0

### 3. Limpiar y Reconstruir
```bash
./gradlew clean
./gradlew assembleDebug
```

## ⚠️ Solución de Problemas Comunes

### Error: "Package not installed"
Los mensajes como "Package com.example.openstreetmap_27_10_25 is not installed" son normales del sistema Android y no afectan la funcionalidad de la app.

### Error: "Pinning is deprecated"
El warning "Pinning is deprecated since Android Q" es del sistema Android y no afecta la aplicación.

### Problemas de Permisos
Si la app no puede acceder a internet o ubicación:
1. Verificar que los permisos estén en AndroidManifest.xml
2. En Android 6+ (API 23+), algunos permisos requieren solicitud en tiempo de ejecución

### Problemas con el Mapa
Si el mapa no se carga:
1. Verificar conexión a internet
2. Verificar permisos de INTERNET y ACCESS_NETWORK_STATE
3. Asegurar que osmdroid esté correctamente configurado

## 🚀 Ejecutar la Aplicación

### Desde Android Studio:
1. Conectar dispositivo Android o iniciar emulador
2. Hacer clic en "Run" (▶️)
3. Seleccionar dispositivo de destino
4. La app se instalará y ejecutará automáticamente

### Desde Terminal:
```bash
./gradlew installDebug
adb shell am start -n com.example.openstreetmap_27_10_25/.MainActivity
```

## 📱 Probar la Aplicación

### Funcionalidades a Probar:
1. **Formulario**: Escribir una dirección y presionar "Buscar"
2. **Geocodificación**: Verificar que encuentre la ubicación
3. **Mapa**: Confirmar que se centre en la ubicación encontrada
4. **Marcador**: Verificar que aparezca el marcador
5. **Gestos**: Probar zoom (pellizco) y movimiento (arrastre)

### Direcciones de Prueba:
- "Madrid, España"
- "París, Francia" 
- "Londres, Reino Unido"
- "Nueva York, Estados Unidos"
- "Tokyo, Japón"

## 🔍 Debugging

### Logs Útiles:
```bash
# Ver logs de la aplicación
adb logcat | grep "openstreetmap"

# Ver logs específicos de osmdroid
adb logcat | grep "osmdroid"

# Ver logs de geocoding
adb logcat | grep "Geocoder"
```

### Verificar Estado de la App:
```bash
# Verificar que la app esté instalada
adb shell pm list packages | grep openstreetmap

# Verificar permisos
adb shell dumpsys package com.example.openstreetmap_27_10_25 | grep permission
```

## 📋 Checklist de Verificación

- [ ] Proyecto compila sin errores
- [ ] Dependencias descargadas correctamente
- [ ] Permisos configurados en AndroidManifest.xml
- [ ] Layouts XML creados y referenciados
- [ ] Fragments se comunican correctamente
- [ ] Mapa se carga y muestra tiles
- [ ] Geocodificación funciona
- [ ] Marcadores se agregan correctamente
- [ ] Gestos de zoom y movimiento funcionan
- [ ] App maneja errores gracefully
