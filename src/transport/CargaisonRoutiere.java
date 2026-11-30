package transport;

public class CargaisonRoutiere extends Cargaison {
    
    public CargaisonRoutiere(double distance) {
        super(distance);
    }
    
    @Override
    public double calculerCout() {
        double volumeTotal = calculerVolumeTotal();
        double poidsTotal = calculerPoidsTotal();
        
        if (volumeTotal < 380000) {
            return 4 * distance * poidsTotal;
        } else {
            return 6 * distance * poidsTotal;
        }
    }
    
    @Override
    public String getType() {
        return "Routière";
    }
}