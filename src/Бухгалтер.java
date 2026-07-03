import javax.swing.text.Position;

public class Бухгалтер  implements PositionSender {
    String position = "Бухгалтер";


    public void sendPosition(String position) {
        position = this.position;
        System.out.println(position);
    }
}
