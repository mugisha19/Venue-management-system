/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.implementation.StaffServiceImpl;
import service.implementation.TicketServiceImpl;
import service.implementation.VenueServiceImpl;

/**
 *
 * @author habiy
 */
public class Server {
    public static void main(String[] args) {
        try {
          System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry = LocateRegistry.createRegistry(5000);
            theRegistry.rebind("staff", new StaffServiceImpl());
            theRegistry.rebind("ticket", new TicketServiceImpl());
            theRegistry.rebind("venue", new VenueServiceImpl());
            System.out.println("Server is rumming on port 5000");
            Thread.currentThread().join();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
