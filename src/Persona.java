public class Persona {
    private String  idPersona;
    private String  nomPersona;
    private String  apePersona;
    private String  fechaNacimiento;
    private String  ciudadNacimiento;
    private String  genero;
    private byte estrato;

    public Persona() {
    }

    public Persona(String idPersona, String nomPersona, String apePersona, String fechaNacimiento, String ciudadNacimiento, String genero, byte estrato) {
        this.idPersona = idPersona;
        this.nomPersona = nomPersona;
        this.apePersona = apePersona;
        this.fechaNacimiento = fechaNacimiento;
        this.ciudadNacimiento = ciudadNacimiento;
        this.genero = genero;
        this.estrato = estrato;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNomPersona() {
        return nomPersona;
    }

    public void setNomPersona(String nomPersona) {
        this.nomPersona = nomPersona;
    }

    public String getApePersona() {
        return apePersona;
    }

    public void setApePersona(String apePersona) {
        this.apePersona = apePersona;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCiudadNacimiento() {
        return ciudadNacimiento;
    }

    public void setCiudadNacimiento(String ciudadNacimiento) {
        this.ciudadNacimiento = ciudadNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public byte getEstrato() {
        return estrato;
    }

    public void setEstrato(byte estrato) {
        this.estrato = estrato;
    }
    public  double   calcularEps(byte estrato){
        double porcEps=0;
        switch (estrato){
            case 1:
                porcEps=0.01;//si lo cambiaramos a float terminaria en f 1/100f or 0.01f si
                             //en el caso que si lo cambiamos a float(como el numero de decimales es mas exacto grandes el numero de decimales)
                break;
            case 2:
                porcEps=0.02;
                break;
            case 3:
                porcEps=0.03;
                break;
            case 4:
                porcEps=0.04;
                break;


        }
        return porcEps;
    }
}
