/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.f;
import net.badlion.a.h;
import net.badlion.a.l;
import net.badlion.a.m;

@m
public class i
implements f {
    private transient h parent;
    protected String identifier;
    private final float xPos;
    private final float yPos;
    private final float widthPercent;
    private final float heightPercent;
    private transient float x;
    private transient float y;
    private transient float width;
    private transient float height;

    public i(float f2, float f3, float f4, float f5) {
        this.xPos = f2;
        this.yPos = f3;
        this.widthPercent = f4;
        this.heightPercent = f5;
    }

    void setParent(h h2) {
        this.parent = h2;
    }

    public h getParent() {
        return this.parent;
    }

    @Override
    public f matchesIdentifier(String string) {
        if (this.identifier != null && this.identifier.equalsIgnoreCase(string.toLowerCase(Locale.ROOT))) {
            return this;
        }
        return null;
    }

    @Override
    public void setIdentifier(String string) {
        this.identifier = string.toLowerCase(Locale.ROOT);
    }

    @Override
    public String getIdentifier() {
        return this.identifier;
    }

    @Override
    public void handleResize(int n2, int n3) {
        this.x = this.parent.getX() + this.parent.getWidth() * this.xPos;
        this.y = this.parent.getY() + this.parent.getHeight() * this.yPos;
        this.width = this.parent.getWidth() * this.widthPercent;
        this.height = this.parent.getHeight() * this.heightPercent;
    }

    @Override
    public l getQuadrant() {
        return this.parent.getQuadrant();
    }

    @Override
    public float getXPercentage() {
        return this.xPos;
    }

    @Override
    public float getYPercentage() {
        return this.yPos;
    }

    @Override
    public float getX() {
        return this.x;
    }

    @Override
    public float getY() {
        return this.y;
    }

    @Override
    public float getWidth() {
        return this.width;
    }

    @Override
    public float getHeight() {
        return this.height;
    }

    @Override
    public void setPosition(l l2, float f2, float f3) {
        throw new UnsupportedOperationException("Sub box position is determined by the parent grouped box");
    }

    @Override
    public void setSize(float f2, float f3) {
        throw new UnsupportedOperationException("Sub box size is determined by the parent grouped box");
    }

    @Override
    public float getActualXPos(float f2) {
        float f3 = f2 - this.width;
        if (this.parent != null) {
            switch (this.parent.getQuadrant()) {
                case TOP_LEFT: 
                case MIDDLE_LEFT: 
                case BOTTOM_LEFT: {
                    return this.x;
                }
                case TOP_CENTER: 
                case MIDDLE_CENTER: 
                case BOTTOM_CENTER: {
                    return this.x - f3 / 2.0f;
                }
                case TOP_RIGHT: 
                case MIDDLE_RIGHT: 
                case BOTTOM_RIGHT: {
                    return this.x - f3;
                }
            }
        }
        return this.x;
    }

    @Override
    public float getActualYPos(float f2) {
        float f3 = f2 - this.height;
        if (this.parent != null) {
            switch (this.parent.getQuadrant()) {
                case TOP_LEFT: 
                case TOP_CENTER: 
                case TOP_RIGHT: {
                    return this.y;
                }
                case MIDDLE_LEFT: 
                case MIDDLE_CENTER: 
                case MIDDLE_RIGHT: {
                    return this.y - f3 / 2.0f;
                }
                case BOTTOM_LEFT: 
                case BOTTOM_CENTER: 
                case BOTTOM_RIGHT: {
                    return this.y - f3;
                }
            }
        }
        return this.y;
    }

    @Override
    public f clone() {
        return new i(this.xPos, this.yPos, this.widthPercent, this.heightPercent);
    }
}

