import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan("cz.cvut.fit.tjv.CDJizdenky.client")
public class WebClient {

    public static void main(String[] args) {
        SpringApplication.run(WebClient.class, args);
    }

}
