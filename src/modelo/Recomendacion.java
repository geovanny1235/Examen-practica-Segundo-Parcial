package modelo;

/** Contacto sugerido y cuántos amigos en común tiene con el usuario. */
public class Recomendacion {
    private final String contacto;
    private int amigosEnComun;

    public Recomendacion(String contacto) {
        this.contacto = contacto;
        this.amigosEnComun = 1;
    }

    public void sumarAmigoEnComun() { amigosEnComun++; }
    public String getContacto() { return contacto; }
    public int getAmigosEnComun() { return amigosEnComun; }

    @Override public String toString() {
        return contacto + " (" + amigosEnComun + " amigo" + (amigosEnComun == 1 ? "" : "s") + " en común)";
    }
}
