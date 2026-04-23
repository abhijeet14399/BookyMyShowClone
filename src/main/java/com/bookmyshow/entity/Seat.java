package com.bookmyshow.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"screen", "tickets"})
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType seatType;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "screen_id", nullable = false)
    // allow setting screen by id when deserializing JSON (write-only), but ignore when serializing to avoid cycles
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Screen screen;

    @OneToMany(mappedBy = "seat", cascade = CascadeType.ALL, fetch = jakarta.persistence.FetchType.LAZY)
    @JsonIgnore
    private List<Ticket> tickets;

    public enum SeatType {
        REGULAR, PREMIUM, VIP
    }
}

