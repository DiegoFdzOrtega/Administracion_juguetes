# 🧸 Admin-Toys v1.0 - Gestión de Inventario

Sistema profesional de gestión de inventario para jugueterías desarrollado en **Java**. Este proyecto ha sido diseñado siguiendo los estándares de la asignatura de **Entornos de Desarrollo**, aplicando conceptos de robustez, persistencia y documentación técnica.

## 🚀 Funcionalidades
* **CRUD Completo**: Registro, listado y eliminación de juguetes.
* **Persistencia de Datos**: Los datos se guardan en un archivo binario (`inventario_juguetes.dat`), permitiendo que la información se mantenga al cerrar el programa.
* **Control de Excepciones**: Gestión de errores de entrada para evitar cierres inesperados (Robustez).
* **Pruebas Unitarias**: Incluye una suite de pruebas para verificar la lógica de negocio.

## 🛠️ Requisitos Técnicos
* **JDK**: Java 17 o superior.
* **IDE**: Visual Studio Code (con Extension Pack for Java).
* **Variables de Entorno**: El `bin` del JDK debe estar en el PATH del sistema.

## 📂 Estructura del Proyecto
* `Main.java`: Interfaz de usuario por consola y menú principal.
* `Juguete.java`: Modelo de datos (POJO) serializable.
* `GestionJuguetes.java`: Lógica de negocio y gestión de archivos.
* `GestionJuguetesTest.java`: Pruebas de integración para validar el sistema.

## 💻 Instalación y Ejecución

### 1. Compilación
Abre una terminal en la carpeta del proyecto y ejecuta:
```bash
javac -encoding UTF-8 *.java
