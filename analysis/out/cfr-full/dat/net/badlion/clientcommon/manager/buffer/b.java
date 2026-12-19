/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import net.badlion.clientcommon.manager.buffer.a;
import net.badlion.clientcommon.util.aJ;

public class b
extends a {
    public aJ asL = new aJ();

    public void Mu() {
        this.asL.getByteBuffer().position(0);
        this.asL.getByteBuffer().limit(this.asJ);
    }

    public void Mv() {
        this.asL.getByteBuffer().limit(this.asL.getByteBuffer().capacity());
    }

    @Override
    public void a(ByteBuffer byteBuffer, int n2) {
        this.asL.getByteBuffer().position(n2);
        this.asL.g(byteBuffer);
    }

    @Override
    public void r(int n2, int n3, int n4) {
        int n5 = n3 - n2;
        this.asK.ao(n4, n5);
        byte[] byArray = new byte[n5];
        this.asL.getByteBuffer().position(n2);
        this.asL.getByteBuffer().get(byArray);
        this.asL.ca(n4, n5);
        this.asL.getByteBuffer().position(n4);
        this.asL.h(byArray);
    }
}

