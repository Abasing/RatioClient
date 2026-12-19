/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anK;
import net.badlion.a.anN;
import net.badlion.a.anO;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fK;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class aa
extends ait {
    @aBP
    private Map<String, Integer> montezumaSoulPieces = new HashMap<String, Integer>();
    private final transient DecimalFormat bJe = new DecimalFormat("#.##");
    private transient anO bJf = null;
    private final transient MutableInt[] bHL = new MutableInt[2];
    private transient boolean bJg;

    public aa() {
        super("Pet Display", "", false, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.0f, 0.5f, 364.0f, 72.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bHL.length; ++i2) {
            this.bHL[i2] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
        this.bJg = true;
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        Object object3;
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (event instanceof fC && ais2.isEnabled() && ais2.enablePetDisplay.isTrue() && asw.isOnSkyblock()) {
            int n2;
            if (this.bJg) {
                this.aUA();
            }
            object3 = ais.bhJ.aQf().orElse(null);
            if (asw.isInTheRift()) {
                object3 = this.bJf;
            }
            object2 = LC.b("No pet selected!", new Object[0]);
            if (object3 != null) {
                object2 = ((anO)object3).fH(true);
            }
            boolean bl2 = ais2.fancyFont.isTrue();
            this.aDY();
            aF.glScalef(2.0f, 2.0f, 1.0f);
            int n3 = n2 = ais2.petDisplayType == a.NAME_ONLY ? 0 : 35;
            if (ais2.petDisplayType != a.ICON_ONLY) {
                aF.glScalef(0.5f, 0.5f, 1.0f);
                this.a(this.bHL[0], (float)n2, bl2 ? 4.0f : 8.0f, (String)object2, bl2, aCN.afV);
                aF.glScalef(2.0f, 2.0f, 1.0f);
            }
            if (object3 != null) {
                if (ais2.petDisplayType != a.ICON_ONLY) {
                    object = this.bJe.format(((anO)object3).aQx().aQp() * 100.0) + "%";
                    if (((anO)object3).aQx().aQo() == 0) {
                        object = "MAX LEVEL";
                    }
                    aF.glScalef(0.5f, 0.5f, 1.0f);
                    this.a(this.bHL[1], (float)n2, 19.0f, (String)object, bl2, aCN.afV);
                    aF.glScalef(2.0f, 2.0f, 1.0f);
                }
                if (ais2.petDisplayType != a.NAME_ONLY) {
                    ((anO)object3).aQG().ifPresent(vg2 -> {
                        aF.glPushMatrix();
                        aF.glScalef(2.25f, 2.25f, 1.0f);
                        this.a((Vg)vg2, 0, 0);
                        aF.glPopMatrix();
                    });
                }
            }
            this.aDZ();
        }
        if (ais2.isEnabled() && (ais2.enablePetDisplay.isTrue() || ais2.aCZ().showFishingUtilities.isTrue()) && event instanceof fK) {
            object3 = db.minecraft.US();
            if (object3 == null) {
                return;
            }
            object2 = object3.afP();
            if (object2 == null) {
                return;
            }
            String string = WY.getTextWithoutFormattingCodes(object2.ZQ());
            if (!string.contains("Pets")) {
                String string2;
                List<String> list;
                fK fK2;
                if (string.equals("SkyBlock Menu") && asw.isInTheRift() && !(object = (fK2 = (fK)event).lB()).isEmpty() && (list = object.dB(false)).size() > 3 && (string2 = WY.getTextWithoutFormattingCodes(list.get(3))).startsWith("Found: ") && string2.endsWith("/9 Soul Pieces")) {
                    String string3 = string2.split("Found: ")[1].split("/9 Soul Pieces")[0];
                    try {
                        this.montezumaSoulPieces.put(asw.getProfileName(), Integer.parseInt(string3));
                        this.bJg = true;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                return;
            }
        }
        if (event instanceof eO && ((String)(object3 = WY.getTextWithoutFormattingCodes(((eO)event).kE().ajo()))).equals("You found Montezuma, or whatever is left of it...")) {
            object2 = this.montezumaSoulPieces.get(asw.getProfileName());
            if (object2 == null) {
                object2 = 0;
            }
            this.montezumaSoulPieces.put(asw.getProfileName(), (Integer)object2 + 1);
            this.bJg = true;
        }
        super.onEvent(event);
    }

    public void aUz() {
        this.bJg = true;
    }

    private void aUA() {
        anN anN2 = anN.ofId("FRACTURED_MONTEZUMA_SOUL").orElse(null);
        if (anN2 == null) {
            return;
        }
        this.bJg = false;
        Integer n2 = this.montezumaSoulPieces.get(asw.getProfileName());
        if (n2 == null || n2 == 0) {
            this.bJf = null;
            return;
        }
        asF asF2 = n2 >= 6 ? asF.EPIC : asF.RARE;
        this.bJf = new anO(asF2, anN2, true, anK.a(100, asF2), null, null, null, null, null);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enablePetDisplay.isTrue() && asw.isOnSkyblock() && anN.isLoaded();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enablePetDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Pet Display", new Object[0]);
    }

    public static enum a {
        BOTH(LC.cW("Name And Icon")),
        ICON_ONLY("Icon Only"),
        NAME_ONLY("Name Only");

        private final String displayName;

        private a(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}

