# Calculate Tip - Kotlin Compose Multiplatform

Este proyecto es una versión refactorizada del codelab original de Android "Calculate Tip", ahora construido utilizando Kotlin Compose Multiplatform. El objetivo principal fue extraer la lógica de negocio y el manejo del estado de la interfaz a un módulo compartido llamado `commonMain`. 

Al implementar un `TipCalculatorViewModel` que extiende la clase multiplataforma `ViewModel`, la aplicación logra con éxito lo siguiente:
* **Reutilización de código:** Tanto la plataforma de Desktop como la de Android comparten exactamente los mismos componentes visuales y la lógica matemática para el cálculo de la propina.
* **Manejo de estado:** El estado de la interfaz (monto de la cuenta, porcentaje de propina, opción de redondeo y resultado final) se encapsula de forma segura y sobrevive a las recomposiciones de pantalla sin perder los datos que ingresa el usuario.
* **Respeto al ciclo de vida:** El `ViewModel` se acopla correctamente al ciclo de vida de su plataforma anfitriona. Se mantiene vivo durante las actualizaciones visuales y solo imprime el mensaje `onCleared()` en la consola cuando la ventana de Desktop o la Actividad de Android se cierran definitivamente.

Cómo ejecutar la aplicación

Desktop
1. Abre el proyecto en IntelliJ IDEA.
2. Espera a que Gradle termine de sincronizar las dependencias.
3. En el menú de configuraciones de ejecución, selecciona **desktop** (o **jvm**).
4. Presiona el botón verde de **Ejecutar**.

Android
1. Activa las "Opciones de desarrollador" en tu dispositivo físico o abre un emulador.
2. En el menú de configuraciones de ejecución de IntelliJ, selecciona **composeApp**.
3. Asegúrate de que tu celular aparezca seleccionado justo al lado de esa opción.
4. Presiona el botón verde de **Ejecutar** para compilar e instalar la app automáticamente.
