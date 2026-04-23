package com.bookmyshow.service.impl;
import com.bookmyshow.dto.BookingDto;
import com.bookmyshow.dto.SeatDto;
import com.bookmyshow.dto.TicketDto;
import com.bookmyshow.entity.Ticket;
import com.bookmyshow.exception.TicketNotFoundException;
import com.bookmyshow.repository.TicketRepository;
import com.bookmyshow.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TicketServiceImpl implements TicketService {
    @Autowired
    private TicketRepository ticketRepository;
    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
    @Override
    public Optional<TicketDto> getTicketById(Long id) {
        TicketDto dto=new TicketDto();
        Optional<Ticket> t= ticketRepository.findById(id);
        if(t.isPresent() && t.get()!=null){
            dto.setId(t.get().getId());
            dto.setPrice(t.get().getPrice());
            SeatDto seatDto=new SeatDto();
            seatDto.setSeatNumber(t.get().getSeat().getSeatNumber());
            BookingDto bookingDto=new BookingDto();
            bookingDto.setBookingTime(t.get().getBooking().getBookingTime());
            dto.setSeat(seatDto);
            dto.setBooking(bookingDto);
        }
        else {
            throw new TicketNotFoundException("Ticket with this id does not present");
        }
        return Optional.of(dto);
    }
    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
    @Override
    public Ticket updateTicket(Long id, Ticket ticket) {
        ticket.setId(id);
        return ticketRepository.save(ticket);
    }
    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
