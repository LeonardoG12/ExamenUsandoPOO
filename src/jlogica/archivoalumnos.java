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

public class archivoalumnos {

    String ruta = "src\\jarchivos\\registroalumnos.txt";
    String rutados = "src\\jarchivos\\copiaregistroalumnos.txt";

    public void creararchivo(clsalumnos alumnos) {
        // escribe en el archivo los nuevos registros del examen
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(ruta, true);
            BufferedWriter bfwriter = new BufferedWriter(fileWriter);
            bfwriter.write(alumnos.getNcontrol() + "," + alumnos.getNombre() + "," + alumnos.getApellido() +","+alumnos.getUnidad()+ "," + alumnos.getCalificacion() + "\n");
            bfwriter.close();
        } catch (Exception e) {

        }
    }

    public void mostrar(JTable tabla) {
        File file = new File(ruta);
        Scanner scanner;
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        Object[] fila = new Object[5];
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                Scanner delimitar = new Scanner(linea);
                delimitar.useDelimiter(",");
                fila[0] = delimitar.next();
                fila[1] = delimitar.next();
                fila[2] = delimitar.next();
                fila[3] = delimitar.next();
                fila[4] = delimitar.next();
                model.addRow(fila);
                //esta funcion llena la tabla con un bucle
            }
            scanner.close();
            tabla.setModel(model);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "error en el archivo" + e.getLocalizedMessage());

        }
    }

    public boolean cregistro(clsalumnos al) {
        //esta funcion corresponde al registro y  verifica que el numero decontol no haya sido 
        //introducido antes
        File file = new File(ruta);
        Scanner scanner;
        boolean a = false;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                Scanner delimitar = new Scanner(linea);
                delimitar.useDelimiter(",");
                String id = String.valueOf(al.getNcontrol());
                if (delimitar.next().toString().equals(id)) {
                    JOptionPane.showMessageDialog(null, "Numero de control ya registrado");
                    a = true;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error" + e.getMessage());
        }
        return a;
    }

    public void actualizar(clsalumnos al) {
        //actualiza los valores de la tabla
        
        File file = new File(ruta);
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
                delimitar.useDelimiter(",");
                String id = String.valueOf(al.getNcontrol());

                if (delimitar.next().toString().equals(id)) {
                    bfWriter.write(al.getNcontrol() + "," + al.getNombre() + "," + al.getApellido() + ","+al.getUnidad()+ "," + al.getCalificacion() + "\n");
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
        //limpia la tabla cada que se haga una modificacion
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        while (tabla.getRowCount() > 0) {
            model.removeRow(0);
        }
    }
    
    public void eliminar(clsalumnos al){
        //elimina el registro seleccionado
        File file=new File(ruta);
        File copyFile=new File(rutados);
        Scanner scanner;
        FileWriter filewriter=null;
      
        try{
        scanner=new Scanner(file);
        filewriter=new FileWriter(rutados, true);
        BufferedWriter bfWriter = new BufferedWriter(filewriter);
            while (scanner.hasNextLine()) {                
                String linea=scanner.nextLine();
                Scanner delimitar=new Scanner(linea);
                delimitar.useDelimiter(",");
                String id=String.valueOf(al.getNcontrol());
                if (!delimitar.next().toString().equals(id)) {
                   bfWriter.write(linea+"\n"); 
                }
            }
            scanner.close();
            bfWriter.close();
            file.delete();
            copyFile.renameTo(file);
        }catch(Exception e){
        
        }
    }
}
