package sistemagestionestudiantes; 
  
public class Estudiante { 
    private String carnet; 
    private String nombre; 
    private String correo;
  
    public Estudiante(String carnet, String nombre, String correo) { 
        this.carnet = carnet; 
        this.nombre = nombre; 
         this.correo = correo;
    } 
  public String getCorreo() { 
    return correo; 
}
    public String getCarnet() { 
        return carnet; 
    } 
  
    public String getNombre() { 
        return nombre; 
    } 
  
    public String mostrarInformacion() { 
        return carnet + " - " + nombre + " - " + correo; 
    } 
    
} 
