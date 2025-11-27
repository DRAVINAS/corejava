package com.tns.mallservice.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.tns.mallservice.entity.Mall;
import com.tns.mallservice.service.MallService;

@RestController
@RequestMapping("/mall")
public class MallController {

    @Autowired
    private MallService mallService;

    @PostMapping("/add")
    public Mall addMall(@RequestBody Mall mall) {
        return mallService.addMall(mall);
    }

    @GetMapping("/all")
    public List<Mall> getAllMalls() {
        return mallService.getAllMalls();
    }

    @GetMapping("/{id}")
    public Mall getMallById(@PathVariable Long id) {
        return mallService.getMallById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMall(@PathVariable Long id) {
        mallService.deleteMall(id);
    }
}