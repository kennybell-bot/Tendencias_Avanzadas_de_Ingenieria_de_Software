import java.io.FileWriter;
import java.io.IOException;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

// Asume que tu paquete de modelo se generó con el prefijo "miempresa"
import MIEmpresa.Empresa;
import MIEmpresa.Empleado;
import MIEmpresa.Gerente;
import MIEmpresa.Desarrollador;
import MIEmpresa.MIEmpresaPackage;

public class GenerarReporteGerente {

    public static void main(String[] args) {

        // 1. Inicializar el registro del paquete de modelo
        MIEmpresaPackage.eINSTANCE.eClass();

        // 2. Configurar el ResourceSet para cargar el archivo .xmi
        ResourceSet resourceSet = new ResourceSetImpl();
        resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put(
            "xmi", new XMIResourceFactoryImpl()
        );

        // 3. Definir la ruta de tu archivo de datos .xmi
        URI fileURI = URI.createFileURI("MiEmpresa_ModeloEjemplo.xmi");
        
        try {
            Resource resource = resourceSet.getResource(fileURI, true);

            // 4. Obtener el objeto raíz del modelo (la instancia de Empresa)
            Empresa empresa = (Empresa) resource.getContents().get(0);
            
            // 5. Encontrar al gerente específico por su nombre
            Gerente gerenteObjetivo = null;
            String nombreGerente = "Juan Perez"; // <-- CAMBIA ESTO por el nombre del gerente
            
            // Iterar sobre todos los empleados para encontrar al gerente
            for (Empleado empleado : empresa.getEmpleados()) {
                if (empleado instanceof Gerente && empleado.getNombre().equals(nombreGerente)) {
                    gerenteObjetivo = (Gerente) empleado;
                    break;
                }
            }

            // 6. Si se encuentra al gerente, generar el reporte
            if (gerenteObjetivo != null) {
                // <--- CAMBIA el nombre del archivo de salida si lo deseas
                String nombreArchivo = "desarrolladores_de_" + gerenteObjetivo.getNombre().replace(" ", "_") + ".txt";
                
                try (FileWriter fileWriter = new FileWriter(nombreArchivo)) {
                    fileWriter.write("Desarrolladores en el equipo de " + gerenteObjetivo.getNombre() + ":\n");
                    fileWriter.write("----------------------------------------\n");

                    // 7. Iterar sobre el equipo del gerente y escribir solo a los desarrolladores
                    for (Empleado miembro : gerenteObjetivo.getEquipo()) {
                        if (miembro instanceof Desarrollador) {
                            Desarrollador desarrollador = (Desarrollador) miembro;
                            fileWriter.write("Nombre: " + desarrollador.getNombre() + 
                                             ", ID: " + desarrollador.getId() + 
                                             ", Lenguaje Principal: " + desarrollador.getLenguajePrincipal() + "\n");
                        }
                    }
                    System.out.println("Archivo generado con éxito: " + nombreArchivo);
                }
            } else {
                System.out.println("Gerente '" + nombreGerente + "' no encontrado.");
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar el archivo o al escribirlo.");
        }
    }
}