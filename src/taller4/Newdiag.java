package taller4;

import net.sourceforge.plantuml.FileFormat;
import net.sourceforge.plantuml.FileFormatOption;
import net.sourceforge.plantuml.SourceStringReader;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Newdiag {
    public static void main(String[] args) {
        try {
            String source = """
                    @startuml
                    skinparam classArrowColor Black
                    skinparam classArrowThickness 1
                    skinparam ArrowFontSize 12
                    skinparam ArrowFontColor DarkBlue
                    skinparam classPadding 8
                    skinparam classMargin 40
                    skinparam linetype ortho
                    top to bottom direction
                    
                    ' --- ENTIDADES PRINCIPALES ---
                    abstract class Pelicula {
                      - titulo: String
                      - genero: String
                      - duracion: int
                      - clasificacionEdad: String
                      - fechaEstreno: Date
                    }
                    
                    class Largometraje {
                      - director: String
                      - actoresPrincipales: List<String>
                    }
                    
                    class Documental {
                      - tematica: String
                      - narrador: String
                    }
                    
                    class Animada {
                      - tecnicaAnimacion: String
                    }
                    
                    Pelicula <|-- Largometraje
                    Pelicula <|-- Documental
                    Pelicula <|-- Animada
                    
                    class Cine {
                      - nombre: String
                      - direccion: String
                    }
                    
                    class Sala {
                      - numeroSala: int
                      - capacidad: int
                      - tipoTecnologia: String
                    }
                    
                    class Asiento {
                      - numeroAsiento: String
                      - numeroFila: String
                      - tipo: String
                      - estado: String
                    }
                    
                    class Funcion {
                      - fechaHora: DateTime
                      - precioBase: double
                    }
                    
                    class Cliente {
                      - idCliente: String
                      - email: String
                      - contrasena: String
                    }
                    
                    class HistorialCompras {
                      - fechaCompra: Date
                      - totalCompra: double
                    }
                    
                    class Empleado {
                      - idEmpleado: String
                      - email: String
                      - contrasena: String
                    }
                    
                    class Pago {
                      - idPago: String
                      - monto: double
                      - fechaTransaccion: Date
                    }
                    
                    abstract class MetodoPago {
                      - tipo: String
                    }
                    
                    class TarjetaDebito {
                      - numeroTarjeta: String
                      - banco: String
                    }
                    
                    class TarjetaCredito {
                      - numeroTarjeta: String
                      - franquicia: String
                    }
                    
                    MetodoPago <|-- TarjetaDebito
                    MetodoPago <|-- TarjetaCredito
                    
                    class Boleto {
                      - idBoleto: String
                      - precioFinal: double
                      - fechaCompra: Date
                    }
                    
                    class ProgramaLealtad {
                      - puntosAcumulados: int
                      - nivelMembresia: String
                      - descuentos: double
                    }
                    
                    class NivelMembresia {
                      - nombre: String
                      - puntosRequeridos: int
                      - beneficios: String
                    }
                    
                    Cine *-- "*" Sala : contiene
                    Sala *-- "*" Asiento : tiene
                    Cliente *-- "*" HistorialCompras : tiene
                    Pago *-- "*" Boleto : incluye
                    ProgramaLealtad *-- "*" NivelMembresia : define
                    
                    Pelicula o-- "*" Funcion : se proyecta en
                    Sala o-- "*" Funcion : alberga
                    Cliente o-- "*" Pago : realiza
                    Pago o-- "1" MetodoPago : mediante
                    Cliente o-- "0..1" ProgramaLealtad : participa en
                    ProgramaLealtad o-- "*" Boleto : acumula por
                    Funcion o-- "*" Boleto : genera
                    Boleto o-- "1" Asiento : asignado a
                    Empleado o-- "*" Funcion : gestiona
                    Empleado o-- "*" Sala : configura
                    
                    @enduml
                    """;

            // === RUTA DE SALIDA ===
            String outputPath = System.getProperty("user.dir") + File.separator + "diagrama_cine.png";

            // === GENERAR PNG ===
            try (FileOutputStream pngFile = new FileOutputStream(outputPath)) {
                SourceStringReader reader = new SourceStringReader(source);
                reader.outputImage(pngFile, new FileFormatOption(FileFormat.PNG));
            }

            System.out.println("✅ Diagrama generado en: " + outputPath);

            // === ABRIR AUTOMÁTICAMENTE ===
            File generatedFile = new File(outputPath);
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(generatedFile);
            } else {
                System.out.println("⚠️ No se puede abrir automáticamente el archivo en este sistema.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error al generar el diagrama: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
