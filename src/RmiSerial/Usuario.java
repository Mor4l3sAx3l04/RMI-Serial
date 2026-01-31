package RmiSerial;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JLG
 */
import java.io.Serializable;
import java.util.List;
public class Usuario implements Serializable  {
    private String nombre;
    private List<String> roles;
    private List<String> permisos;

    public Usuario(String nombre, List<String> roles, List<String> permisos) {
        this.nombre = nombre;
        this.roles = roles;
        this.permisos = permisos;
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getRoles() {
        return roles;
    }

    public List<String> getPermisos() {
        return permisos;
    }

    @Override 
    public String toString(){
        return "Usuario: "+ nombre +", Roles"+ roles + ", Permisos"+ permisos;
    }
    
    
    
    
}
