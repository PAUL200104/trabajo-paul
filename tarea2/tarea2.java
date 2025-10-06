package tarea2;

public class tarea2 {
    String nombre;
    int edad;
    String DNI;

    public tarea2(){
    }

    public tarea2(String nombre, int edad, String DNI) {
        this.nombre = nombre;
        this.edad = edad;
        this.DNI = DNI;
    }

    void Estudiante (){
        System.out.printf("Hola un gusto soy un estudiante de naranjillo");
    }
    public void Estudiante1 (){
        System.out.printf(" Nombre: "+nombre);
        System.out.printf(" Edad: "+ edad);
        System.out.printf(" DNI: "+DNI);
    }
}
