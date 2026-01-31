/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RmiSerial;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ServicioUsuarioImpl extends UnicastRemoteObject implements ServicioUsuario{
     protected  ServicioUsuarioImpl() throws RemoteException{
        super();
    }
    
    @Override
    public String ProcesarUsuario(Usuario usuario) throws RemoteException{
        return "procesado " + usuario.toString();
    }
}
