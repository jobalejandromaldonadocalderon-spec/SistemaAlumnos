
package ControlEscolar;

import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class ControlEscolarTests {
    public static void main(String[] args) {
        FastReader fr=new FastReader();
        ControlEscolar obj=new ControlEscolar();
        
        
        boolean salir=false;
        int opcion;
        while(!salir){
            System.out.println("----------------------------");
            System.out.println("1.-AGREGAR ALUMNOS");
            System.out.println("2.-VER ALUMNOS");
            System.out.println("3.-BUSCAR ALUMNO");
            System.out.println("4.-ELIMINAR ALUMNO");
            System.out.println("5.-SALIR");
            
            opcion=fr.nextInt();
            switch(opcion){
                //Agregar alumnos
                case 1:
                    System.out.println("-----------------------------------2");
                    System.out.println("BIENBENIDO AGREGE UN ALUMNOS...");
                    
                    System.out.println("INGRESE SU ID");
                    String id=fr.next();
                    
                    System.out.println("INGRESE SU NOMBRE DEL ALUMNOS");
                    String nombre=fr.next();
                    
                    System.out.println("INGRESE SU PRIMER APELLIDO");
                    String primerApellido=fr.next();
                    
                    System.out.println("INGRESE SU SEGUNDO APELLIDO");
                    String segumdoApellido=fr.next();
                    
                    System.out.println("INGRESE LA CALIFICACION 1");
                    double calificacion1=fr.nextDouble();
                    
                    System.out.println("INGRESE SU SEGUNDA CALIFICACION");
                    double calificacion2=fr.nextDouble();
                    
                    System.out.println("INGRESE SU TERCER CALIFICACION");
                    double calificacion3=fr.nextDouble();
                    
                    Alumnos a=new Alumnos(id, nombre, primerApellido, segumdoApellido, calificacion1, calificacion2, calificacion3);
                    obj.agregrarAlumnos(a);
                    System.out.println("SE AGREGO ALUMNO CORRECTAMENTE");
                    break;
                    
                    
                    
                    //Ver alumnos
                case 2:
                    System.out.println("------------------------------");
                    obj.verAlumnos();
                    break;
                    
                    
                 
                    //Buscar alumno
                case 3:
                    System.out.println("------------------------------");
                    System.out.println("INGRESA EL ID DEL ALUMNO QUE QUIERES BUSCAR");
                   String idBuscar=fr.next();
                   Alumnos encontrado=  obj.buscarAlumnos(idBuscar);
                   if(encontrado != null){
                       System.out.println("ALUMNO ENCONTRADO");
                       System.out.println(encontrado);
                   }else{
                       System.out.println("ALUMNO NO ENCNOTRADO");
                   }
                    break;
                    
                    
                    
                case 4: 
                    System.out.println("----------------------------");
                    System.out.println("INGRESA EL ID DEL ALUMNO QUE QUIERES ELIMINAR");
                    String idEliminar=fr.next();
boolean eliminaDO=obj.eliminarAlumnos(idEliminar);
if(eliminaDO){
    System.out.println("ALUMNO ELIMINADO");
}else{
    System.out.println("NO SE ENCONTRO EL ALUMNO");
}

                    break;
                    
                    
                    
                    //Salir
                case 5:
                    salir=true;
                    break;
                    
                default:
                    System.out.println("OPCION INVALIDA");
                    
                    
                    
            }
        }
        
    }
    
    static class FastReader {
    BufferedReader br;
    StringTokenizer st;

    public FastReader() {
        br = new BufferedReader(new InputStreamReader(System.in));
    }

    String next() {
        while (st == null || !st.hasMoreElements()) {
            try {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            } catch (Exception e) {
                return null;
            }
        }
        return st.nextToken();
    }

    int nextInt() { return Integer.parseInt(next()); }
    
        double nextDouble() { return Double.parseDouble(next()); }

}
}
