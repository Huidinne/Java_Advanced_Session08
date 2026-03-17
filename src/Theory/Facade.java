package Theory;

public class Facade {
    public static void main(String[] args) {
        FacadeRestaurant restaurant = new FacadeRestaurant();
        restaurant.order();
        restaurant.pay();
    }
}

class FacadeRestaurant {
    private Chef chef =  new Chef();
    private Staff staff =  new Staff();
    private Manager manager =  new Manager();
    void order() {
        staff.order();
        chef.cook();
    }
    void pay(){
        staff.invoice();
        manager.feedback();
        manager.complainToChef();
    }
}
class Chef{
    public void cook(){
        System.out.println("Chef cooked");
    }
}
class Staff{
    public void order(){
        System.out.println("Staff ordered");
    }
    public void invoice(){
        System.out.println("Staff invoice");
    }
}
class Manager{
    public void feedback(){
        System.out.println("Staff feedback");
    }
    public void complainToChef(){
        System.out.println("This dish shit💩!!");
    }
}
