package andreasaderi.L1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter

public class Topping {
    private String name;
    private int calories;
    private double price;

    @Override
    public String toString() {
        return name;
    }
}
