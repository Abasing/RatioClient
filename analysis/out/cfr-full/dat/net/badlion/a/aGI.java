/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.aGd;
import net.badlion.a.aGe;

@aBN
public class aGi {
    private final String username;
    private final aGe onlineStatus;
    private final aGd setting;
    private final boolean showServerToFriends;
    private final boolean showLastOnline;

    public aGi(String string, aGe aGe2, aGd aGd2, boolean bl2, boolean bl3) {
        this.username = string;
        this.onlineStatus = aGe2;
        this.setting = aGd2;
        this.showServerToFriends = bl2;
        this.showLastOnline = bl3;
    }

    public aGi() {
        this.username = "";
        this.onlineStatus = aGe.OFFLINE;
        this.setting = aGd.EVERYONE;
        this.showServerToFriends = false;
        this.showLastOnline = true;
    }

    public String getUsername() {
        return this.username;
    }

    public aGe bxt() {
        return this.onlineStatus;
    }

    public aGd bxw() {
        return this.setting;
    }

    public boolean bxx() {
        return this.showServerToFriends;
    }

    public boolean bxy() {
        return this.showLastOnline;
    }
}

