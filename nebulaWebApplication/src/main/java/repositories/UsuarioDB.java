/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositories;

import java.util.HashMap;
import java.util.Map;
import models.Usuario;

/**
 *
 * @author adell
 */
public class UsuarioDB {

    private static Map<String, Usuario> usuarios = new HashMap<>();

    public static void registrar(Usuario usuario) {
        usuarios.put(usuario.getCorreo(), usuario);
    }

    public static boolean autenticar(String correo, String contraseña) {
        if (!usuarios.containsKey(correo)) {
            return false;
        }
        return usuarios.get(correo).getContraseña().equals(contraseña);
    }

    public static boolean existeCorreo(String correo) {

        return usuarios.containsKey(correo);
    }
}
