/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.util.glu.GLU
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import net.badlion.a.LW;
import net.badlion.a.aKl;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.a;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.util.glu.GLU;

public class c
extends a {
    private static final int asM = 128000;
    int asN;
    int size;
    int asO;
    public boolean deleted;
    static int asP;
    static boolean debug;
    boolean asQ;
    Runnable asR;
    private final String owner;

    public c(String string, Runnable runnable) {
        this(string, true, 1000000, runnable);
    }

    public c(String string) {
        this(string, true, 1000000, null);
    }

    public c(String string, boolean bl2) {
        this(string, bl2, 1000000, null);
    }

    public c(String string, int n2) {
        this(string, true, n2, null);
    }

    public c(String string, boolean bl2, int n2, Runnable runnable) {
        this.owner = string;
        this.asQ = bl2;
        if (bl2) {
            this.asO = GL30.glGenVertexArrays();
        }
        this.asN = GL15.glGenBuffers();
        if (bl2) {
            GL30.glBindVertexArray((int)this.asO);
        }
        this.size = n2;
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asQ) {
            if (runnable != null) {
                runnable.run();
                this.asR = runnable;
            } else {
                LW.MX();
            }
        }
        GL15.glBufferData((int)34962, (long)this.size, (int)35044);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        if (bl2) {
            GL30.glBindVertexArray((int)db.iW.aeI());
        }
        this.Mw();
        db.getInstance().fp().gj().b(this.owner, n2);
    }

    @Override
    public void a(ByteBuffer byteBuffer, int n2) {
        if (this.deleted) {
            return;
        }
        if (n2 + byteBuffer.limit() > this.size) {
            this.bE(n2 + byteBuffer.limit());
        }
        GL15.glBindBuffer((int)34962, (int)this.asN);
        GL15.glBufferSubData((int)34962, (long)n2, (ByteBuffer)byteBuffer);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        this.Mw();
    }

    @Override
    public void r(int n2, int n3, int n4) {
        boolean bl2;
        if (this.deleted) {
            return;
        }
        int n5 = n3 - n2;
        if (n5 == 0) {
            return;
        }
        if (n4 + n5 > this.size) {
            this.bE(n4 + n5);
        }
        int n6 = n4 + n5;
        boolean bl3 = bl2 = n4 >= n2 && n4 <= n3 || n6 >= n2 && n6 <= n3 || n4 <= n3 && n6 >= n3;
        if (!bl2) {
            GL15.glBindBuffer((int)36662, (int)this.asN);
            GL15.glBindBuffer((int)36663, (int)this.asN);
            aKl.glCopyBufferSubData(36662, 36663, n2, n4, n5);
            this.Mw();
        } else {
            int n7;
            int n8;
            int n9;
            if (n4 < n2) {
                n9 = n2;
                n8 = n4;
                n7 = 1;
            } else {
                n9 = n3 - Math.min(100000, n5);
                n8 = n6 - Math.min(100000, n5);
                n7 = -1;
            }
            while (n5 > 0) {
                int n10 = 100000;
                if (n5 < 100000) {
                    n10 = n5;
                    n5 = 0;
                } else {
                    n5 -= 100000;
                }
                GL15.glBindBuffer((int)36662, (int)this.asN);
                GL15.glBindBuffer((int)36663, (int)asP);
                aKl.glCopyBufferSubData(36662, 36663, n9, 0L, n10);
                this.Mw();
                GL15.glBindBuffer((int)36662, (int)asP);
                GL15.glBindBuffer((int)36663, (int)this.asN);
                aKl.glCopyBufferSubData(36662, 36663, 0L, n8, n10);
                this.Mw();
                GL15.glBufferData((int)36662, (long)100000L, (int)35044);
                if (n5 < 100000 && n7 == -1) {
                    n9 -= n5;
                    n8 -= n5;
                    continue;
                }
                n9 += n10 * n7;
                n8 += n10 * n7;
            }
        }
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glBindBuffer((int)36663, (int)0);
        this.Mw();
    }

    public void bE(int n2) {
        if (this.deleted) {
            return;
        }
        int n3 = n2 - this.size;
        if (n3 < 128000) {
            n2 = this.size + 128000;
            n3 = 128000;
        }
        db.getInstance().fp().gj().b(this.owner, n3);
        int n4 = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)n4);
        GL15.glBufferData((int)34962, (long)n2, (int)35044);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        GL15.glBindBuffer((int)36662, (int)this.asN);
        GL15.glBindBuffer((int)36663, (int)n4);
        aKl.glCopyBufferSubData(36662, 36663, 0L, 0L, this.size);
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glBindBuffer((int)36663, (int)0);
        GL15.glDeleteBuffers((int)this.asN);
        this.Mw();
        this.size = n2;
        this.asN = n4;
        if (this.asQ) {
            GL30.glBindVertexArray((int)this.asO);
        }
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asQ) {
            if (this.asR != null) {
                this.asR.run();
            } else {
                LW.MX();
            }
        }
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        if (this.asQ) {
            GL30.glBindVertexArray((int)db.iW.aeI());
        }
        this.Mw();
    }

    public void Mw() {
        if (debug) {
            int n2;
            while ((n2 = GL11.glGetError()) != 0) {
                String string = GLU.gluErrorString((int)n2);
                System.out.println("########## GL BufferManager ERROR ##########");
                System.out.println(n2 + " message " + string);
                StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
                if (stackTraceElementArray[2].toString().contains("shiftData")) {
                    GL15.glBindBuffer((int)34962, (int)this.asN);
                    int n3 = GL15.glGetBufferParameteri((int)34962, (int)34660);
                    System.out.println("size:" + n3);
                    GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
                }
                System.out.println(stackTraceElementArray[2]);
                System.out.println(stackTraceElementArray[3]);
                System.out.println(stackTraceElementArray[4]);
            }
        }
    }

    public void delete() {
        this.deleted = true;
        GL15.glDeleteBuffers((int)this.asN);
        db.getInstance().fp().gj().c(this.owner, this.size);
        if (this.asQ) {
            GL30.glDeleteVertexArrays((int)this.asO);
        }
    }

    public int Mx() {
        return this.asN;
    }

    public void bind() {
        if (this.asQ) {
            GL30.glBindVertexArray((int)this.asO);
        }
    }

    public void My() {
        if (this.asQ) {
            GL30.glBindVertexArray((int)db.iW.aeI());
        }
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
    }

    static {
        debug = false;
        asP = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)asP);
        GL15.glBufferData((int)34962, (long)100000L, (int)35044);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
    }
}

