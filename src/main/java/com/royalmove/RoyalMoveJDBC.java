package com.royalmove;

public class RoyalMoveJDBC {

    public static void main(String[] args) {

        ConexionBD conexion = new ConexionBD();
        conexion.conectar();

    }
}