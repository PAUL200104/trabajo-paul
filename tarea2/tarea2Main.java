package tarea2;

public class tarea2Main {
    public static void main(String[] args) {
        tarea2 tarea21 = new tarea2("Brad", 29, "26541515");
        tarea2 tarea22 = new tarea2("Mauricio", 19, "26692515");
        tarea2 tarea23 = new tarea2("Renzo", 20, "26746515");
        tarea2 tarea24 = new tarea2("Kevin", 24, "26754515");

        tarea22.Estudiante1();
        System.out.printf("--------------------------------------");
        tarea21.Estudiante();
        System.out.printf("--------------------------------------");
        tarea23.Estudiante();
        System.out.printf("--------------------------------------");
    }
}
