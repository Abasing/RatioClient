/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.load;

import java.util.Objects;
import net.badlion.a.aNH;
import net.badlion.a.gN;

public final class e
implements gN {
    private final aNH type;
    private final int id;
    private final String cuV;
    private final int cuW;
    private final String suffix;
    private String cuX;

    public e(aNH aNH2, int n2, String string, int n3, String string2) {
        this.type = aNH2;
        this.id = n2;
        this.cuV = string;
        this.cuW = n3;
        this.suffix = string2;
    }

    public e(aNH aNH2, int n2, String string, String string2) {
        this(aNH2, n2, string, -1, string2);
    }

    public e(aNH aNH2, int n2, String string, int n3) {
        this(aNH2, n2, string, n3, null);
    }

    public e(aNH aNH2, int n2, String string) {
        this(aNH2, n2, string, -1, null);
    }

    public aNH buI() {
        return this.type;
    }

    public int getId() {
        return this.id;
    }

    public String getModel() {
        return this.cuV;
    }

    public int buJ() {
        return this.cuW;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getAsString() {
        String string = this.cuX;
        if (string == null) {
            int n2;
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.type.name()).append('-').append(this.id);
            String string3 = this.cuV;
            if (string3 != null) {
                stringBuilder.append('-').append(string3);
            }
            if ((string2 = this.suffix) != null) {
                stringBuilder.append('-').append(string2);
            }
            if ((n2 = this.cuW) != -1) {
                stringBuilder.append('-').append(n2);
            }
            this.cuX = stringBuilder.toString();
            return this.cuX;
        }
        return string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        e e2 = (e)object;
        if (this.id != e2.id) {
            return false;
        }
        if (this.cuW != e2.cuW) {
            return false;
        }
        if (this.type != e2.type) {
            return false;
        }
        if (!Objects.equals(this.cuV, e2.cuV)) {
            return false;
        }
        return Objects.equals(this.suffix, e2.suffix);
    }

    public int hashCode() {
        int n2 = this.type.hashCode();
        n2 = 31 * n2 + this.id;
        n2 = 31 * n2 + Objects.hashCode(this.cuV);
        n2 = 31 * n2 + this.cuW;
        n2 = 31 * n2 + Objects.hashCode(this.suffix);
        return n2;
    }

    @Override
    public String nz() {
        return this.getAsString();
    }
}

