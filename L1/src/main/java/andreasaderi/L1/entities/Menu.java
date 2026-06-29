package andreasaderi.L1.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
public class Menu {
    private List<Pizza> pizzaList;
    private List<Topping> toppingList;
    private List<Drink> drinkList;

    @Override
    public String toString() {
        return "MENU\n\nPizze:\n" +
                pizzaList.stream()
                        .map(Pizza::toString)
                        .collect(Collectors.joining("\n")) +
                "\nTopping:\n" +
                toppingList.stream()
                        .map(Topping::toString)
                        .collect(Collectors.joining("\n"))
                + "\nDrinks:\n" +
                drinkList.stream()
                        .map(Drink::toString)
                        .collect(Collectors.joining("\n"))
                ;
    }
}
