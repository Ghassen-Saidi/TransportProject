package transport;

public class Marchandise {
    private int id;
    private double poids;  // en kg
    private double volume; // en cm³
    
    public Marchandise(int id, double poids, double volume) {
        this.id = id;
        this.poids = poids;
        this.volume = volume;
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public double getPoids() {
        return poids;
    }
    
    public double getVolume() {
        return volume;
    }
    
    // Setters
    public void setId(int id) {
        this.id = id;
    }
    
    public void setPoids(double poids) {
        this.poids = poids;
    }
    
    public void setVolume(double volume) {
        this.volume = volume;
    }
    
    @Override
    public String toString() {
        return String.format("Marchandise[ID=%d, Poids=%.2fkg, Volume=%.2fcm³]", 
                           id, poids, volume);
    }
}