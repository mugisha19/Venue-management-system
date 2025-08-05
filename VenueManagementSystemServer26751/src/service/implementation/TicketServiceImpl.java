package service.implementation;


import dao.TicketDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Ticket;
import service.TicketService;

public class TicketServiceImpl extends UnicastRemoteObject implements TicketService {
    private TicketDao ticketDao;
    
    public TicketServiceImpl() throws RemoteException {
        super();
        ticketDao = new TicketDao();
    }
    
    @Override
    public boolean createTicket(Ticket ticket) throws RemoteException {
        System.out.println("Service: Creating ticket for " + ticket.getCustomerName() + 
                          " at venue " + ticket.getVenueId() + " - " + ticket.getVenueName());
        return ticketDao.createTicket(ticket);
    }
    
    @Override
    public List<Ticket> getAllTickets(int venueId) throws RemoteException {
        System.out.println("Service: Fetching all tickets for venue ID " + venueId);
        return ticketDao.getAllTickets(venueId);
    }
    
    @Override
    public List<Ticket> getAllTickets() throws RemoteException {
        System.out.println("Service: Fetching all tickets");
        return ticketDao.getAllTickets();
    }
    
    @Override
    public Ticket getTicket(int id) throws RemoteException {
        System.out.println("Service: Fetching ticket with ID " + id);
        return ticketDao.getTicket(id);
    }
    
    @Override
    public boolean updateTicket(Ticket ticket) throws RemoteException {
        System.out.println("Service: Updating ticket with ID " + ticket.getId());
        return ticketDao.updateTicket(ticket);
    }
    
    @Override
    public boolean deleteTicket(int id) throws RemoteException {
        System.out.println("Service: Deleting ticket with ID " + id);
        return ticketDao.deleteTicket(id);
    }
    
    @Override
    public int countTicketsForVenue(int venueId) throws RemoteException {
        System.out.println("Service: Counting tickets for venue ID " + venueId);
        return ticketDao.countTicketsForVenue(venueId);
    }
}