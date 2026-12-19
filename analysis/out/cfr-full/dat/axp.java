/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  org.lwjgl.input.Keyboard
 */
import net.badlion.a.C;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.db;
import net.badlion.a.hL;
import net.badlion.clientcommon.hooks.h;
import net.badlion.clientcommon.util.bf;
import org.lwjgl.input.Keyboard;

public class axp
extends axu {
    private boolean confirmDisconnect;
    private int a;
    private int f;
    private avs pauseReplayButton = null;
    private bf searchContainer = null;

    @Override
    public void b() {
        this.a = 0;
        this.n.clear();
        int n2 = -16;
        boolean bl2 = true;
        this.n.add(new avs(4, this.l / 2 - 100, this.m / 4 + 24 + n2, bnq.a((String)"menu.returnToGame", (Object[])new Object[0])));
        this.n.add(new avs(5, this.l / 2 - 100, this.m / 4 + 48 + n2, 98, 20, LC.b("Emotes", new Object[0])));
        this.n.add(new C("MC_cosmeticEscBtn", db.getInstance().eY().bsP() ? new Jc() : null, 6, this.l / 2 + 2, this.m / 4 + 48 + n2, 98, 20, LC.b("Cosmetics", new Object[0])));
        this.n.add(new avs(8, this.l / 2 - 100, this.m / 4 + 72 + n2, LC.b("Mods", new Object[0])));
        this.n.add(new avs(9, this.l / 2 - 100, this.m / 4 + 96 + n2, 98, 20, LC.b("Server List", new Object[0])));
        this.n.add(new C("MC_premiumEscMenuBtn", new Jc().a(Jd.NEW_USER), 10, this.l / 2 + 2, this.m / 4 + 96 + n2, 98, 20, LC.b("Premium", new Object[0])));
        this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 120 + n2, 98, 20, LC.b("MC Options", new Object[0])));
        this.n.add(new avs(7, this.l / 2 + 2, this.m / 4 + 120 + n2, 98, 20, LC.b("BLC Options", new Object[0])));
        this.pauseReplayButton = new avs(15, this.l / 2 - 100, this.m / 4 + 144 + n2, 98, 20, db.getInstance().getActiveModProfile().getReplay().isPaused() ? LC.b("Resume Recording", new Object[0]) : LC.b("Pause Recording", new Object[0]));
        if (db.getInstance().getActiveModProfile() != null && db.getInstance().getActiveModProfile().getReplay().isEnabled()) {
            if (db.getInstance().fC().isRecording() || db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                this.n.add(new avs(14, this.l / 2 + 2, this.m / 4 + 144 + n2, 98, 20, LC.b("Stop Recording", new Object[0])));
                this.n.add(this.pauseReplayButton);
            } else {
                this.n.add(new avs(14, this.l / 2 - 100, this.m / 4 + 144 + n2, LC.b("Start Recording", new Object[0])));
            }
            n2 = (byte)(n2 + 24);
        }
        avs avs2 = new avs(1, this.l / 2 - 100, this.m / 4 + 144 + n2, bnq.a((String)"menu.returnToMenu", (Object[])new Object[0]));
        this.n.add(avs2);
        if (!this.j.E()) {
            avs2.j = bnq.a((String)"menu.disconnect", (Object[])new Object[0]);
        }
        this.n.add(new avs(11, 5, this.m - 25, 98, 20, LC.b("Reload Resources", new Object[0])));
        this.searchContainer = new bf(this.l - 98 - 5, this.m - 25, 98, 20);
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        if (!bf.hP || !this.searchContainer.ar(n2, n3, n4)) {
            super.a(n2, n3, n4);
        }
    }

    @Override
    protected void a(char c2, int n2) {
        Keyboard.enableRepeatEvents((boolean)true);
        if (bf.hP && this.searchContainer.isFocused()) {
            this.searchContainer.f(c2, n2);
        } else {
            super.a(c2, n2);
        }
    }

    @Override
    public void b(ave ave2, int n2, int n3) {
        super.b(ave2, n2, n3);
        db.getInstance().fI().m(hL.class);
    }

    @Override
    protected void a(avs avs2) {
        switch (avs2.k) {
            case 0: {
                db.jg.cQ();
                break;
            }
            case 1: {
                if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSmartDisconnect().booleanValue() && !this.confirmDisconnect) {
                    avs2.j = LC.b((Object)((Object)WY.RED) + "Confirm Disconnect", new Object[0]);
                    this.confirmDisconnect = true;
                    break;
                }
                db.jg.cS();
            }
            default: {
                break;
            }
            case 4: {
                this.j.a((axu)null);
                this.j.n();
                break;
            }
            case 5: {
                db.jg.abv();
                break;
            }
            case 6: {
                db.jg.aby();
                break;
            }
            case 7: {
                db.jg.abx();
                break;
            }
            case 8: {
                db.jg.abA();
                break;
            }
            case 9: {
                db.jg.abw();
                break;
            }
            case 10: {
                db.jg.abz();
                break;
            }
            case 11: {
                db.jg.cT();
                break;
            }
            case 12: {
                db.jg.cO();
                break;
            }
            case 13: {
                db.jg.cN();
                break;
            }
            case 14: {
                if (db.getInstance().fC().isRecording() || db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                    if (db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                        db.getInstance().getActiveModProfile().getReplay().azY();
                    }
                    db.getInstance().fC().stopRecording();
                    avs2.j = LC.b("Start Recording", new Object[0]);
                    avs2.f = 200;
                    avs2.h = this.l / 2 - 100;
                    this.n.remove(this.pauseReplayButton);
                    break;
                }
                db.getInstance().fC().startRecording();
                avs2.j = LC.b("Stop Recording", new Object[0]);
                avs2.f = 98;
                avs2.h = this.l / 2 + 2;
                this.n.add(this.pauseReplayButton);
                this.pauseReplayButton.j = db.getInstance().getActiveModProfile().getReplay().isPaused() ? LC.b("Resume Recording", new Object[0]) : LC.b("Pause Recording", new Object[0]);
                break;
            }
            case 15: {
                db.getInstance().getActiveModProfile().getReplay().azY();
                avs2.j = db.getInstance().getActiveModProfile().getReplay().isPaused() ? LC.b("Resume Recording", new Object[0]) : LC.b("Pause Recording", new Object[0]);
            }
        }
    }

    @Override
    public void e() {
        super.e();
        ++this.f;
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (!h.KT()) {
            this.c();
        }
        super.a(n2, n3, f2);
        if (bf.hP) {
            this.searchContainer.render(n2, n3);
        }
    }
}

