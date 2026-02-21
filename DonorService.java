package com.jdbc.bloodbank.service;

import java.util.List;

import com.jdbc.bloodbank.exception.DonorNotFoundException;
import com.jdbc.bloodbank.model.Donor;

public interface DonorService {

    void save(Donor donor);

    List<Donor> findAll();

    Donor findById(int id) throws DonorNotFoundException;

    void update(Donor donor) throws DonorNotFoundException;

    void deleteById(int id) throws DonorNotFoundException;
}
