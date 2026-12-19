/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.atO;
import net.badlion.a.auV;
import net.badlion.a.db;

@aBN
public class _do {
    private static final Set<String> IGNORED_MODS = new HashSet<String>();
    private Map<String, Boolean> mods = new HashMap<String, Boolean>();

    public _do() {
        for (Yq yq2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (IGNORED_MODS.contains(yq2.getName()) || yq2 instanceof atO || yq2 instanceof auV) continue;
            this.mods.put(yq2.getName(), yq2.isEnabled());
        }
    }

    static {
        IGNORED_MODS.add("Notifications");
    }
}

