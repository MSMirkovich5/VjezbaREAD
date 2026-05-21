import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="product")
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    private String username;
    private BigDecimal price;

    public Product(){}
    public Product(String username,BigDecimal price){
        this.username = username;
        this.price = price;
    }
    public long getId() {
        return id;
    }
    public String getUsername(){
        return username;
    }
    public BigDecimal getPrice(){
        return price;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setPrice(BigDecimal price){
        this.price = price;
    }
    @Override
    public String toString(){
        return username+" "+price;
    }

}
