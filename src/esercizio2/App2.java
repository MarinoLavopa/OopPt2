package esercizio2;

public class App2 {
    public static void main(String[] args) {
        Dish[] dishes=new Dish[3];
        dishes[0]= new Dish("Pizza Margherita", 10, new String[]{"Pomodoro", "Mozzarella"});
        dishes[1]= new Dish("Pizza Prosciutto", 12, new String[]{"Pomodoro", "Mozzarella", "Prosciutto"});
        dishes[2]= new Dish("Pizza Funghi", 14, new String[]{"Pomodoro", "Mozzarella", "Funghi"});


        Drink[] drinks =new Drink[2];
        drinks[0]= new Drink("Coca-Cola", 2);
        drinks[1]= new Drink("Fanta", 2);

        Ristorante daGino= new Ristorante("Pizzeria Da Gino", dishes, drinks);

        daGino.stampaMenu();
    }

}

