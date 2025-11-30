package modelo;

public class Nomina {
    private static final Double SMLV = 1423500.0; // Salario Mínimo Legal Vigente (ejemplo)

    private Empleado empleado;
    private Double salarioBase;
    private Double transporte;
    private Double descuentoSalud;
    private Double descuentoPension;
    private Double totalDescuento;
    private Double salarioNeto;

    public Nomina(Empleado empleado) {
        this.empleado = empleado;
        this.salarioBase = (empleado.getSalario() / 30.0) * empleado.getDiasTrabajados();
        // Los cálculos se ejecutan aquí o justo después de la instanciación en el bean
    }

    // Calcula el auxilio de transporte
    public void calcularAuxTransporte(){
        this.transporte = 0.0;
        // Se calcula auxilio si el salario (del empleado) es <= 2 SMLV
        if(empleado.getSalario() <= SMLV * 2){
            // 6667 es el valor diario de auxilio (ejemplo: 200.000 / 30 días)
            this.transporte = empleado.getDiasPresenciales() * 6667.0; 
        }
    }

    // Calcula el descuento del 8% total (4% salud + 4% pensión)
    public void calcularDescuento() {
        Double valorBase = empleado.getSalario() * empleado.getDiasTrabajados() / 30.0;
        
        this.descuentoSalud = valorBase * 0.04;
        this.descuentoPension = valorBase * 0.04;
        this.totalDescuento = this.descuentoSalud + this.descuentoPension;
    }

    // Calcula el salario neto final
    public void calcularSalarioNeto() {
        this.salarioNeto = this.salarioBase + this.transporte - this.totalDescuento;
    }

    // Getters para acceder a los resultados
    public Empleado getEmpleado() { return empleado; }
    public Double getSalarioBase() { return salarioBase; }
    public Double getTransporte() { return transporte; }
    public Double getDescuentoSalud() { return descuentoSalud; }
    public Double getDescuentoPension() { return descuentoPension; }
    public Double getTotalDescuento() { return totalDescuento; }
    public Double getSalarioNeto() { return salarioNeto; }
}