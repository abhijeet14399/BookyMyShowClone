package com.bookmyshow.service;

import com.bookmyshow.dto.TicketDto;
import com.bookmyshow.entity.Ticket;
import java.util.List;
import java.util.Optional;

public interface TicketService {
    List<Ticket> getAllTickets();
    Optional<TicketDto> getTicketById(Long id);
    Ticket createTicket(Ticket ticket);
    Ticket updateTicket(Long id, Ticket ticket);
    void deleteTicket(Long id);
}

