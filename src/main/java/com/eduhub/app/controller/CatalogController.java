package com.eduhub.app.controller;

import com.eduhub.app.model.CompanyProfile;
import com.eduhub.app.model.Course;
import com.eduhub.app.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogController {
    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/company")
    public CompanyProfile company() {
        return catalogService.companyProfile();
    }

    @GetMapping("/courses")
    public List<Course> courses() {
        return catalogService.courses();
    }
}
