/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auc;
import net.badlion.a.auf;

public class aud {
    @aBP
    private List<auc> boxes = new ArrayList<auc>();

    public aud kP(String string) {
        this.boxes.add(new auc(string));
        return this;
    }

    public aud d(String string, aCN aCN2) {
        this.boxes.add(new auc(string, aCN2));
        return this;
    }

    public aud a(auf auf2) {
        this.boxes.add(new auc(auf2));
        return this;
    }

    public aud a(auf auf2, aCN aCN2) {
        this.boxes.add(new auc(auf2, aCN2));
        return this;
    }

    public List<auc> getBoxes() {
        return this.boxes;
    }

    public auc bhL() {
        return this.boxes.get(this.boxes.size() - 1);
    }

    public int hashCode() {
        return Objects.hash(this.boxes);
    }
}

