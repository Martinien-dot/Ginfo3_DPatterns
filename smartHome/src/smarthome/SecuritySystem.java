package smarthome;

public class SecuritySystem implements Observer {
    
    @Override
    public void update(String sensorName, boolean detected) {
        if (detected) {
            System.out.println("🚨 [ALERTE SÉCURITÉ] Intrusion détectée par " + sensorName + " ! Envoi de notification...");
            System.out.println("   >>> Dring Dring (Sirène activée)");
        } else {
            System.out.println("🛡️ [SÉCURITÉ] Fin d'alerte sur " + sensorName + ".");
        }
    }
}