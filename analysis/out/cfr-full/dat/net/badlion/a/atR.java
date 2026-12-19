/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.UP;
import net.badlion.a.VH;
import net.badlion.a.WJ;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.db;

class atR {
    private final String name;
    private final UUID bXH;

    atR(String string, UUID uUID) {
        this.name = string;
        this.bXH = uUID;
    }

    public UP ls() {
        return db.minecraft.kA().q(this.bXH);
    }

    public Optional<Integer> bgY() {
        String string;
        Ww ww2;
        Wx wx2;
        Wy wy2 = db.minecraft.UP().YV();
        if (wy2 != null && (wx2 = wy2.dr(0)) != null && (ww2 = wy2.a(string = this.name, wx2)) != null) {
            return Optional.of(ww2.getValue());
        }
        return Optional.empty();
    }

    public WJ bgZ() {
        List<VH> list = db.minecraft.UY().acT();
        if (list == null) {
            return db.jl.eN();
        }
        return list.stream().filter(vH2 -> vH2.getId().equals(this.bXH)).findFirst().map(VH::acZ).orElse(db.jl.eN());
    }

    public String getName() {
        return this.name;
    }

    public UUID getId() {
        return this.bXH;
    }
}

