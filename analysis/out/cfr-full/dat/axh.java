/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 */
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.R;
import net.badlion.a.db;

public class axh
extends axu {
    private String a;
    private eu f;
    private List<String> g;
    private final axu h;
    private int i;
    public final AtomicInteger reconnectCounter = new AtomicInteger();
    public boolean cancelled = false;
    public avs reconnectButton;

    public axh(axu axu2, String string, eu eu2) {
        this.h = axu2;
        this.a = bnq.a((String)string, (Object[])new Object[0]);
        this.f = eu2;
    }

    @Override
    protected void a(char c2, int n2) {
    }

    @Override
    public void b() {
        this.n.clear();
        this.g = this.q.c(this.f.d(), this.l - 50);
        this.i = this.g.size() * this.q.a;
        this.n.add(new avs(0, this.l / 2 - 100, this.m / 2 + this.i / 2 + this.q.a * 5, bnq.a((String)"gui.toMenu", (Object[])new Object[0])));
        if (awz.lastServer != null) {
            boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect();
            if (bl2) {
                this.reconnectCounter.set(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAutoReconnectSeconds().intValue());
            }
            this.reconnectButton = new avs(1, this.l / 2 - 100, this.m / 2 + this.i / 2 + this.q.a * 2, this.getButtonText());
            this.n.add(this.reconnectButton);
            if (bl2) {
                R.startAutoReconnectTask(this);
            }
        }
    }

    public void reconnect() {
        this.j.a(new awz(this.h, this.j, awz.lastServer));
    }

    public String getButtonText() {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasAutoReconnect()) {
            return this.a.contains("disconnect") ? LC.b("Reconnect ({0}...)", this.reconnectCounter.get()) : LC.b("Retry ({0}...)", this.reconnectCounter.get());
        }
        return this.a.contains("disconnect") ? LC.b("Reconnect", new Object[0]) : LC.b("Retry", new Object[0]);
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.k == 0) {
            this.j.a(this.h);
        } else if (avs2.k == 1 && awz.lastServer != null) {
            this.j.a(new awz(this.h, this.j, awz.lastServer));
        }
        this.cancelled = true;
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.c();
        if (this.j.D() != null && this.j.D().b != null && this.j.D().b.contains("badlion.net")) {
            this.a(this.q, "Never forget <3", this.l / 2, this.m / 2 - this.i / 2 - this.q.a * 2, 0xAAAAAA);
        } else {
            this.a(this.q, this.a, this.l / 2, this.m / 2 - this.i / 2 - this.q.a * 2, 0xAAAAAA);
        }
        int n4 = this.m / 2 - this.i / 2;
        if (this.g != null) {
            for (String string : this.g) {
                this.a(this.q, string, this.l / 2, n4, 0xFFFFFF);
                n4 += this.q.a;
            }
        }
        super.a(n2, n3, f2);
    }
}

