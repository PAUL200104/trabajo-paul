package tarea3;

public class tarea3Main {
    public static void main(String[] args) {
        tarea3 tarea31 = new tarea3("Novela","Gabriel Márquez",417);
        tarea3 tarea32 = new tarea3("Diario autobiografico","Ana Frank",320);
        tarea3 tarea33 = new tarea3("Novela distopica","George Orwell",328);
        tarea3 tarea34 = new tarea3("Obra cientifica","Charles Darwin",502);

        tarea32.Autor1();
        System.out.printf("------------------------------------");
        tarea33.Autor();
        System.out.printf("------------------------------------");
    }
}
