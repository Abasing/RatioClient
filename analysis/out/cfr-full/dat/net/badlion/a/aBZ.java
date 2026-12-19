/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aCd;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ap;

public enum aBZ {
    IN_GAME(LC.cW("In Game"), "blc/textures/gui/icon/controller.png"),
    BLC(LC.cW("Badlion Client"), "blc/textures/gui/icon/flag.png"),
    BLC_DM(LC.cW("Badlion DMs"), "blc/textures/gui/icon/enveloppe.png");

    private final String name;
    private final String iconPath;
    private aCd selectedChat;
    private boolean buttonRendered = false;
    private int buttonWidth;
    private int buttonHeight;
    private int buttonXCoordinate;
    private int buttonYCoordinate;

    private aBZ(String string2, String string3) {
        this.name = string2;
        this.iconPath = string3;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }

    public void setSelectedChat(aCd aCd2) {
        this.selectedChat = aCd2;
        if (this.selectedChat != null) {
            this.selectedChat.setHidden(false);
            this.selectedChat.bqa();
            if (db.jF != null) {
                db.jF.a(this.selectedChat);
            }
        }
    }

    public aCd getSelectedChat() {
        return this.selectedChat;
    }

    public boolean isMouseOverButton(int n2, int n3) {
        return this.buttonRendered && ap.l(n2, n3, this.buttonXCoordinate, this.buttonYCoordinate, this.buttonWidth, this.buttonHeight);
    }

    public void setButtonRendered(boolean bl2) {
        this.buttonRendered = bl2;
    }

    public void setButtonCoordinates(int n2, int n3, int n4, int n5) {
        this.buttonWidth = n2;
        this.buttonHeight = n3;
        this.buttonXCoordinate = n4;
        this.buttonYCoordinate = n5;
    }

    public int getNumberOfUnreadMessages() {
        int n2 = 0;
        for (aCd aCd2 : db.jF.MM().get((Object)this)) {
            if (aCd2.isHidden()) continue;
            n2 += aCd2.getNumberOfUnreadMessages();
        }
        return n2;
    }

    public String getIcon() {
        return db.jl.a("category-" + this.name(), this.iconPath, true, true, true);
    }
}

