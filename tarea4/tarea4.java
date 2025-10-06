package tarea4;

import javax.swing.plaf.PanelUI;

public class tarea4 {
    String nombre_animakl;
    String especie;
    int edad_tiene;

    public tarea4 (){
    }

    public tarea4(String nombre_animakl, String especie, int edad_tiene) {
        this.nombre_animakl = nombre_animakl;
        this.especie = especie;
        this.edad_tiene = edad_tiene;
    }

    void Animal (){
        System.out.printf("ANIMAL SALVAJE DE LA SELVA");
    }

    public void Animal1 (){
        System.out.printf(" Nombre de Animal: "+nombre_animakl);
        System.out.printf(" Especie: "+especie);
        System.out.printf(" Que edadd tiene: "+edad_tiene);
    }
}
