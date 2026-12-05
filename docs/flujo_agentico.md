# Documentación del Flujo de Trabajo Asistido (Agéntico)

## 1. Objetivo
Diseñar, implementar, documentar y validar el caso de uso **Despachar Notificación de Préstamo Bibliográfico** aplicando el patrón creacional **Factory Method** en Java, permitiendo que variantes concretas de un creador definan qué canal de notificación instanciar mientras se mantiene estable el flujo general de negocio, entregando código en español, diagramas UML en SVG e infografía.

## 2. Entradas
* **Especificación funcional:** Flujo estable de notificación de vencimiento de préstamos en biblioteca con dos variantes de entrega (`DespachadorCorreoBiblioteca` y `DespachadorSmsBiblioteca`).
* **Criterios de aceptación:**
  * Clase creadora base (`ServicioNotificacionPrestamo`) con flujo estable y método de fábrica abstracto (`crearNotificacion()`).
  * Al menos dos creadores concretos (`DespachadorCorreoBiblioteca` y `DespachadorSmsBiblioteca`) que seleccionen productos distintos (`NotificacionCorreoElectronico` y `NotificacionSms`).
  * Flujo común desacoplado de las clases concretas, operando exclusivamente mediante la interfaz `NotificacionPrestamo`.
  * Explicación detallada de la diferencia entre **Factory Method** y **Simple Factory** en `README.md`.
* **Entregables obligatorios:** Código Java organizado en carpetas en español, `README.md`, `docs/flujo_agentico.md`, diagramas UML en `.svg` dentro de `docs/uml/` y `docs/infografia_patron.pdf`.

## 3. Pasos del Flujo de Trabajo
1. **Diseño de jerarquía Creator y Product:** Definición de la interfaz `NotificacionPrestamo`, las implementaciones `NotificacionCorreoElectronico` y `NotificacionSms`, la clase abstracta `ServicioNotificacionPrestamo` y sus dos subclases concretas.
2. **Implementación del flujo estable:** Codificación de `notificarVencimientoPrestamo(...)` en `ServicioNotificacionPrestamo` sin importaciones hacia productos concretos.
3. **Generación de diagramas UML en SVG:** Creación de `diagrama_clases.svg` y `diagrama_secuencia.svg` ilustrando los roles del patrón Factory Method y la invocación polimórfica de `crearNotificacion()`.
4. **Elaboración de documentación e infografía:** Redacción de `README.md` (incluyendo comparativa contra Simple Factory), `docs/flujo_agentico.md` y diseño de `docs/infografia_patron.pdf`.
5. **Validación de compilación y estructura:** Verificación de paquetes Java, rutas de entregables y contenido visual de los archivos `.svg` y `.pdf`.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA / Agente de Codificación (LLM):** Utilizado para estructurar los paquetes Java, implementar la jerarquía de creadores y productos, generar los diagramas UML en SVG y redactar la documentación.
* **Compilador y Entorno Java (JDK):** `javac` y `java` para compilar los paquetes `productos` y `creador` y ejecutar la demostración en `Main.java`.
* **Generador de Documentos PDF (ReportLab / Python):** Creación de la infografía `docs/infografia_patron.pdf`.
* **Control de Versiones (Git) y Navegador Web:** Control de versiones del repositorio e inspección visual de los diagramas `.svg`.

## 5. Archivos Generados
* `src/mx/com/cuh/biblioteca/productos/NotificacionPrestamo.java`
* `src/mx/com/cuh/biblioteca/productos/NotificacionCorreoElectronico.java`
* `src/mx/com/cuh/biblioteca/productos/NotificacionSms.java`
* `src/mx/com/cuh/biblioteca/creador/ServicioNotificacionPrestamo.java`
* `src/mx/com/cuh/biblioteca/creador/DespachadorCorreoBiblioteca.java`
* `src/mx/com/cuh/biblioteca/creador/DespachadorSmsBiblioteca.java`
* `src/mx/com/cuh/biblioteca/Main.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana del Flujo Asistido
* **Verificación de desacoplamiento del flujo común:** Se inspeccionó `ServicioNotificacionPrestamo.java` comprobando que únicamente importa `NotificacionPrestamo` y nunca referencia `NotificacionCorreoElectronico` ni `NotificacionSms`.
* **Revisión de la comparativa con Simple Factory:** Se verificó que `README.md` contraste claramente herencia polimórfica y cumplimiento de OCP frente a una fábrica centralizada con condicionales.
* **Inspección visual de UML e Infografía:** Se revisó la claridad tipográfica y estructural de `diagrama_clases.svg`, `diagrama_secuencia.svg` y `docs/infografia_patron.pdf`.
