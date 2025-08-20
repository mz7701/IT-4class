package member;

import branch.city.seoul.Timesq.Timesq;
import menu.coffee.Americano.Americano;

public class Guest {
    public void go(Timesq sb) {
        Americano ame = buy (sb);
        System.out.println("coffee:"+ame);

    }
    Americano buy (Timesq sb) {
        return sb.sell();
    }

}
