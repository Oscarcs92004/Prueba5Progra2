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
    
    private void recorrerYBuscar(File raiz, String texto, StringBuilder resultados, int[] cantEncontrados){
        File[] contenido = raiz.listFiles();
        if(contenido == null){
            return;
        } 
        for (File actual : contenido){
            if(actual.isDirectory()){
                recorrerYBuscar(actual, texto, resultados, cantEncontrados);
            } else if (actual.isFile()){
                if(actual.getName().toLowerCase().contains(texto)){
                    resultados.append(actual.getAbsolutePath()).append("\n");
                    cantEncontrados[0]++;
                }
            }
        }
    }
    
    public String buscarNombre(File raiz, String texto, int[] cantEncontrados){
        StringBuilder resultados = new StringBuilder();
        String textoLower = texto.toLowerCase();
        cantEncontrados[0] = 0;
        recorrerYBuscar(raiz, textoLower, resultados, cantEncontrados);
        return resultados.toString();
    }
    
    public static File validarDir(String ruta){
        if(ruta == null || ruta.trim().isEmpty()){
            return null;
        }
        File f = new File(ruta.trim());
        if(!f.exists() || !f.isDirectory()){
            return null;
        }
        return f;
    }
    
}
