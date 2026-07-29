import java.util.HashMap;

public class RoomMovement{

    private final HashMap<int[], String> coordinatesToDirection = new HashMap<int[], String>();
    private final HashMap<String, int[]> DirectionToCoordinates = new HashMap<String, int[]>();
    private final String[] MovementToInt = {"forward", "right", "back", "left"};


    private final HashMap<String, String> directionToInt = new HashMap<String, String>();
    private final HashMap<String, String> movementToInt = new HashMap<String, String>();


    String[] possibleDirections = {"north", "east", "south", "west"};
    String[] possibleMovements = {"forwards", "right", "back", "left"};
    private final int cardinalDirections = 4;

    public void main(){
        int[] north = {-1, 0};
        int[] east = {0, 1};
        int[] south = {1, 0};
        int[] west = {0, -1};

        int[][] possibleCoords = {north, east, south, west};
        

        

        for (int i=0; i<(possibleCoords.length); i++){
            coordinatesToDirection.put(possibleCoords[i], possibleDirections[i]);
            DirectionToCoordinates.put(possibleDirections[i], possibleCoords[i]);
        }

        for (String i : DirectionToCoordinates.keySet()) {
            System.out.println(i);
}
    }

    public void populateHashMap(){
        int[] north = {-1, 0};
        int[] east = {0, 1};
        int[] south = {1, 0};
        int[] west = {0, -1};

        int[][] possibleCoords = {north, east, south, west};
        
        

        for (int i=0; i<(possibleCoords.length); i++){
            coordinatesToDirection.put(possibleCoords[i], possibleDirections[i]);
            DirectionToCoordinates.put(possibleDirections[i], possibleCoords[i]);

        }

    }

    public String getNewDirection(String movement, String direction){
        //System.out.println(coordinatesToDirection.get(coordinates));
        //return coordinatesToDirection.get(coordinates);

        int movementAsInt = possibleMovements.indexOf(movement);
        int DirectionAsInt = possibleDirections.indexOf(direction); 

        int totalDirection = movementAsInt + DirectionAsInt;
        int newDirectionInt = totalDirection % cardinalDirections;
        return possibleDirections[newDirectionInt];
    }

    public int[] getNewCoordinates(String direction){
        return DirectionToCoordinates.get(direction);
    }
}