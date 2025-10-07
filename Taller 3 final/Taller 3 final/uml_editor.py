import tkinter as tk
from tkinter import ttk, messagebox, filedialog, simpledialog
import json
import uuid
from typing import List, Dict, Any, Optional, Tuple
import math
from uml_to_xml import transform_to_xml

class UMLClass:
    """Representa una clase UML con sus atributos y métodos"""
    
    def __init__(self, name: str, attributes: List[str], methods: List[str], x: int = 0, y: int = 0):
        self.id = str(uuid.uuid4())
        self.name = name
        self.attributes = attributes
        self.methods = methods
        self.x = x
        self.y = y
        self.width = max(150, len(name) * 10 + 20)
        self.height = 80 + len(attributes) * 15 + len(methods) * 15
        
    def to_dict(self) -> Dict[str, Any]:
        """Convierte la clase a diccionario para serialización JSON"""
        return {
            'id': self.id,
            'name': self.name,
            'attributes': self.attributes,
            'methods': self.methods,
            'x': self.x,
            'y': self.y,
            'width': self.width,
            'height': self.height
        }
    
    @classmethod
    def from_dict(cls, data: Dict[str, Any]) -> 'UMLClass':
        """Crea una instancia de UMLClass desde un diccionario"""
        instance = cls(data['name'], data['attributes'], data['methods'], data['x'], data['y'])
        instance.id = data['id']
        instance.width = data['width']
        instance.height = data['height']
        return instance

class UMLRelation:
    """Representa una relación UML entre dos clases"""
    
    RELATION_TYPES = ["association", "aggregation", "composition", "inheritance", "dependency"]
    
    def __init__(self, from_class_id: str, to_class_id: str, relation_type: str, label: str = ""):
        self.id = str(uuid.uuid4())
        self.from_class_id = from_class_id
        self.to_class_id = to_class_id
        self.relation_type = relation_type
        self.label = label
        
    def to_dict(self) -> Dict[str, Any]:
        """Convierte la relación a diccionario para serialización JSON"""
        return {
            'id': self.id,
            'from_class_id': self.from_class_id,
            'to_class_id': self.to_class_id,
            'relation_type': self.relation_type,
            'label': self.label
        }
    
    @classmethod
    def from_dict(cls, data: Dict[str, Any]) -> 'UMLRelation':
        """Crea una instancia de UMLRelation desde un diccionario"""
        instance = cls(data['from_class_id'], data['to_class_id'], data['relation_type'], data['label'])
        instance.id = data['id']
        return instance

class AddClassDialog:
    """Ventana emergente para agregar una nueva clase UML"""
    
    def __init__(self, parent):
        self.result = None
        
        self.dialog = tk.Toplevel(parent)
        self.dialog.title("Agregar Clase UML")
        self.dialog.geometry("400x300")
        self.dialog.transient(parent)
        self.dialog.grab_set()
        
        # Configurar el diálogo en el centro de la pantalla
        self.dialog.update_idletasks()
        x = (self.dialog.winfo_screenwidth() // 2) - (self.dialog.winfo_width() // 2)
        y = (self.dialog.winfo_screenheight() // 2) - (self.dialog.winfo_height() // 2)
        self.dialog.geometry(f"+{x}+{y}")
        
        self.create_widgets()
        
    def create_widgets(self):
        """Crea los widgets del diálogo"""
        main_frame = ttk.Frame(self.dialog, padding="10")
        main_frame.grid(row=0, column=0, sticky=(tk.W, tk.E, tk.N, tk.S))
        
        # Nombre de la clase
        ttk.Label(main_frame, text="Nombre de la clase:").grid(row=0, column=0, sticky=tk.W, pady=5)
        self.name_entry = ttk.Entry(main_frame, width=30)
        self.name_entry.grid(row=0, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Atributos
        ttk.Label(main_frame, text="Atributos (uno por línea):").grid(row=1, column=0, sticky=(tk.W, tk.N), pady=5)
        self.attributes_text = tk.Text(main_frame, width=30, height=6)
        self.attributes_text.grid(row=1, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Métodos
        ttk.Label(main_frame, text="Métodos (uno por línea):").grid(row=2, column=0, sticky=(tk.W, tk.N), pady=5)
        self.methods_text = tk.Text(main_frame, width=30, height=6)
        self.methods_text.grid(row=2, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Botones
        button_frame = ttk.Frame(main_frame)
        button_frame.grid(row=3, column=0, columnspan=2, pady=20)
        
        ttk.Button(button_frame, text="Agregar", command=self.accept).pack(side=tk.LEFT, padx=5)
        ttk.Button(button_frame, text="Cancelar", command=self.cancel).pack(side=tk.LEFT, padx=5)
        
        # Configurar el grid
        main_frame.columnconfigure(1, weight=1)
        self.dialog.columnconfigure(0, weight=1)
        self.dialog.rowconfigure(0, weight=1)
        
        # Enfocar el campo de nombre
        self.name_entry.focus()
        
    def accept(self):
        """Acepta el diálogo y crea la clase"""
        name = self.name_entry.get().strip()
        if not name:
            messagebox.showerror("Error", "El nombre de la clase es obligatorio")
            return
            
        attributes = [attr.strip() for attr in self.attributes_text.get("1.0", tk.END).strip().split('\n') if attr.strip()]
        methods = [method.strip() for method in self.methods_text.get("1.0", tk.END).strip().split('\n') if method.strip()]
        
        self.result = (name, attributes, methods)
        self.dialog.destroy()
        
    def cancel(self):
        """Cancela el diálogo"""
        self.result = None
        self.dialog.destroy()

class AddRelationDialog:
    """Ventana emergente para agregar una nueva relación UML"""
    
    def __init__(self, parent, classes: List[UMLClass]):
        self.result = None
        self.classes = classes
        
        if len(classes) < 2:
            messagebox.showwarning("Advertencia", "Se necesitan al menos 2 clases para crear una relación")
            return
            
        self.dialog = tk.Toplevel(parent)
        self.dialog.title("Agregar Relación UML")
        self.dialog.geometry("350x200")
        self.dialog.transient(parent)
        self.dialog.grab_set()
        
        # Configurar el diálogo en el centro de la pantalla
        self.dialog.update_idletasks()
        x = (self.dialog.winfo_screenwidth() // 2) - (self.dialog.winfo_width() // 2)
        y = (self.dialog.winfo_screenheight() // 2) - (self.dialog.winfo_height() // 2)
        self.dialog.geometry(f"+{x}+{y}")
        
        self.create_widgets()
        
    def create_widgets(self):
        """Crea los widgets del diálogo"""
        main_frame = ttk.Frame(self.dialog, padding="10")
        main_frame.grid(row=0, column=0, sticky=(tk.W, tk.E, tk.N, tk.S))
        
        # Clase origen
        ttk.Label(main_frame, text="Clase origen:").grid(row=0, column=0, sticky=tk.W, pady=5)
        self.from_class_var = tk.StringVar()
        self.from_class_combo = ttk.Combobox(main_frame, textvariable=self.from_class_var, 
                                           values=[cls.name for cls in self.classes], state="readonly")
        self.from_class_combo.grid(row=0, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Clase destino
        ttk.Label(main_frame, text="Clase destino:").grid(row=1, column=0, sticky=tk.W, pady=5)
        self.to_class_var = tk.StringVar()
        self.to_class_combo = ttk.Combobox(main_frame, textvariable=self.to_class_var,
                                         values=[cls.name for cls in self.classes], state="readonly")
        self.to_class_combo.grid(row=1, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Tipo de relación
        ttk.Label(main_frame, text="Tipo de relación:").grid(row=2, column=0, sticky=tk.W, pady=5)
        self.relation_type_var = tk.StringVar()
        self.relation_type_combo = ttk.Combobox(main_frame, textvariable=self.relation_type_var,
                                              values=UMLRelation.RELATION_TYPES, state="readonly")
        self.relation_type_combo.grid(row=2, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Etiqueta (opcional)
        ttk.Label(main_frame, text="Etiqueta (opcional):").grid(row=3, column=0, sticky=tk.W, pady=5)
        self.label_entry = ttk.Entry(main_frame, width=30)
        self.label_entry.grid(row=3, column=1, sticky=(tk.W, tk.E), pady=5)
        
        # Botones
        button_frame = ttk.Frame(main_frame)
        button_frame.grid(row=4, column=0, columnspan=2, pady=20)
        
        ttk.Button(button_frame, text="Agregar", command=self.accept).pack(side=tk.LEFT, padx=5)
        ttk.Button(button_frame, text="Cancelar", command=self.cancel).pack(side=tk.LEFT, padx=5)
        
        # Configurar el grid
        main_frame.columnconfigure(1, weight=1)
        self.dialog.columnconfigure(0, weight=1)
        self.dialog.rowconfigure(0, weight=1)
        
        # Valores por defecto
        if self.classes:
            self.from_class_combo.current(0)
            if len(self.classes) > 1:
                self.to_class_combo.current(1)
        if UMLRelation.RELATION_TYPES:
            self.relation_type_combo.current(0)
            
    def accept(self):
        """Acepta el diálogo y crea la relación"""
        from_class_name = self.from_class_var.get()
        to_class_name = self.to_class_var.get()
        relation_type = self.relation_type_var.get()
        
        if not from_class_name or not to_class_name or not relation_type:
            messagebox.showerror("Error", "Todos los campos son obligatorios")
            return
            
        if from_class_name == to_class_name:
            messagebox.showerror("Error", "Las clases origen y destino deben ser diferentes")
            return
            
        # Buscar las clases por nombre
        from_class = next((cls for cls in self.classes if cls.name == from_class_name), None)
        to_class = next((cls for cls in self.classes if cls.name == to_class_name), None)
        
        if not from_class or not to_class:
            messagebox.showerror("Error", "No se pudieron encontrar las clases seleccionadas")
            return
            
        label = self.label_entry.get().strip()
        
        self.result = (from_class.id, to_class.id, relation_type, label)
        self.dialog.destroy()
        
    def cancel(self):
        """Cancela el diálogo"""
        self.result = None
        self.dialog.destroy()

class UMLEditor:
    """Editor principal de diagramas UML"""
    
    def __init__(self):
        self.root = tk.Tk()
        self.root.title("Editor de Diagramas UML")
        self.root.geometry("1000x700")
        
        self.classes: List[UMLClass] = []
        self.relations: List[UMLRelation] = []
        self.selected_class = None
        self.drag_data = {"x": 0, "y": 0, "item": None}
        
        self.create_widgets()
        self.create_menu()
        
    def create_menu(self):
        """Crea el menú de la aplicación"""
        menubar = tk.Menu(self.root)
        self.root.config(menu=menubar)
        
        # Menú Archivo
        file_menu = tk.Menu(menubar, tearoff=0)
        menubar.add_cascade(label="Archivo", menu=file_menu)
        file_menu.add_command(label="Nuevo", command=self.new_diagram)
        file_menu.add_command(label="Abrir", command=self.open_diagram)
        file_menu.add_command(label="Guardar", command=self.save_diagram)
        file_menu.add_command(label="Exportar JSON", command=self.export_json)
        file_menu.add_command(label="Exportar DTD", command=self.export_dtd)
        file_menu.add_separator()
        file_menu.add_command(label="Salir", command=self.root.quit)
        
    def create_widgets(self):
        """Crea los widgets de la interfaz"""
        # Frame superior con botones
        toolbar_frame = ttk.Frame(self.root)
        toolbar_frame.pack(side=tk.TOP, fill=tk.X, padx=5, pady=5)
        
        ttk.Button(toolbar_frame, text="Agregar Clase", command=self.add_class).pack(side=tk.LEFT, padx=5)
        ttk.Button(toolbar_frame, text="Agregar Relación", command=self.add_relation).pack(side=tk.LEFT, padx=5)
        ttk.Button(toolbar_frame, text="Limpiar Canvas", command=self.clear_canvas).pack(side=tk.LEFT, padx=5)
        ttk.Button(toolbar_frame, text="Exportar JSON", command=self.export_json).pack(side=tk.LEFT, padx=5)
        ttk.Button(toolbar_frame, text="Exportar DTD", command=self.export_dtd).pack(side=tk.LEFT, padx=5)
        
        # Frame del canvas con scrollbars
        canvas_frame = ttk.Frame(self.root)
        canvas_frame.pack(side=tk.TOP, fill=tk.BOTH, expand=True, padx=5, pady=5)
        
        # Canvas con scrollbars
        self.canvas = tk.Canvas(canvas_frame, bg="white", scrollregion=(0, 0, 2000, 2000))
        
        h_scrollbar = ttk.Scrollbar(canvas_frame, orient=tk.HORIZONTAL, command=self.canvas.xview)
        v_scrollbar = ttk.Scrollbar(canvas_frame, orient=tk.VERTICAL, command=self.canvas.yview)
        self.canvas.configure(xscrollcommand=h_scrollbar.set, yscrollcommand=v_scrollbar.set)
        
        h_scrollbar.pack(side=tk.BOTTOM, fill=tk.X)
        v_scrollbar.pack(side=tk.RIGHT, fill=tk.Y)
        self.canvas.pack(side=tk.LEFT, fill=tk.BOTH, expand=True)
        
        # Eventos del canvas
        self.canvas.bind("<Button-1>", self.on_canvas_click)
        self.canvas.bind("<B1-Motion>", self.on_canvas_drag)
        self.canvas.bind("<ButtonRelease-1>", self.on_canvas_release)
        self.canvas.bind("<Double-Button-1>", self.on_canvas_double_click)
        
    def add_class(self):
        """Abre el diálogo para agregar una nueva clase"""
        dialog = AddClassDialog(self.root)
        self.root.wait_window(dialog.dialog)
        
        if dialog.result:
            name, attributes, methods = dialog.result
            # Posicionar la nueva clase en una ubicación libre
            x, y = self.find_free_position()
            new_class = UMLClass(name, attributes, methods, x, y)
            self.classes.append(new_class)
            self.refresh_canvas()
            
    def add_relation(self):
        """Abre el diálogo para agregar una nueva relación"""
        dialog = AddRelationDialog(self.root, self.classes)
        if hasattr(dialog, 'dialog'):
            self.root.wait_window(dialog.dialog)
            
            if dialog.result:
                from_class_id, to_class_id, relation_type, label = dialog.result
                new_relation = UMLRelation(from_class_id, to_class_id, relation_type, label)
                self.relations.append(new_relation)
                self.refresh_canvas()
                
    def clear_canvas(self):
        """Limpia el canvas eliminando todas las clases y relaciones"""
        if messagebox.askyesno("Confirmar", "¿Está seguro de que desea limpiar el canvas?"):
            self.classes.clear()
            self.relations.clear()
            self.refresh_canvas()
            
    def find_free_position(self) -> Tuple[int, int]:
        """Encuentra una posición libre para una nueva clase"""
        x, y = 50, 50
        step = 30
        
        while any(abs(cls.x - x) < 200 and abs(cls.y - y) < 150 for cls in self.classes):
            x += step
            if x > 800:
                x = 50
                y += step
                
        return x, y
        
    def refresh_canvas(self):
        """Refresca el canvas dibujando todas las clases y relaciones"""
        self.canvas.delete("all")
        
        # Dibujar relaciones primero (para que queden detrás de las clases)
        for relation in self.relations:
            self.draw_relation(relation)
            
        # Dibujar clases
        for uml_class in self.classes:
            self.draw_class(uml_class)
            
    def draw_class(self, uml_class: UMLClass):
        """Dibuja una clase UML en el canvas"""
        x, y = uml_class.x, uml_class.y
        width, height = uml_class.width, uml_class.height
        
        # Rectángulo principal
        rect_id = self.canvas.create_rectangle(x, y, x + width, y + height, 
                                             fill="lightblue", outline="black", width=2,
                                             tags=(f"class_{uml_class.id}", "class"))
        
        # Nombre de la clase
        text_y = y + 15
        self.canvas.create_text(x + width//2, text_y, text=uml_class.name, 
                              font=("Arial", 12, "bold"), tags=f"class_{uml_class.id}")
        
        # Línea separadora
        text_y += 20
        self.canvas.create_line(x + 5, text_y, x + width - 5, text_y, 
                              fill="black", tags=f"class_{uml_class.id}")
        
        # Atributos
        text_y += 15
        for attr in uml_class.attributes:
            self.canvas.create_text(x + 10, text_y, text=f"- {attr}", anchor="w",
                                  font=("Arial", 10), tags=f"class_{uml_class.id}")
            text_y += 15
            
        # Línea separadora
        if uml_class.methods:
            self.canvas.create_line(x + 5, text_y, x + width - 5, text_y, 
                                  fill="black", tags=f"class_{uml_class.id}")
            text_y += 15
            
        # Métodos
        for method in uml_class.methods:
            self.canvas.create_text(x + 10, text_y, text=f"+ {method}", anchor="w",
                                  font=("Arial", 10), tags=f"class_{uml_class.id}")
            text_y += 15
            
    def draw_relation(self, relation: UMLRelation):
        """Dibuja una relación UML en el canvas"""
        from_class = next((cls for cls in self.classes if cls.id == relation.from_class_id), None)
        to_class = next((cls for cls in self.classes if cls.id == relation.to_class_id), None)
        
        if not from_class or not to_class:
            return
            
        # Calcular puntos de conexión
        from_center_x = from_class.x + from_class.width // 2
        from_center_y = from_class.y + from_class.height // 2
        to_center_x = to_class.x + to_class.width // 2
        to_center_y = to_class.y + to_class.height // 2
        
        # Encontrar puntos de conexión en los bordes de las clases
        from_x, from_y = self.get_connection_point(from_class, to_center_x, to_center_y)
        to_x, to_y = self.get_connection_point(to_class, from_center_x, from_center_y)
        
        # Dibujar línea
        line_color = self.get_relation_color(relation.relation_type)
        line_style = self.get_relation_style(relation.relation_type)
        
        if line_style == "dashed":
            self.canvas.create_line(from_x, from_y, to_x, to_y, fill=line_color, 
                                  width=2, dash=(5, 5), tags=f"relation_{relation.id}")
        else:
            self.canvas.create_line(from_x, from_y, to_x, to_y, fill=line_color, 
                                  width=2, tags=f"relation_{relation.id}")
        
        # Dibujar flecha según el tipo de relación
        self.draw_relation_arrow(relation.relation_type, to_x, to_y, from_x, from_y, relation.id)
        
        # Etiqueta de relación
        if relation.label:
            mid_x = (from_x + to_x) // 2
            mid_y = (from_y + to_y) // 2
            self.canvas.create_text(mid_x, mid_y - 10, text=relation.label, 
                                  font=("Arial", 9), fill="purple", 
                                  tags=f"relation_{relation.id}")
                                  
    def get_connection_point(self, uml_class: UMLClass, target_x: int, target_y: int) -> Tuple[int, int]:
        """Calcula el punto de conexión en el borde de una clase"""
        cx = uml_class.x + uml_class.width // 2
        cy = uml_class.y + uml_class.height // 2
        
        # Calcular la dirección
        dx = target_x - cx
        dy = target_y - cy
        
        # Determinar qué lado de la clase usar
        if abs(dx) > abs(dy):
            # Conexión horizontal
            if dx > 0:
                # Lado derecho
                return uml_class.x + uml_class.width, cy
            else:
                # Lado izquierdo
                return uml_class.x, cy
        else:
            # Conexión vertical
            if dy > 0:
                # Lado inferior
                return cx, uml_class.y + uml_class.height
            else:
                # Lado superior
                return cx, uml_class.y
                
    def get_relation_color(self, relation_type: str) -> str:
        """Retorna el color para un tipo de relación"""
        colors = {
            "association": "black",
            "aggregation": "blue",
            "composition": "red",
            "inheritance": "green",
            "dependency": "gray"
        }
        return colors.get(relation_type, "black")
        
    def get_relation_style(self, relation_type: str) -> str:
        """Retorna el estilo de línea para un tipo de relación"""
        if relation_type == "dependency":
            return "dashed"
        return "solid"
        
    def draw_relation_arrow(self, relation_type: str, to_x: int, to_y: int, 
                          from_x: int, from_y: int, relation_id: str):
        """Dibuja la flecha apropiada para el tipo de relación"""
        # Calcular el ángulo de la línea
        dx = to_x - from_x
        dy = to_y - from_y
        angle = math.atan2(dy, dx)
        
        # Longitud de la flecha
        arrow_length = 15
        arrow_angle = math.pi / 6  # 30 grados
        
        # Puntos de la flecha
        x1 = to_x - arrow_length * math.cos(angle - arrow_angle)
        y1 = to_y - arrow_length * math.sin(angle - arrow_angle)
        x2 = to_x - arrow_length * math.cos(angle + arrow_angle)
        y2 = to_y - arrow_length * math.sin(angle + arrow_angle)
        
        color = self.get_relation_color(relation_type)
        
        if relation_type == "inheritance":
            # Flecha triangular vacía
            self.canvas.create_polygon(to_x, to_y, x1, y1, x2, y2, 
                                     fill="white", outline=color, width=2,
                                     tags=f"relation_{relation_id}")
        elif relation_type == "composition":
            # Diamante lleno
            diamond_size = 8
            dx_norm = dx / math.sqrt(dx*dx + dy*dy) if dx*dx + dy*dy > 0 else 0
            dy_norm = dy / math.sqrt(dx*dx + dy*dy) if dx*dx + dy*dy > 0 else 0
            
            diamond_x = to_x - diamond_size * dx_norm
            diamond_y = to_y - diamond_size * dy_norm
            
            perp_x = -dy_norm * diamond_size / 2
            perp_y = dx_norm * diamond_size / 2
            
            self.canvas.create_polygon(
                to_x, to_y,
                diamond_x + perp_x, diamond_y + perp_y,
                diamond_x - diamond_size * dx_norm, diamond_y - diamond_size * dy_norm,
                diamond_x - perp_x, diamond_y - perp_y,
                fill=color, outline=color, tags=f"relation_{relation_id}"
            )
        elif relation_type == "aggregation":
            # Diamante vacío
            diamond_size = 8
            dx_norm = dx / math.sqrt(dx*dx + dy*dy) if dx*dx + dy*dy > 0 else 0
            dy_norm = dy / math.sqrt(dx*dx + dy*dy) if dx*dx + dy*dy > 0 else 0
            
            diamond_x = to_x - diamond_size * dx_norm
            diamond_y = to_y - diamond_size * dy_norm
            
            perp_x = -dy_norm * diamond_size / 2
            perp_y = dx_norm * diamond_size / 2
            
            self.canvas.create_polygon(
                to_x, to_y,
                diamond_x + perp_x, diamond_y + perp_y,
                diamond_x - diamond_size * dx_norm, diamond_y - diamond_size * dy_norm,
                diamond_x - perp_x, diamond_y - perp_y,
                fill="white", outline=color, width=2, tags=f"relation_{relation_id}"
            )
        else:
            # Flecha simple
            self.canvas.create_line(to_x, to_y, x1, y1, fill=color, width=2,
                                  tags=f"relation_{relation_id}")
            self.canvas.create_line(to_x, to_y, x2, y2, fill=color, width=2,
                                  tags=f"relation_{relation_id}")
                                  
    def on_canvas_click(self, event):
        """Maneja el clic en el canvas"""
        # Convertir coordenadas del canvas
        x = self.canvas.canvasx(event.x)
        y = self.canvas.canvasy(event.y)
        
        # Buscar si se hizo clic en una clase
        clicked_item = self.canvas.find_closest(x, y)[0]
        tags = self.canvas.gettags(clicked_item)
        
        for tag in tags:
            if tag.startswith("class_"):
                class_id = tag.replace("class_", "")
                self.selected_class = next((cls for cls in self.classes if cls.id == class_id), None)
                if self.selected_class:
                    self.drag_data["x"] = x
                    self.drag_data["y"] = y
                    self.drag_data["item"] = self.selected_class
                break
        else:
            self.selected_class = None
            self.drag_data["item"] = None
            
    def on_canvas_drag(self, event):
        """Maneja el arrastre en el canvas"""
        if self.drag_data["item"]:
            # Convertir coordenadas del canvas
            x = self.canvas.canvasx(event.x)
            y = self.canvas.canvasy(event.y)
            
            # Calcular el desplazamiento
            dx = x - self.drag_data["x"]
            dy = y - self.drag_data["y"]
            
            # Actualizar la posición de la clase
            self.drag_data["item"].x += dx
            self.drag_data["item"].y += dy
            
            # Actualizar las coordenadas de arrastre
            self.drag_data["x"] = x
            self.drag_data["y"] = y
            
            # Redibujar el canvas
            self.refresh_canvas()
            
    def on_canvas_release(self, event):
        """Maneja la liberación del mouse en el canvas"""
        self.drag_data["item"] = None
        
    def on_canvas_double_click(self, event):
        """Maneja el doble clic en el canvas"""
        # Convertir coordenadas del canvas
        x = self.canvas.canvasx(event.x)
        y = self.canvas.canvasy(event.y)
        
        # Buscar si se hizo doble clic en una clase
        clicked_item = self.canvas.find_closest(x, y)[0]
        tags = self.canvas.gettags(clicked_item)
        
        for tag in tags:
            if tag.startswith("class_"):
                class_id = tag.replace("class_", "")
                uml_class = next((cls for cls in self.classes if cls.id == class_id), None)
                if uml_class:
                    self.edit_class(uml_class)
                break
                
    def edit_class(self, uml_class: UMLClass):
        """Abre el diálogo para editar una clase existente"""
        dialog = AddClassDialog(self.root)
        
        # Prellenar con los datos existentes
        dialog.name_entry.insert(0, uml_class.name)
        dialog.attributes_text.insert("1.0", "\n".join(uml_class.attributes))
        dialog.methods_text.insert("1.0", "\n".join(uml_class.methods))
        
        self.root.wait_window(dialog.dialog)
        
        if dialog.result:
            name, attributes, methods = dialog.result
            uml_class.name = name
            uml_class.attributes = attributes
            uml_class.methods = methods
            # Recalcular dimensiones
            uml_class.width = max(150, len(name) * 10 + 20)
            uml_class.height = 80 + len(attributes) * 15 + len(methods) * 15
            self.refresh_canvas()
            
    def export_json(self):
        """Exporta el diagrama a formato JSON"""
        data = {
            "classes": [cls.to_dict() for cls in self.classes],
            "relations": [rel.to_dict() for rel in self.relations]
        }
        
        filename = filedialog.asksaveasfilename(
            defaultextension=".json",
            filetypes=[("JSON files", "*.json"), ("All files", "*.*")]
        )
        
        if filename:
            try:
                with open(filename, 'w', encoding='utf-8') as f:
                    json.dump(data, f, indent=2, ensure_ascii=False)
                messagebox.showinfo("Éxito", f"Diagrama exportado a {filename}")
            except Exception as e:
                messagebox.showerror("Error", f"Error al exportar: {str(e)}")
    
    def export_dtd(self):
    # Armar el JSON igual que en guardar
       data = {
        "classes": [cls.to_dict() for cls in self.classes],
        "relations": [rel.to_dict() for rel in self.relations]
    }

    # Convertir a DTD usando la función importada
       dtd_str = transform_to_xml(data)

       filepath = filedialog.asksaveasfilename(
           defaultextension=".dtd",
           filetypes=[("DTD files", "*.dtd"), ("All files", "*.*")]
       )
       if filepath:
           with open(filepath, "w", encoding="utf-8") as f:
            f.write(dtd_str)
           messagebox.showinfo("Exportación exitosa", f"DTD guardado en:\n{filepath}")

                
    def save_diagram(self):
        """Guarda el diagrama en formato JSON"""
        self.export_json()
        
    def open_diagram(self):
        """Abre un diagrama desde un archivo JSON"""
        filename = filedialog.askopenfilename(
            filetypes=[("JSON files", "*.json"), ("All files", "*.*")]
        )
        
        if filename:
            try:
                with open(filename, 'r', encoding='utf-8') as f:
                    data = json.load(f)
                
                # Limpiar el diagrama actual
                self.classes.clear()
                self.relations.clear()
                
                # Cargar clases
                for class_data in data.get("classes", []):
                    uml_class = UMLClass.from_dict(class_data)
                    self.classes.append(uml_class)
                
                # Cargar relaciones
                for relation_data in data.get("relations", []):
                    relation = UMLRelation.from_dict(relation_data)
                    self.relations.append(relation)
                
                self.refresh_canvas()
                messagebox.showinfo("Éxito", f"Diagrama cargado desde {filename}")
                
            except Exception as e:
                messagebox.showerror("Error", f"Error al abrir el archivo: {str(e)}")
                
    def new_diagram(self):
        """Crea un nuevo diagrama (limpia el actual)"""
        if self.classes or self.relations:
            if messagebox.askyesno("Confirmar", "¿Está seguro de que desea crear un nuevo diagrama? Se perderán los cambios no guardados."):
                self.clear_canvas()
        
    def run(self):
        """Ejecuta la aplicación"""
        self.root.mainloop()
        
        

if __name__ == "__main__":
    app = UMLEditor()
    app.run()