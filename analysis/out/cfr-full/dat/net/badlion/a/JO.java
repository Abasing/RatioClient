/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Aw;
import net.badlion.a.WJ;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jo {
    private Aw.a style;
    private WJ switchTexture;
    private WJ backgroundTexture;
    private aCN switchColor;
    private aCN switchOutlineColor;
    private aCN backgroundColor;
    private aCN activeBackgroundColor;

    public Jo(Aw.a a2, WJ wJ2, WJ wJ3, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5) {
        this.style = a2;
        this.switchTexture = wJ2;
        this.backgroundTexture = wJ3;
        this.switchColor = aCN2;
        this.switchOutlineColor = aCN3;
        this.backgroundColor = aCN4;
        this.activeBackgroundColor = aCN5;
    }

    public Aw.a Jx() {
        return this.style;
    }

    public WJ Jy() {
        return this.switchTexture;
    }

    public WJ Jc() {
        return this.backgroundTexture;
    }

    public aCN HQ() {
        return this.switchColor;
    }

    public aCN Jz() {
        return this.switchOutlineColor;
    }

    public aCN JA() {
        return this.activeBackgroundColor;
    }

    public aCN Ic() {
        return this.backgroundColor;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("Toggle Style: " + this.style.name());
        arrayList.add("Toggle Switch Color: " + this.switchColor.brh());
        arrayList.add("Toggle Switch Outline Color: " + this.switchOutlineColor.brh());
        arrayList.add("Toggle BG Color: " + this.backgroundColor.brh());
        arrayList.add("Toggle Active Color: " + this.activeBackgroundColor.brh());
        return arrayList;
    }

    public Jo JB() {
        return new Jo(this.style, this.switchTexture, this.backgroundTexture, this.switchColor, this.switchOutlineColor, this.backgroundColor, this.activeBackgroundColor);
    }

    public /* synthetic */ Object clone() {
        return this.JB();
    }
}

