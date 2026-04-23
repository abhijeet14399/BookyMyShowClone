package com.bookmyshow.dto;

import com.bookmyshow.entity.Booking;
import com.bookmyshow.entity.Movie;
import com.bookmyshow.entity.Screen;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ShowDto {

    private Long id;


    private LocalDateTime startTime;


    private LocalDateTime endTime;

}
