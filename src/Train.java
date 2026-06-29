public class Train {


    private  int trainId;

     private  String tname;

     private  String source;

     private  String destination;

     private  int totalSeats;

     private  int availableSeats;

    public Train( String destination, String source, String tname, int totalSeats, int trainId) {
        this.availableSeats = totalSeats;
        this.destination = destination;
        this.source = source;
        this.tname = tname;
        this.totalSeats = totalSeats;
        this.trainId = trainId;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getTname() {
        return tname;
    }

    public void setTname(String tname) {
        this.tname = tname;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public Boolean  BookSeats(int count){
        if(count<=availableSeats){
            availableSeats-=count;
            return  true;

        }
        return  false;

    }
    public  void CancelSeats(int count){
        if(count>=availableSeats){

            availableSeats+=count;

        }




    }

    @Override
    public String toString() {
        return trainId +"|"+tname+"|"+source+"|"+destination+"|"+totalSeats+"|"+availableSeats;
    }
}