package Theory;

import java.util.ArrayList;
import java.util.List;

public class Observer {
    public static void main(String[] args) {
        ReciverObserver r1 = new ConcreteReciever("Nguyễn Văn A");
        ReciverObserver r2 = new ConcreteReciever("Trần Thị B");
        SourceNews vnExpress = new SourceNews();
        vnExpress.addReciever(r1);
        vnExpress.addReciever(r2);
        vnExpress.sendNews();
    }
}
// người nhận là ai
interface ReciverObserver {
    public void update(String news);
}
//nguồn tin
class SourceNews{
    public List<ReciverObserver> observers = new ArrayList<>();
    public void addReciever(ReciverObserver reciever){
        observers.add(reciever);
    }

    public void sendNews(){
        String content = "Hà Thị Minh Trang học hành sa sút, ko chú ý!";
        observers.forEach(reciever -> reciever.update(content));
    }
}
class ConcreteReciever implements ReciverObserver{
    private String name;
    public ConcreteReciever(String name){
        this.name = name;
    }
    @Override
    public void update(String news) {
        System.out.println(name + " nhận được tin: " + news);
    }
}
