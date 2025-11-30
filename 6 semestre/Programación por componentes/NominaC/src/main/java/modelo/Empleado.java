package modelo;

public class Empleado extends Persona {
    private Double salario;
    private String cargo;
    private String modalidad;
    private Double diasTrabajados;
    private Double diasPresenciales;
    
    public Empleado() {
        super();
        this.modalidad = "VIRTUAL";
        this.diasTrabajados = 0.0;
        this.diasPresenciales = 0.0;
    }

    public Empleado(Double salario, String cargo, String modalidad, String id, String nombre, Double diasTrabajados, Double diasPresenciales) {
        super(id, nombre);
        this.salario = salario;
        this.cargo = cargo;
        this.modalidad = modalidad;
        this.diasTrabajados = diasTrabajados;
        this.diasPresenciales = diasPresenciales;
    }

    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { 
        this.modalidad = modalidad; 
    }
    public Double getDiasTrabajados() { return diasTrabajados; }
    public void setDiasTrabajados(Double diasTrabajados) { 
        this.diasTrabajados = diasTrabajados;
    }
    public Double getDiasPresenciales() { return diasPresenciales; }
    public void setDiasPresenciales(Double diasPresenciales) { 
        this.diasPresenciales = diasPresenciales; 
    }
    public String bienvenida() {
        return "Hola " + nombre;
    }
}
