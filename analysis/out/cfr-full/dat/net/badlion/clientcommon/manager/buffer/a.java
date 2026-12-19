/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.manager.buffer.d;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class a {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    public final Map<Integer, h> asI = new HashMap<Integer, h>();
    public int id = 0;
    public int asJ;
    public d asK = new d();

    public void b(int n2, ByteBuffer byteBuffer) {
        int n3;
        h h2 = this.asI.get(n2);
        if (h2 == null) {
            return;
        }
        int n4 = byteBuffer.limit();
        int n5 = Integer.compare(n4, h2.length);
        this.asK.ao(h2.start, n4);
        if (n5 < 1) {
            this.a(byteBuffer, h2.start);
            if (n5 != 0) {
                n3 = h2.start + h2.length;
                this.r(n3, this.asJ, h2.start + n4);
            }
        } else {
            n3 = h2.start + h2.length;
            this.r(n3, this.asJ, h2.start + n4);
            this.a(byteBuffer, h2.start);
        }
        byteBuffer.flip();
        this.asJ -= h2.length;
        this.asJ += n4;
        n3 = n4 - h2.length;
        h2.length = n4;
        for (Map.Entry<Integer, h> entry : this.asI.entrySet()) {
            h h3 = entry.getValue();
            if (h3.index <= h2.index) continue;
            h3.start += n3;
        }
    }

    public final e b(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            LOGGER.error((Object)new Throwable("Uploading zero data to abstractBufferManager"));
        }
        int n2 = byteBuffer.limit();
        this.asK.ao(this.asJ, n2);
        this.a(byteBuffer, this.asJ);
        byteBuffer.flip();
        h h2 = new h(this.asJ, n2, this.asI.size());
        this.asJ += n2;
        int n3 = this.id++;
        this.asI.put(n3, h2);
        return new e(n3, h2);
    }

    public final boolean bD(int n2) {
        h h2 = this.asI.remove(n2);
        if (h2 == null) {
            return false;
        }
        int n3 = h2.start + h2.length;
        this.r(n3, this.asJ, h2.start);
        this.asJ -= h2.length;
        for (Map.Entry<Integer, h> entry : this.asI.entrySet()) {
            h h3 = entry.getValue();
            if (h3.index <= h2.index) continue;
            h3.start -= h2.length;
            --h3.index;
        }
        return true;
    }

    public void reset() {
        this.id = 0;
        this.asJ = 0;
        this.asK.reset();
        this.asI.clear();
    }

    public d Ms() {
        return this.asK;
    }

    public abstract void a(ByteBuffer var1, int var2);

    public abstract void r(int var1, int var2, int var3);

    public Map<Integer, h> Mt() {
        return this.asI;
    }
}

