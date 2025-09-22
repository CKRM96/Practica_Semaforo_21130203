/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crucevial;

/**
 *
 * @author diego
 */
public class Semaforo implements Runnable{
    String nombre;
    boolean activo;
    private Semaforo otro;

    public Semaforo(String nombre, boolean activo) {
        this.nombre = nombre;
        this.activo = activo;
    }

    public void setOtro(Semaforo otro) {
        this.otro = otro;
    }
   public void activar() {
        this.activo = true;
    }

    public void desactivar() {
        this.activo = false;
    }

    @Override
    public void run() {
        while (true) {
            if (activo) {
                try {
                    // Ciclo del semáforo
                    System.out.println(nombre + " ROJO");
                    Thread.sleep(2000);

                    System.out.println(nombre + " AMARILLO");
                    Thread.sleep(1000);

                    System.out.println(nombre + " VERDE");
                    Thread.sleep(2000);

                    
                    desactivar();
                    otro.activar();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
