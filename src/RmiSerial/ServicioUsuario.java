package RmiSerial;

import java.rmi.Remote;
import java.rmi.RemoteException;
public interface ServicioUsuario extends Remote{
    String ProcesarUsuario(Usuario usuario) throws RemoteException;
}
