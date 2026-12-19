/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bon
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.bC;
import net.badlion.clientcommon.util.j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cv {
    private static final Logger logger = LogManager.getLogger();
    private final jy hF;
    protected int hG = -1;
    protected boolean hH;
    private boolean hI;
    boolean hJ = false;
    boolean hK = false;
    private ByteBuffer buffer;
    private int width;
    private int height;
    private j.a hL = null;

    public cv(jy jy2) {
        this.hF = jy2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(bni bni2) {
        try (InputStream inputStream = null;){
            bnh bnh2 = bni2.a(this.hF);
            inputStream = bnh2.b();
            bC bC2 = new bC(inputStream);
            this.width = bC2.getWidth();
            this.height = bC2.getHeight();
            this.hL = new j.a(this.width, this.height);
            this.buffer = ByteBuffer.allocateDirect(4 * this.width * this.height);
            bC.a a2 = bC2.a(bC.cHQ);
            bC2.a(this.buffer, this.width * 4, a2);
            this.buffer.flip();
            this.hH = false;
            this.hI = false;
            if (bnh2.c()) {
                try {
                    bon bon2 = (bon)bnh2.a("texture");
                    if (bon2 != null) {
                        this.hH = bon2.a();
                        this.hI = bon2.b();
                    }
                }
                catch (RuntimeException runtimeException) {
                    logger.warn("Failed reading metadata of: " + this.hF, (Throwable)runtimeException);
                }
            }
            this.hJ = true;
        }
    }

    public void M(int n2) {
        this.hG = n2;
    }

    public int eD() {
        this.hG = bml.a();
        return this.hG;
    }

    public int eE() {
        if (this.hG == -1) {
            this.hG = bml.a();
        }
        return this.hG;
    }

    public void eF() {
        if (this.hG != -1) {
            bml.a(this.hG);
            this.hG = -1;
            this.cleanup();
        }
    }

    public void cleanup() {
        if (this.hJ) {
            this.buffer = null;
        }
    }

    public boolean eG() {
        return this.hJ;
    }

    public boolean eH() {
        return this.hK;
    }

    public void o(boolean bl2) {
        this.hK = bl2;
        if (bl2) {
            this.cleanup();
        }
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public boolean eI() {
        return this.hH;
    }

    public boolean eJ() {
        return this.hI;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public j.a eK() {
        return this.hL;
    }
}

