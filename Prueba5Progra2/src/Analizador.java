/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.io.File;
/**
 *
 * @author oscar
 */
public class Analizador {
    public static final int TXT = 0;
    public static final int JAVA = 1;
    public static final int PDF = 2;
    public static final int OTROS = 3;
    
    private int clasificar(File archivo){
        String nombre = archivo.getName().toLowerCase();
        if (nombre.endsWith(".txt")) {
            return TXT;
        } else if (nombre.endsWith(".java")) {
            return JAVA;
        } else if (nombre.endsWith(".pdf")) {
            return PDF;
        } else {
            return OTROS;
        }
    }
    
    private void recorrerYContar(File raiz, int[] conteo){
        File[] contenido = raiz.listFiles();
        if(contenido == null){
            return;
        }
        for (File actual: contenido){
            if(actual.isDirectory()){
                recorrerYContar(actual, conteo);
            } else if(actual.isFile()){
                int categoria = clasificar(actual);
                conteo[categoria]++;
            }
        }
    }
    
    public int[] contearPorExtension(File raiz){
        int[] conteo = new int[4];
        recorrerYContar(raiz, conteo);
        return conteo;
    }
}
