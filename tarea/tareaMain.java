package tarea;

public class tareaMain {
    public static void main(String[] args) {
        tarea tarea1 = new tarea("Toyota","Corolla",2,"Negro");
        tarea tarea2 = new tarea("Ford","Ranger",1,"Azul");
        tarea tarea3 = new tarea("Mazada","CX-5",1,"Rojo");
        tarea tarea4 = new tarea("Lexus","LBX",3,"Blanco");

        tarea1.Manejar();
        System.out.printf("------------------------------------");
        tarea4.Manejar();
        System.out.printf("-------------------------------------");
    }
}
