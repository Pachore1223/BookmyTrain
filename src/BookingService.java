import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {


    private List<Train> trainList=new ArrayList<>();

    private  List<Ticket> ticketList =new ArrayList<>();

        public BookingService(){


            trainList.add( new Train("nagpur","delhi","rajdhani Experss",100,101));
            trainList.add( new Train("delhi","aagra","tejas",50,102));
            trainList.add( new Train("indore","Gwalior","pathan-mahel",76,103));
            trainList.add( new Train("jodhapur","raipur","superfast-Express",86,104));
            trainList.add( new Train("indore","ruthyi","vande-bhart",87,105));
            trainList.add( new Train("narmadapusam ","rajethan","raimel-express", 67,106));



            }
            public List<Train> SearchTrain(String source, String destination){

            List<Train> res=new ArrayList<>();
            for(Train train: trainList){
                 if (train.getSource().equalsIgnoreCase(source)&& train.getDestination().equalsIgnoreCase(destination)){
                     res.add(train);


                 }
            }
            return res;


        }
        private  Ticket  BookedTicket(User user , int trainId, int SeatCount){
             for(Train train: trainList){
                  if (train.getTrainId()==trainId){
                      if(train.BookSeats(SeatCount)){
                          Ticket ticket=new Ticket(user, train,SeatCount);
                           trainList.add(ticket.getTrain());
                           return ticket;

                      }
                      else{
                           System.out.println("not enough sits are available");
                           return  null;
                      }
                  }

             }
             System.out.print("train ID not found");
             return null;
        }
        public List<Ticket> getTicketByUser(User user){
            List<Ticket> res= new ArrayList<>();
            for(Ticket ticket: ticketList){
                 if(ticket.getUser().intern().equalsIgnoreCase(user.getUsername())){
                     res.add(ticket);
                 }
            }
            return  res;
        }
        public  boolean CancelTicket(int tickedId, User user) {
            Iterator<Ticket> ticketIterator = ticketList.iterator();
            while (ticketIterator.hasNext()) {

                Ticket ticket = ticketIterator.next();
                if (ticket.getTicekdId() == tickedId && ticket.getUser().equalsIgnoreCase(user.setUsername())) {
                    Train train = ticket.getTrain();
                    train.CancelSeats(ticket.getSeatBooked());
                    ticketIterator.remove();
                    System.out.println("Cancel tickes sucessfully");
                    return true;
                }

            }
            System.out.println("ticket not found for cancel");
            return false;
        }

        public  void listAllTrains(){
            for(Train train : trainList){
                System.out.println(train);
            }

        }
}