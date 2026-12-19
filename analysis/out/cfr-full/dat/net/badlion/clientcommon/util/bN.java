/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bo;

@aBN
public class bn {
    private final LinkedList<bo> categories = new LinkedList();

    public bn() {
        this.categories.add(new bo("Favorites"));
        this.categories.add(new bo("Default"));
    }

    public LinkedList<bo> bCi() {
        this.bCn();
        this.bCm();
        this.bCl();
        return this.categories;
    }

    public bo mw(String string) {
        bo bo2 = this.mx(string);
        if (bo2 == null) {
            bo2 = new bo(string);
            this.categories.add(bo2);
            return bo2;
        }
        return null;
    }

    public void a(bo bo2, String string) {
        bo2.setName(string);
    }

    public void f(bo bo2) {
        this.categories.remove(bo2);
        this.bCj().bCo().addAll(bo2.bCo());
    }

    private bo mx(String string) {
        for (bo bo2 : this.categories) {
            if (!bo2.bCo().contains(string)) continue;
            return bo2;
        }
        return null;
    }

    public bo bCj() {
        for (bo bo2 : this.categories) {
            if (!"Default".equals(bo2.getName())) continue;
            return bo2;
        }
        bo bo3 = new bo("Default");
        this.categories.add(bo3);
        return bo3;
    }

    public bo bCk() {
        for (bo bo2 : this.categories) {
            if (!"Favorites".equals(bo2.getName())) continue;
            return bo2;
        }
        bo bo3 = new bo("Favorites");
        this.categories.addFirst(bo3);
        return bo3;
    }

    private void bCl() {
        bo bo2 = this.bCj();
        for (Yq yq2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            bo bo3;
            if (!yq2.isShowInModslist() || (bo3 = this.mx(yq2.getName())) != null) continue;
            bo2.a(yq2, true);
        }
    }

    private void bCm() {
        bo bo2 = this.bCk();
        for (Yq yq2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            bo bo3;
            if (!yq2.isShowInModslist() || !yq2.isFavorite() || (bo3 = this.mx(yq2.getName())) == null || !bo3.getName().equals("Default")) continue;
            bo3.w(yq2);
            bo2.a(yq2, true);
        }
    }

    private void bCn() {
        Object object;
        HashSet<String> hashSet = new HashSet<String>();
        Iterator iterator = this.categories.iterator();
        while (iterator.hasNext()) {
            object = (bo)iterator.next();
            if (hashSet.add(((bo)object).getName())) continue;
            iterator.remove();
        }
        object = new HashSet();
        for (bo bo2 : this.categories) {
            Iterator<String> iterator2 = bo2.bCo().iterator();
            while (iterator2.hasNext()) {
                String string = iterator2.next();
                if (object.add(string)) continue;
                iterator2.remove();
            }
        }
    }

    public bo my(String string) {
        for (bo bo2 : this.categories) {
            if (!bo2.getName().equals(string)) continue;
            return bo2;
        }
        return null;
    }
}

