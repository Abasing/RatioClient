/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.PY;
import net.badlion.a.TQ;
import net.badlion.a.TR;
import net.badlion.a.TV;
import net.badlion.a.TX;
import net.badlion.a.TY;

public class TW {
    private static final List<TQ> aKD = new ArrayList<TQ>();
    private final List<TQ> elements = new ArrayList<TQ>();
    private final List<TY> aKE = new ArrayList<TY>();
    public final int screenWidth;
    public final int screenHeight;

    public TW(List<TQ> list, int n2, int n3) {
        this.elements.addAll(list);
        Collections.sort(this.elements, new TX(this));
        this.screenWidth = n2;
        this.screenHeight = n3;
    }

    public TY Ut() {
        TY tY2 = new TY(Collections.singletonList(this.elements.get(0)));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY Uu() {
        TY tY2 = new TY(Collections.singletonList(this.elements.get(this.elements.size() - 1)));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY aN(int n2, int n3) {
        TY tY2 = new TY(Collections.unmodifiableList(this.elements.subList(n2, n3)));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY cD(int n2) {
        TY tY2 = new TY(Collections.unmodifiableList(this.elements.subList(0, n2)));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY cE(int n2) {
        TY tY2 = new TY(Collections.unmodifiableList(this.elements.subList(Math.min(this.elements.size() - 1, n2 + 1), this.elements.size())));
        this.aKE.add(tY2);
        return tY2;
    }

    public int a(TR tR2) {
        for (int i2 = 0; i2 < this.elements.size(); ++i2) {
            if (!tR2.b(this.elements, i2)) continue;
            return i2;
        }
        return -1;
    }

    public TY cF(int n2) {
        TY tY2 = new TY(Collections.singletonList(this.elements.get(n2)));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY a(TY tY2) {
        int n2 = this.elements.indexOf(tY2.getElements().get(0));
        return this.cF(n2 - 1);
    }

    public TY b(TY tY2) {
        int n2 = this.elements.indexOf(tY2.getElements().get(tY2.getElements().size() - 1));
        return this.cF(n2 + 1);
    }

    public TY b(TR tR2) {
        ArrayList<TQ> arrayList = new ArrayList<TQ>();
        List<TQ> list = Collections.unmodifiableList(this.elements);
        int n2 = 0;
        for (TQ tQ2 : this.elements) {
            if (!tR2.b(list, n2++)) continue;
            arrayList.add(tQ2);
        }
        TY tY2 = new TY(Collections.unmodifiableList(arrayList));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY Uv() {
        TY tY2 = new TY(Collections.unmodifiableList(this.elements));
        this.aKE.add(tY2);
        return tY2;
    }

    public TY a(PY ... pYArray) {
        ArrayList<TQ> arrayList = new ArrayList<TQ>();
        for (PY pY2 : pYArray) {
            arrayList.add(new TQ(pY2));
        }
        TY tY2 = new TY(arrayList);
        tY2.Uz().add(new TV<TV.a>(TV.c.INSERT, new TV.a(pYArray)));
        this.aKE.add(tY2);
        return tY2;
    }

    public List<TQ> getElements() {
        return this.elements;
    }

    public List<TY> Uw() {
        return this.aKE;
    }

    public static TW Ux() {
        return new TW(aKD, 0, 0);
    }
}

