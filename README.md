# 📱 EncuestaInteractiva

Aplicación móvil desarrollada con Jetpack Compose en Kotlin, que permite a los usuarios seleccionar sus actividades favoritas mediante casillas de verificación, 
visualizar un resumen en un diálogo emergente y recibir confirmación visual mediante Snackbar y Toast.
## 🧩 Funcionalidades

- Selección múltiple de actividades con `Checkbox`
- Validación de entrada (no permite enviar sin seleccionar)
- Visualización de respuestas en `AlertDialog`
- Confirmación con `Snackbar`
- Advertencia con `Toast` si no hay selección

## 🛠️ Tecnologías

- Kotlin + Jetpack Compose
- Material 3
- Android Studio

## 🚀 Cómo usar

1. El usuario selecciona una o más actividades:
   - Hacer deporte
   - Escuchar música
   - Leer libros

2. Presiona el botón **Enviar respuestas**:
   - Si no hay selección, aparece un `Toast` de advertencia.
   - Si hay selección, se muestra un `AlertDialog` con el resumen.
   - Al confirmar el diálogo, aparece un `Snackbar` como confirmación.

## 📁 Archivos principales

- `MainActivity.kt`: lógica principal
- `EncuestaScreen.kt`: interfaz con Jetpack Compose
- `ui.theme/`: configuración visual

## ✨ Autor

Daniel Parra, Sebastian Lopez, Rigoberto Ayon  
Apasionado por el desarrollo móvil y el diseño modular.

