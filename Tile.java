public class Tile {
    private char letter;
    private int value;
    
    public Tile(char letter, int value) {
        this.letter = letter;
        this.value = value;
    }
    
    public static void printTile(Tile t) {
        System.out.println(t);
    }
    
    public String toString() {
        return "Letter: " + letter + " Score: " + value;
    }
    
    public boolean equals(Tile t) {
        return this.letter == t.letter;
    }
    
    public char getLetter() {
        return this.letter;
    }
    
    public int getValue() {
        return this.value;
    }
    
    public void setLetter(char c) {
        this.letter = c;
    }
    
    public void setValue(int v) {
        this.value = v;
    }
    
    
    
}