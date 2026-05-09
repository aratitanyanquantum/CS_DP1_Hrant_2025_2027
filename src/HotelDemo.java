import java.awt.print.Book;
import java.util.LinkedList;

class Client {
    public static LinkedList<Client> Bookings = new LinkedList<>();
    private int customerID;
    private String name;
    private Dates arrive;
    private Dates leave;
    private Room bedroom;

    public Client(int id, String c, Dates dateIn, Dates dateOut, Room r) {
        setCustomerID(id);
        setName(c);
        setArrive(dateIn);
        setLeave(dateOut);
        setBedroom(r);
    }

    public void NewClient(Client a){


        Bookings.add(a);
    }

    public void setCustomerID(int id) {
        customerID = id;
    }

    public void setName(String c) {
        name = c;
    }

    public void setArrive(Dates dateIn) {
        arrive = dateIn;
    }

    public void setLeave(Dates dateOut) {
        leave = dateOut;
    }

    public void setBedroom(Room r) {
        bedroom = r;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public Dates getArrive() {
        return arrive;
    }

    public Dates getLeave() {
        return leave;
    }

    public Room getBedroom() {
        return bedroom;
    }

    public void bill() {
        System.out.println(name);
        System.out.println(bedroom.getRoomNumber());
        System.out.println(arrive.getDay()+"."+arrive.getMonth()+"."+arrive.getYear());
        System.out.println(leave.getDay()+"."+leave.getMonth()+"."+leave.getYear());
        System.out.println(Dates.StayDays(arrive,leave));
        System.out.println(Dates.StayDays(arrive,leave)*bedroom.getPrice());
    }

}

class Dates {
    private int day;
    private int month;
    private int year;

    public Dates(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public static int StayDays(Dates x, Dates y) {
        return ((y.year- x.year)*365)+((y.month-x.month)*30)+(y.day-x.day);
    }

    public static Dates compareDate(Dates x, Dates y){
        if (StayDays(x,y)>=0)return x;
        else{
            return y;
        }
    }

    public static Boolean equalDate(Dates x, Dates y){
        if (StayDays(x,y)==0)return true;
        else return false;
    }

}

class Room {
    private int roomNumber;
    private int beds;
    private double price;
    private boolean empty;

    public Room(int roomNumber, int beds, double price, boolean empty){
        this.roomNumber = roomNumber;
        this.beds = beds;
        this.price = price;
        this.empty = empty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getBeds() {
        return beds;
    }

    public void setBeds(int beds) {
        this.beds = beds;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public boolean isEmpty(){
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }

    void findRooms(Room[] allRooms){
        for (int i = 0; i < allRooms.length; i++) {
            if (allRooms[i].isEmpty() && allRooms[i].getBeds() == 2){
                System.out.println(allRooms[i].getRoomNumber());
            }
        }
    }


}
class Group
{
    private String name; // name of group
    private int number; // number of rooms allocated to the group
    public Group(String name, int number)
    {
        this.name = name;
        this.number = number;
    }
    public String getName() {return name;}
    public int getNumber() {return number;}
    int[] gRooms = new int[number];
    public double bill(int[] gRooms, Room[] allRooms) {
        double totalcost = 0;
        for (int i = 0; i < gRooms.length; i++) {
            int room = gRooms[i] - 1;
            totalcost += allRooms[room].getPrice();
        }
        return totalcost;
    }
}

class GClient extends Client{
    private int groupName;
    public GClient(int id, String c, Dates dateIn, Dates dateOut, Room r, int groupname) {
        super(id,c,dateIn, dateOut,r);
        this.groupName = groupname;
    }

    public void setGroupName(int groupName) {
        this.groupName = groupName;
    }

    public int getGroupName() {
        return groupName;
    }
}



public class HotelDemo {
    static void main() {

    }
}
