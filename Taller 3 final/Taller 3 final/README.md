# Editor de Diagramas UML

Un editor interactivo de diagramas UML desarrollado en Python con Tkinter que permite crear, editar y exportar diagramas de clases.

## Características

### ✨ Funcionalidades Principales
- **Canvas interactivo** para dibujar diagramas UML
- **Agregar clases** con atributos y métodos
- **Crear relaciones** entre clases (asociación, agregación, composición, herencia, dependencia)
- **Arrastrar y soltar** clases para reposicionarlas
- **Editar clases** haciendo doble clic
- **Exportar a JSON** para guardar el diagrama
- **Abrir diagramas** guardados previamente
- **Limpiar canvas** para empezar un nuevo diagrama

### 🎯 Tipos de Relaciones UML Soportadas
1. **Association** (Asociación) - Línea negra con flecha simple
2. **Aggregation** (Agregación) - Línea azul con diamante vacío
3. **Composition** (Composición) - Línea roja con diamante lleno
4. **Inheritance** (Herencia) - Línea verde con flecha triangular vacía
5. **Dependency** (Dependencia) - Línea gris punteada con flecha simple

## 🚀 Instalación y Ejecución

### Prerrequisitos
- Python 3.8 o superior
- Tkinter (incluido por defecto en Python)

### Ejecutar la aplicación
```bash
python uml_editor.py
```

O usando el entorno virtual:
```bash
"C:/Users/pablo/Documents/2025-3/Tendencias Avanzadas de Ingenieria de Software/Taller 3/.venv/Scripts/python.exe" uml_editor.py
```

## 📖 Guía de Uso

### 1. Agregar una Clase
1. Haga clic en el botón **"Agregar Clase"**
2. Se abrirá una ventana emergente
3. Complete los campos:
   - **Nombre de la clase**: Nombre de la clase UML
   - **Atributos**: Un atributo por línea (ej: `nombre: String`)
   - **Métodos**: Un método por línea (ej: `getName(): String`)
4. Haga clic en **"Agregar"**

### 2. Crear una Relación
1. Asegúrese de tener al menos 2 clases en el canvas
2. Haga clic en el botón **"Agregar Relación"**
3. Seleccione:
   - **Clase origen**: La clase desde donde sale la relación
   - **Clase destino**: La clase hacia donde llega la relación
   - **Tipo de relación**: Elija entre los 5 tipos disponibles
   - **Etiqueta** (opcional): Texto descriptivo para la relación
4. Haga clic en **"Agregar"**

### 3. Editar una Clase
1. Haga **doble clic** sobre cualquier clase en el canvas
2. Se abrirá la ventana de edición con los datos actuales
3. Modifique los campos necesarios
4. Haga clic en **"Agregar"** para aplicar los cambios

### 4. Mover Clases
- **Arrastre** cualquier clase haciendo clic y manteniendo presionado el botón del mouse
- Suelte para posicionar la clase en la nueva ubicación
- Las relaciones se actualizarán automáticamente

### 5. Exportar a JSON
1. Haga clic en **"Exportar JSON"** o use el menú **Archivo > Exportar JSON**
2. Elija la ubicación y nombre del archivo
3. El diagrama se guardará en formato JSON con toda la información

### 6. Abrir un Diagrama
1. Use el menú **Archivo > Abrir**
2. Seleccione un archivo JSON previamente guardado
3. El diagrama se cargará en el canvas

### 7. Limpiar Canvas
- Haga clic en **"Limpiar Canvas"** para eliminar todas las clases y relaciones
- Se solicitará confirmación antes de proceder

## 🗂️ Formato JSON

Los diagramas se exportan en el siguiente formato:

```json
{
  "classes": [
    {
      "id": "uuid-unico",
      "name": "NombreClase",
      "attributes": ["atributo1: tipo", "atributo2: tipo"],
      "methods": ["metodo1()", "metodo2()"],
      "x": 100,
      "y": 50,
      "width": 200,
      "height": 150
    }
  ],
  "relations": [
    {
      "id": "uuid-unico",
      "from_class_id": "id-clase-origen",
      "to_class_id": "id-clase-destino",
      "relation_type": "association",
      "label": "etiqueta opcional"
    }
  ]
}
```

## 🎮 Controles

| Acción | Control |
|--------|---------|
| Agregar clase | Botón "Agregar Clase" |
| Agregar relación | Botón "Agregar Relación" |
| Mover clase | Arrastrar con el mouse |
| Editar clase | Doble clic sobre la clase |
| Limpiar canvas | Botón "Limpiar Canvas" |
| Exportar JSON | Botón "Exportar JSON" |
| Scroll horizontal/vertical | Barras de desplazamiento |

## 🧪 Pruebas

Para ejecutar las pruebas automatizadas:

```bash
python test_uml_editor.py
```

Las pruebas validan:
- Creación y serialización de clases UML
- Creación y serialización de relaciones UML  
- Exportación completa a formato JSON

## 📝 Estructura del Proyecto

```
Taller 3/
├── uml_editor.py          # Aplicación principal
├── test_uml_editor.py     # Pruebas automatizadas
├── README.md              # Este archivo
├── iconoClase.png         # Ícono para clases (disponible)
├── iconoRelacion.png      # Ícono para relaciones (disponible)
└── .venv/                 # Entorno virtual de Python
```

## 🏗️ Arquitectura del Código

### Clases Principales

1. **`UMLClass`**: Representa una clase UML con atributos, métodos y posición
2. **`UMLRelation`**: Representa una relación entre dos clases
3. **`AddClassDialog`**: Ventana emergente para agregar/editar clases
4. **`AddRelationDialog`**: Ventana emergente para crear relaciones
5. **`UMLEditor`**: Clase principal que maneja la interfaz y la lógica

### Características Técnicas

- **Serialización JSON**: Conversión completa entre objetos Python y JSON
- **Interfaz gráfica**: Tkinter con canvas para dibujo vectorial
- **Gestión de eventos**: Manejo de clics, arrastre y teclado
- **Validación de datos**: Verificación de entrada de usuario
- **IDs únicos**: Uso de UUID para identificar elementos únicamente

## 🤝 Contribuciones

El código está estructurado de manera modular para facilitar extensiones futuras:

- Agregar nuevos tipos de relaciones UML
- Implementar zoom en el canvas  
- Añadir exportación a otros formatos (SVG, PNG)
- Soporte para más elementos UML (interfaces, paquetes, etc.)

## 📄 Licencia

Este proyecto es de código abierto y está disponible para uso educativo y comercial.