package clases;

public class Director extends Gerente {
    private double acciones;

    public Director(String nombre, String identificador, double salarioBase, double bono, double acciones) {
        super(nombre, identificador, salarioBase, bono);
        this.acciones = acciones;
    }

    public double getAcciones() {
        return acciones;
    }

    
    @Override
    public double calcularSalarioTotal() {
        return super.calcularSalarioTotal() + acciones;
    }

    
    @Override
    public String toString() {
        return "Director [Nombre: " + getNombre() + ", ID: " + getIdentificador() +
            ", Salario Base: " + getSalarioBase() + ", Bono: " + getBono() +
            ", Acciones: " + acciones + "]";
    }
}
