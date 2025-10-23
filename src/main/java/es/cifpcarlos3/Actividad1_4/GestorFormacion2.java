package es.cifpcarlos3.Actividad1_4;

import es.cifpcarlos3.Actividad1_4.vo.Ciclo;
import es.cifpcarlos3.Actividad1_4.vo.FamiliaProfesional;
import es.cifpcarlos3.Actividad1_4.vo.Grado;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorFormacion2 {
    public static void main(String[] args) {
        if(args.length != 2) {
            System.err.println("Uso: GestorFormacion2 <codigo_familia> <codigo_grado>");
            return;
        }
        cargarFamilia(args[0]);
        cargarGrado(args[1]);
    }

    public static FamiliaProfesional cargarFamilia(String codigo){
        String path = "Actividad1_4/src/main/java/es/cifpcarlos3/Actividad1_4/familia_profesional.dat";
        try(BufferedReader br = new BufferedReader(new FileReader(path))){
            String linea;
            while((linea = br.readLine()) != null){
                //linea = linea.trim().split("=")[0];
                if(linea.trim().split("=")[0].equals(codigo)){
                    return new FamiliaProfesional(linea.trim().split("=")[0], linea.trim().split("=")[1]);
                }

            }
        }catch (Exception e){

        }
        return null;
    }

    public static Grado cargarGrado(String codigo){
        String path = "Actividad1_4/src/main/java/es/cifpcarlos3/Actividad1_4/grados.csv";
        try(BufferedReader br = new BufferedReader(new FileReader(path))){
            String linea;
            linea = br.readLine();
            while((linea = br.readLine()) != null){
                if(linea.trim().split("=")[1].equals(codigo)){
                    return new Grado(linea.trim().split("=")[0], linea.trim().split("=")[1]);
                }
            }

        } catch (Exception e){

        }
        return null;
    }

    public static List<Ciclo> cargarCiclo(String codigo){
        List<Ciclo> ciclos = new ArrayList<>();
        String path = "Actividad1_4/src/main/java/es/cifpcarlos3/Actividad1_4/informacion_ciclos.txt";

        try(BufferedReader br = new BufferedReader(new FileReader((path)))){
            String linea;
            while ((linea = br.readLine()) != null){
                linea = linea.replace("'", "").trim().split(",")[1];
                for()

            }
        }catch (Exception e){

        }
        return null;
    }
}
