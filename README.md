# DS.3E2--Ejercicio-1-Notificador-de-Cambio-de-Temperatura

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio de la estacion meteorologica digital, aplique el patron Observer. Este patron permite establecer una relacion de uno a muchos entre un sujeto central y multiples observadores, de modo que cuando el estado del sujeto cambia, todos los observadores son notificados de forma automatica.

El razonamiento de la solucion fue el siguiente:

* La interfaz (Observador): Define el contrato comun mediante el metodo actualizar. Gracias a esto, cualquier dispositivo visual o pantalla puede suscribirse y recibir cambios de temperatura sin importar como este construida internamente.
* La interfaz (Sujeto): Declara los metodos para registrar, desvincular y notificar a los observadores.
* El Sujeto Concreto (EstacionMeteorologica): Implementa la interfaz Sujeto y mantiene una lista generica de observadores junto con la temperatura actual. Cada vez que se modifica la temperatura con el metodo setTemperatura, la estacion recorre la lista de observadores y llama al metodo actualizar de cada uno.
* Los Observadores Concretos (PantallaEdificio y PantallaOficina): Implementan la interfaz Observador para reaccionar y mostrar la nueva temperatura en la pantalla.

Con esta estructura se logra desacoplar completamente la estacion meteorologica de los dispositivos visuales, permitiendo agregar o quitar pantallas en tiempo de ejecucion sin modificar el codigo del sensor principal.

<img width="890" height="740" alt="image" src="https://github.com/user-attachments/assets/7fabbcc9-3a41-45bb-aa87-717e88e5915f" />
