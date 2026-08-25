package sistemagestionestudiantes; 
  
public class Main { 
    
    public static void main(String[] args) { 
        Estudiante estudiante = 
                new Estudiante("C12345", "Ana", "ana@gmail.com"); 
  System.out.println("Bienvenido al sistema");
        System.out.println(estudiante.mostrarInformacion()); 
    } 
} 
