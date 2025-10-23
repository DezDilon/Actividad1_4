package es.cifpcarlos3.Actividad1_4;

import es.cifpcarlos3.Actividad1_4.vo.Ciclo;
import es.cifpcarlos3.Actividad1_4.vo.FamiliaProfesional;
import es.cifpcarlos3.Actividad1_4.vo.Grado;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorFormacion2 {
    public static void main(String[] args) {
        FamiliaProfesional fp = null;
        Grado gr = null;
        List<Ciclo> ciclos = new ArrayList<>();
        File archivo = new File("./src/main/java/es/cifpcarlos3/Actividad1_4/lista_ciclos.ser");
        if(args.length != 2) {
            System.err.println("Uso: GestorFormacion2 <codigo_familia> <codigo_grado>");
            return;
        }
        fp = cargarFamilia(args[0]);
        gr = cargarGrado(args[1]);
        cargarCiclo(fp, gr);
        if (archivo.exists()){
            archivo.delete();
        }
        crearArchivo(archivo, fp, gr, ciclos);




    }

    public static void crearArchivo(File archivo, FamiliaProfesional fp, Grado gr, List<Ciclo> ciclos){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))){
            oos.writeObject(fp);
            oos.writeObject(gr);
            oos.writeObject(ciclos);
            System.out.println("Archivo serializado correctamente en: " + archivo.getAbsolutePath());
        }catch(IOException ex){

        }
    };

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

    public static List<Ciclo> cargarCiclo(FamiliaProfesional fp, Grado grado){
        List<Ciclo> ciclos = new ArrayList<>();
        String path = "Actividad1_4/src/main/java/es/cifpcarlos3/Actividad1_4/informacion_ciclos.txt";

        try(BufferedReader br = new BufferedReader(new FileReader((path)))){
            String linea;
            while ((linea = br.readLine()) != null){
                String codigo = linea.replace("'", "").trim().split(",")[0];
                String nombre = linea.replace("'", "").trim().split(",")[1];
                String horas = linea.replace("'", "").trim().split(",")[2];
                String codigoFamilia = linea.replace("'", "").trim().split(",")[3];
                String codigoGrado = linea.replace("'", "").trim().split(",")[4];
                if(codigoFamilia.equals(fp.getCodigo()) || codigoGrado.equals(grado.getCodigo())){
                    Ciclo ciclo = new Ciclo(codigo, nombre, horas, codigoFamilia, codigoGrado);
                    ciclos.add(ciclo);
                    return ciclos;
                }

            }
        }catch (Exception e){

        }
        return null;
    }
}
