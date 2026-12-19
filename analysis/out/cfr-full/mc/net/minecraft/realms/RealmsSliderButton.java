/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.realms.RealmsButton;

public class RealmsSliderButton
extends RealmsButton {
    public float value = 1.0f;
    public boolean sliding;
    private final float minValue;
    private final float maxValue;
    private int steps;

    public RealmsSliderButton(int n2, int n3, int n4, int n5, int n6, int n7) {
        this(n2, n3, n4, n5, n7, 0, 1.0f, n6);
    }

    public RealmsSliderButton(int n2, int n3, int n4, int n5, int n6, int n7, float f2, float f3) {
        super(n2, n3, n4, n5, 20, "");
        this.minValue = f2;
        this.maxValue = f3;
        this.value = this.toPct(n7);
        this.getProxy().j = this.getMessage();
    }

    public String getMessage() {
        return "";
    }

    public float toPct(float f2) {
        return ns.a((this.clamp(f2) - this.minValue) / (this.maxValue - this.minValue), 0.0f, 1.0f);
    }

    public float toValue(float f2) {
        return this.clamp(this.minValue + (this.maxValue - this.minValue) * ns.a(f2, 0.0f, 1.0f));
    }

    public float clamp(float f2) {
        f2 = this.clampSteps(f2);
        return ns.a(f2, this.minValue, this.maxValue);
    }

    protected float clampSteps(float f2) {
        if (this.steps > 0) {
            f2 = this.steps * Math.round(f2 / (float)this.steps);
        }
        return f2;
    }

    @Override
    public int getYImage(boolean bl2) {
        return 0;
    }

    @Override
    public void renderBg(int n2, int n3) {
        if (!this.getProxy().m) {
            return;
        }
        if (this.sliding) {
            this.value = (float)(n2 - (this.getProxy().h + 4)) / (float)(this.getProxy().b() - 8);
            this.value = ns.a(this.value, 0.0f, 1.0f);
            float f2 = this.toValue(this.value);
            this.clicked(f2);
            this.value = this.toPct(f2);
            this.getProxy().j = this.getMessage();
        }
        ave.A().P().a(WIDGETS_LOCATION);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.blit(this.getProxy().h + (int)(this.value * (float)(this.getProxy().b() - 8)), this.getProxy().i, 0, 66, 4, 20);
        this.blit(this.getProxy().h + (int)(this.value * (float)(this.getProxy().b() - 8)) + 4, this.getProxy().i, 196, 66, 4, 20);
    }

    @Override
    public void clicked(int n2, int n3) {
        this.value = (float)(n2 - (this.getProxy().h + 4)) / (float)(this.getProxy().b() - 8);
        this.value = ns.a(this.value, 0.0f, 1.0f);
        this.clicked(this.toValue(this.value));
        this.getProxy().j = this.getMessage();
        this.sliding = true;
    }

    public void clicked(float f2) {
    }

    @Override
    public void released(int n2, int n3) {
        this.sliding = false;
    }
}

