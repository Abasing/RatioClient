/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bpf
 *  bpj
 *  jy
 */
import net.badlion.a.B;
import net.badlion.a.aQl;
import net.badlion.a.db;

public class avs
extends avp {
    protected static final jy a = new jy("textures/gui/widgets.png");
    public static final jy earthIcon = new jy("blc/textures/menu/home/earth-icon.svg_large.png");
    public static final jy newButton = new jy("blc/textures/menu/home/regular-button.svg_large.png");
    public static final jy newButtonHover = new jy("blc/textures/menu/home/hoverstate-button.svg_large.png");
    public static final jy disconnectButton = new jy("blc/textures/menu/esc/disconnect-button.svg_large.png");
    public static final jy backToGameButton = new jy("blc/textures/menu/esc/back-to-game-button.svg_large.png");
    public static final jy singleplayerIcon = new jy("blc/textures/menu/home/singleplayer-icon.svg_large.png");
    public static final jy multiplayerIcon = new jy("blc/textures/menu/home/multiplayer-icon.svg_large.png");
    protected int f = 200;
    protected int g = 20;
    public int h;
    public int i;
    public String j;
    public int k;
    public boolean l = true;
    public boolean m = true;
    protected boolean n;
    private B buttonType = B.NORMAL;
    private aQl iconTexture = null;
    private int iconWidth;
    private int iconHeight;
    protected avp parentGui;

    public avs(int n2, int n3, int n4, int n5, int n6, String string, B b2, jy jy2, int n7, int n8) {
        this(n2, n3, n4, n5, n6, string);
        this.buttonType = b2;
        this.iconTexture = new aQl(jy2);
        this.iconWidth = n7;
        this.iconHeight = n8;
    }

    public avs(int n2, int n3, int n4, int n5, int n6, String string, B b2) {
        this(n2, n3, n4, n5, n6, string);
        this.buttonType = b2;
    }

    public avs(int n2, int n3, int n4, String string) {
        this(n2, n3, n4, 200, 20, string);
    }

    public avs(int n2, int n3, int n4, int n5, int n6, String string) {
        this.k = n2;
        this.h = n3;
        this.i = n4;
        this.f = n5;
        this.g = n6;
        this.j = string;
    }

    protected int a(boolean bl2) {
        int n2 = 1;
        if (!this.l) {
            n2 = 0;
        } else if (bl2) {
            n2 = 2;
        }
        return n2;
    }

    public void a(ave ave2, int n2, int n3) {
        if (this.m) {
            int n4;
            avn avn2 = ave2.k;
            ave2.P().a(a);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            boolean bl2 = this.n = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
            if (this.parentGui != null) {
                this.n &= !this.parentGui.isButtonOccludedByOtherGui(n2, n3);
            }
            int n5 = this.a(this.n);
            bfl.l();
            bqs.c(770, 771, 1, 0);
            bfl.b(770, 771);
            this.b(this.h, this.i, 0, 46 + n5 * 20, this.f / 2, this.g);
            this.b(this.h + this.f / 2, this.i, 200 - this.f / 2, 46 + n5 * 20, this.f / 2, this.g);
            this.b(ave2, n2, n3);
            int n6 = 0xE0E0E0;
            if (!this.l) {
                n6 = 0xA0A0A0;
            } else if (this.n) {
                n6 = 0xFFFFA0;
            }
            int n7 = 14;
            int n8 = n4 = avn2.a(this.j);
            int n9 = 0;
            if (this.iconTexture != null) {
                int n10 = 2;
                n9 = this.iconWidth + n10;
                db.jl.a(this.iconTexture);
                avp.a(this.h + this.f / 2 - (n8 += this.iconWidth + n10) / 2, this.i + (this.g - 14) / 2 + 3, 0.0f, 0.0f, this.iconWidth, this.iconHeight, this.iconWidth, this.iconHeight);
            }
            this.c(avn2, this.j, this.h + this.f / 2 - n8 / 2 + n9, this.i + (this.g - 8) / 2, n6);
        }
    }

    protected void b(ave ave2, int n2, int n3) {
    }

    public void a(int n2, int n3) {
    }

    public boolean c(ave ave2, int n2, int n3) {
        return !this.isButtonOccludedByOtherGui(n2, n3) && this.l && this.m && n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
    }

    public boolean a() {
        return this.n;
    }

    public void b(int n2, int n3) {
    }

    public void a(bpz bpz2) {
        bpz2.a((bpj)bpf.a((jy)new jy("gui.button.press"), (float)1.0f));
    }

    public int b() {
        return this.f;
    }

    public void a(int n2) {
        this.f = n2;
    }

    public void setParentGui(avp avp2) {
        this.parentGui = avp2;
    }
}

