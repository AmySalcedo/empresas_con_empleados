package clases;

public class Empleado {
    private String nombre;
    private String identificador;
    private double salarioBase;

    public Empleado(String nombre, String identificador, double salarioBase) {
        this.nombre = nombre;
        this.identificador = identificador;
        this.salarioBase = salarioBase;
    }

    public double calcularSalarioTotal() {
        return salarioBase * 160;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificador() {
        return identificador;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    @Override
public String toString() {
    return "Empleado [Nombre: " + nombre + ", ID: " + identificador + ", Salario Base: " + salarioBase + "]";
}
}

