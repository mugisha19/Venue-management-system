package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Ticket;

public interface TicketService extends Remote {
    boolean createTicket(Ticket ticket) throws RemoteException;
    List<Ticket> getAllTickets(int venueId) throws RemoteException;
    List<Ticket> getAllTickets() throws RemoteException;
    Ticket getTicket(int id) throws RemoteException;
    boolean updateTicket(Ticket ticket) throws RemoteException;
    boolean deleteTicket(int id) throws RemoteException;
    int countTicketsForVenue(int venueId) throws RemoteException;
}