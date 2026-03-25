package esercizio2;

public class Dish {
    protected String name;
    protected double price;
    protected String[] ingredients;

    public Dish(String name, double price, String[] ingredints){
        this.name=name;
        this.price=price;
        this.ingredients=ingredints;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        this.price = price;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public void setIngredients(String[]ingredients) {
        this.ingredients = ingredients;
    }

    

}
