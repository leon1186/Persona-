import java.text.DecimalFormat;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //instanciar a un a persona
        Persona p1= new Persona();
        p1.setIdPersona("45");
        p1.setApePersona("suarez");
        p1.setNomPersona("juan");
        p1.setEstrato((byte)1);
        p1.setGenero("masculino");
        p1.setFechaNacimiento("09/15/2008");
        p1.setCiudadNacimiento("lima");

        Persona p2=new Persona("88","carla","ramirez","12/11/1986","lima","masculino",(byte)1);
        System.out.println(p1.getCiudadNacimiento());
        System.out.println(p2.getCiudadNacimiento());
       // short pEps =p2.calcularEps(p2.getEstrato());
        double salario=2000000;
      //  double valorEps=p2.calcularEps(p2.getEstrato())*salario;
        //System.out.println(valorEps);
        System.out.println(p2.calcularEps((byte)1));
        System.out.println(p2.calcularEps(p2.getEstrato())*salario);


        DecimalFormat formato=new DecimalFormat();
        formato.setMaximumFractionDigits(0);// con esta linea
        double valorEps=p2.calcularEps(p2.getEstrato())*salario;
        System.out.println(formato.format(valorEps));



    }
}