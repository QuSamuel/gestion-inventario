# Documentación de la Base de Datos: Gestión de Inventario

## 🎯 Objetivo del Modelo

Este Diagrama Entidad-Relación (DER) define la estructura fundamental de la base de datos para la aplicación de Gestión de Inventario. El modelo está diseñado para garantizar la **integridad de los datos** mediante la **normalización**, asegurando que la clasificación de productos sea coherente y fácil de mantener.


## Entidades Principales

El esquema se basa en tres tablas principales, estableciendo relaciones de **Uno a Muchos (1:N)**:

### 1. `productos`
* **Propósito:** La tabla central que almacena la información de cada artículo del inventario (stock).
* **Clave Primaria (PK):** `id_producto`
* **Atributos Clave:** `nombre_producto`, `cantidad`.
* **Relaciones:** Contiene las Claves Foráneas (`FK`) de las tablas de clasificación.

### 2. `categorias`
* **Propósito:** Almacena la lista maestra de categorías permitidas (ej: Lácteos, Carnes, Abarrotes). Esto evita errores de tipeo y garantiza la unicidad.
* **Clave Primaria (PK):** `id_categoria`

### 3. `unidades`
* **Propósito:** Almacena la lista maestra de unidades de medida (ej: Kilogramo, Litro, Unidad).
* **Clave Primaria (PK):** `id_unidad`

## Relaciones (Uno a Muchos: 1:N)

Todas las relaciones son del tipo **Uno a Muchos (1:N)**, donde la **Clave Foránea (FK)** y el lado **"Muchos" (N)** residen en la tabla `productos`.

### 1. Relación Productos - Categorías (1:N)
* **Relación:** Una Categoría puede clasificar a Muchos Productos.
* **Implementación:** La tabla `productos` tiene la FK `id_categoria` que apunta a `categorias.id_categoria`.

### 2. Relación Productos - Unidades (1:N)
* **Relación:** Una Unidad de Medida puede ser utilizada por Muchos Productos.
* **Implementación:** La tabla `productos` tiene la FK `id_unidad` que apunta a `unidades.id_unidad`.


## Vista del Diagrama (Modelo Simple)

![image](planteo-DER.png)


## Próximas Funcionalidades (Roadmap)

Se planea escalar el DER para añadir las siguientes entidades, lo cual implicará la introducción de relaciones de Muchos a Muchos (N:M):

* **`LISTAS` y `DETALLE_LISTA`:** Para permitir a los usuarios crear listas de productos personalizadas (pedidos, reposición, etc.).

Además se planea mejorar la funcionalidad de la tabla `USUARIOS`.
