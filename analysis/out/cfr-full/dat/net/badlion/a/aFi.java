/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.ZR;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ajY;
import net.badlion.a.gm;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

@Deprecated
public class afi
extends Ys {
    public final transient List<String> baY;
    @aBP
    public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
    @aBP
    public MutableBoolean itemCollectionLog = new MutableBoolean(false);
    @aBP
    public MutableBoolean auctionHouse = new MutableBoolean(false);
    @aBP
    public Map<String, Set<ajY>> profileEnabledChallenges = new HashMap<String, Set<ajY>>();
    @aBP
    public Map<String, Set<String>> profileUnlockedItems = new HashMap<String, Set<String>>();
    @aBP
    public aCN jungleAxeAOEIndicatorColor = new aCN(-2147418128);
    @aBP
    private gm activateAuctionHouse = new gm(Xv.a.KEY_I, false, false, false);
    @aBP
    private Xv.a activateKey = Xv.a.KEY_I;
    @aBP
    public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
    @aBP
    public aCN defaultEnchantColor = new aCN(-11184641);
    @aBP
    public aCN globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
    @aBP
    public aCN globalColor = new aCN(this.defaultEnchantColor.Ay());

    public afi() {
        super(LC.cW("NotEnoughUpdates"), LC.cW("More useful mods for Hypixel Skyblock"), false, new Yv[0]);
        this.iconDimension = new aU(64, 86);
        this.addModCredits(new Yu(LC.cW("Created by Moulberry")).a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw").a(Yu.a.TWITTER, "https://twitter.com/moulberry"));
        this.baY = Arrays.asList("custom", "ultimate");
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setEnabled(false);
    }

    @Override
    public void reset() {
        this.jungleAxeTreecapitatorIndicator.setValue(false);
        this.itemCollectionLog.setValue(false);
        this.profileEnabledChallenges.clear();
        this.profileUnlockedItems.clear();
        this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
        this.activateAuctionHouse.reset();
        this.useCustomEnchantColors.setValue(false);
        this.defaultEnchantColor = new aCN(-11184641);
        this.globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
        this.globalColor = new aCN(this.defaultEnchantColor.Ay());
        this.refreshSettingsPage();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        return new LinkedHashMap();
    }

    public static class a
    implements ZR {
        @Override
        public JsonObject j(JsonObject jsonObject) {
            if (!jsonObject.has("notEnoughUpdates") || !jsonObject.has("skyblockAddons")) {
                return jsonObject;
            }
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("notEnoughUpdates");
            JsonObject jsonObject3 = jsonObject.getAsJsonObject("skyblockAddons");
            for (Field field : afi.class.getDeclaredFields()) {
                String string;
                if (field.getAnnotation(aBP.class) == null || !jsonObject2.has(string = field.getName())) continue;
                if (jsonObject3.has(string)) {
                    jsonObject3.remove(string);
                }
                jsonObject3.add(string, jsonObject2.get(string));
            }
            return jsonObject;
        }
    }
}

