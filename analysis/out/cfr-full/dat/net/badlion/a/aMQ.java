/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import net.badlion.a.aBN;
import net.badlion.a.amr;
import org.joml.Vector3d;
import org.joml.Vector3dc;

@aBN
public class amq {
    public static final amq EMPTY = new amq();
    public String swapOnLocked;
    public List<a> textHolograms;
    private transient String swapOnLockedCache;
    private transient List<amr> swapOnLockedCacheList;

    public amq() {
    }

    public amq(amq amq2) {
        this.swapOnLocked = amq2.swapOnLocked;
        this.textHolograms = amq2.textHolograms.stream().map(a::new).collect(Collectors.toList());
    }

    public List<amr> aNc() {
        if (!Objects.equals(this.swapOnLockedCache, this.swapOnLocked)) {
            this.swapOnLockedCacheList = amr.hN(this.swapOnLocked);
            this.swapOnLockedCache = this.swapOnLocked;
        }
        return this.swapOnLockedCacheList;
    }

    public List<a> aNd() {
        if (this.textHolograms == null) {
            this.textHolograms = new ArrayList<a>();
        }
        return this.textHolograms;
    }

    @aBN
    public static class a {
        public String text;
        public Vector3d pos;

        public a() {
        }

        public a(String string, Vector3d vector3d) {
            this.text = string;
            this.pos = vector3d;
        }

        public a(a a2) {
            this.text = a2.text;
            this.pos = new Vector3d((Vector3dc)a2.pos);
        }
    }
}

