package com.mycompany.audiovisual;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor extends Thread {

    @Override
    public void run() {

        ExecutorService executor = Executors.newCachedThreadPool();

        int id = 0;

        try {

            ServerSocket servidor = new ServerSocket(6000);

            System.out.println("Servidor iniciado");

            while (true) {

                Socket conexion = servidor.accept();

                System.out.println("Cliente conectado");

                id++;

                HiloCliente tarea = new HiloCliente(conexion, id);

                executor.submit(tarea);

            }

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }
    }
}