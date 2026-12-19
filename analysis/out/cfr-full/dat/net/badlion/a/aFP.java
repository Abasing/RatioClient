/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Vq;
import net.badlion.a.afH;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class afP
implements Vq.a {
    private static final Logger LOGGER = LogManager.getLogger(afP.class);
    private final String bcb;
    private final String bcc;

    public afP(String string) {
        this(string, "leave");
    }

    public afP(String string, String string2) {
        this.bcb = string;
        this.bcc = string2;
    }

    @Override
    public String getCommandName() {
        return this.bcb;
    }

    @Override
    public int abK() {
        return 0;
    }

    @Override
    public String abL() {
        return "/" + this.bcb;
    }

    @Override
    public List<String> abM() {
        return new ArrayList<String>();
    }

    @Override
    public void i(String[] stringArray) {
        afH afH2 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        if (stringArray.length == 0) {
            db.minecraft.UP().dP("/" + this.bcc);
        } else if (stringArray.length == 1) {
            try {
                int n2 = Integer.parseInt(stringArray[0]);
                db.minecraft.UP().dP("/swaplobby " + n2);
            }
            catch (Exception exception) {
                db.minecraft.UP().dP("/" + this.bcc + " " + stringArray[0]);
            }
        } else {
            try {
                int n3 = Integer.parseInt(stringArray[1]);
                db.minecraft.UP().dP("/" + this.bcc + " " + stringArray[0]);
                afH2.fW("/swaplobby " + n3);
            }
            catch (NumberFormatException numberFormatException) {
                LOGGER.error(numberFormatException.getMessage());
            }
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        afH afH2 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        boolean bl2 = afH2.axN();
        afH2.eQ(false);
        return afH2.isEnabled() && (afH2.axU().isTrue() || bl2) && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA();
    }
}

