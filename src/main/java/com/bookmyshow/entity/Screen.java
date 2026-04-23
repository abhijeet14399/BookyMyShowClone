package com.bookmyshow.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "screens")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"theatre", "seats", "shows"})
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Screen name cannot be blank")
    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "theatre_id", nullable = false)
    // allow setting theatre by id when deserializing JSON, but keep it write-only to avoid circular serialization
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Theatre theatre;

    @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL, fetch = jakarta.persistence.FetchType.LAZY)
    @JsonIgnore
    private List<Seat> seats;

    @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL, fetch = jakarta.persistence.FetchType.LAZY)
    @JsonIgnore
    private List<Show> shows;
}

