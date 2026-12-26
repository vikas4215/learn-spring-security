package Spring.Security.learn.security;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SecureSevice {

    @Value("101")
    private int price;

    public int getPrice()
    {
        if(price > 100)
        {
            return price;
        }
        return 0;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
}