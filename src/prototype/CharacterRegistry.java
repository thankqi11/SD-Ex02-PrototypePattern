package prototype;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class CharacterRegistry {
    private final Map<String, GameCharacter> templates = new LinkedHashMap<>();

    public void register(String key, GameCharacter template) {
        Objects.requireNonNull(key, "key");
        templates.put(key, Objects.requireNonNull(template, "template").clone());
    }

    public GameCharacter create(String key) {
        GameCharacter template = templates.get(key);
        if (template == null) {
            throw new IllegalArgumentException("Không tìm thấy mẫu nhân vật: " + key);
        }
        return template.clone();
    }

    public Set<String> keys() {
        return Collections.unmodifiableSet(templates.keySet());
    }
}
