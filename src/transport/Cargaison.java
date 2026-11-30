package transport;

import java.util.ArrayList;
import java.util.List;

public abstract class Cargaison {
    protected int id;
    protected double distance; // en km
    protected List<Marchandise> marchandises;
    
    public Cargaison(double distance) {
        this.distance = distance;
        this.marchandises = new ArrayList<>();
    }
    
    // Abstract method for calculating cost (to be implemented by subclasses)
    public abstract double calculerCout();
    
    public abstract String getType();
    
    // Add a marchandise
    public void ajouterMarchandise(Marchandise marchandise) {
        marchandises.add(marchandise);
    }
    
    // Get all marchandises
    public List<Marchandise> getMarchandises() {
        return new ArrayList<>(marchandises);
    }
    
    // Find marchandise by ID
    public Marchandise consulterMarchandise(int id) throws MarchandiseNotFoundException {
        for (Marchandise m : marchandises) {
            if (m.getId() == id) {
                return m;
            }
        }
        throw new MarchandiseNotFoundException("Marchandise introuvable avec ID: " + id);
    }
    
    // Calculate total volume
    public double calculerVolumeTotal() {
        double total = 0;
        for (Marchandise m : marchandises) {
            total += m.getVolume();
        }
        return total;
    }
    
    // Calculate total weight
    public double calculerPoidsTotal() {
        double total = 0;
        for (Marchandise m : marchandises) {
            total += m.getPoids();
        }
        return total;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public double getDistance() {
        return distance;
    }
    
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    public int getNombreMarchandises() {
        return marchandises.size();
    }
    
    public double getCout() {
        return calculerCout();
    }
}