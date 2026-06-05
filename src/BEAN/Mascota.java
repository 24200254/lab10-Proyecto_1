package BEAN;
public class Mascota {
    private int id_Mascota;
    private String descMascota;

    public Mascota() {
    }

    public Mascota(int id_Mascota, String descMascota) {
        this.id_Mascota = id_Mascota;
        this.descMascota = descMascota;
    }

    public int getId_Mascota() {
        return id_Mascota;
    }

    public void setId_Mascota(int id_Mascota) {
        this.id_Mascota = id_Mascota;
    }

    public String getDescMascota() {
        return descMascota;
    }

    public void setDescMascota(String descMascota) {
        this.descMascota = descMascota;
    }
    
    
    
}
