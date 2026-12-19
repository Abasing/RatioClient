/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.b;
import net.badlion.a.f;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.m;

@m
public class h
extends b {
    private final List<i> boxes;
    private boolean editable = true;
    private transient boolean initialized = false;

    public h(List<i> list, l l2, float f2, float f3, float f4, float f5, int n2, int n3) {
        super(l2, f2, f3, f4, f5, n2, n3);
        this.boxes = list;
        this.init();
    }

    @Override
    public f matchesIdentifier(String string) {
        this.init();
        for (i i2 : this.boxes) {
            f f2 = i2.matchesIdentifier(string);
            if (f2 == null) continue;
            return f2;
        }
        return super.matchesIdentifier(string);
    }

    @Override
    public void handleResize(int n2, int n3) {
        this.init();
        super.handleResize(n2, n3);
        for (i i2 : this.boxes) {
            i2.handleResize(n2, n3);
        }
    }

    @Override
    public void setPosition(l l2, float f2, float f3) {
        super.setPosition(l2, f2, f3);
        for (i i2 : this.boxes) {
            i2.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
        }
    }

    @Override
    public void setSize(float f2, float f3) {
        super.setSize(f2, f3);
        for (i i2 : this.boxes) {
            i2.handleResize(this.quadrant.getWidth(), this.quadrant.getHeight());
        }
    }

    @Override
    public f clone() {
        throw new UnsupportedOperationException("Grouped boxes cannot be cloned!");
    }

    public List<i> getBoxes() {
        return this.boxes;
    }

    public void setEditable(boolean bl2) {
        this.editable = bl2;
    }

    public boolean isEditable() {
        return this.editable;
    }

    private void init() {
        if (!this.initialized) {
            for (i i2 : this.boxes) {
                i2.setParent(this);
            }
            this.initialized = true;
        }
    }
}

