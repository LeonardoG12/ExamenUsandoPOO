package jlogica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class leerpreguntasrespuestas {
    public int c=0;
    public String dd() {
        System.out.println(c);
        String ruta;
        if (c==0) {
            ruta = "src\\jarchivos\\unidad1.txt";
        } else if (c==1) {
            ruta = "src\\jarchivos\\unidad2.txt";
        } else if (c==2) {
            ruta = "src\\jarchivos\\unidad3.txt";
        } else if (c==3) {
            ruta = "src\\jarchivos\\unidad4.txt";
        } else if (c==4) {
            ruta = "src\\jarchivos\\unidad5.txt";
        } else {
            ruta = "src\\jarchivos\\unidad6.txt";
        }
        System.out.println(ruta);
        return ruta;
    }
    

    public String leer[] = new String[15];
    //este arreglo obtiene las lineas del txt tal como estan escritas

    public void array(boolean c) {
        //esta funcion llena el arreglo anteriormente declarado leyendo el txt

        try {
            FileReader fr = new FileReader(dd());
            BufferedReader br = new BufferedReader(fr);
            String cadena;
            int i = 0;
            while ((cadena = br.readLine()) != null) {
                leer[i] = cadena;
                i++;
            }
        } catch (IOException e) {
        }
    }

    public String preyresp[] = new String[5];
    //creamos el arreglo que mandara cada parte de la pregunta

    public void separar(int pocicion) {
        //Esta funcion llena el arreglo declarado anteriormente de acuerdo a la 
        //pocision que nos manda el formulario examen

        String linea = leer[pocicion];
        StringTokenizer token = new StringTokenizer(linea, "~");
        int i = 0;
        while (token.hasMoreTokens()) {
            if (i >= 0 && i <= 5) {
                preyresp[i] = token.nextToken();
                i++;
            }
        }
    }

    public String calificar[] = new String[15];
    //creamos un arreglo para guardar el numero de pregunta mas la respuesta correcta para poder calificar

    String tokens[] = new String[5];
    //Primerpo se separan las cadenas para llenar el arreglo de arriba

    public void respcorrectas(boolean c) {
        //Esta funcion primero llena el arreglo tokens, despues la pocicion 0 y 1 que contienen 
        //el numero de pregunta mas la respuesta correcta crean una cadena que llenara el arreglo calificar 

        for (int i = 0; i < 15; i++) {
            String linea = leer[i];
            StringTokenizer token = new StringTokenizer(linea, "~");
            int o = 0;
            while (token.hasMoreTokens()) {
                tokens[o] = token.nextToken();
                o++;
            }
            calificar[i] = tokens[0] + "," + tokens[2];
            System.out.println(calificar[i]);
        }
    }
}
