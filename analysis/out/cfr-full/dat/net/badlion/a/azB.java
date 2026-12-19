/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.aza;
import net.badlion.a.aze;
import net.badlion.a.db;

public class azb {
    private final long handle;
    private final UUID mcUuid;
    private aze coF;
    private boolean coG;

    public azb(long l2, UUID uUID) {
        this.handle = l2;
        this.mcUuid = uUID;
    }

    public long getHandle() {
        return this.handle;
    }

    public UUID bnD() {
        return this.mcUuid;
    }

    public Optional<aze> bnE() {
        return this.coF == null ? Optional.empty() : Optional.of(this.coF);
    }

    public boolean bnF() {
        return this.coG && !this.bnh() && !this.bni();
    }

    public boolean bnh() {
        if (this.bnG()) {
            return aza.bnA().bnh();
        }
        return this.bnE().map(aze::bnM).orElse(false);
    }

    public boolean bni() {
        if (this.bnG()) {
            return aza.bnA().bni();
        }
        return this.bnE().map(aze::bnN).orElse(false);
    }

    public boolean bnG() {
        return Objects.equals(this.mcUuid, db.minecraft.lT().getPlayerUUID());
    }

    void a(aze aze2) {
        this.coF = aze2;
    }

    void gU(boolean bl2) {
        this.coG = bl2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        azb azb2 = (azb)object;
        return this.handle == azb2.handle && Objects.equals(this.mcUuid, azb2.mcUuid);
    }

    public int hashCode() {
        return Objects.hash(this.handle, this.mcUuid);
    }
}

