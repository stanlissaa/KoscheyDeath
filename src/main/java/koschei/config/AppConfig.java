package koschei.config;

import koschei.models.Island2;
import koschei.models.Ocean1;
import koschei.models.Wood3;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "koschei")
public class AppConfig {
    @Bean
    public Ocean1 ocean(Island2 island) {
        Ocean1 ocean = new Ocean1();
        ocean.setIsland(island);
        return ocean;
    }
    @Bean
    public static Island2 getIsland(Wood3 wood) {
        return new Island2(wood);
    }
}
