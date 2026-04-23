package com.bookmyshow.repository;

import com.bookmyshow.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {

    @Query("Select t from Theatre t where t.location=:location")
    public List<Theatre> getAllTheatresByLocation(@Param("location") String location);
}

