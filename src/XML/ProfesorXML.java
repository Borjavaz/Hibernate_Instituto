package XML;

import Model.ProfesorModel;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileWriter;
import java.util.List;

public class ProfesorXML {

    // Pasar a xml los profesores
    public static void XMLProfesor(List<ProfesorModel> profesorModels){
        try {
            // Preparamos para la escritura del xml
            XMLOutputFactory xmlOutputFactory = XMLOutputFactory.newInstance();
            XMLStreamWriter xmlStreamWriter = xmlOutputFactory.createXMLStreamWriter(new FileWriter("Profesor.xml"));

            xmlStreamWriter.writeStartDocument("1.0");

            xmlStreamWriter.writeStartElement("Profesores");

            for(ProfesorModel profesorModel : profesorModels){

                xmlStreamWriter.writeStartElement("Profesor");

                xmlStreamWriter.writeStartElement("ID");
                xmlStreamWriter.writeCharacters(""+profesorModel.getId());
                xmlStreamWriter.writeEndElement();

                xmlStreamWriter.writeStartElement("Nome");
                xmlStreamWriter.writeCharacters(profesorModel.getNome());
                xmlStreamWriter.writeEndElement();

                xmlStreamWriter.writeStartElement("Nacemento");
                xmlStreamWriter.writeCharacters(""+profesorModel.getNacemento());
                xmlStreamWriter.writeEndElement();

                xmlStreamWriter.writeEndElement();

            }

            xmlStreamWriter.writeEndElement();
            xmlStreamWriter.writeEndDocument();
            xmlStreamWriter.close();
            System.out.println("Profesores guardados en Profesor.xml");

        } catch (Exception e) {
            System.out.println("Error al crear el xml: "+e.getMessage());
        }
    }
}