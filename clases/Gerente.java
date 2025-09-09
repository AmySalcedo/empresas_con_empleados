package clases;

public class Gerente extends Empleado {

    private double bono;


    public Gerente(String nombre, String identificador, double salarioBase, double bono) {
        super(nombre, identificador, salarioBase);
        this.bono = bono;
    }

    public double getBono(){
        return bono;
    }

    @Override
    public double calcularSalarioTotal() {
        return super.calcularSalarioTotal() + bono;
    }

    @Override
    public String toString() {
    return "Gerente [Nombre: " + super.getNombre() + ", ID: " + super.getIdentificador() +
    ", Salario Base: " + super.getSalarioBase() + ", Bono: " + bono + "]";

    }
}
