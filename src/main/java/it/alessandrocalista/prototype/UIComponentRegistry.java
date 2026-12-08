package it.alessandrocalista.prototype;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class UIComponentRegistry {
    private static UIComponentRegistry instance;
    private final Map<String, UIComponent> uiComponents = new HashMap<>();
    private UIComponentRegistry() {}

    public void register(String name, UIComponent component) {
        uiComponents.put(name.toLowerCase(Locale.ROOT), component);
    }

    public UIComponent getClonedComponent(String name) {
        String formattedName = name.toLowerCase(Locale.ROOT);
        if(!uiComponents.containsKey(formattedName))
            throw new NullPointerException("Could not find component with id: " + formattedName);
        return uiComponents.get(formattedName).clone();
    }

    public static UIComponentRegistry getInstance() {
        if(instance == null) instance = new UIComponentRegistry();
        return instance;
    }
}
