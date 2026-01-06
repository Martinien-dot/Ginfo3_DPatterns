package smarthome;

public interface Observer {
    // sensorName : qui a déclenché ?
    // detected : vrai (détection) ou faux (fin de détection)
    void update(String sensorName, boolean detected);
}