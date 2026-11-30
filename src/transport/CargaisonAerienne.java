package transport;

public class CargaisonAerienne extends Cargaison {
    
    public CargaisonAerienne(double distance) {
        super(distance);
    }
    
    @Override
    public double calculerCout() {
        double volumeTotal = calculerVolumeTotal();
        double poidsTotal = calculerPoidsTotal();
        
        if (volumeTotal < 80000) {
            return 10 * distance * poidsTotal;
        } else {
            return 12 * distance * poidsTotal;
        }
    }
    
    @Override
    public String getType() {
        return "Aérienne";
    }
}