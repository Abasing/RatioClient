/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufInputStream
 *  io.netty.buffer.Unpooled
 *  io.netty.handler.codec.base64.Base64
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azk
implements awd.a {
    private static final Logger a = LogManager.getLogger();
    private static final ThreadPoolExecutor b = new ScheduledThreadPoolExecutor(5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build());
    private static final jy c = new jy("textures/misc/unknown_server.png");
    private static final jy d = new jy("textures/gui/server_selection.png");
    private final azh e;
    private final ave f;
    private final bde g;
    private final jy h;
    private String i;
    private blz j;
    private long k;

    protected azk(azh azh2, bde bde2) {
        this.e = azh2;
        this.g = bde2;
        this.f = ave.A();
        this.h = new jy("servers/" + bde2.b + "/icon");
        this.j = (blz)this.f.P().b(this.h);
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2) {
        String cfr_renamed_6;
        boolean bl3;
        if (!this.g.h) {
            this.g.h = true;
            this.g.e = -2L;
            this.g.d = "";
            this.g.c = "";
            b.submit(new Runnable(){

                @Override
                public void run() {
                    try {
                        azk.this.e.g().a(azk.this.g);
                    }
                    catch (UnknownHostException unknownHostException) {
                        ((azk)azk.this).g.e = -1L;
                        ((azk)azk.this).g.d = (Object)((Object)a.e) + "Can't resolve hostname";
                    }
                    catch (Exception exception) {
                        ((azk)azk.this).g.e = -1L;
                        ((azk)azk.this).g.d = (Object)((Object)a.e) + "Can't connect to server.";
                    }
                }
            });
        }
        cfr_renamed_1 = this.g.f > 47;
        cfr_renamed_1 = this.g.f < 47;
        bl3 = cfr_renamed_1 || cfr_renamed_1;
        this.f.k.a(this.g.a, n3 + 32 + 3, n4 + 1, 0xFFFFFF);
        List<String> list = this.f.k.c(this.g.d, n5 - 32 - 2);
        for (int i2 = 0; i2 < Math.min(list.size(), 2); ++i2) {
            this.f.k.a(list.get(i2), n3 + 32 + 3, n4 + 12 + this.f.k.a * i2, 0x808080);
        }
        String cfr_renamed_0 = bl3 ? (Object)((Object)a.e) + this.g.g : this.g.c;
        int cfr_renamed_2 = this.f.k.a(cfr_renamed_0);
        this.f.k.a(cfr_renamed_0, n3 + n5 - cfr_renamed_2 - 15 - 2, n4 + 1, 0x808080);
        int cfr_renamed_4 = 0;
        String cfr_renamed_5 = null;
        if (bl3) {
            int n9 = 5;
            cfr_renamed_6 = cfr_renamed_1 ? "Client out of date!" : "Server out of date!";
            cfr_renamed_5 = this.g.i;
        } else if (this.g.h && this.g.e != -2L) {
            n9 = this.g.e < 0L ? 5 : (this.g.e < 150L ? 0 : (this.g.e < 300L ? 1 : (this.g.e < 600L ? 2 : (this.g.e < 1000L ? 3 : 4))));
            if (this.g.e < 0L) {
                cfr_renamed_6 = "(no connection)";
            } else {
                cfr_renamed_6 = this.g.e + "ms";
                cfr_renamed_5 = this.g.i;
            }
        } else {
            cfr_renamed_4 = 1;
            n9 = (int)(ave.J() / 100L + (long)(n2 * 2) & 7L);
            if (n9 > 4) {
                n9 = 8 - n9;
            }
            cfr_renamed_6 = "Pinging...";
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.f.P().a(avp.d);
        avp.a(n3 + n5 - 15, n4, cfr_renamed_4 * 10, 176 + n9 * 8, 10, 8, 256.0f, 256.0f);
        if (this.g.c() != null && !this.g.c().equals(this.i)) {
            this.i = this.g.c();
            this.c();
            this.e.h().b();
        }
        if (this.j != null) {
            this.a(n3, n4, this.h);
        } else {
            this.a(n3, n4, c);
        }
        cfr_renamed_1 = n7 - n3;
        cfr_renamed_1 = n8 - n4;
        if (cfr_renamed_1 >= n5 - 15 && cfr_renamed_1 <= n5 - 5 && cfr_renamed_1 >= 0 && cfr_renamed_1 <= 8) {
            this.e.a(cfr_renamed_6);
        } else if (cfr_renamed_1 >= n5 - cfr_renamed_2 - 15 - 2 && cfr_renamed_1 <= n5 - 15 - 2 && cfr_renamed_1 >= 0 && cfr_renamed_1 <= 8) {
            this.e.a(cfr_renamed_5);
        }
        if (this.f.t.A || bl2) {
            this.f.P().a(d);
            avp.a(n3, n4, n3 + 32, n4 + 32, -1601138544);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            cfr_renamed_1 = n7 - n3;
            cfr_renamed_1 = n8 - n4;
            if (this.b()) {
                if (cfr_renamed_1 < 32 && cfr_renamed_1 > 16) {
                    avp.a(n3, n4, 0.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                } else {
                    avp.a(n3, n4, 0.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                }
            }
            if (this.e.a(this, n2)) {
                if (cfr_renamed_1 < 16 && cfr_renamed_1 < 16) {
                    avp.a(n3, n4, 96.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                } else {
                    avp.a(n3, n4, 96.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                }
            }
            if (this.e.b(this, n2)) {
                if (cfr_renamed_1 < 16 && cfr_renamed_1 > 16) {
                    avp.a(n3, n4, 64.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                } else {
                    avp.a(n3, n4, 64.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                }
            }
        }
    }

    protected void a(int n2, int n3, jy jy2) {
        this.f.P().a(jy2);
        bfl.l();
        avp.a(n2, n3, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
        bfl.k();
    }

    private boolean b() {
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void c() {
        if (this.g.c() == null) {
            this.f.P().c(this.h);
            this.j = null;
        } else {
            ByteBuf byteBuf = Unpooled.copiedBuffer((CharSequence)this.g.c(), (Charset)Charsets.UTF_8);
            cfr_renamed_1 = Base64.decode((ByteBuf)byteBuf);
            try {
                BufferedImage bufferedImage = bml.a((InputStream)new ByteBufInputStream(cfr_renamed_1));
                Validate.validState((bufferedImage.getWidth() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels wide", (Object[])new Object[0]);
                Validate.validState((bufferedImage.getHeight() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels high", (Object[])new Object[0]);
            }
            catch (Throwable throwable) {
                a.error("Invalid icon for server " + this.g.a + " (" + this.g.b + ")", throwable);
                this.g.a((String)null);
                return;
            }
            finally {
                byteBuf.release();
                cfr_renamed_1.release();
            }
            if (this.j == null) {
                this.j = new blz(bufferedImage.getWidth(), bufferedImage.getHeight());
                this.f.P().a(this.h, (bmk)this.j);
            }
            bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), this.j.e(), 0, bufferedImage.getWidth());
            this.j.d();
        }
    }

    @Override
    public boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        if (n6 <= 32) {
            if (n6 < 32 && n6 > 16 && this.b()) {
                this.e.b(n2);
                this.e.f();
                return true;
            }
            if (n6 < 16 && n7 < 16 && this.e.a(this, n2)) {
                this.e.a(this, n2, axu.r());
                return true;
            }
            if (n6 < 16 && n7 > 16 && this.e.b(this, n2)) {
                this.e.b(this, n2, axu.r());
                return true;
            }
        }
        this.e.b(n2);
        if (ave.J() - this.k < 250L) {
            this.e.f();
        }
        this.k = ave.J();
        return false;
    }

    @Override
    public void a(int n2, int n3, int n4) {
    }

    @Override
    public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
    }

    public bde a() {
        return this.g;
    }
}

