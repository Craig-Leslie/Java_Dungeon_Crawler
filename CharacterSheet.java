public class CharacterSheet{
        private String name;
        private int health;
        private int classIndex;
        private String currentDirection;
        private int[] currentCoords;

        public String getName(){
            return name;
        }

        public void setName(String newName){
            this.name = newName;
        }

        public int getHealth(){
            return health;
        }

        public void setHealth(int newHealth){
            this.health = newHealth;
        }

        public int getClassIndex(){
            return classIndex;
        }

        public void setClassIndex(int newClassIndex){
            this.classIndex = newClassIndex;
        }

        public String getCurrentDirection(){
            return currentDirection;
        }

        public void setCurrentDirection(String newDirection){
            this.currentDirection = newDirection;
        }

        public int[] getCurrentCoords(){
            return currentCoords;
        }

        public void setCurrentCoords(int[] newCoords){
            this.currentCoords = newCoords;
        }
}

