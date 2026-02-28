package com.eduhub.app.service;

import com.eduhub.app.model.CompanyProfile;
import com.eduhub.app.model.Course;
import com.eduhub.app.model.CoursePlan;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    public CompanyProfile companyProfile() {
        return new CompanyProfile(
                "EduHub Learning",
                "Rise with logic, lead with science.",
                List.of("PVM Maths", "Physics", "Chemistry", "Biology"),
                List.of("Std 8-10", "Std 10-12"),
                "Build strong Maths and Science foundations with mentorship and outcome-driven plans."
        );
    }

    public List<Course> courses() {
        return List.of(
                new Course(
                        "maths-pvm",
                        "PVM Maths Mastery",
                        "Maths",
                        "Std 8-10",
                        List.of(
                                new CoursePlan("Crash Course", "3 months", "₹9,500"),
                                new CoursePlan("Foundation Track", "6 months", "₹18,000"),
                                new CoursePlan("Year Plan", "12 months", "₹32,000")
                        ),
                        List.of("Algebra confidence", "Board prep", "Problem-solving skills")
                ),
                new Course(
                        "pcmb-integrated",
                        "PCMB Integrated Program",
                        "Maths + Science",
                        "Std 10-12",
                        List.of(
                                new CoursePlan("Revision Sprint", "4 months", "₹16,000"),
                                new CoursePlan("Board + Entrance", "8 months", "₹34,000"),
                                new CoursePlan("Complete Year", "12 months", "₹49,000")
                        ),
                        List.of("JEE/NEET-aligned practice", "Weekly testing", "Mentor reports")
                ),
                new Course(
                        "pcb-biology",
                        "PCB Biology Excellence",
                        "Science",
                        "Std 10-12",
                        List.of(
                                new CoursePlan("Crash Course", "3 months", "₹11,000"),
                                new CoursePlan("Core Track", "6 months", "₹20,000"),
                                new CoursePlan("Mentored Year", "12 months", "₹36,000")
                        ),
                        List.of("Diagram-based Biology", "Physics numericals", "Chemistry concept drills")
                )
        );
    }
}
