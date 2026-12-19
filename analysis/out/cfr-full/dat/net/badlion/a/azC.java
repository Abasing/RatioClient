/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.azC;
import net.badlion.a.azb;
import org.jetbrains.annotations.NotNull;

public class azc {
    private final long handle;
    private final azC roomData;
    private final Set<azb> coH = new LinkedHashSet<azb>();

    public azc(long l2, @NotNull azC azC2) {
        this.handle = l2;
        this.roomData = azC2;
    }

    public long getHandle() {
        return this.handle;
    }

    public azC bnH() {
        return this.roomData;
    }

    public Set<azb> bnI() {
        return this.coH;
    }

    public Optional<azb> as(long l2) {
        return this.coH.stream().filter(azb2 -> azb2.getHandle() == l2).findFirst();
    }

    public boolean bnJ() {
        return this.roomData.bnJ();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        azc azc2 = (azc)object;
        return this.handle == azc2.handle && Objects.equals(this.roomData, azc2.roomData);
    }

    public int hashCode() {
        return Objects.hash(this.handle, this.roomData);
    }
}

