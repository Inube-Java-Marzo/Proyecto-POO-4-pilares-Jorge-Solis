public class main {

    public static void main(String[] args) {

        Empleado emp1 = new EmpleadoTiempoCompleto("Pedro", 1, 30000);
        Empleado emp2 = new EmpleadoPorHoras("Cesar", 2, 120, 150);

        emp1.mostrarInfo();
        System.out.println("Salario: " + emp1.calcularSalario());

        System.out.println();

        emp2.mostrarInfo();
        System.out.println("Salario: " + emp2.calcularSalario());
    }
}


// Aqui uso ABSTRACCIÓN
abstract class Empleado {

    protected String nombre;
    protected int id;

    public Empleado(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }

    public abstract double calcularSalario();

    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " | ID: " + id);
    }
}


// Aqui usoHERENCIA
class EmpleadoTiempoCompleto extends Empleado {

    private double salarioMensual; // ENCAPSULAMIENTO

    public EmpleadoTiempoCompleto(String nombre, int id, double salarioMensual) {
        super(nombre, id);
        this.salarioMensual = salarioMensual;
    }

    // Aqui uso POLIMORFISMO
    @Override
    public double calcularSalario() {
        return salarioMensual;
    }
}


class EmpleadoPorHoras extends Empleado {

    private int horas; // ENCAPSULAMIENTO
    private double pagoPorHora; // ENCAPSULAMIENTO

    public EmpleadoPorHoras(String nombre, int id, int horas, double pagoPorHora) {
        super(nombre, id);
        this.horas = horas;
        this.pagoPorHora = pagoPorHora;
    }

    // Aqui uso POLIMORFISMO
    @Override
    public double calcularSalario() {
        return horas * pagoPorHora;
    }
}