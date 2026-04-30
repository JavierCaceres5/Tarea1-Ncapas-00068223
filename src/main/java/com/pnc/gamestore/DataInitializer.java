package com.pnc.gamestore;

import com.pnc.gamestore.model.Platforms;
import com.pnc.gamestore.repositories.PlatformsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initPlatforms(PlatformsRepository platformsRepository) {
        return args -> {
            if (platformsRepository.count() == 0) {
                platformsRepository.saveAll(List.of(
                        new Platforms("Nintendo Switch", "Nintendo"),
                        new Platforms("PlayStation 5", "Sony"),
                        new Platforms("Xbox Series X", "Microsoft"),
                        new Platforms("PC", "Various"),
                        new Platforms("Nintendo 3DS", "Nintendo")
                ));
            }
        };
    }
}
