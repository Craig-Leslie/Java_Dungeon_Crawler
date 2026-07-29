import java.util.Scanner;

public class Main{
    public static Scanner myScanner = new Scanner(System.in);
    public static final int mapWidth = 3;
    public static final int mapHeight = 3;



    public static int globalDirection = 0;
    enum Actions{
        LOOK("look"),
        GO("go"),
        USE("use")

    } 

    public static void main(String[] args){
        CharacterSheet player = characterCreator();
        Room[][] roomMap = roomGenerator();
        
        
        int[] initialPlayerCoordinates = player.getCurrentCoords();
        Room initRoom = roomMap[initialPlayerCoordinates[0]][initialPlayerCoordinates[1]];
        boolean won = false;
        getAction(initRoom, player, roomMap);
        while(won == false){
            int[] newCoords = player.getCurrentCoords();
            initRoom = roomMap[newCoords[0]][newCoords[1]];
            getAction(initRoom, player, roomMap);
        }
        

        //getAction();
        int menuChoice;
        System.out.println("Adventure Main Menu\nPlease select an option:\n1. New Game");
        menuChoice = myScanner.nextInt();
        // Validation needed
        if(menuChoice == 1){
            characterCreator();
        }
        
    };

    public static CharacterSheet characterCreator(){
        CharacterSheet player = new CharacterSheet();
        
        int[] initCoords = {1,1};
        //System.out.println("Choose your Player Class:\n1. Warrior\n2.Mage\n3.")
        player.setClassIndex(0);
        player.setHealth(100);
        player.setCurrentDirection("north");
        player.setCurrentCoords(initCoords);

        System.out.println("Choose your Player Name:");
        String name = myScanner.next();

        while(name.length() < 1 || name.length() > 255){
            System.out.println("Invalid name chosen - please try again.\nChoose your Player Name:");
            name = myScanner.next();

        }
        player.setName(name);
        System.out.println("Welcome to the adventure, " + name + "!");
        
        return player;
    }

    public static Room[][] roomGenerator(){
        Room[][] roomMap = new Room[mapHeight][mapWidth];
        String[][] defaultRoomNames = {{"a", "b", "c"}, {"d", "e", "f"}, {"g", "h", "i"}};
        for (int row=0; row < mapHeight; row++){
            for (int col=0; col < mapWidth; col++){
                Room newRoom = new Room();
                //System.out.println("Enter Room Name:");
                //String newRoomName = myScanner.next();
                //newRoom.roomName =  newRoomName;
                newRoom.roomName = defaultRoomNames[row][col];
                roomMap[row][col] = newRoom;



                /*
                if ((row == 0 && col == 0) || (row == 0 && col == mapWidth - 1) || (row == mapHeight -1 && col == 0) || (row == mapHeight - 1 && col == mapWidth - 1)){
                    System.out.println("Corner");
                }

                else if (col == 0 || col == mapWidth - 1 || row == 0 || row == mapHeight - 1){
            ]
                     System.out.println("Wall");
                }

                else{
                     System.out.println("Regular");
                }
                     */

            }
            
        }
        return roomMap;

    }

    public static void getAction(Room curRoom, CharacterSheet player, Room[][] roomMap){
        
        RoomMovement roomMovementSystem = new RoomMovement();
        roomMovementSystem.main();

        
        
        roomMovementSystem.printNeighbouringRooms(curRoom, player, roomMap);

        String[] validDirections = {"forwards", "back", "left", "right"};

        

        boolean userDirectionValid = false;
        boolean initialQuery = true;
        String userDirection ="";
        while (!userDirectionValid){
            if(initialQuery == false){
                System.out.println("Error. Invalid direction entered. Valid directions are: Forwards, Back, Left, Right.");
            }
            initialQuery = false;
            System.out.println("Choose a direction to move: ");
            userDirection = myScanner.next();
            userDirection = userDirection.toLowerCase();

            for (int i=0; i < validDirections.length; i++){
                if(validDirections[i].equals(userDirection)){
                    userDirectionValid = true;
                    break;
                }
            }
        }
        String currentDirection = player.getCurrentDirection();

        String newDirection = roomMovementSystem.getNewDirection(userDirection, currentDirection);
        player.setCurrentDirection(newDirection);

        int[] coordsToAdd = {0,0};
        coordsToAdd = roomMovementSystem.getNewCoordinates(newDirection);


        int[] currentCoords = player.getCurrentCoords();
        
        int newRow = currentCoords[0] + coordsToAdd[0];
        int newCol = currentCoords[1] + coordsToAdd[1];

        int[] newCoords = {newRow, newCol};
        player.setCurrentCoords(newCoords);
        

    }

    

};


