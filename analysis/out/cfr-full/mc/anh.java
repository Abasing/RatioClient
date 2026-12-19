/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class anh {
    private static final byte[] a = new byte[4096];
    private final File b;
    private RandomAccessFile c;
    private final int[] d = new int[1024];
    private final int[] e = new int[1024];
    private List<Boolean> f;
    private int g;
    private long h;

    public anh(File file) {
        this.b = file;
        this.g = 0;
        try {
            int n2;
            if (file.exists()) {
                this.h = file.lastModified();
            }
            this.c = new RandomAccessFile(file, "rw");
            if (this.c.length() < 4096L) {
                for (n2 = 0; n2 < 1024; ++n2) {
                    this.c.writeInt(0);
                }
                for (n2 = 0; n2 < 1024; ++n2) {
                    this.c.writeInt(0);
                }
                this.g += 8192;
            }
            if ((this.c.length() & 0xFFFL) != 0L) {
                n2 = 0;
                while ((long)n2 < (this.c.length() & 0xFFFL)) {
                    this.c.write(0);
                    ++n2;
                }
            }
            n2 = (int)this.c.length() / 4096;
            this.f = Lists.newArrayListWithCapacity((int)n2);
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                this.f.add(true);
            }
            this.f.set(0, false);
            this.f.set(1, false);
            this.c.seek(0L);
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 1024; ++cfr_renamed_1) {
                this.d[cfr_renamed_1] = cfr_renamed_1 = this.c.readInt();
                if (cfr_renamed_1 == 0 || (cfr_renamed_1 >> 8) + (cfr_renamed_1 & 0xFF) > this.f.size()) continue;
                for (cfr_renamed_1 = 0; cfr_renamed_1 < (cfr_renamed_1 & 0xFF); ++cfr_renamed_1) {
                    this.f.set((cfr_renamed_1 >> 8) + cfr_renamed_1, false);
                }
            }
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 1024; ++cfr_renamed_1) {
                this.e[cfr_renamed_1] = cfr_renamed_1 = this.c.readInt();
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public synchronized DataInputStream a(int n2, int n3) {
        if (this.d(n2, n3)) {
            return null;
        }
        try {
            cfr_renamed_1 = this.e(n2, n3);
            if (cfr_renamed_1 == 0) {
                return null;
            }
            cfr_renamed_1 = cfr_renamed_1 >> 8;
            cfr_renamed_1 = cfr_renamed_1 & 0xFF;
            if (cfr_renamed_1 + cfr_renamed_1 > this.f.size()) {
                return null;
            }
            this.c.seek(cfr_renamed_1 * 4096);
            cfr_renamed_1 = this.c.readInt();
            if (cfr_renamed_1 > 4096 * cfr_renamed_1) {
                return null;
            }
            if (cfr_renamed_1 <= 0) {
                return null;
            }
            byte by = this.c.readByte();
            if (by == 1) {
                byte[] byArray = new byte[cfr_renamed_1 - 1];
                this.c.read(byArray);
                return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(byArray))));
            }
            if (by == 2) {
                byte[] byArray = new byte[cfr_renamed_1 - 1];
                this.c.read(byArray);
                return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(byArray))));
            }
            return null;
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public DataOutputStream b(int n2, int n3) {
        if (this.d(n2, n3)) {
            return null;
        }
        return new DataOutputStream(new DeflaterOutputStream(new a(n2, n3)));
    }

    protected synchronized void a(int n2, int n3, byte[] byArray, int n4) {
        try {
            cfr_renamed_1 = this.e(n2, n3);
            cfr_renamed_1 = cfr_renamed_1 >> 8;
            cfr_renamed_1 = cfr_renamed_1 & 0xFF;
            cfr_renamed_1 = (n4 + 5) / 4096 + 1;
            if (cfr_renamed_1 >= 256) {
                return;
            }
            if (cfr_renamed_1 != 0 && cfr_renamed_1 == cfr_renamed_1) {
                this.a(cfr_renamed_1, byArray, n4);
            } else {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                    this.f.set(cfr_renamed_1 + cfr_renamed_1, true);
                }
                cfr_renamed_1 = this.f.indexOf(true);
                cfr_renamed_1 = 0;
                if (cfr_renamed_1 != -1) {
                    for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 < this.f.size(); ++cfr_renamed_1) {
                        if (cfr_renamed_1 != 0) {
                            cfr_renamed_1 = this.f.get(cfr_renamed_1).booleanValue() ? ++cfr_renamed_1 : 0;
                        } else if (this.f.get(cfr_renamed_1).booleanValue()) {
                            cfr_renamed_1 = cfr_renamed_1;
                            cfr_renamed_1 = 1;
                        }
                        if (cfr_renamed_1 >= cfr_renamed_1) break;
                    }
                }
                if (cfr_renamed_1 >= cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1;
                    this.a(n2, n3, cfr_renamed_1 << 8 | cfr_renamed_1);
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                        this.f.set(cfr_renamed_1 + cfr_renamed_1, false);
                    }
                    this.a(cfr_renamed_1, byArray, n4);
                } else {
                    this.c.seek(this.c.length());
                    cfr_renamed_1 = this.f.size();
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
                        this.c.write(a);
                        this.f.add(false);
                    }
                    this.g += 4096 * cfr_renamed_1;
                    this.a(cfr_renamed_1, byArray, n4);
                    this.a(n2, n3, cfr_renamed_1 << 8 | cfr_renamed_1);
                }
            }
            this.b(n2, n3, (int)(MinecraftServer.az() / 1000L));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void a(int n2, byte[] byArray, int n3) throws IOException {
        this.c.seek(n2 * 4096);
        this.c.writeInt(n3 + 1);
        this.c.writeByte(2);
        this.c.write(byArray, 0, n3);
    }

    private boolean d(int n2, int n3) {
        return n2 < 0 || n2 >= 32 || n3 < 0 || n3 >= 32;
    }

    private int e(int n2, int n3) {
        return this.d[n2 + n3 * 32];
    }

    public boolean c(int n2, int n3) {
        return this.e(n2, n3) != 0;
    }

    private void a(int n2, int n3, int n4) throws IOException {
        this.d[n2 + n3 * 32] = n4;
        this.c.seek((n2 + n3 * 32) * 4);
        this.c.writeInt(n4);
    }

    private void b(int n2, int n3, int n4) throws IOException {
        this.e[n2 + n3 * 32] = n4;
        this.c.seek(4096 + (n2 + n3 * 32) * 4);
        this.c.writeInt(n4);
    }

    public void c() throws IOException {
        if (this.c != null) {
            this.c.close();
        }
    }

    class a
    extends ByteArrayOutputStream {
        private int b;
        private int c;

        public a(int n2, int n3) {
            super(8096);
            this.b = n2;
            this.c = n3;
        }

        @Override
        public void close() {
            anh.this.a(this.b, this.c, this.buf, this.count);
        }
    }
}

