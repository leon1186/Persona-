public class Docente extends  Persona{
    private String areaFormacion;
    private String tituloProfesional;
    private String unidadAcademico;

    public Docente() {
    }

    public Docente(String idPersona, String nomPersona, String apePersona, String fechaNacimiento, String ciudadNacimiento, String genero, byte estrato, String areaFormacion, String tituloProfesional, String unidadAcademico) {
        super(idPersona, nomPersona, apePersona, fechaNacimiento, ciudadNacimiento, genero, estrato);
        this.areaFormacion = areaFormacion;
        this.tituloProfesional = tituloProfesional;
        this.unidadAcademico = unidadAcademico;
    }

    public String getAreaFormacion() {
        return areaFormacion;
    }

    public void setAreaFormacion(String areaFormacion) {
        this.areaFormacion = areaFormacion;
    }

    public String getTituloProfesional() {
        return tituloProfesional;
    }

    public void setTituloProfesional(String tituloProfesional) {
        this.tituloProfesional = tituloProfesional;
    }

    public String getUnidadAcademico() {
        return unidadAcademico;
    }

    public void setUnidadAcademico(String unidadAcademico) {
        this.unidadAcademico = unidadAcademico;
    }
}
