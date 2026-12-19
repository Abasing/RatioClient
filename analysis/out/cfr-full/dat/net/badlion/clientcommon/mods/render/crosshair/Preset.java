/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import java.util.Objects;
import net.badlion.a.WJ;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;

@aBP
public class Preset {
    @aBP
    private final String id;
    @aBP
    private final PresetSnapshot snapshot;
    private transient WJ texture;

    public Preset(String string) {
        this(string, null);
    }

    public Preset(String string, PresetSnapshot presetSnapshot) {
        this.id = string;
        this.snapshot = presetSnapshot;
    }

    public PresetSnapshot getSnapshot() {
        return this.snapshot;
    }

    public WJ getTexture() {
        if (this.snapshot != null) {
            return null;
        }
        if (this.texture == null) {
            this.texture = db.jd.dY(this.id);
        }
        return this.texture;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        Preset preset = (Preset)object;
        return this.id.equals(preset.id) && Objects.equals(this.snapshot, preset.snapshot);
    }

    public int hashCode() {
        if (this.snapshot == null) {
            return Objects.hash(this.id);
        }
        return Objects.hash(this.id, this.snapshot);
    }
}

