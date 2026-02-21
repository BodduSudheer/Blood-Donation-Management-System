package com.jdbc.bloodbank.service;

import java.util.List;

import com.jdbc.bloodbank.dao.DonorDao;
import com.jdbc.bloodbank.dao.DonorDaoImpl;
import com.jdbc.bloodbank.exception.DonorNotFoundException;
import com.jdbc.bloodbank.model.Donor;

public class DonorServiceImpl implements DonorService {

    private DonorDao dao = new DonorDaoImpl();

    @Override
    public void save(Donor donor) {
        dao.save(donor);
    }

    @Override
    public List<Donor> findAll() {
        return dao.findAll();
    }

    @Override
    public Donor findById(int id) throws DonorNotFoundException {
        return dao.findById(id);
    }

    @Override
    public void update(Donor donor) throws DonorNotFoundException {
        dao.update(donor);
    }

    @Override
    public void deleteById(int id) throws DonorNotFoundException {
        dao.deleteById(id);
    }
}
