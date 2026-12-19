/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL31
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public class g {
    private static final ExecutorService atd = Executors.newSingleThreadExecutor();
    private static int ate = 0;
    private final int id = ate++;
    private static final Logger LOGGER = LogManager.getLogger(g.class);
    private int asO = -1;
    public long size;
    private int asN;
    private Runnable asR;
    private final f<a> atf = new f();
    private final String owner;
    private long atg = 0L;

    public g(String string, long l2, Runnable runnable) {
        this.owner = string;
        this.size = g.i(l2);
        a a2 = new a(0L, this.size);
        this.atf.a(a2.MF());
        this.asO = GL30.glGenVertexArrays();
        this.asN = GL15.glGenBuffers();
        GL30.glBindVertexArray((int)this.asO);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (runnable != null) {
            this.asR = runnable;
            this.asR.run();
        }
        GL15.glBufferData((int)34962, (long)this.size, (int)35044);
        GL30.glBindVertexArray((int)db.iW.aeI());
        db.getInstance().fp().gj().b(this.owner, this.size);
    }

    public a c(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.remaining();
        if (n2 % 4 != 0) {
            LOGGER.warn("{} Allocating unaligned buffer: {}", (Object)this.id, (Object)n2);
        }
        a a2 = this.g(n2);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        GL15.glBufferSubData((int)34962, (long)a2.ath, (ByteBuffer)byteBuffer);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        return a2;
    }

    public a d(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.remaining();
        if (n2 % 4 != 0) {
            LOGGER.warn("{} Allocating unaligned buffer: {}", (Object)this.id, (Object)n2);
        }
        a a2 = this.g(n2);
        a2.e(byteBuffer);
        return a2;
    }

    private a g(long l2) {
        long l3 = 0L;
        a a2 = null;
        for (f.b<a> b2 : this.atf) {
            a a3 = b2.getItem();
            if (a3.ME() || a3.getSize() < l2 || a2 != null && a3.getSize() >= l3) continue;
            l3 = a3.getSize();
            a2 = a3;
        }
        if (a2 == null) {
            a2 = this.h(l2);
        }
        if (a2 != null) {
            if (l3 == l2) {
                a2.db(true);
                this.atg += a2.getSize();
                return a2;
            }
            a a4 = a2.k(l2);
            a4.db(true);
            this.atf.b(a2.MF(), a4.MF());
            this.atg += a4.getSize();
            return a4;
        }
        throw new RuntimeException("Could not allocate memory despite ensuring capacity");
    }

    public void a(a a2) {
        if (a2 == null) {
            return;
        }
        a2.o(() -> this.b(a2));
    }

    public void delete() {
        if (this.asN != -1) {
            GL15.glDeleteBuffers((int)this.asN);
            db.getInstance().fp().gj().c(this.owner, this.size);
            this.asN = -1;
        }
        if (this.asO != -1) {
            GL30.glDeleteVertexArrays((int)this.asO);
            this.asO = -1;
        }
    }

    private void b(a a2) {
        f.b b2 = a2.MF();
        a a3 = b2.ata == null ? null : (a)b2.ata.getItem();
        a a4 = b2.atb == null ? null : (a)b2.atb.getItem();
        this.atg -= a2.getSize();
        if (a3 != null && !a3.ME()) {
            a a5 = a3;
            a5.size = a5.size + a2.size;
            this.atf.b(a2.MF());
            if (a4 != null && !a4.ME()) {
                a5 = a3;
                a5.size = a5.size + a4.size;
                this.atf.b(a4.MF());
            }
        } else if (a4 != null && !a4.ME()) {
            a a6 = a2;
            a6.size = a6.size + a4.size;
            a2.db(false);
            this.atf.b(a4.MF());
        } else {
            a2.db(false);
        }
        if (this.size / 4L > this.atg + 409600L) {
            this.h(-this.size / 2L);
        }
    }

    private a h(long l2) {
        Object object;
        long l3 = Math.max(g.i(409600L + this.size / 4L), g.i(l2));
        if (l2 >= 0L) {
            if ((this.atg + l2) * 2L < this.size) {
                l3 = 0L;
            }
        } else {
            l3 = l2;
        }
        this.size += l3;
        db.getInstance().fp().gj().b(this.owner, l3);
        int n2 = GL15.glGenBuffers();
        GL15.glBindBuffer((int)36663, (int)n2);
        GL15.glBufferData((int)36663, (long)this.size, (int)35044);
        GL15.glBindBuffer((int)36662, (int)this.asN);
        ArrayList<a> arrayList = new ArrayList<a>();
        long l4 = 0L;
        for (f.b<a> b2 : this.atf) {
            object = b2.getItem();
            if (!((a)object).ME()) {
                arrayList.add((a)object);
                continue;
            }
            if (!((a)object).MG()) {
                GL31.glCopyBufferSubData((int)36662, (int)36663, (long)((a)object).ath, (long)l4, (long)((a)object).size);
            }
            ((a)object).j(l4);
            l4 += ((a)object).size;
        }
        GL15.glBindBuffer((int)36663, (int)0);
        GL15.glBindBuffer((int)36662, (int)0);
        GL15.glDeleteBuffers((int)this.asN);
        this.asN = n2;
        GL30.glBindVertexArray((int)this.asO);
        GL15.glBindBuffer((int)34962, (int)this.asN);
        if (this.asR != null) {
            this.asR.run();
        }
        GL30.glBindVertexArray((int)db.iW.aeI());
        long l5 = this.size - l4;
        for (a a2 : arrayList) {
            this.atf.b(a2.MF());
        }
        object = new a(l4, l5);
        this.atf.a(((a)object).MF());
        return object;
    }

    private static long i(long l2) {
        long l3 = l2 % 4096L;
        if (l2 != 0L) {
            l2 += 4096L - l3;
        }
        return l2;
    }

    public int Mx() {
        return this.asN;
    }

    public int MC() {
        return this.asO;
    }

    public class a {
        private long ath;
        private long size;
        private boolean ati = false;
        private final f.b<a> atj;
        private volatile boolean atk = false;
        private final List<Runnable> atl = new ArrayList<Runnable>();

        public a(long l2, long l3) {
            this.ath = l2;
            this.size = l3;
            this.atj = new f.b<a>(this);
        }

        public boolean ME() {
            return this.ati;
        }

        public long getAddress() {
            return this.ath;
        }

        private void j(long l2) {
            this.ath = l2;
        }

        public long getSize() {
            return this.size;
        }

        private void db(boolean bl2) {
            this.ati = bl2;
        }

        private f.b<a> MF() {
            return this.atj;
        }

        private a k(long l2) {
            long l3 = this.ath;
            this.ath += l2;
            this.size -= l2;
            return new a(l3, l2);
        }

        public void o(Runnable runnable) {
            if (!this.atk) {
                runnable.run();
                return;
            }
            this.atl.add(runnable);
        }

        public boolean MG() {
            return this.atk;
        }

        private void e(ByteBuffer byteBuffer) {
            this.atk = true;
            int n2 = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)n2);
            GL15.glBufferData((int)34962, (long)byteBuffer.remaining(), (int)35046);
            ByteBuffer byteBuffer2 = GL15.glMapBuffer((int)34962, (int)35001, null);
            atd.execute(() -> {
                byteBuffer2.put(byteBuffer);
                db.jp.m(() -> {
                    GL15.glBindBuffer((int)36662, (int)n2);
                    GL15.glUnmapBuffer((int)36662);
                    GL15.glBindBuffer((int)36663, (int)g.this.asN);
                    GL31.glCopyBufferSubData((int)36662, (int)36663, (long)0L, (long)this.ath, (long)this.size);
                    GL15.glDeleteBuffers((int)n2);
                    this.atk = false;
                    this.atl.forEach(Runnable::run);
                    this.atl.clear();
                });
            });
        }
    }
}

