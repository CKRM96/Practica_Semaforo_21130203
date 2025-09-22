/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.crucevial;

/**
 *
 * @author diego
 */
public class CruceVial {

    public static void main(String[] args) {
        
        Semaforo s1 = new Semaforo("Semáforo 1", true);
        Semaforo s2 = new Semaforo("Semáforo 2", false);

        s1.setOtro(s2);
        s2.setOtro(s1);
        Thread t1 = new Thread(s1);
        Thread t2 = new Thread(s2);
        t1.start();
        t2.start();
    }
}
