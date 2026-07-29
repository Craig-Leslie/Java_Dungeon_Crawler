import java.util.HashMap;

public class RoomMovement{

    private record Coord(int x, int y) {}

    private final HashMap<String, String> directionToInt = new HashMap<String, String>();
    private final HashMap<String, String> movementToInt = new HashMap<String, String>();
    private final HashMap<String, int[]> directionToCoordinates = new HashMap<String, int[]>();
    private final HashMap<Coord, String> coordinatesToDirection = new HashMap<Coord, String>();

    

    String[] possibleDirections = {"north", "east", "south", "west"};
    String[] possibleMovements = {"forwards", "right", "back", "left"};
    private final int cardinalDirections = 4;

    public void main(){
        int[] north = {-1, 0};
        int[] east = {0, 1};
        int[] south = {1, 0};
        int[] west = {0, -1};

        int[][] possibleCoords = {north, east, south, west};

        for (int i=0; i<(possibleDirections.length); i++){
            directionToInt.put(possibleDirections[i], String.valueOf(i));
            movementToInt.put(possibleMovements[i], String.valueOf(i));
            directionToCoordinates.put(possibleDirections[i], possibleCoords[i]);
            coordinatesToDirection.put(new Coord(possibleCoords[i][0], possibleCoords[i][1]), possibleDirections[i]);
        }

    }

    public String getNewDirection(String movement, String direction){
        System.out.println("Movement:" + movement);
        System.out.println("Direction:" + direction);


        String movementAsString = movementToInt.get(movement);

        int movementAsInt = Integer.parseInt(movementAsString);
        
        String DirectionAsString = directionToInt.get(direction);
        int DirectionAsInt = Integer.parseInt(DirectionAsString); 

        int totalDirection = movementAsInt + DirectionAsInt;
        int newDirectionInt = totalDirection % cardinalDirections;
        return possibleDirections[newDirectionInt];
    }

    public int[] getNewCoordinates(String direction){
        return directionToCoordinates.get(direction);
    }

    public String directionFromCoordinate(int[] coordinates){
        /*
        for (Coord variableName : coordinatesToDirection.keySet())
        {
            Coord variableKey = variableName;
            String variableValue = coordinatesToDirection.get(variableName);

            System.out.println("Coords: " + variableKey);
            System.out.println("Direction: " + variableValue);
        } 
             */

        Coord coordinatesRecord = new Coord(coordinates[0], coordinates[1]);
        return coordinatesToDirection.get(coordinatesRecord);
    }

    public void printNeighbouringRooms(Room curRoom, CharacterSheet player, Room[][] roomMap){


            System.out.println("You are in room: " + curRoom.roomName);
            int neighbouringRooms = 4;
            int[] curRoomCoords = player.getCurrentCoords();
            
            String currentDirection = player.getCurrentDirection();
            
            int directionOffset = 0;
            switch (currentDirection) {
                case "north":
                    directionOffset = 0;
                    break;
    
                case "east":
                    directionOffset = 1;
                    break;
            
                case "south":
                    directionOffset = 2;
                    break;
    
                case "west":
                    directionOffset = 3;
                    break;
            
                default:
                    break;
            }
            // get current direction coords from coords to direction in room movement
            int[] cardinalCoordinates = getNewCoordinates(currentDirection);
            for(int i = 0; i < neighbouringRooms; i++){
                //System.out.println(cardinalCoordinates[0] + ", " + cardinalCoordinates[1]);
                int[] neighbouringCoordinates = {0,0};
            
            // get curRoom coords, add current direction coords to get neighbour room
                for (int j = 0; j < curRoomCoords.length; j++){
                    neighbouringCoordinates[j] = cardinalCoordinates[j] + curRoomCoords[j];
                }
                // print room and direction i.e 'north: room B'
                try{
                    System.out.println(currentDirection + ": Room " + roomMap[neighbouringCoordinates[0]][neighbouringCoordinates[1]].roomName);
                } catch (Exception e){
                    System.out.println(currentDirection + ": Wall");
                }
            
                    int firstCardinalCoordinate = (int) Math.sin(((directionOffset + i) * Math.PI) / 2);
                    int secondCardinalCoordinate = (int) Math.cos(((directionOffset + i) * Math.PI) / 2);

                    cardinalCoordinates[0] = firstCardinalCoordinate;
                    cardinalCoordinates[1] = secondCardinalCoordinate;
                    //System.out.println("New coordinates: " + cardinalCoordinates[0] +"," + cardinalCoordinates[1]);
                    
                    currentDirection = directionFromCoordinate(cardinalCoordinates);
            }
        }
}