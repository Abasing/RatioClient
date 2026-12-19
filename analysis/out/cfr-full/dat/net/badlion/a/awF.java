/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Objects;
import net.badlion.a.XT;
import net.badlion.a.db;
import net.badlion.clientcommon.util.br;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class awf {
    public static final String cjH = "$ServerMapWorld$";
    @NotNull
    private final String cjI;
    @Nullable
    private final Path cjJ;

    public awf(@NotNull String string) {
        String string2 = this.cjI = string.equals(cjH) ? cjH : br.mA(string);
        if (this.bjT()) {
            this.cjJ = Paths.get(db.minecraft.UE().getAbsolutePath(), "BLClient-Map", this.cjI);
            if (Files.notExists(this.cjJ, new LinkOption[0])) {
                try {
                    Files.createDirectories(this.cjJ, new FileAttribute[0]);
                }
                catch (IOException iOException) {
                    throw new IllegalStateException("Failed to make map data directory " + this.cjJ);
                }
            }
        } else {
            this.cjJ = null;
        }
    }

    @NotNull
    public Path d(XT xT2, int n2, int n3) {
        Objects.requireNonNull(this.cjJ);
        return this.cjJ.resolve(xT2.getId() + "_" + n2 + "," + n3 + ".gz");
    }

    public boolean bjT() {
        return !this.cjI.equals(cjH);
    }

    public int hashCode() {
        return this.cjI.hashCode();
    }

    public boolean equals(Object object) {
        return object instanceof awf && ((awf)object).cjI.equals(this.cjI);
    }
}

