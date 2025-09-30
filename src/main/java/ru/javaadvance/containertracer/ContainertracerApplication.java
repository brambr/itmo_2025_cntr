package ru.javaadvance.containertracer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.javaadvance.containertracer.repository.Cntr;

import java.util.List;

@SpringBootApplication
@RestController
public class ContainertracerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContainertracerApplication.class, args);

    }


}
