import org.w3c.dom.events.Event;

public class Room{
    public String roomName;
    public String roomDescription;
    public Room[] roomConnections;
    public String[] roomPaths;
    private int curRow = 0;
    private int curCol = 0;

    public int getRow(){
        return curRow;
    }

    public void setRow(int newRow){
        curRow = newRow;
    }

    public int getCol(){
        return curCol;
    }

    public void setCol(int newCol){
        curRow = newCol;
    }

    public void readRoomInfoFile(){
        

        
    }
}