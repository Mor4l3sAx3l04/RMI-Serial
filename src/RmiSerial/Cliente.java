package RmiSerial;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Arrays;
public class Cliente {
    public static void main(String[] args){
          try{
            Registry registro=LocateRegistry.getRegistry("192.168.176.248",1099);
            ServicioUsuario servicio = (ServicioUsuario) registro.lookup("ServicioUsuario");
            Usuario usuario = new Usuario(
                    "Axel"
                    , Arrays.asList("Admin", "User"),
                        Arrays.asList("Read", "Write", "Delete"));
            
            String respuesta= servicio.ProcesarUsuario(usuario);
              System.out.println("Respuesta del servidor desde 192.168.176.248" + respuesta);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
