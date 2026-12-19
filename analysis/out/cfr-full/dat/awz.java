/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  el
 *  ep
 *  ff
 *  jc
 *  jl
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.aO;
import net.badlion.a.aOX;
import net.badlion.a.cJ;
import net.badlion.a.db;
import net.badlion.a.fJ;
import net.badlion.a.ml;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awz
extends axu {
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final Logger f = LogManager.getLogger();
    public ek g;
    public boolean h;
    public final axu i;
    public static bde lastServer;
    private String message;
    private long guiOpenedAt;
    private boolean error;
    private String ip;
    private int port;
    private boolean connecting;
    private cJ worker;
    private axu screenError;

    public awz(axu axu2, ave ave2, bde bde2) {
        lastServer = bde2;
        this.j = ave2;
        this.i = axu2;
        bdd bdd2 = bdd.a(bde2.b.replaceFirst("^(\\.)+", ""));
        if (ave.A().f != null) {
            ave.A().f.H();
        }
        ave2.a((bdb)null);
        ave2.a(bde2);
        this.worker = new cJ();
        new Thread(this.worker).start();
        this.a(bdd2.a(), bdd2.b());
        this.guiOpenedAt = System.currentTimeMillis();
    }

    public awz(axu axu2, ave ave2, String string, int n2) {
        this.j = ave2;
        this.i = axu2;
        if (ave.A().f != null) {
            ave.A().f.H();
        }
        ave2.a((bdb)null);
        this.worker = new cJ();
        new Thread(this.worker).start();
        this.a(string.replaceFirst("^(\\.)+", ""), n2);
        this.guiOpenedAt = System.currentTimeMillis();
    }

    public void a(final String string, final int n2) {
        db.jE.reset();
        this.ip = string;
        this.port = n2;
        f.info("Connecting to " + this.ip + ", " + this.port);
        if (this.worker != null) {
            this.worker.a(this, this.ip, this.port);
        }
        if (this.worker == null || !this.worker.isDone()) {
            return;
        }
        fJ fJ2 = new fJ(string, n2);
        db.getInstance().getActiveModProfile().passEvent(fJ2);
        bdd bdd2 = bdd.a(this.worker.vf().replaceFirst("^(\\.)+", "") + ":" + this.worker.getPort());
        final bdd bdd3 = bdd.a(this.worker.bAg().replaceFirst("^(\\.)+", "") + ":" + this.worker.bAh());
        this.ip = bdd2.a();
        this.port = bdd2.b();
        f.info("Worker done, connecting to " + this.ip + ", " + this.port);
        this.connecting = true;
        new Thread("Server Connector #" + a.incrementAndGet()){

            @Override
            public void run() {
                InetAddress inetAddress = null;
                try {
                    if (awz.this.h) {
                        return;
                    }
                    inetAddress = InetAddress.getByName(awz.this.ip);
                    ek ek2 = ek.a(inetAddress, awz.this.port, ((awz)awz.this).j.t.f());
                    ek2.a((ep)new bcx(ek2, awz.this.j, awz.this.i));
                    awz.this.g = ek2;
                    ((aO)db.getInstance().fC().ayr()).a(awz.this.g);
                    if (db.getInstance().getActiveModProfile().getReplay().isEnabled() && db.getInstance().getActiveModProfile().getReplay().azv().booleanValue()) {
                        db.getInstance().fC().stopRecording();
                        db.getInstance().fC().startRecording();
                    }
                    awz.this.g.a((ff)new jc(47, bdd3.a(), bdd3.b(), el.d));
                    awz.this.g.a((ff)new jl(awz.this.j.L().e()));
                    Wrapper.getInstance().setCurrentConnection(inetAddress.getHostAddress() + ":" + awz.this.port);
                }
                catch (UnknownHostException unknownHostException) {
                    if (awz.this.h) {
                        return;
                    }
                    f.error("Couldn't connect to server", (Throwable)unknownHostException);
                    awz.this.setError(new axh(awz.this.i, "connect.failed", (eu)((Object)new fb("disconnect.genericReason", "Unknown host"))));
                }
                catch (Exception exception) {
                    if (awz.this.h) {
                        return;
                    }
                    f.error("Couldn't connect to server", (Throwable)exception);
                    String string3 = exception.toString();
                    if (inetAddress != null) {
                        String string2 = string + ":" + n2;
                        string3 = string3.replaceAll(string2, "");
                    }
                    awz.this.setError(new axh(awz.this.i, "connect.failed", (eu)((Object)new fb("disconnect.genericReason", string3))));
                }
            }
        }.start();
    }

    @Override
    public void e() {
        if (this.g != null) {
            if (this.g.g()) {
                this.g.a();
            } else {
                this.g.l();
            }
        }
        if (this.screenError != null) {
            ave.A().a(this.screenError);
        }
    }

    @Override
    protected void a(char c2, int n2) {
    }

    @Override
    public void b() {
    }

    @Override
    protected void a(avs avs2) {
    }

    public void cancel() {
        if (this.g != null) {
            this.g.a((eu)((Object)new fa("Aborted")));
        }
        Wrapper wrapper = Wrapper.getInstance();
        wrapper.premium = false;
        wrapper.currentPremiumConnection = null;
        wrapper.currentIp = null;
        wrapper.updateConnection(false);
        this.j.a(this.i);
    }

    public void setError(axh axh2) {
        this.message = "Problem when connecting to server";
        this.screenError = axh2;
    }

    public void setMessage(String string) {
        this.message = string;
    }

    @Override
    public void a(int n2, int n3, float f2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n4 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);
        for (int i2 = 0; i2 < n4; ++i2) {
            stringBuilder.append(".");
        }
        aOX aOX2 = ave.A().getLoadingScreenManager();
        String string = this.message != null ? this.message : (this.g == null ? LC.b("Connecting to server", new Object[0]) : LC.b("Logging in to server", new Object[0]));
        aOX2.a(this, string + stringBuilder, -1.0f, Pair.of(LC.b("Cancel", new Object[0]), aOX2.a(this)), ml.MULTIPLAYER_JOIN);
        super.a(n2, n3, f2);
    }

    public String getIP() {
        return this.ip;
    }

    public int getPort() {
        return this.port;
    }

    public boolean isConnecting() {
        return this.connecting;
    }
}

