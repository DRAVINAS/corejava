package com.tns.mallservice.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tns.mallservice.entity.Mall;
import com.tns.mallservice.repository.MallRepository;

@Service
public class MallService {

    @Autowired
    private MallRepository mallRepository;

    public Mall addMall(Mall mall) {
        return mallRepository.save(mall);
    }

    public List<Mall> getAllMalls() {
        return mallRepository.findAll();
    }

    public Mall getMallById(Long id) {
        return mallRepository.findById(id).orElse(null);
    }

    public void deleteMall(Long id) {
        mallRepository.deleteById(id);
    }
}