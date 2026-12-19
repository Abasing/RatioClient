/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UT;
import net.badlion.a.UX;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.awF;
import net.badlion.a.awH;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awU {
    private static final Logger LOGGER = LogManager.getLogger(awU.class);
    public final awF gO;
    public final UP ri;
    public final Yc qA;
    public final File file;
    public final String format;
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;
    private final int minZ;
    private final int maxZ;
    private final int cli;
    private final int clj;
    private final int clk;
    private final int cll;
    private int clm;
    private int cln;
    public final int clo;
    private int clp;

    public awU(awF awF2, UP uP2, Yc yc2, File file, String string, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.gO = awF2;
        this.ri = uP2;
        this.qA = yc2;
        this.file = file;
        this.format = string;
        this.minX = n2;
        this.maxX = n3;
        this.minY = n4;
        this.maxY = n5;
        this.minZ = n6;
        this.maxZ = n7;
        this.cli = this.minX >> 4;
        this.clj = this.maxX >> 4;
        this.clk = this.minZ >> 4;
        this.cll = this.maxZ >> 4;
        this.clm = this.cli;
        this.cln = this.clk;
        this.clo = (this.clj - this.cli + 1) * (this.cll - this.clk + 1);
    }

    public void next() {
        if (!this.hasNext()) {
            return;
        }
        LOGGER.debug("Copying chunk at [{},{}] into {}", (Object)this.clm, (Object)this.cln, (Object)this.file.getName());
        this.a(this.gO, this.qA, this.clm, this.cln, this.minX, this.maxX, this.minY, this.maxY, this.minZ, this.maxZ);
        ++this.clp;
        ++this.clm;
        if (this.clm > this.clj) {
            this.clm = this.cli;
            ++this.cln;
        }
    }

    public boolean isFirst() {
        return this.clm == this.cli && this.cln == this.clk;
    }

    public boolean hasNext() {
        return this.clm <= this.clj && this.cln <= this.cll;
    }

    private void a(awF awF2, Yc yc2, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        int n10;
        int n11;
        int n12;
        int n13;
        XH xH2 = new XH();
        XH xH3 = new XH();
        int n14 = n4 < n2 << 4 ? 0 : n4 & 0xF;
        int n15 = n5 > (n2 << 4) + 15 ? 15 : n5 & 0xF;
        int n16 = n8 < n3 << 4 ? 0 : n8 & 0xF;
        int n17 = n9 > (n3 << 4) + 15 ? 15 : n9 & 0xF;
        for (n13 = n14; n13 <= n15; ++n13) {
            for (n12 = n16; n12 <= n17; ++n12) {
                for (n11 = n6; n11 <= n7; ++n11) {
                    n10 = n13 | n2 << 4;
                    int n18 = n12 | n3 << 4;
                    int n19 = n10 - n4;
                    int n20 = n11 - n6;
                    int n21 = n18 - n8;
                    xH2.Q(n10, n11, n18);
                    xH3.Q(n19, n20, n21);
                    try {
                        UT uT2;
                        XX xX2 = yc2.k(xH2);
                        XW xW2 = xX2.alW();
                        boolean bl2 = awF2.a((Xk)xH3, xX2);
                        if (!bl2 || !xW2.b(xX2) || (uT2 = yc2.l(xH2)) == null) continue;
                        try {
                            UT uT3 = awH.a(uT2, n4, n6, n8);
                            awF2.a((Xk)xH3, uT3);
                        }
                        catch (Exception exception) {
                            LOGGER.error("Error while trying to save tile entity '{}'!", (Object)uT2, (Object)exception);
                            awF2.a((Xk)xH3, db.minecraft.UW().d(UX.BEDROCK));
                        }
                        continue;
                    }
                    catch (Exception exception) {
                        LOGGER.error("Something went wrong!", (Throwable)exception);
                    }
                }
            }
        }
        n13 = n14 | n2 << 4;
        n12 = n16 | n3 << 4;
        n11 = n15 | n2 << 4;
        n10 = n17 | n3 << 4;
        List<UI> list = yc2.e(n13, n6, n12, n11 + 1, n7 + 1, n10 + 1);
        for (UI uI2 : list) {
            try {
                UI uI3 = awH.a(uI2, n4, n6, n8);
                awF2.ag(uI3);
            }
            catch (Exception exception) {
                LOGGER.error("Error while trying to save entity '{}'!", (Object)uI2, (Object)exception);
            }
        }
    }
}

