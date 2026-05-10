package Campania.Negocio;

public class CampaniaDigital {
    private String nombreCampania;
    private int clics;
    private int conversiones;

    // constructor

    public CampaniaDigital(String nombreCampania, int clics, int conversiones) {
        setNombreCampania(nombreCampania);
        setClics(clics);
        setConversiones(conversiones);
    }

    // getter

    public String getNombreCampania() {
        return nombreCampania;
    }

    public int getClics() {
        return clics;
    }

    public int getConversiones() {
        return conversiones;
    }

    // setter

    public void setNombreCampania(String nombreCampania) {
        this.nombreCampania = nombreCampania;
    }

    public void setClics(int clics) {
        if (clics > 0) {
            this.clics = clics;
        } else {
            System.out.println("No se pudo almacenar los clics, se asigna 1 para evitar division por cero...");
            this.clics = 1;
        }
    }

    public void setConversiones(int conversiones) {
        if (conversiones >= 0) {
            this.conversiones = conversiones;
        } else {
            System.out.println("No se pudo almacenar conversiones negativas, se asigna 0...");
            this.conversiones = 0;
        }
    }

    // metodo tasaConversion()

    public double tasaConversion() {
        double tasa;
        tasa = ((double) conversiones / clics) * 100;
        return tasa;
    }

    // metodo mostrarReporte()

    public String mostrarReporte() {
        return "\nNombre de campaña: " + nombreCampania +
                "\nClics: " + clics +
                "\nConversiones: " + conversiones +
                "\nTasa de conversion: " + tasaConversion() + "%";
    }

    // to string

    @Override
    public String toString() {
        return "\n NombreCampania = " + nombreCampania +
                "\n Clics = " + clics +
                "\n Conversiones = " + conversiones;
    }
}