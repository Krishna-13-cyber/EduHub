package com.eduhub.app.model;

import java.util.List;

public record Course(String id, String title, String category, String segment, List<CoursePlan> plans, List<String> outcomes) {
}
