/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.db;

@aBN
public class bo {
    private String name;
    private final LinkedList<String> mods;
    private Boolean open;

    public bo(String string) {
        this(string, new LinkedList<String>());
    }

    public bo(String string, LinkedList<String> linkedList) {
        this.name = string;
        this.mods = linkedList;
    }

    public String getName() {
        return this.name;
    }

    public List<String> bCo() {
        return this.mods;
    }

    public List<Yq> bCp() {
        ArrayList<Yq> arrayList = new ArrayList<Yq>();
        for (String string : this.mods) {
            Yq yq2 = db.getInstance().getWrapper().getActiveModProfile().getModFromNameExact(string);
            if (yq2 == null) continue;
            arrayList.add(yq2);
        }
        return arrayList;
    }

    public void u(Yq yq2) {
        this.mods.addFirst(yq2.getName());
    }

    public void s(Yq yq2) {
        this.a(yq2, false);
    }

    public void a(int n2, Yq yq2) {
        this.mods.add(n2, yq2.getName());
    }

    public void a(Yq yq2, boolean bl2) {
        String string = yq2.getName().toLowerCase(Locale.ROOT);
        if (bl2) {
            String string2;
            int n2 = 0;
            Iterator iterator = this.mods.iterator();
            while (iterator.hasNext() && string.compareTo((string2 = (String)iterator.next()).toLowerCase(Locale.ROOT)) >= 0) {
                ++n2;
            }
            this.mods.add(n2, yq2.getName());
        } else {
            this.mods.add(yq2.getName());
        }
    }

    public int v(Yq yq2) {
        return this.mods.indexOf(yq2.getName());
    }

    public void w(Yq yq2) {
        this.mods.remove(yq2.getName());
    }

    public void setName(String string) {
        this.name = string;
    }

    public boolean isOpen() {
        if (this.open == null) {
            this.open = true;
        }
        return this.open;
    }

    public void bX(boolean bl2) {
        this.open = bl2;
    }
}

