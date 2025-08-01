package informacion.DTO;

public class DatosDTO {
    String Nombre;
    String Edad;
    String Correo;
    String NumCel;

    public DatosDTO() {
    }

    public DatosDTO(String Nombre, String Edad, String Correo, String NoCel) {
        this.Nombre = Nombre;
        this.Edad = Edad;
        this.Correo = Correo;
        this.NumCel = NoCel;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }

    public String getEdad() {
        return Edad;
    }

    public void setEdad(String edad) {
        this.Edad = edad;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo) {
        this.Correo = correo;
    }

    public String getNumCel() {
        return NumCel;
    }

    public void setNumcel(String NoCel) {
        this.NumCel = NoCel;
    }   
}