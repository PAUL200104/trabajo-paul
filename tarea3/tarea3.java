package tarea3;

public class tarea3 {
    String titulo;
    String autor;
    int paginas;

    public tarea3(){
    }

    public tarea3(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    void Autor (){
        System.out.printf("Hola soy el creador de este libro");
    }
    public void Autor1 (){
        System.out.printf("Titulo: "+ titulo);
        System.out.printf("Autor: "+ autor);
        System.out.printf("CUANTOS TOTAL PAGINAS: "+ paginas);
    }
}
