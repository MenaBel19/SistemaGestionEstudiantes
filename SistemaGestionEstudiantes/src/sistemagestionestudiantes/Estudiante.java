package sistemagestionestudiantes; 
  
public class Estudiante { 
    private String carnet; 
    private String nombre; 
  
    public Estudiante(String carnet, String nombre) { 
        this.carnet = carnet; 
        this.nombre = nombre; 
    } 
  
    public String getCarnet() { 
        return carnet; 
    } 
  
    public String getNombre() { 
        return nombre; 
    } 
  
    public String mostrarInformacion() { 
        return carnet + " - " + nombre; 
    } 
} 
