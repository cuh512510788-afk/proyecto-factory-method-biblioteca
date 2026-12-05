# Sistema de Gestión de Biblioteca — Caso de Uso con Patrón Factory Method

## 1. Problema y Caso de Uso
En un sistema de gestión de biblioteca, el módulo de **Notificación de Préstamos y Vencimientos** debe alertar a los lectores cuando registran un préstamo o cuando su fecha de devolución está próxima a vencer.

El **flujo general de notificación es estable** para toda la biblioteca:
1. Validar los datos del préstamo (folio, nombre del lector, título del libro y contacto).
2. Construir el mensaje institucional estandarizado con la fecha límite de entrega.
3. Validar el formato del destino de envío.
4. Despachar el aviso y registrar la confirmación del canal utilizado.

Sin embargo, el **canal concreto de entrega varía** según la sede o preferencia operativa:
* **Despachador por Correo Electrónico (`DespachadorCorreoBiblioteca`):** Envía notificaciones detalladas vía servidor SMTP hacia direcciones de correo (`usuario@dominio.com`).
* **Despachador por Mensajería SMS (`DespachadorSmsBiblioteca`):** Envía alertas breves de máximo 160 caracteres vía pasarela móvil hacia números telefónicos de 10 dígitos.

Si el flujo principal instanciara directamente `new NotificacionCorreoElectronico()` o `new NotificacionSms()` mediante condicionales (`if / switch`), cada nuevo canal (como WhatsApp o notificaciones *push*) obligaría a modificar la lógica central de negocio.

El caso de uso **Despachar Notificación de Préstamo Bibliográfico** aplica el patrón **Factory Method** para mantener **estable el flujo general** en una clase creadora base mientras cada subclase creadora decide qué producto concreto instanciar.

---

## 2. Patrón Aplicado: Factory Method (Método de Fábrica)
Se implementó el patrón creacional **Factory Method** con los siguientes roles:
* **Producto (`NotificacionPrestamo`):** Interfaz común que define las operaciones de cualquier medio de aviso (`obtenerCanal()`, `validarDestino(String)`, `enviar(String, String, String)`).
* **Productos Concretos:**
  * `NotificacionCorreoElectronico`: Implementa el envío institucional por correo electrónico con asunto y cuerpo completo.
  * `NotificacionSms`: Implementa el envío por mensaje de texto corto (160 caracteres) con validación de teléfono a 10 dígitos.
* **Creador Base (`ServicioNotificacionPrestamo`):** Clase abstracta que contiene el flujo general estable (`notificarVencimientoPrestamo(...)`) —operando exclusivamente mediante la interfaz `NotificacionPrestamo`— y declara el método de fábrica abstracto `protected abstract NotificacionPrestamo crearNotificacion()`.
* **Creadores Concretos:**
  * `DespachadorCorreoBiblioteca`: Sobrescribe `crearNotificacion()` para retornar `NotificacionCorreoElectronico`.
  * `DespachadorSmsBiblioteca`: Sobrescribe `crearNotificacion()` para retornar `NotificacionSms`.
* **Cliente (`Main`):** Instancia los creadores concretos bajo el tipo base `ServicioNotificacionPrestamo` y ejecuta el mismo flujo sin acoplarse a las clases concretas de producto.

---

## 3. Diferencia frente a Simple Factory

Aunque ambos enfoques encapsulan la creación de objetos, **Simple Factory** y **Factory Method** tienen estructuras y alcances distintos:

1. **Mecanismo de diseño (Clase única vs. Herencia polimórfica):**
   * **Simple Factory** (no es un patrón oficial GoF) centraliza la creación en una sola clase utilitaria (por ejemplo, `FabricaSimpleNotificaciones`) con un método que recibe un parámetro (`"CORREO"` o `"SMS"`) y decide qué clase instanciar mediante `if` o `switch`.
   * **Factory Method** (patrón GoF) define una **jerarquía de creadores**: una clase creadora base declara un método de fábrica abstracto (`crearNotificacion()`) y delega en sus **subclases concretas** la decisión de qué producto instanciar.
2. **Cumplimiento del Principio Abierto/Cerrado (OCP):**
   * En **Simple Factory**, agregar un nuevo tipo de notificación exige modificar el bloque condicional de la fábrica central.
   * En **Factory Method**, agregar un nuevo canal consiste en crear una nueva subclase creadora (por ejemplo, `DespachadorWhatsAppBiblioteca`) sin alterar el código existente.
3. **Integración con un flujo estable:**
   * **Simple Factory** únicamente fabrica y devuelve el objeto.
   * **Factory Method** suele formar parte de una clase creadora base que ejecuta un **flujo de negocio completo y estable**, invocando internamente su propio método de fábrica para obtener el producto necesario en tiempo de ejecución.

| Característica | Simple Factory | Factory Method (GoF) |
| :--- | :--- | :--- |
| **Naturaleza** | Idioma de programación / utilidad centralizada. | Patrón de diseño creacional oficial (GoF). |
| **Decisión de instanciación** | Centralizada en un método con condicionales (`if / switch`). | Distribuida en subclases creadoras mediante sobrescritura. |
| **Extensibilidad (OCP)** | Requiere modificar la fábrica existente al añadir productos. | Se extiende creando nuevas subclases creadoras sin tocar las previas. |
| **Flujo de operación** | Solo devuelve la instancia solicitada. | Integra la creación dentro de un flujo estable en la clase creadora base. |

---

## 4. Estructura de Carpetas
```text
proyecto-factory-method-biblioteca/
├── README.md
├── .gitignore
├── src/
│   └── mx/com/cuh/biblioteca/
│       ├── Main.java
│       ├── productos/
│       │   ├── NotificacionPrestamo.java
│       │   ├── NotificacionCorreoElectronico.java
│       │   └── NotificacionSms.java
│       └── creador/
│           ├── ServicioNotificacionPrestamo.java
│           ├── DespachadorCorreoBiblioteca.java
│           └── DespachadorSmsBiblioteca.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.pdf
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## 5. Requisitos
* **Java Development Kit (JDK):** Versión 17 o superior.
* Terminal o consola de comandos (Windows PowerShell, CMD, Linux o macOS).

## 6. Instrucciones para Compilar y Ejecutar
Desde la carpeta raíz del repositorio (`proyecto-factory-method-biblioteca/`):

1. **Compilar el proyecto:**
   ```bash
   javac -encoding UTF-8 -d out src/mx/com/cuh/biblioteca/productos/*.java src/mx/com/cuh/biblioteca/creador/*.java src/mx/com/cuh/biblioteca/Main.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java -cp out mx.com.cuh.biblioteca.Main
   ```
