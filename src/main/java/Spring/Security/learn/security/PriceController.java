package Spring.Security.learn.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.web.bind.annotation.RestController
public class PriceController {


    private final SecureSevice ss;

    //not in use
    public PriceController(SecureSevice ss)
    {
        this.ss = ss;
    }

    @RequestMapping
    public String Home()
    {
        System.out.print("Server up and running!");
        return  "Welcome to SprignBoot Security Application";
    }

    @PostMapping("/setdata/{price}")
    public void setData(@PathVariable int price)
    {
        ss.setPrice(price);
        System.out.println(price);
    }

    @GetMapping("getprice")
    public  ResponseEntity<Integer> mainpage()
    {

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(ss.getPrice());
    }
}