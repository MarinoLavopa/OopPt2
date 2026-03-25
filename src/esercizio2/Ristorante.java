package esercizio2;
import java.util.Arrays;

public class Ristorante {
    public String name;
    public Dish[] dishes;
    public Drink[] drinks;

    public Ristorante(String name,Dish[]dishes, Drink[]drinks){
        this.name=name;
        this.dishes=dishes;
        this.drinks=drinks;   
    }
    
    public void stampaMenu(){
        
        System.out.println("Il menù della pizzeria " + name + " :");

        for(Dish dish:dishes){
            System.out.println(dish.getName() + " " + dish.getPrice() + "€" + " ");

            System.out.println(Arrays.toString(dish.getIngredients()));
                
        }

        for(Drink drink:drinks){
            System.out.println(drink.getName()+ " "+ drink.getPrice()+ "€" + " ");

        }

    }
    
}
