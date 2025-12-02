# Sistema de Gestión de Inventarios

## Descripción del Proyecto

Este proyecto es un **Sistema de Gestión de Inventarios** diseñado para permitir a los usuarios administrar productos de manera eficiente. El objetivo principal es ofrecer una solución robusta que soporte las operaciones fundamentales de gestión de datos: **Alta**, **Baja**, **Modificación** y **Listado** (CRUD/ABML) de productos.

## Tecnologías Clave

| Categoría | Tecnología | Notas |
| :--- | :--- | :--- |
| **Lenguaje Principal** | **Java** | Base de la lógica de negocio y aplicación. |
| **Base de Datos** | **MySQL** | O alternativa relacional como **SQLite**, **PostgreSQL**, **SQL Server** o **OracleDB**, para la persistencia de datos. |
| **Control de Versiones** | **Git / GitHub** | Utilizado para la colaboración y el control de cambios. |


## Características y Funcionalidades Principales

El sistema ofrece un menú operativo con las siguientes funcionalidades, divididas en gestión de **Productos** y gestión de **Inventario (Stock)**:

### 1. Gestión de Productos (CRUD/ABML)

Estas operaciones manejan la información fundamental del producto (nombre, descripción, precio, etc.).

| Opción | Función | Descripción |
| :---: | :--- | :--- |
| **5** | `agregarProducto()` | **Alta (C):** Registra un nuevo tipo de producto en el sistema. |
| **6** | `actualizarProducto()` | **Modificación (U):** Modifica los detalles de un producto existente. |
| **7** | `disminuirProducto()` | **Disminución (D/Ajuste):** Posiblemente ajusta o marca el producto para baja/descontinuación. |
| **8** | `eliminarProducto()` | **Baja (D):** Elimina permanentemente un tipo de producto del sistema. |
| **1** | `listarProducto()` | **Listado (R):** Muestra todos los productos registrados o permite la búsqueda. |

### 2. Gestión de Inventario (Stock/Cantidad)

Estas operaciones se centran en el manejo de las unidades físicas o *stock* del producto.

| Opción | Función | Descripción |
| :---: | :--- | :--- |
| **2** | `agregarInventario()` | Aumenta las unidades de un producto en el stock (ej. entrada por compra/producción). |
| **3** | `disminuirInventario()` | Reduce las unidades de un producto en el stock (ej. salida por venta/uso). |
| **4** | `actualizarInventario()` | Ajusta directamente la cantidad de unidades en stock. |
| **9** | `eliminarInventario()` | Posiblemente reinicia o elimina el registro de stock de un producto. |

### 3. Otras Opciones

| Opción | Función | Descripción |
| :---: | :--- | :--- |
| **10** | `salirMenu()` | Cierra la aplicación o el menú actual. |

## Colaboradores

Este proyecto fue desarrollado por el siguiente equipo de **3 integrantes**:

| Nombre | Usuario de GitHub (si aplica) | Enlace al perfil |
| :--- | :--- | :--- |
| QuSamuel | `QuSamuel` | https://github.com/QuSamuel |
| Franco Garrido | `Cofran24` | https://github.com/Cofran24 |
| Santi | `DevSantiagoO` | https://github.com/DevSantiagoO |

