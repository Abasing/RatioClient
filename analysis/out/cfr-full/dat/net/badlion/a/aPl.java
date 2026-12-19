/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class apl {
    private final Map<String, String> values = new HashMap<String, String>();
    private final Map<String, String> bFq = new HashMap<String, String>();
    private final List<String> dH = new ArrayList<String>();
    private final List<String> bFr = new ArrayList<String>();
    private String name = "";
    private String value = "";
    private String bFs;

    public void iE(String string) {
        if (this.bFs == null) {
            this.bFs = string;
            this.aSJ();
            return;
        }
        this.bFs = this.bFs + " " + string;
        this.aSJ();
    }

    private void aSJ() {
        String[] stringArray = this.bFs.split(":", 2);
        if (stringArray.length == 2) {
            this.name = stringArray[0].trim();
            this.value = stringArray[1].trim();
        }
    }

    public void M(String string, String string2) {
        this.dH.add(string);
        this.bFr.add(string2);
        if (string.contains(":")) {
            String[] stringArray = string.split(":");
            this.values.put(stringArray[0].trim(), stringArray[1].trim());
            this.bFq.put(stringArray[0].trim(), string2);
        }
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Optional<String> iF(String string) {
        return Optional.ofNullable(this.values.get(string));
    }

    public Optional<String> iG(String string) {
        return Optional.ofNullable(this.bFq.get(string));
    }

    public Set<Map.Entry<String, String>> entrySet() {
        return this.values.entrySet();
    }

    public Set<String> keySet() {
        return this.values.keySet();
    }

    public List<String> aSK() {
        return this.dH;
    }

    public List<String> aSL() {
        return this.bFr;
    }
}

