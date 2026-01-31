/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RmiSerial;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class Servidor {
    public static void main(String[] args){
        try{
            ServicioUsuarioImpl servicio = new ServicioUsuarioImpl();
            Registry registro=LocateRegistry.createRegistry(1099);
            registro.rebind("ServicioUsuario",servicio);
            System.out.println("Servidor RMI listo para recibir objetos Usuario.... 192.168.176.115");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
