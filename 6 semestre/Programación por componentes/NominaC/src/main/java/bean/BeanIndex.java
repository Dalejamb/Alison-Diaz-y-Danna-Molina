package bean;

import jakarta.enterprise.context.SessionScoped; // Importante: Usamos SessionScoped para mantener la lista viva entre peticiones
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import modelo.Empleado;
import modelo.Nomina;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("bean")
@SessionScoped // Cambiado a SessionScoped para persistir la lista de nóminas
public class BeanIndex implements Serializable {

    private Empleado objetoEmpleado = new Empleado();
    private List<Nomina> nominasCalculadas = new ArrayList<>(); // Lista para almacenar todas las nóminas

    public String procesar() {
        FacesContext context = FacesContext.getCurrentInstance();
        boolean error = false;

        // Validación de datos básicos
        if (objetoEmpleado.getNombre() == null || objetoEmpleado.getNombre().trim().isEmpty()) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Debe ingresar el nombre", null));
            error = true;
        }

        // Validación de días trabajados
        if (objetoEmpleado.getDiasTrabajados() < 0 || objetoEmpleado.getDiasTrabajados() > 30) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Los días trabajados deben estar entre 0 y 30", null));
            error = true;
        }

        // Lógica de validación de modalidad y días presenciales
        switch (objetoEmpleado.getModalidad()) {
            case "VIRTUAL":
                objetoEmpleado.setDiasPresenciales(0.0);
                break;
            case "PRESENCIAL":
                // Si es PRESENCIAL, se asume que todos los días son presenciales
                objetoEmpleado.setDiasPresenciales(objetoEmpleado.getDiasTrabajados());
                break;
            case "MIXTO":
                if (objetoEmpleado.getDiasPresenciales() > objetoEmpleado.getDiasTrabajados()) {
                    // Solo se lanza un error si los días presenciales exceden a los trabajados
                    context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "En modalidad Mixto, los días presenciales no pueden ser mayores que los días trabajados.", null));
                    error = true;
                }
                break;
            default:
                // Manejar caso de modalidad no seleccionada o inválida si aplica
                break;
        }

        if (error) {
            return null; // Detiene la adición si hay errores de validación
        }

        // Crear una nueva instancia de Empleado y Nomina para agregar a la lista
        // Es crucial crear una copia del empleado para que el formulario pueda limpiarse o usarse para otro cálculo
        Empleado nuevoEmpleado = new Empleado(
            objetoEmpleado.getSalario(),
            objetoEmpleado.getCargo(),
            objetoEmpleado.getModalidad(),
            objetoEmpleado.getId(),
            objetoEmpleado.getNombre(),
            objetoEmpleado.getDiasTrabajados(),
            objetoEmpleado.getDiasPresenciales()
        );

        Nomina nuevaNomina = new Nomina(nuevoEmpleado);
        
        // Ejecutar los cálculos de la nómina para establecer los valores
        nuevaNomina.calcularAuxTransporte();
        nuevaNomina.calcularDescuento();
        nuevaNomina.calcularSalarioNeto();

        // Agregar la nueva nómina a la lista
        nominasCalculadas.add(nuevaNomina);
        
        // Limpiar el objeto de formulario para el siguiente ingreso
        resetFormulario();

        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Nómina de " + nuevoEmpleado.getNombre() + " calculada y agregada.", null));

        return null;
    }

    // Método de reseteo para la lista completa (y el formulario)
    public void reset() {
        resetFormulario();
        nominasCalculadas.clear();
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Todas las nóminas han sido eliminadas.", null));
    }
    
    // Método para limpiar solo el formulario después de un cálculo exitoso
    private void resetFormulario() {
        objetoEmpleado = new Empleado();
    }

    // Getters y Setters
    public Empleado getObjetoEmpleado() { return objetoEmpleado; }
    public void setObjetoEmpleado(Empleado objetoEmpleado) { this.objetoEmpleado = objetoEmpleado; }

    public List<Nomina> getNominasCalculadas() { return nominasCalculadas; }
    public void setNominasCalculadas(List<Nomina> nominasCalculadas) { this.nominasCalculadas = nominasCalculadas; }
}
