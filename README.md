# Sistema de Gestión de Productos

## Descripción

Aplicación de escritorio desarrollada en Java para administrar el inventario de una pequeña tienda. El sistema permite registrar, consultar, actualizar y eliminar productos físicos y digitales.

Los productos se almacenan temporalmente en memoria utilizando un `ArrayList`, por lo que no se utiliza una base de datos.

## Objetivo

Desarrollar una aplicación de escritorio que facilite la gestión de productos de un inventario mediante una interfaz gráfica construida con `JFrame`.

El proyecto aplica conceptos de:

- Programación Orientada a Objetos.
- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Abstracción.
- Arquitectura por capas.
- Colecciones de Java.
- Manejo de excepciones.
- Validación de datos.
- Interfaces gráficas con Swing.

## Tecnologías utilizadas

- Java.
- Java Swing.
- JFrame.
- JPanel.
- JTable.
- JComboBox.
- JOptionPane.
- ArrayList.

## Funcionalidades

La aplicación permite realizar las siguientes operaciones:

- Registrar productos físicos.
- Registrar productos digitales.
- Consultar todos los productos registrados.
- Buscar un producto por su código.
- Actualizar la información de un producto.
- Eliminar productos con confirmación previa.
- Activar o desactivar productos.
- Calcular el precio final de cada producto.
- Consultar la cantidad total de productos.
- Calcular el valor total del inventario.
- Mostrar productos físicos y digitales.
- Filtrar productos activos e inactivos.
- Ordenar productos por nombre.
- Ordenar productos por precio final.
- Ordenar productos por cantidad disponible.
- Aumentar o disminuir el stock.
- Mostrar productos agotados.
- Consultar un resumen general del inventario.

## Tipos de productos

El sistema permite registrar:

- Productos físicos.
- Productos digitales.

## Estructura del proyecto

```text
Tienda
├src
│ └── com
│     └── codeup
│           └── tienda
│                 ├── Main.java
│                 ├── model
├Dependencies     ├── dto
├Java Dependencies├── factory
└Project Files    ├── repository
                  ├── service
                  ├── controller
                  └── view
```   
## Requisitos

Para ejecutar el proyecto se necesita:

- Java JDK 8 o superior.
- Un entorno de desarrollo compatible con Java, por ejemplo:
  - IntelliJ IDEA.
  - NetBeans.
  - Eclipse.
- Git, si se desea clonar el repositorio.

## Instalación

1. Clonar el repositorio:

```bash
git clone [URL_DEL_REPOSITORIO]
```

2. Entrar en la carpeta del proyecto:

```bash
cd [NOMBRE_DEL_PROYECTO]
```

3. Abrir el proyecto utilizando el entorno de desarrollo de preferencia.

4. Verificar que el proyecto utilice una versión compatible del JDK.

5. Ejecutar la clase principal:

```text
Main.java
```
La aplicación abrirá la ventana principal del sistema.

## Ejecución desde un entorno de desarrollo

### NetBeans

1. Abrir NetBeans.
2. Seleccionar `Open Project`.
3. Elegir la carpeta del proyecto.
4. Hacer clic derecho sobre el proyecto.
5. Seleccionar `Run`.

## Resumen del inventario

El sistema puede mostrar:

- Cantidad total de productos.
- Cantidad de productos físicos.
- Cantidad de productos digitales.
- Cantidad de productos activos.
- Cantidad de productos inactivos.
- Valor total del inventario.
- Producto con mayor precio final.
- Producto con menor precio final.

## Diagrama de clases

El proyecto puede representarse mediante el siguiente esquema:

```text
                 <<abstract>>
                  Producto
                     ▲
          ┌──────────┴──────────┐
          │                     │
 ProductoFisico          ProductoDigital


ProductoRepository
        │
        ▼
 ArrayList<Producto>
        ▲
        │
 ProductoService
        ▲
        │
 ProductoController
        ▲
        │
      JFrame
```

## Mejoras futuras

Como posibles mejoras para futuras versiones se podrían implementar:

- Persistencia de datos mediante una base de datos.
- Inicio de sesión para diferentes usuarios.
- Exportación del inventario a archivos CSV o PDF.
- Generación de reportes.
- Diseño visual más avanzado.
- Pruebas unitarias automatizadas.
- Uso de una excepción personalizada para los errores del inventario.
- Registro de movimientos de entrada y salida de productos.

## Autor

**Daniel Viaña**

- GitHub: vianadaniel-dev (https://github.com/vianadaniel-dev)
- Correo: spideycuentas2711@gmail.com
- Curso: Ruta Avanzada Java.
- Fecha: 30/08/2026

## Licencia

Este proyecto fue desarrollado con fines académicos.
