/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.Yl;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.adU;
import net.badlion.a.azW;
import net.badlion.a.azX;
import net.badlion.a.dE;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.dt;

@aBN
public class dr {
    private e vanilla = new e();
    private a graphics;
    private b insider;
    private c optifine;
    private d other;

    public dr(boolean bl2) {
        this.graphics = new a(bl2);
        this.insider = new b();
        this.optifine = new c();
        this.other = new d();
    }

    @aBN
    private class d {
        private boolean newChat;
        private boolean disableAchievements;
        private boolean spraySound;
        private boolean skippedTutorial;
        private String selectedTheme;
        private String titleMenuType;
        private String modMenuType;
        private boolean blcLite;
        private boolean vanillaEscapeMenu;

        public d() {
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            dE dE2 = db.getInstance().fu();
            this.newChat = dF2.isNewChat().booleanValue();
            this.disableAchievements = dF2.isDisableAcheievements().booleanValue();
            this.spraySound = dF2.getSpraySound().booleanValue();
            this.skippedTutorial = dE2.hq();
            this.selectedTheme = this.gk();
            this.titleMenuType = dE2.hm().name();
            this.modMenuType = dE2.hl().name();
            this.blcLite = db.eX();
            this.vanillaEscapeMenu = dF2.getLiteShowVanillaEscapeMenu().booleanValue();
        }

        private String gk() {
            String string = db.getInstance().fI().zX().HX().getName();
            if (string.equals("Dark") || string.equals("Light")) {
                return string;
            }
            return "Other";
        }
    }

    @aBN
    private class c {
        private Map<String, String> optifineOptions = new HashMap<String, String>();

        public c() {
            azX azX2;
            db db2 = db.getInstance();
            if (db2.fL() && (azX2 = db2.fK()) instanceof azW) {
                this.optifineOptions.putAll(((azW)azX2).boI());
            }
            if (db2.fN() && (azX2 = db2.fM()) instanceof azW) {
                this.optifineOptions.putAll(((azW)azX2).boI());
            }
        }
    }

    @aBN
    private class b {
        private boolean showNameTagIcon;
        private boolean showNameTagMessage;

        public b() {
            for (aCU aCU2 : db.getInstance().eY().bsc().buK()) {
                switch (aCU2.brv()) {
                    case INSIDER_NAMETAG_ICON: {
                        this.showNameTagIcon = aCU2.isActive();
                        break;
                    }
                    case INSIDER_NAMETAG_MESSAGE: {
                        this.showNameTagMessage = aCU2.isActive();
                    }
                }
            }
        }
    }

    @aBN
    private class a {
        private boolean fpsBoost;
        private boolean simpleTextShadow;
        private boolean fancyTextShadow;
        private boolean cloaks;
        private boolean cloakParticles;
        private boolean wings;
        private boolean shields;
        private boolean hats;
        private boolean emotes;
        private String cloakType;
        private boolean worldOptimization;
        private dF.b lazyChunkLoading;
        private boolean experimentalFPSBoost;
        private dF.f occlusionCulling;
        private Map<String, String> modRenderTimes;
        private boolean distantHorizonsActive;

        public a(boolean bl2) {
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            this.fpsBoost = dF2.getFpsBoost().booleanValue();
            this.simpleTextShadow = yl2.getTextModeSettings().jp().booleanValue();
            this.fancyTextShadow = yl2.getGraphicModeSettings().jp().booleanValue();
            this.cloaks = dF2.getShowCloaks().booleanValue();
            this.cloakParticles = dF2.getShowCloakParticles().booleanValue();
            this.wings = dF2.getShowWings().booleanValue();
            this.shields = dF2.getShowShield().booleanValue();
            this.hats = dF2.getShowHats().booleanValue();
            this.emotes = yl2.getEmoteSettings().getEnabled().booleanValue();
            this.cloakType = dF2.getBadlionCloakType().name();
            this.worldOptimization = dF2.getWorldOptimization().booleanValue();
            this.lazyChunkLoading = dF2.getChunkLoadingSpeed();
            this.experimentalFPSBoost = dF2.getAdvancedFpsBoost().getValue();
            this.occlusionCulling = dF2.getOcclusionCulling();
            if (bl2) {
                this.modRenderTimes = dt.go();
            }
            this.distantHorizonsActive = adU.aux();
        }
    }

    @aBN
    private class e {
        private boolean fullscreen = db.minecraft.UC();
        private int viewDistance = db.minecraft.getGameSettings().agq();
        private boolean fancyGraphics = db.minecraft.getGameSettings().agt();
        private int limitFramerate = this.gl();
        private int clouds = db.minecraft.getGameSettings().ahr();
        boolean useVbos = db.minecraft.getGameSettings().ahu();

        private int gl() {
            int n2 = db.minecraft.getGameSettings().agp();
            if (n2 <= 0) {
                return 0;
            }
            if (n2 < 30) {
                return 1;
            }
            if (n2 < 60) {
                return 2;
            }
            if (n2 < 100) {
                return 3;
            }
            if (n2 < 165) {
                return 4;
            }
            if (n2 < 260) {
                return 5;
            }
            return 6;
        }
    }
}

