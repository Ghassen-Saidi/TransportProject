package transport;

public class CargaisonMaritime extends Cargaison {
    
    public CargaisonMaritime(double distance) {
        super(distance);
    }
    
    @Override
    public double calculerCout() {
        double poidsTotal = calculerPoidsTotal();
        
        if (poidsTotal < 300000) {
            return 5 * distance * poidsTotal;
        } else {
            return 8 * distance * poidsTotal;
        }
    }
    
    @Override
    public String getType() {
        return "Maritime";
    }
}