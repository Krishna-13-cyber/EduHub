package com.eduhub.app.model;

import java.util.List;

public record CompanyProfile(String name, String anthem, List<String> subjects, List<String> segments, String mission) {
}
