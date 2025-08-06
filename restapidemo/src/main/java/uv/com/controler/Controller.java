package uv.com.controler;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller
{
    // Basic hello message
    @GetMapping("/get")
    public String hello()
    {
        return "Hello welcome to spring boot:";
    }

    // Greeting with path variable
    @GetMapping("/get-by-name/{name}")
    public String getByName(@PathVariable String name)
    {
        return " Hello, " +name+ " Have a great day";
    }

    // Greeting with query parameter
    @GetMapping("/greet")
    public String getByQuery(@RequestParam String name)
    {
        return " Hi "  + name + " , this is query parameter!";
    }
}







