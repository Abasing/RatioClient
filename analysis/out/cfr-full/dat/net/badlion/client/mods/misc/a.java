/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Xl;
import net.badlion.a.aQu;
import net.badlion.a.aaj;
import net.badlion.clientcommon.util.Pair;

public class a
extends aaj {
    @Override
    public List<Pair<Xl, Float>> dr() {
        ArrayList<Pair<Xl, Float>> arrayList = new ArrayList<Pair<Xl, Float>>();
        if (bfc.b > 0) {
            String string = bfc.c == null ? "" : bfc.c;
            arrayList.add(new Pair<aQu, Float>(new aQu((eu)((Object)new fa(string))), Float.valueOf(bfc.a)));
        }
        return arrayList;
    }
}

