package imagen;

import com.sun.image.codec.jpeg.ImageFormatException;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;

public class Imagen {

    public static void main(String[] args) {
        try {
            InputStream input = new FileInputStream("C:\\Users\\CORTANA\\Downloads\\b88c13fbfb5e38c3e6a604204f97e7cf.png");
            ImageInputStream imagei = ImageIO.createImageInputStream(input);
            BufferedImage imagenl = ImageIO.read(imagei);
            int alto = imagenl.getHeight();
            int ancho = imagenl.getWidth();

            System.out.println("Alto: " + alto + " Ancho: " + ancho);
            for (int i = 0; i < alto; i++) {
                for (int j = 0; j < ancho; j++) {

                    int srcpixel = imagenl.getRGB(i, j);
                    Color c = new Color(srcpixel);
                    String salida = "";
                    int valr = c.getRed();
                    int valg = c.getGreen();
                    int valb = c.getBlue();

                    if (valr >= 160 && valg >= 160 && valb >= 160) {
                        if (valr >= 215 && valg >= 215 && valb >= 215) {
                            salida = "##";
                        } else {
                            salida = "//";
                        }
                    } else {
                        salida = "  ";
                    }
                    System.out.print(salida);
                }
                System.out.println("");
            }
        } catch (Exception e) {
        }
    }

}
