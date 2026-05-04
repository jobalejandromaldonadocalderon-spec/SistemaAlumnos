
package ControlEscolar;


public class Alumnos {
    private String id;
    private String nombre;
    private String primerApellido;
    private String segumdoApellido;
    private double calificacion1;
    private double calificacion2;
    private double calificacion3;

    public Alumnos(String id, String nombre, String primerApellido, String segumdoApellido, double calificacion1, double calificacion2, double calificacion3) {
        this.id = id;
        this.nombre = nombre;
        this.primerApellido = primerApellido;
        this.segumdoApellido = segumdoApellido;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
    }

    //Calcula el promedio del alumno
    public double calcularPromedio(){
       return (calificacion1+calificacion2+calificacion3)/3;
    }
    
    //Te dice si esta aprobado o reprobado
    public String estadoAlumno(){
        if(calcularPromedio() >= 7){
            return "Aprobado";
        }else{
            return "Reprobado";
        }
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegumdoApellido() {
        return segumdoApellido;
    }

    public void setSegumdoApellido(String segumdoApellido) {
        this.segumdoApellido = segumdoApellido;
    }

    public double getCalificacion1() {
        return calificacion1;
    }

    public void setCalificacion1(double calificacion1) {
        this.calificacion1 = calificacion1;
    }

    public double getCalificacion2() {
        return calificacion2;
    }

    public void setCalificacion2(double calificacion2) {
        this.calificacion2 = calificacion2;
    }

    public double getCalificacion3() {
        return calificacion3;
    }

    public void setCalificacion3(double calificacion3) {
        this.calificacion3 = calificacion3;
    }


    @Override
    public String toString() {
        return "Alumnos{" + "id=" + id + ", nombre=" + nombre +
                ", primerApellido=" + primerApellido + ", segumdoApellido=" + segumdoApellido + 
                ", calificacion1=" + calificacion1 + ", calificacion2=" + calificacion2 + 
                ", calificacion3=" + calificacion3 + ", promedio=" + calcularPromedio() + ", Estado del alumno="+ estadoAlumno()+ '}';
    }

    

  

    
    
    
    
}
