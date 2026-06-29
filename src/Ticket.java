public class Ticket {
    private   int ticekdId;
    private  String user;
    private  Train train;
    private  int SeatBooked;

    private static int counter=1000;

    public Ticket(User train, Train ticekdId, int user) {
        SeatBooked = counter++;
        this.train = train;
        this.ticekdId = ticekdId;
        this.user = user;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public int getSeatBooked() {
        return SeatBooked;
    }

    public void setSeatBooked(int seatBooked) {
        SeatBooked = seatBooked;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getTicekdId() {
        return ticekdId;
    }

    public void setTicekdId(int ticekdId) {
        this.ticekdId = ticekdId;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "SeatBooked=" + SeatBooked +
                ", ticekdId=" + ticekdId +
                ", user='" + user + '\'' +
                ", train=" + train +
                '}';
    }
}



