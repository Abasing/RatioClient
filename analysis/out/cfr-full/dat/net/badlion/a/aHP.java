/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.badlion.a.ahD;
import net.badlion.a.ahL;
import net.badlion.a.aim;

public class ahp
implements ahD {
    private long time;
    private final Map<ahL, Object> properties = new HashMap<ahL, Object>();

    public ahp(long l2) {
        this.time = l2;
    }

    @Override
    public long getTime() {
        return this.time;
    }

    @Override
    public void setTime(long l2) {
        throw new IllegalStateException("Keyframes can not have their time set after they have been created!");
    }

    @Override
    public <T> aim<T> d(ahL<T> ahL2) {
        return this.properties.containsKey(ahL2) ? aim.F(this.properties.get(ahL2)) : aim.aCm();
    }

    @Override
    public <T> void b(ahL<T> ahL2, T t2) {
        this.properties.put(ahL2, t2);
    }

    @Override
    public void e(ahL ahL2) {
        this.properties.remove(ahL2);
    }

    @Override
    public Set<ahL> aAV() {
        return Collections.unmodifiableSet(this.properties.keySet());
    }
}

