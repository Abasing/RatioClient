/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.f;
import net.badlion.a.l;
import net.badlion.a.m;
import org.apache.logging.log4j.LogManager;

@m
public class d
implements f {
    protected String identifier;
    protected l quadrant;
    protected float xPosition;
    protected float yPosition;
    protected float scale;
    protected transient float width;
    protected transient float height;
    protected transient float xPos;
    protected transient float yPos;

    public d(l l2, float f2, float f3, float f4) {
        if (f2 < 0.0f) {
            LogManager.getLogger().warn("xPosition cannot be < 0 (percent based): " + f2);
            f2 = 0.0f;
        }
        if (f3 < 0.0f) {
            LogManager.getLogger().warn("yPosition cannot be < 0 (percent based): " + f3);
            f3 = 0.0f;
        }
        if (f2 > 1.0f) {
            LogManager.getLogger().warn("xPosition cannot be > 1 (percent based): " + f2);
            f2 = 1.0f;
        }
        if (f3 > 1.0f) {
            LogManager.getLogger().warn("yPosition cannot be > 1 (percent based): " + f3);
            f3 = 1.0f;
        }
        this.quadrant = l2;
        this.xPosition = f2;
        this.yPosition = f3;
        this.width = 0.0f;
        this.height = 0.0f;
        this.scale = f4;
        this.xPos = this.quadrant.getQuadrantX() + Math.round((float)l2.getWidth() * this.xPosition);
        this.yPos = this.quadrant.getQuadrantY() + Math.round((float)l2.getHeight() * this.yPosition);
    }

    @Override
    public f matchesIdentifier(String string) {
        if (this.identifier != null && this.identifier.equals(string.toLowerCase(Locale.ROOT))) {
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
        this.xPos = this.quadrant.getQuadrantX() + Math.round((float)n2 * this.xPosition);
        this.yPos = this.quadrant.getQuadrantY() + Math.round((float)n3 * this.yPosition);
    }

    @Override
    public l getQuadrant() {
        return this.quadrant;
    }

    @Override
    public float getXPercentage() {
        return this.xPosition;
    }

    @Override
    public float getYPercentage() {
        return this.yPosition;
    }

    @Override
    public float getX() {
        return this.getActualXPos(this.getWidth());
    }

    @Override
    public float getY() {
        return this.getActualYPos(this.getHeight());
    }

    @Override
    public float getWidth() {
        return this.width * this.scale;
    }

    @Override
    public float getHeight() {
        return this.height * this.scale;
    }

    @Override
    public void setPosition(l l2, float f2, float f3) {
        if (f2 < 0.0f) {
            LogManager.getLogger().warn("xPosition cannot be < 0 (percent based): " + f2);
            f2 = 0.0f;
        }
        if (f3 < 0.0f) {
            LogManager.getLogger().warn("yPosition cannot be < 0 (percent based): " + f3);
            f3 = 0.0f;
        }
        if (f2 > 1.0f) {
            LogManager.getLogger().warn("xPosition cannot be > 1 (percent based): " + f2);
            f2 = 1.0f;
        }
        if (f3 > 1.0f) {
            LogManager.getLogger().warn("yPosition cannot be > 1 (percent based): " + f3);
            f3 = 1.0f;
        }
        this.quadrant = l2;
        this.xPosition = f2;
        this.yPosition = f3;
        this.xPos = this.quadrant.getQuadrantX() + Math.round((float)l2.getWidth() * this.xPosition);
        this.yPos = this.quadrant.getQuadrantY() + Math.round((float)l2.getHeight() * this.yPosition);
    }

    @Override
    public void setSize(float f2, float f3) {
        if (this.scale <= 0.0f) {
            this.scale = 1.0f;
        }
        this.width = f2 / this.scale;
        this.height = f3 / this.scale;
    }

    public float getScale() {
        return this.scale;
    }

    public void setScale(float f2) {
        this.scale = f2;
    }

    @Override
    public float getActualXPos(float f2) {
        switch (this.quadrant) {
            case TOP_LEFT: 
            case MIDDLE_LEFT: 
            case BOTTOM_LEFT: {
                return this.xPos;
            }
            case TOP_CENTER: 
            case MIDDLE_CENTER: 
            case BOTTOM_CENTER: {
                return (int)Math.round((double)this.xPos - (double)f2 / 2.0);
            }
            case TOP_RIGHT: 
            case MIDDLE_RIGHT: 
            case BOTTOM_RIGHT: {
                return this.xPos - f2;
            }
        }
        return this.xPos;
    }

    @Override
    public float getActualYPos(float f2) {
        switch (this.quadrant) {
            case TOP_LEFT: 
            case TOP_CENTER: 
            case TOP_RIGHT: {
                return this.yPos;
            }
            case MIDDLE_LEFT: 
            case MIDDLE_CENTER: 
            case MIDDLE_RIGHT: {
                return (int)Math.round((double)this.yPos - (double)f2 / 2.0);
            }
            case BOTTOM_LEFT: 
            case BOTTOM_CENTER: 
            case BOTTOM_RIGHT: {
                return this.yPos - f2;
            }
        }
        return this.yPos;
    }

    @Override
    public f clone() {
        return new d(this.quadrant, this.xPosition, this.yPosition, this.scale);
    }
}

