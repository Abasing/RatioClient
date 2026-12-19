/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.aJv;
import net.badlion.clientcommon.util.Internals;

public class Mi {
    public final ByteBuffer auX;
    public final ByteBuffer auY;
    private boolean auZ = false;

    public Mi(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        this.auX = byteBuffer;
        this.auY = byteBuffer2;
    }

    public void free() {
        if (this.auZ) {
            return;
        }
        this.auZ = true;
        Internals.UNSAFE.freeMemory(aJv.getAddress0(this.auX));
        if (this.auY != null) {
            Internals.UNSAFE.freeMemory(aJv.getAddress0(this.auY));
        }
    }
}

