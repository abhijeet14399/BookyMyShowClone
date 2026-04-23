package com.bookmyshow.service.impl;
import com.bookmyshow.entity.Seat;
import com.bookmyshow.exception.SeatNotFoundException;
import com.bookmyshow.repository.SeatRepository;
import com.bookmyshow.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class SeatServiceImpl implements SeatService {
    @Autowired
    private SeatRepository seatRepository;
    @Override
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }
    @Override
    public Optional<Seat> getSeatById(Long id) {
        return seatRepository.findById(id);
    }
    @Override
    @Transactional
    public Seat createSeat(Seat seat) {
        System.out.println(Thread.currentThread().getName());
        Seat s=seatRepository.save(seat);
        if(seat.getScreen().getId()==1){
            return seat;
        }
        else {
            throw new SeatNotFoundException("Not found");
        }
    }
    @Override
    public Seat updateSeat(Long id, Seat seat) {
        seat.setId(id);
        return seatRepository.save(seat);
    }
    @Override
    public void deleteSeat(Long id) {
        seatRepository.deleteById(id);
    }
}
