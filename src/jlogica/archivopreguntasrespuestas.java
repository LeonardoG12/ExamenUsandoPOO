package jlogica;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class archivopreguntasrespuestas {

    String rutados;
    public int c;
    
    public String dd() {
        System.out.println(c+" ");
        String ruta = null;
        if (c == 0) {
            ruta = "src\\jarchivos\\unidad1.txt";
            rutados = "src\\jarchivos\\unidad1copia.txt";
        } else if (c == 1) {
            ruta = "src\\jarchivos\\unidad2.txt";
            rutados = "src\\jarchivos\\unidad2copia.txt";
        } else if (c == 2) {
            ruta = "src\\jarchivos\\unidad3.txt";
            rutados = "src\\jarchivos\\unidad3copia.txt";
        } else if (c == 3) {
            ruta = "src\\jarchivos\\unidad4.txt";
            rutados = "src\\jarchivos\\unidad4copia.txt";
        } else if (c == 4) {
            ruta = "src\\jarchivos\\unidad5.txt";
            rutados = "src\\jarchivos\\unidad5copia.txt";
        } else if (c == 5) {
            ruta = "src\\jarchivos\\unidad6.txt";
            rutados = "src\\jarchivos\\unidad6copia.txt";
        }
        System.out.println(ruta);
        System.out.println(rutados);
        return ruta;
    }

    public void creararchivo(clspreyresp pr) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(dd(), true);
            BufferedWriter bfwriter = new BufferedWriter(fileWriter);
            bfwriter.write(pr.getIndice() + "~" + pr.getPregunta() + "~" + pr.getOpccorrecta() + "~" + pr.getOpc2() + "~" + pr.getOpc3() + "\n");
            bfwriter.close();
        } catch (Exception e) {

        }
    }

    public void mostrar(JTable tabla) {
        File file = new File(dd());
        Scanner scanner;
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        Object[] fila = new Object[5];

        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                System.out.println(linea);
                Scanner delimitar = new Scanner(linea);
                delimitar.useDelimiter("~");
                fila[0] = delimitar.next();
                fila[1] = delimitar.next();
                fila[2] = delimitar.next();
                fila[3] = delimitar.next();
                fila[4] = delimitar.next();
                model.addRow(fila);
            }
            scanner.close();
            tabla.setModel(model);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "error en el archivo" + e.getLocalizedMessage());

        }
        System.out.println(dd() + "\n" + rutados);
    }

    public void actualizar(clspreyresp resp) {
        File file = new File(dd());
        File copyFile = new File(rutados);
        Scanner scanner;
        FileWriter filewriter = null;
        try {
            scanner = new Scanner(file);
            filewriter = new FileWriter(rutados, true);
            BufferedWriter bfWriter = new BufferedWriter(filewriter);

            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                Scanner delimitar = new Scanner(linea);
                delimitar.useDelimiter("~");
                String id = String.valueOf(resp.getIndice());

                if (delimitar.next().toString().equals(id)) {
                    bfWriter.write(resp.getIndice() + "~" + resp.getPregunta() + "~" + resp.getOpccorrecta() + "~" + resp.getOpc2() + "~" + resp.getOpc3() + "\n");
                } else {
                    bfWriter.write(linea + "\n");
                }
            }
            scanner.close();
            bfWriter.close();
            file.delete();
            copyFile.renameTo(file);

        } catch (FileNotFoundException e) {
            System.out.println("Error" + e.getMessage());
        } catch (IOException ex) {

        }
    }

    public void limpiartabla(JTable tabla) {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        while (tabla.getRowCount() > 0) {
            model.removeRow(0);
        }
    }

}
