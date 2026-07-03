public class Директор implements PositionSender {
    String position = "Директор";
    public void sendPosition(String position) {
        position = this.position;
        System.out.println(position);
    }


}
