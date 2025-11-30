package com.insea.esim_backend.repo;

import com.insea.esim_backend.entity.EsimOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EsimOfferRepo extends JpaRepository<EsimOffer,Long> {
    List<EsimOffer> findByCountry(String country) ;
}
