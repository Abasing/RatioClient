/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import net.badlion.a.II;
import net.badlion.a.JV;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Ks;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.azb;
import net.badlion.a.db;
import net.badlion.a.gK;
import net.badlion.a.gM;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.yA;
import net.badlion.a.yB;
import net.badlion.a.yG;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.util.j;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yz
extends zt {
    private static final Logger LOGGER = LogManager.getLogger(yz.class);
    private static final Jg Tt = new Jg(3.0f, yx.Tl);
    private static final Ji Tu = new Ji(10.0f);
    private static final aCN Tv = new aCN(-11513776);
    private String Tw = null;

    public yz(azb azb2, boolean bl2) {
        this.a(new JV(zw.b.COLUMN, zw.c.FLEX_START, zw.d.FORCE, zw.d.FORCE));
        this.s(69.0f, 69.0f);
        this.P(100.0f);
        yA yA2 = new yA(this, (gN)new gK(this.a(azb2)), azb2, bl2);
        int n2 = yA2.getLayer();
        yA2.aH(yA2.getLayer() + 1);
        yA2.Ca().aH(n2);
        yA2.Ca().d(() -> {
            boolean bl3 = yA2.tl() && bl2;
            boolean bl4 = azb2.bni();
            boolean bl5 = azb2.bnh();
            return bl3 || bl4 || bl5 ? Tv : null;
        });
        yA2.p(68.0f, 68.0f);
        yA2.a(Tu);
        yA2.a(new Jg(false));
        yA2.Ca().bU("transparent-icon-button-btn-icon");
        yA2.Ca().a(new Ji(4.0f));
        yA2.Ca().p(54.0f, 54.0f);
        yA2.Ca().O(7.5f);
        yA2.Ca().R(1.5f);
        yA2.Ca().nx();
        yA2.nx();
        if (bl2) {
            yA2.y(new II(LC.b("Click to Ban {0}", azb2.bnE().get().getUsername()), new String[0]));
            yA2.f(() -> db.getInstance().fI().c(new yG(azb2), true));
        }
        this.y(yA2);
        this.y((zu<?>)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START, zw.d.FORCE, zw.d.FORCE))).a(Ks.a.CENTER)).h(68.0f, 50.0f, 68.0f, 50.0f)).O(4.0f)).y((zu)((gM)((gM)new yB(this, azb2.bnE().get().getUsername()).bT("voice-text-content-style")).a(Ks.a.CENTER)).od()));
    }

    private String a(azb azb2) {
        String string = gP.uA.nz();
        if (!azb2.bnE().isPresent()) {
            LOGGER.info("No peer data for {} {}", (Object)azb2.getHandle(), (Object)azb2.bnD());
            return string;
        }
        try {
            byte[] byArray = Base64.decodeBase64((String)azb2.bnE().get().bnL());
            BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(byArray));
            if (bufferedImage != null) {
                j j2 = db.jl;
                this.Tw = string = "voice_user_icon" + azb2.bnD();
                if (!j2.isRegistered(string)) {
                    j2.e(string, bufferedImage);
                }
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load user skin head {}", (Object)azb2.toString(), (Object)exception);
        }
        return string;
    }

    @Override
    public void nQ() {
        if (this.Tw != null) {
            db.jl.mg(this.Tw);
            this.Tw = null;
        }
        super.nQ();
    }

    static /* synthetic */ Jg zi() {
        return Tt;
    }

    static /* synthetic */ Ji zj() {
        return Tu;
    }
}

