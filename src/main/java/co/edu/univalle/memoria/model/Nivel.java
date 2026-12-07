package co.edu.univalle.memoria.model;

public enum Nivel {
    //Valores posibles según la tabla ( es decir niveles)
    FACIL ("Fácil", 2, 4),
    INTERMEDIO ("Intermedio", 4, 4),
    AVANZADO ("Avanzado", 4, 6);

    //Atributos, Se le asigna un valor solo una vez al constructor
    private final String nombre;
    private final int filas;
    private final int columnas;

    Nivel (String nombre, int filas, int columnas){
        this.nombre = nombre;
        this.filas = filas;
        this.columnas = columnas;
    }

    public String getNombre(){
        return nombre;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }
    public int getTotalBloques(){
        return filas * columnas;
    }
    public int getTotalParejas(){
        return getTotalBloques()/2 ;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
