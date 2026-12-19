/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auf;
import org.apache.commons.lang3.mutable.MutableInt;

public class auc {
    @aBP
    private String text = null;
    @aBP
    private auf variable = null;
    @aBP
    private aCN modColor = new aCN(-1);
    private transient MutableInt renderStringId = new MutableInt(-1);

    public auc() {
        this.renderStringId = new MutableInt(-1);
    }

    public auc(String string) {
        this.text = string;
    }

    public auc(auf auf2) {
        this.variable = auf2;
    }

    public auc(auf auf2, aCN aCN2) {
        this.variable = auf2;
        this.modColor = aCN2;
    }

    public auc(String string, aCN aCN2) {
        this.text = string;
        this.modColor = aCN2;
    }

    public boolean bhH() {
        return this.text != null;
    }

    public boolean bhI() {
        return this.variable != null;
    }

    public String getText() {
        return this.text;
    }

    public auf bhJ() {
        return this.variable;
    }

    public String bfX() {
        return this.text != null ? this.text : "%" + this.variable.toString() + "%";
    }

    public String bhK() {
        if (this.bhI()) {
            return this.variable.getText();
        }
        if (this.bhH()) {
            return this.text;
        }
        return "";
    }

    public aCN getModColor() {
        return this.modColor;
    }

    public void setText(String string) {
        this.text = string;
    }

    public void G(aCN aCN2) {
        this.modColor = aCN2;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.text, this.variable, this.modColor});
    }

    public MutableInt getRenderStringId() {
        return this.renderStringId;
    }
}

