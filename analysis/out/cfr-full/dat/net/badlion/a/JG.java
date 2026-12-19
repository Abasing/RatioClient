/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aCN;

@aBN
public class Jg
implements Cloneable {
    private boolean border;
    private float thickness;
    private float offset;
    private aCN topColor;
    private aCN rightColor;
    private aCN bottomColor;
    private aCN leftColor;
    private float topLeftRadius;
    private float topRightRadius;
    private float bottomRightRadius;
    private float bottomLeftRadius;
    private boolean inline = true;

    public Jg() {
        this(false, 4.0f, new aCN(-16777216));
    }

    public Jg(boolean bl2) {
        this(bl2, 4.0f, new aCN(-16777216));
    }

    public Jg(aCN aCN2) {
        this(true, 4.0f, aCN2);
    }

    public Jg(float f2) {
        this(true, f2, new aCN(-16777216));
    }

    public Jg(float f2, aCN aCN2) {
        this(true, f2, aCN2);
    }

    public Jg(float f2, aCN aCN2, float f3) {
        this(true, f2, aCN2, f3);
    }

    public Jg(boolean bl2, float f2, aCN aCN2) {
        this(bl2, f2, aCN2, 0.0f);
    }

    public Jg(boolean bl2, float f2, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5) {
        this(bl2, f2, 0.0f, aCN2, aCN3, aCN4, aCN5, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public Jg(boolean bl2, float f2, aCN aCN2, float f3) {
        this(bl2, f2, 0.0f, aCN2, aCN2, aCN2, aCN2, f3, f3, f3, f3);
    }

    public Jg(boolean bl2, float f2, float f3, aCN aCN2, aCN aCN3, aCN aCN4, aCN aCN5, float f4, float f5, float f6, float f7) {
        this.border = bl2;
        this.thickness = f2;
        this.offset = f3;
        this.topColor = aCN2;
        this.rightColor = aCN3;
        this.bottomColor = aCN4;
        this.leftColor = aCN5;
        this.topLeftRadius = f4;
        this.topRightRadius = f5;
        this.bottomRightRadius = f6;
        this.bottomLeftRadius = f7;
    }

    public float Ij() {
        return this.thickness;
    }

    public float Ik() {
        return this.offset;
    }

    public aCN Il() {
        return this.topColor;
    }

    public aCN Im() {
        return this.rightColor;
    }

    public aCN In() {
        return this.bottomColor;
    }

    public aCN Io() {
        return this.leftColor;
    }

    public float Ip() {
        return this.topLeftRadius;
    }

    public float Iq() {
        return this.topRightRadius;
    }

    public float Ir() {
        return this.bottomRightRadius;
    }

    public float Is() {
        return this.bottomLeftRadius;
    }

    public boolean It() {
        return this.inline;
    }

    public void cL(boolean bl2) {
        this.border = bl2;
    }

    public boolean Iu() {
        return this.border;
    }

    public void t(aCN aCN2) {
        this.bottomColor = aCN2;
    }

    public void u(aCN aCN2) {
        this.leftColor = aCN2;
    }

    public void v(aCN aCN2) {
        this.rightColor = aCN2;
    }

    public void w(aCN aCN2) {
        this.topColor = aCN2;
    }

    public void o(aCN aCN2) {
        this.t(aCN2);
        this.w(aCN2);
        this.u(aCN2);
        this.v(aCN2);
    }

    public void aV(float f2) {
        this.thickness = f2;
    }

    public void aW(float f2) {
        this.topLeftRadius = f2;
        this.topRightRadius = f2;
        this.bottomRightRadius = f2;
        this.bottomLeftRadius = f2;
    }

    public void q(float f2, float f3, float f4, float f5) {
        this.topLeftRadius = f2;
        this.topRightRadius = f3;
        this.bottomRightRadius = f4;
        this.bottomLeftRadius = f5;
    }

    public Jg cM(boolean bl2) {
        this.inline = bl2;
        return this;
    }

    public List<String> oG() {
        return this.cF("");
    }

    public List<String> cF(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (!this.border) {
            arrayList.add("Outline: False");
            return arrayList;
        }
        arrayList.add(string + "Outline Thickness: " + this.thickness);
        if (this.offset != 0.0f) {
            arrayList.add(string + "Outline Offset: " + this.offset);
        }
        if (this.topLeftRadius == this.topRightRadius && this.topLeftRadius == this.bottomRightRadius && this.topLeftRadius == this.bottomLeftRadius) {
            arrayList.add(string + "Outline Radius: " + this.topLeftRadius);
        } else {
            if (this.topLeftRadius != 0.0f) {
                arrayList.add(string + "Outline TL Radius: " + this.topLeftRadius);
            }
            if (this.topRightRadius != 0.0f) {
                arrayList.add(string + "Outline TR Radius: " + this.topRightRadius);
            }
            if (this.bottomRightRadius != 0.0f) {
                arrayList.add(string + "Outline BR Radius: " + this.bottomRightRadius);
            }
            if (this.bottomLeftRadius != 0.0f) {
                arrayList.add(string + "Outline BL Radius: " + this.bottomLeftRadius);
            }
        }
        if (this.topColor != null && this.topColor.equals(this.rightColor) && this.topColor.equals(this.bottomColor) && this.topColor.equals(this.leftColor)) {
            arrayList.add(string + "Outline Color: " + this.topColor.brh());
        } else {
            if (this.topColor != null) {
                arrayList.add(string + "Outline Top Color: " + this.topColor.brh());
            }
            if (this.rightColor != null) {
                arrayList.add(string + "Outline Right Color: " + this.rightColor.brh());
            }
            if (this.bottomColor != null) {
                arrayList.add(string + "Outline Bottom Color: " + this.bottomColor.brh());
            }
            if (this.leftColor != null) {
                arrayList.add(string + "Outline Left Color: " + this.leftColor.brh());
            }
        }
        return arrayList;
    }

    public Jg Iv() {
        try {
            return new Jg(this.border, this.thickness, this.offset, this.topColor, this.rightColor, this.bottomColor, this.leftColor, this.topLeftRadius, this.topRightRadius, this.bottomRightRadius, this.bottomLeftRadius);
        }
        catch (Exception exception) {
            throw new RuntimeException("Could not clone outline data!");
        }
    }

    public /* synthetic */ Object clone() {
        return this.Iv();
    }
}

