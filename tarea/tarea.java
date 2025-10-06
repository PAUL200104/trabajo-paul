package tarea;

public class tarea {
    String marca;
    String modelo;
    int año;
    String color;

    public tarea (){
    }

    public tarea(String marca, String modelo, int año, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
    }

    public void Manejar (){
        System.out.printf("Marca: "+ marca);
        System.out.printf("Modelo: "+ modelo);
        System.out.printf("Color: "+ color);
        System.out.printf("Estoy manejado: "+ año);
    }
}
