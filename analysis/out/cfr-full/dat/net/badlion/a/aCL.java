/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.acH;
import net.badlion.a.ace;
import net.badlion.a.acg;

public class acl
extends acg {
    @aBP
    private acH settings;

    public acl() {
    }

    public acl(boolean bl2) {
        super(bl2);
    }

    public acH asJ() {
        return this.settings;
    }

    @Override
    public ace asD() {
        return ace.SETTINGS;
    }
}

