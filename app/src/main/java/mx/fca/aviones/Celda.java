package mx.fca.aviones;

public class Celda {

    public enum Tipo { VACIA, AVION, COLISION }

    public Tipo tipo;
    public Avion avion;
    public Colision colision;

    public Celda() {
        tipo = Tipo.VACIA;
    }

    public Celda(Avion avion) {
        tipo = Tipo.AVION;
        this.avion = avion;
    }

    public Celda(Colision colision) {
        tipo = Tipo.COLISION;
        this.colision = colision;
    }

    public int getImage() {
        switch (tipo) {
            case AVION:    return avion.getImage();
            case COLISION: return colision.getImage();
            default:       return 0;
        }
    }
}
