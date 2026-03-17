package Theory;

public class Adapter {
}
class YoungHuman{
    void move2foot(){
        System.out.println("Young human moves on two feet");
    }
}
interface OldHuman{
    void move3foot();
}
class HumanAdapter implements OldHuman{
    private YoungHuman old;
    public HumanAdapter (YoungHuman old){
        this.old = old;
    }
    @Override
    public void move3foot() {
        old.move2foot();
        System.out.println("Old human moves on three feet");
    }
}
