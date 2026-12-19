/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.a;
import org.joml.Vector4f;

@aBP
public class Emote {
    @aBP
    private String classImpl;
    @aBP
    public String id;
    @aBP
    public String title;
    @aBP
    public int looping = 1;
    @aBP
    public boolean supportsRunning = false;
    @aBP
    public String nextId;
    public static Random rand = new Random();
    public transient a icon;
    public transient List<String> armatures;

    public Emote() {
        if (db.getInstance() != null) {
            this.icon = a.qr;
        }
        this.armatures = new ArrayList<String>();
    }

    public Emote(String string, String string2) {
        this.title = string;
        this.id = string2;
    }

    public String getId() {
        return this.id;
    }

    public String getNextId() {
        return this.nextId;
    }

    public void setClassImpl(String string) {
        this.classImpl = string;
    }

    public Emote looping(int n2) {
        this.looping = n2;
        return this;
    }

    public Emote armatures(String ... stringArray) {
        this.armatures.addAll(Arrays.asList(stringArray));
        return this;
    }

    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
    }

    public void startAnimation(eH eH2) {
        for (String string : this.armatures) {
            eH2.cE().qb.get((Object)string).enabled = true;
        }
    }

    public void stopAnimation(eH eH2) {
        for (String string : this.armatures) {
            eH2.cE().qb.get((Object)string).enabled = false;
        }
    }

    public Emote getDynamicEmote() {
        return this;
    }

    public Emote getDynamicEmote(String string) {
        return this;
    }

    public Emote set(String string) {
        return this;
    }

    public String getKey() {
        return this.id;
    }

    public String getActionName() {
        return "emote_" + this.id;
    }

    public void spawnParticle(eH eH2, aOk aOk2, double d2, double d3, double d4, float f2) {
        double d5 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        double d6 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        double d7 = rand.nextDouble() * (double)f2 * 2.0 - (double)f2;
        eH2.a(aOk2, d2, d3, d4, d5, d6, d7);
    }

    public Vector4f direction(eH eH2, eB eB2, float f2) {
        return this.direction(eH2, eB2, 0.0f, 0.1f, 0.0f, f2);
    }

    public Vector4f direction(eH eH2, eB eB2, float f2, float f3, float f4, float f5) {
        Vector4f vector4f = eH2.a(eB2, 0.0f, 0.0f, 0.0f, f5);
        float f6 = vector4f.x;
        float f7 = vector4f.y;
        float f8 = vector4f.z;
        vector4f = eH2.a(eB2, f2, f3, f4, f5);
        vector4f.set(vector4f.x - f6, vector4f.y - f7, vector4f.z - f8, vector4f.w);
        return vector4f;
    }

    public Vector4f position(eH eH2, eA eA2, String string, float f2, float f3, float f4, float f5) {
        return eH2.a(eA2.pF.get(string), f2, f3, f4, f5);
    }

    public float rand(float f2) {
        return rand.nextFloat() * f2 - f2 / 2.0f;
    }

    protected aBS version() {
        return db.getInstance().fr();
    }

    protected int tick(int n2) {
        return (int)((float)n2 / 30.0f * 20.0f);
    }

    public void setInfinite() {
        this.looping = Integer.MAX_VALUE;
    }

    public boolean isInfinite() {
        return this.looping == Integer.MAX_VALUE || this.looping == -1;
    }

    public void resetLoops() {
        this.looping = db.getInstance().fk().b(this);
    }

    public String getTitle() {
        return this.title;
    }

    public int getRepetitions() {
        return this.looping != -1 ? this.looping : Integer.MAX_VALUE;
    }
}

