/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Base64;
import java.util.Collection;
import net.badlion.a.aCN;
import net.badlion.a.axS;
import net.badlion.a.ayn;
import net.badlion.a.ayq;
import net.badlion.a.ayr;
import net.badlion.a.ays;

public class ayo
extends ayn {
    public static final int cnA = 0;
    private final ByteArrayOutputStream cnB = new ByteArrayOutputStream();
    private final DataOutputStream cnC = new DataOutputStream(this.cnB);
    private final ayr cnD = new ayr();
    private final ayq cnE = new ayq();

    public ayo(Collection<axS> collection) {
        super(collection);
    }

    @Override
    public String bmM() {
        Object object2;
        ays.push("Encoding");
        ays.comment("Data version");
        ays.log("Byte(0)");
        ays.hx(8);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeByte(-128);
        ays.push("Groups");
        ays.comment("Group Count");
        this.ar(this.cnz.size());
        for (Object object2 : this.cnz) {
            ((axS)object2).a(this);
        }
        ays.pop();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        object2 = new DataOutputStream(byteArrayOutputStream2);
        this.cnD.a((DataOutputStream)object2, this.cnE);
        this.cnE.b(dataOutputStream);
        dataOutputStream.write(byteArrayOutputStream2.toByteArray());
        dataOutputStream.write(this.cnB.toByteArray());
        ays.pop();
        return this.f(byteArrayOutputStream.toByteArray());
    }

    private String f(byte[] byArray) {
        return "BLCWP:" + Base64.getEncoder().encodeToString(byArray) + ";";
    }

    public void writeString(String string) {
        ays.push("String(\"" + string + "\")");
        this.cnD.a(string, this);
        ays.pop();
    }

    public void gL(boolean bl2) {
        this.cnE.gM(bl2);
    }

    public void hw(int n2) {
        ays.push("IntMaybeByte(" + n2 + ")");
        ays.comment("whether value is bigger than a byte");
        if (n2 > 127 || n2 < -128) {
            this.gL(true);
            ays.comment("whether value is an int");
            if (n2 > Short.MAX_VALUE || n2 < Short.MIN_VALUE) {
                this.gL(true);
                this.writeInt(n2);
            } else {
                this.gL(false);
                this.writeShort(n2);
            }
        } else {
            this.gL(false);
            this.writeByte(n2);
        }
        ays.pop();
    }

    private void writeShort(int n2) {
        ays.log("Short(" + n2 + ")");
        ays.hx(16);
        this.cnC.writeShort(n2);
    }

    public void writeInt(int n2) {
        ays.log("Int(" + n2 + ")");
        ays.hx(32);
        this.cnC.writeInt(n2);
    }

    public void writeFloat(float f2) {
        ays.log("Float(" + f2 + ")");
        ays.hx(32);
        this.cnC.writeFloat(f2);
    }

    public void dE(float f2) {
        short s2 = (short)Math.round(f2 * 4.0f);
        ays.log("FixedNumber(" + (double)s2 / 4.0 + ")");
        ays.hx(16);
        this.cnC.writeShort(s2);
    }

    public void writeByte(int n2) {
        ays.log("Byte(" + n2 + ")");
        ays.hx(8);
        this.cnC.writeByte(n2);
    }

    public void ar(long l2) {
        ays.push("UnsignedIntMaybeByte(" + l2 + ")");
        ays.comment("whether value is bigger than a byte");
        if (l2 > 255L) {
            this.gL(true);
            ays.comment("whether value is an int");
            if (l2 > 65535L) {
                this.gL(true);
                this.writeUnsignedInt(l2);
            } else {
                this.gL(false);
                this.writeUnsignedShort((int)l2);
            }
        } else {
            this.gL(false);
            this.writeUnsignedByte((int)l2);
        }
        ays.pop();
    }

    private void writeUnsignedShort(int n2) {
        ays.log("UnsignedShort(" + n2 + ")");
        int n3 = n2 + Short.MIN_VALUE;
        ays.hx(32);
        this.cnC.writeShort(n3);
    }

    public void writeUnsignedInt(long l2) {
        ays.log("UnsignedInt(" + l2 + ")");
        int n2 = (int)(l2 + Integer.MIN_VALUE);
        ays.hx(32);
        this.cnC.writeInt(n2);
    }

    public void writeUnsignedByte(int n2) {
        ays.log("UnsignedByte(" + n2 + ")");
        int n3 = n2 + -128;
        ays.hx(8);
        this.cnC.writeByte(n3);
    }

    public void J(aCN aCN2) {
        ays.push("Color");
        this.gL(aCN2.isEnabled());
        if (!aCN2.isEnabled()) {
            ays.pop();
            return;
        }
        ays.push("Enum(DynamicColorMode." + aCN2.bqU().name() + ")");
        this.ar(aCN2.bqU().ordinal());
        ays.pop();
        switch (aCN2.bqU()) {
            case BREATHING: {
                this.writeByte(aCN2.Ay().getRedByte());
                this.writeByte(aCN2.Ay().getGreenByte());
                this.writeByte(aCN2.Ay().getBlueByte());
                this.dF(aCN2.brd());
                ays.pop();
                return;
            }
            case RAINBOW: 
            case CHROMA: {
                this.writeByte(aCN2.Ay().getAlphaByte());
                this.dF(aCN2.brd());
                ays.pop();
                return;
            }
            case STATIC: {
                this.writeByte(aCN2.Ay().getRedByte());
                this.writeByte(aCN2.Ay().getGreenByte());
                this.writeByte(aCN2.Ay().getBlueByte());
                this.writeByte(aCN2.Ay().getAlphaByte());
                ays.pop();
                return;
            }
            case GRADIENT: {
                this.writeByte(aCN2.Ay().getRedByte());
                this.writeByte(aCN2.Ay().getGreenByte());
                this.writeByte(aCN2.Ay().getBlueByte());
                this.writeByte(aCN2.Ay().getAlphaByte());
                this.dF(aCN2.brd());
                this.writeByte(aCN2.bqW().getRedByte());
                this.writeByte(aCN2.bqW().getGreenByte());
                this.writeByte(aCN2.bqW().getBlueByte());
                this.ar(aCN2.bqX().ordinal());
                this.gL(aCN2.bqY().isTrue());
                ays.pop();
                return;
            }
        }
        ays.pop();
        throw new IllegalStateException("Missing color mode encoding!");
    }

    public void dF(float f2) {
        ays.push("TinyFraction(" + f2 + ")");
        int n2 = (int)(f2 * 255.0f);
        this.writeUnsignedByte(n2);
        ays.pop();
    }
}

