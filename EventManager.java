import java.util.ArrayList;

public class EventManager {
    private static EventManager instance;

    private ArrayList<EventListener> listeners = new ArrayList<>();

    private EventManager() {}

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void addListener(EventListener listener) {
        listeners.add(listener);
    }

    public void removeListener(EventListener listener) {
        listeners.remove(listener);
    }

    public void statusUpdate(Boolean gotIn) {
        for (EventListener listener : listeners) {
            listener.update(gotIn);
        }
    }
}
