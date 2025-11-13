package XML;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LeerXML {
    public static void leerXML() {
        try {
            System.out.println("\n--- Lectura de Profesor.xml ---");
            // Preparamos para la lectura xml
            XMLInputFactory factory = XMLInputFactory.newInstance();
            XMLStreamReader reader = factory.createXMLStreamReader(new FileInputStream("Profesor.xml"));

            // Recorrer el XML
            while (reader.hasNext()) {
                int event = reader.next();

                switch (event) {
                    case XMLStreamConstants.START_ELEMENT:
                        if (!reader.getLocalName().equals("Profesores")) {
                            System.out.println("Inicio de elemento: " + reader.getLocalName());
                        }
                        break;

                    case XMLStreamConstants.CHARACTERS:
                        String texto = reader.getText().trim();
                        if (!texto.isEmpty()) {
                            System.out.println("  Texto: " + texto);
                        }
                        break;

                    case XMLStreamConstants.END_ELEMENT:
                        if (!reader.getLocalName().equals("Profesores")) {
                            System.out.println("Fin de elemento: " + reader.getLocalName());
                        }
                        break;
                }
            }

            reader.close();
            System.out.println("----------------------------------");

        } catch (FileNotFoundException | XMLStreamException e) {
            System.out.println("Error al leer xml: "+e.getMessage());
        }
    }
}