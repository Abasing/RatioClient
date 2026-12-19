/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.ace;
import net.badlion.a.acg;
import net.badlion.a.acn;

public class acm
extends acg {
    @aBP
    private List<a> tips;

    public acm() {
    }

    public acm(boolean bl2) {
        super(bl2);
    }

    private acm(List<a> list) {
        this.tips = list;
    }

    public static acm asK() {
        return new acm(Collections.singletonList(new a("all", null, null)));
    }

    public List<a> asL() {
        return this.tips;
    }

    @Override
    public ace asD() {
        return ace.TIP;
    }

    @aBN
    public static class a {
        private String gamemode;
        private String username;

        private a() {
        }

        private a(String string, String string2) {
            this.gamemode = string;
            this.username = string2;
        }

        public String asM() {
            return this.gamemode;
        }

        public String getUsername() {
            return this.username != null ? this.username : "";
        }

        public String asN() {
            return "/tip " + this.toString();
        }

        public String toString() {
            return (this.username != null && !this.username.isEmpty() ? this.username + " " : "") + this.gamemode;
        }

        /* synthetic */ a(String string, String string2, acn acn2) {
            this(string, string2);
        }
    }
}

