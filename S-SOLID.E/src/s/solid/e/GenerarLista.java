/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s.solid.e;

import java.io.File;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

/**
 *
 * @author USER
 */
public class GenerarLista {
    public void mostrarEmpleado(Estudiante estudiante){
        CalcularNota nota =new CalcularNota();
        System.out.println("----DATOS DEL Estudiante-----");
        System.out.println("Nombres: "+estudiante.getNombre());
        System.out.println("Asignatura: "+estudiante.getAcignatura());
        System.out.println("Nota: "+nota.clacular(estudiante));    
    }
    public void generarPDF(ArrayList<Estudiante> estudiantes){
        try {  
        PDDocument documento = new PDDocument();
        PDPage pagina = new PDPage();
        CalcularNota salario =new CalcularNota();
        
        File archivo = new File("Estudiante.pdf");

        if(archivo.exists()){
            archivo.delete();
        }
        documento.addPage(pagina);

        PDPageContentStream contenido =
                new PDPageContentStream(documento, pagina);

        contenido.beginText();

        contenido.setFont(
            new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD),
            16);

        contenido.newLineAtOffset(100, 700);

        contenido.showText("REPORTE DE ESTUDIANTE");

        int y = 40;

        contenido.setFont(
            new PDType1Font(Standard14Fonts.FontName.HELVETICA),
            12);

        for (Estudiante estu : estudiantes) {

            contenido.newLineAtOffset(0, -y);
            contenido.showText("Nombre: "
                    + estu.getNombre());

            contenido.newLineAtOffset(0, -20);
            contenido.showText("Asignatura: "
                    + estu.getAcignatura());

            contenido.newLineAtOffset(0, -20);
            contenido.showText("Nota 1: "
                    + estu.getNota1());

            contenido.newLineAtOffset(0, -20);
            contenido.showText("Nota 2: "
                    + estu.getNota2());
            
            contenido.newLineAtOffset(0, -20);
            contenido.showText("Nota: "
                    + salario.clacular(estu));

            contenido.newLineAtOffset(0, -30);
            contenido.showText("--------------------------------");

            y = 30;
        }

        contenido.endText();
        contenido.close();

        documento.save("Estudiante.pdf");
        documento.close();

        System.out.println("PDF generado correctamente.");
        } catch (Exception ex) {

            System.out.println("Error al generar PDF: "
                    + ex.getMessage());
        }
    }
}
