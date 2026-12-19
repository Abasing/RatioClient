/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.aBN;
import net.badlion.a.ace;
import net.badlion.a.acg;
import net.badlion.a.acy;

@aBN
public class aci
extends acg {
    private Locale lang;
    private JsonObject locale;

    public aci() {
    }

    public aci(boolean bl2) {
        super(bl2);
    }

    public acy asE() {
        return new acy(this.lang, this.locale);
    }

    @Override
    public ace asD() {
        return ace.LOCALE;
    }
}

