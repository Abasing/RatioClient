/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface Vq {
    public void a(a var1);

    public void b(a var1);

    public boolean dS(String var1);

    @NotNull
    public List<String> dT(String var1);

    public static interface a {
        public String getCommandName();

        public int abK();

        public String abL();

        public List<String> abM();

        public void i(String[] var1);

        @NotNull
        public List<String> j(String[] var1);

        public boolean isEnabled();
    }
}

