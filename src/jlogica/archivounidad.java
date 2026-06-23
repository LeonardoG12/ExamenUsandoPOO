/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jlogica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author CORTANA
 */
public class archivounidad {

    String ruta = "src\\jarchivos\\datosmateria.txt";
    //  String rutados = "C:\\Users\\CORTANA\\Documents\\NetBeansProjects\\ExamenPOO\\src\\jarchivos\\datosmateriacopia.txt";
    public String datos[] = new String[7];

    public void limpiar() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
            bw.write("");
            bw.close();
        } catch (Exception e) {
        }
    }

    public void actualizar(clsmateria mat) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
            System.out.println(mat.getMateria() + "\n" + mat.getU1() + "\n" + mat.getU2() + "\n" + mat.getU3() + "\n" + mat.getU4() + "\n" + mat.getU5() + "\n" + mat.getU6());
            bw.write(mat.getMateria() + "\n" + mat.getU1() + "\n" + mat.getU2() + "\n" + mat.getU3() + "\n" + mat.getU4() + "\n" + mat.getU5() + "\n" + mat.getU6());
            bw.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error" + e.getMessage());
        } catch (IOException ex) {

        }
    }

    public void array(boolean c) {
        //esta funcion llena el arreglo anteriormente declarado leyendo el txt

        try {
            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);
            String cadena;
            int i = 0;
            while ((cadena = br.readLine()) != null) {
                datos[i] = cadena;
                i++;
            }
        } catch (IOException e) {
        }
    }

}
