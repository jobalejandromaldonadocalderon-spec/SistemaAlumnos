
package ControlEscolar;

import java.util.ArrayList;


public class ControlEscolar {
    private ArrayList<Alumnos> listaAlumnos;

    public ControlEscolar() {
        listaAlumnos =new ArrayList<>();
    }
    
    public void agregrarAlumnos(Alumnos a){
        listaAlumnos.add(a);
    }
    
    public void verAlumnos(){
        //if para ver si esta basia la lista
        if(listaAlumnos.isEmpty()){
            System.out.println("NO HAY ALUMNOS REGISTRADOS");
        }else{
        for(Alumnos a: listaAlumnos){
            System.out.println("LOS ALUMNOS SON: ");
            System.out.println(a);
        }
        }
    }
        
    
    public Alumnos buscarAlumnos(String idBuscar){
        for(Alumnos a: listaAlumnos){
            if(a.getId().equals(idBuscar)){
                return a;
            }
        }
        return null;
    }
    
    
    
    
    public boolean eliminarAlumnos(String idEliminar){
        for(int i=0; i<listaAlumnos.size(); i++){
            if(listaAlumnos.get(i).getId().equals(idEliminar)){
                listaAlumnos.remove(i);
                return true;
            }
        }
        return false;
    }
    
    
    
}
