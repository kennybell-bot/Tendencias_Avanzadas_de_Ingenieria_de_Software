import json
from collections import defaultdict

def clean_attr(attr: str) -> str:
    """Limpia un atributo UML para que regrese el nombre."""
    attr = attr.strip()
    attr = attr.lstrip("+-#").rstrip(";")
    return attr.split(":")[0].strip()

def clean_method(method: str) -> str:
    """Limpia un método UML para que regrese el nombre."""
    method = method.strip()
    method = method.lstrip("+-#").rstrip(";")
    return method.split("(")[0].strip()

def transform_to_xml(data: dict) -> str:
    classes = data.get("classes", [])
    relations = data.get("relations", [])

    table = {}
    incoming = defaultdict(int)

    for rel in relations:
        incoming[rel["to_class_id"]] += 1

    for cls in classes:
        cls_id = cls["id"]
        table[cls_id] = {
            "name": cls["name"],
            "grado": incoming.get(cls_id, 0),
            "requiere_id": False,
            "attrs": [clean_attr(a) for a in cls.get("attributes", [])],
            "methods": [clean_method(m) for m in cls.get("methods", [])]
        }

    # Cada clase: lista de hijos (attrs + methods)
    element_defs = {
        cls["name"]: table[cls["id"]]["attrs"] + table[cls["id"]]["methods"]
        for cls in classes
    }

    attr_defs, method_defs, extra_defs = set(), set(), []

    #Procesar las asociaciones
    for rel in relations:
        if rel["relation_type"] != "association":
            continue

        from_cls = next(c for c in classes if c["id"] == rel["from_class_id"])
        to_cls = next(c for c in classes if c["id"] == rel["to_class_id"])
        multiplicidad = rel.get("label", "").replace(" ", "")

        ap_name = f"ap{to_cls['name']}"

        if multiplicidad in ("1", "1..1", "1...1"):  # Regla 2
            element_defs[from_cls["name"]].append(ap_name)
            extra_defs.append(f"<!ELEMENT {ap_name} EMPTY>")
            extra_defs.append(f"<!ATTLIST {ap_name} point IDREF #REQUIRED>")
            table[to_cls["id"]]["requiere_id"] = True

        elif multiplicidad == "0..1":  # Regla 3
            element_defs[from_cls["name"]].append(f"{ap_name}?")
            extra_defs.append(f"<!ELEMENT {ap_name} EMPTY>")
            extra_defs.append(f"<!ATTLIST {ap_name} point IDREF #REQUIRED>")
            table[to_cls["id"]]["requiere_id"] = True

        elif multiplicidad == "1..*":  # Regla 4
            col_name = f"col{to_cls['name']}"
            element_defs[from_cls["name"]].append(col_name)
            extra_defs.append(f"<!ELEMENT {col_name} ({ap_name}+)>")
            extra_defs.append(f"<!ELEMENT {ap_name} EMPTY>")
            extra_defs.append(f"<!ATTLIST {ap_name} point IDREF #REQUIRED>")
            table[to_cls["id"]]["requiere_id"] = True

        elif multiplicidad in ("0..*", "*"):  # Regla 5
            col_name = f"col{to_cls['name']}"
            element_defs[from_cls["name"]].append(col_name)
            extra_defs.append(f"<!ELEMENT {col_name} ({ap_name}*)>")
            extra_defs.append(f"<!ELEMENT {ap_name} EMPTY>")
            extra_defs.append(f"<!ATTLIST {ap_name} point IDREF #REQUIRED>")
            table[to_cls["id"]]["requiere_id"] = True

    # Procesar herencia
    inheritance_map = defaultdict(list)
    for rel in relations:
        if rel["relation_type"] == "inheritance":
            inheritance_map[rel["from_class_id"]].append((rel["to_class_id"], rel["label"]))

    for super_id, subs in inheritance_map.items():
        super_name = table[super_id]["name"]
        sub_names = [table[sub_id]["name"] for sub_id, _ in subs]

        # Si alguna relación tiene multiplicidad "1" o "1..1" → Regla 6
        if any(label in ("1", "1..1") for _, label in subs):
            element_defs[super_name].append("(" + " | ".join(sub_names) + ")")

        else:  # Regla 7 → colección opcional de subclases
            col_name = f"col{sub_names[0]}Group"
            element_defs[super_name].append(col_name)
            extra_defs.append(f"<!ELEMENT {col_name} ({' | '.join(sub_names)})*>")

    #Generar definiciones finales
    xml_defs = []
    for cls in classes:
        contents = element_defs[cls["name"]]
        body = ", ".join(contents) if contents else "EMPTY"
        xml_defs.append(f"<!ELEMENT {cls['name']} ({body})>")

        # Atributos
        for attr in table[cls["id"]]["attrs"]:
            if attr not in attr_defs:
                xml_defs.append(f"<!ELEMENT {attr} (#PCDATA)>")
                attr_defs.add(attr)

        # Métodos
        for m in table[cls["id"]]["methods"]:
            if m not in method_defs:
                xml_defs.append(f"<!ELEMENT {m} EMPTY>")
                method_defs.add(m)

    # Agregar extras (apuntadores y colecciones)
    xml_defs.extend(extra_defs)

    # IDs en clases que los requieren
    for cls_id, info in table.items():
        if info["requiere_id"]:
            xml_defs.append(f"<!ATTLIST {info['name']} id ID #REQUIRED>")

    return "\n".join(xml_defs)


#if __name__ == "__main__":
 #   with open("diagramaDePrueba2.json", "r", encoding="utf-8") as f:
  #      data = json.load(f)

   # xml_str = transform_to_xml(data)
    #print(xml_str)


