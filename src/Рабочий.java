public class Рабочий implements PositionSender {
    String position = "Рабочий";
    public void sendPosition(String position) {
        position = this.position;
        System.out.println(position);
    }
}
