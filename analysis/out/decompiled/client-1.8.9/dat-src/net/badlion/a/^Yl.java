package net.badlion.a;

import com.google.common.base.Supplier;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.BedwarsTweaks;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
@aBO
public class Yl {
   private static final Logger LOGGER = LogManager.getLogger(Yl.class);
   protected transient YB modProfileInfo;
   protected transient List<Yq> allMods;
   private transient Map<net.badlion.clientcommon.event.a, List<Yq>> registeredEvents;
   private final transient YI modProvider;
   private final transient List<Yq> dynamicallyEnabledMods = new ArrayList<>();
   @Deprecated
   private final List<Integer> recentColors = new ArrayList<>();
   private final LinkedList<aCN> recentModColors = new LinkedList<>();
   private final net.badlion.clientcommon.util.bn modCategories = new net.badlion.clientcommon.util.bn();
   @Deprecated
   private final net.badlion.clientcommon.util.az successNotification = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private final net.badlion.clientcommon.util.az warningNotification = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private final net.badlion.clientcommon.util.az infoNotification = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private final net.badlion.clientcommon.util.az errorNotification = new net.badlion.clientcommon.util.az(true);
   @Deprecated
   private int lastDisplayWidth;
   @Deprecated
   private int lastDisplayHeight;
   private dF betterframesConfig;
   private dG chatSettingsNew;
   private dM friendSettings;
   private dQ localPartySettings;
   private transient dV remotePartySettings;
   private eb slideoutSettings;
   private dI emoteSettings;
   private ed spraySettings;
   private dU petEmoteSettings;
   private dX schematicaSettings;
   private gb defaultModMode = gb.GRAPHICS;
   private eh textModeSettings = new eh();
   private dO graphicModeSettings = new dO();
   private MutableBoolean hideModsInF3 = new MutableBoolean(false);
   private final Set<f> boxes = new HashSet<>();
   protected net.badlion.clientcommon.mods.render.b hitboxes;
   protected aak enchantGlint;
   protected net.badlion.clientcommon.mods.render.ci scoreboard;
   protected aah blockOverlay;
   protected net.badlion.clientcommon.mods.render.a clearWater;
   protected aar perspective;
   protected net.badlion.clientcommon.mods.render.cq shinypots;
   protected net.badlion.clientcommon.mods.render.d particles;
   protected net.badlion.clientcommon.mods.render.c itemPhysic;
   protected aag antiXray;
   protected aaN autotip;
   private aaz autoGG;
   private aaL autoGL;
   protected net.badlion.clientcommon.mods.render.bc levelHead;
   private aas autoFriend;
   private afH quickPlay;
   private auq bedwarsDisplay;
   private net.badlion.clientcommon.mods.render.y bedwarsDisplayMod;
   private ais skyblockAddons;
   private net.badlion.clientcommon.mods.render.dg tntTime;
   private net.badlion.clientcommon.mods.render.aQ heightLimitBlockOverlay;
   private net.badlion.clientcommon.mods.render.w bedwarsBeds;
   private atS bedwarsTeams;
   private abf hypixelUtils;
   protected atV chooseMap;
   private atZ showUsersLeft;
   private aua showUsersRight;
   private atU cwModToggle;
   protected net.badlion.clientcommon.mods.render.e showItemPickupInfo;
   private afi notEnoughUpdates;
   private net.badlion.clientcommon.mods.render.Z coordinates;
   private atm toggleSneak;
   private atn toggleSprint;
   private atE armorStatus;
   private net.badlion.clientcommon.mods.render.bs potionStatus;
   private net.badlion.clientcommon.mods.render.cC showFPS;
   private net.badlion.clientcommon.mods.render.cz showDirection;
   private net.badlion.clientcommon.mods.render.cr showCPS;
   private net.badlion.clientcommon.mods.render.cJ showPing;
   private net.badlion.clientcommon.mods.render.cN showTps;
   private net.badlion.clientcommon.mods.render.cM showProtection;
   private net.badlion.clientcommon.mods.render.cH showItemInfo;
   private net.badlion.clientcommon.mods.render.db stopwatch;
   private net.badlion.a.ava keyStroke;
   private net.badlion.clientcommon.mods.render.aL fullbright;
   private awy saturation;
   private abS timeChanger;
   private abU weatherChanger;
   private avQ newMiniMap;
   private net.badlion.clientcommon.mods.render.aq crosshair;
   private aaV fovChanger;
   private auG itemCounter;
   private axJ waypoints;
   private net.badlion.clientcommon.mods.render.I chat;
   private aaP bossBar;
   private abW zoom;
   private net.badlion.clientcommon.mods.render.g autoText;
   private net.badlion.clientcommon.mods.render.bC reachDisplay;
   private atX showTimeIcon;
   private abO tcpNoDelay;
   private net.badlion.clientcommon.mods.render.dj timers;
   private net.badlion.a.axr music;
   private awE schematica;
   private net.badlion.clientcommon.mods.render.dh teamSpeak;
   private net.badlion.clientcommon.mods.render.be mlgCobweb;
   private abj mumbleLink;
   private agf replay;
   private afn nickHider;
   private awt motionBlur;
   private net.badlion.clientcommon.mods.render.aZ inventoryBlur;
   private net.badlion.clientcommon.mods.render.da sponsoredBy;
   private net.badlion.clientcommon.mods.render.M clock;
   private net.badlion.clientcommon.mods.render.bY resourcePackDisplay;
   private net.badlion.clientcommon.mods.render.f animations;
   private net.badlion.clientcommon.mods.render.bh memoryDisplay;
   private net.badlion.clientcommon.mods.render.W comboCounter;
   private net.badlion.clientcommon.mods.render.cn serverAddress;
   private net.badlion.clientcommon.mods.render.aX hitColor;
   private net.badlion.clientcommon.mods.render.K chunkBorders;
   private aaR clearGlass;
   private abk nameHistory;
   private net.badlion.clientcommon.mods.render.bn playerCounter;
   private abT toggleChat;
   private net.badlion.clientcommon.mods.render.D blockInfo;
   private aeO justEnoughItems;
   private net.badlion.clientcommon.mods.render.as customFonts;
   private abq packTweaks;
   private auX itemTracker;
   private atg worldEditCUI;
   private net.badlion.clientcommon.mods.render.T colorSaturation;
   private net.badlion.clientcommon.mods.render.dm uptime;
   private afa nameTags;
   private abF playerList;
   private net.badlion.clientcommon.mods.render.z blockCounter;
   private afx oofMod;
   private net.badlion.clientcommon.mods.render.cV speedometer;
   private net.badlion.clientcommon.mods.render.aw damageTint;
   private MouseStrokes mouse;
   private axb shaders;
   private aaW guiMod;
   private abo pvpInfo;
   private aeR tacticalMarkers;
   private avM lightOverlay;
   private asQ survival;
   private aaO autoWho;
   private abP teamMarker;
   private abL skinsMod;
   private atl afkDetector;
   private net.badlion.a.aza voiceMod;
   private abh itemSize;
   private asI soundsMod;
   private net.badlion.clientcommon.mods.render.aK fogCustomizer;
   private ayU serversMod;
   private BedwarsTweaks bedwarsTweaks;
   private aaU debugOverlayMod;
   private adU distantHorizons;
   private axf speedrun;

   public Yl(YI var1) {
      this.modProvider = var1;
      this.betterframesConfig = new dF();
      this.chatSettingsNew = new dG();
      this.friendSettings = new dM();
      this.slideoutSettings = new eb();
      this.emoteSettings = new dI();
      this.spraySettings = new ed();
      this.petEmoteSettings = new dU();
      this.schematicaSettings = new dX();
      this.allMods = new ArrayList<>();
      this.registeredEvents = new EnumMap<>(net.badlion.clientcommon.event.a.class);
   }

   public Yl(YI var1, String var2) {
      this(var1);
      this.modProfileInfo = new YB();
      this.modProfileInfo.k(12);
      this.modProfileInfo.l(12);
      this.modProfileInfo.a(db.getInstance().fr());
      this.modProfileInfo.eW("4.4.4");
      this.modProfileInfo.fc(YB.m(db.minecraft.getGameSettings().aho()));
      this.modProfileInfo.setName(var2);
   }

   public void setModProfileInfo(YB var1) {
      this.modProfileInfo = var1;
   }

   public YB getModProfileInfo() {
      return this.modProfileInfo;
   }

   public void registerMods() {
      this.allMods = new ArrayList<>();
      this.createMods();
      this.allMods.add(this.hitboxes);
      this.allMods.add(this.enchantGlint);
      this.allMods.add(this.blockOverlay);
      this.allMods.add(this.perspective);
      this.allMods.add(this.particles);
      this.allMods.add(this.shinypots);
      this.allMods.add(this.itemPhysic);
      this.allMods.add(this.antiXray);
      if (db.getInstance().fr().is1_8AndUp()) {
         this.allMods.add(this.levelHead);
         this.allMods.add(this.autotip);
      }

      this.allMods.add(this.armorStatus);
      this.allMods.add(this.coordinates);
      this.allMods.add(this.fullbright);
      this.allMods.add(this.keyStroke);
      this.allMods.add(this.newMiniMap);
      this.allMods.add(this.potionStatus);
      this.allMods.add(this.showCPS);
      this.allMods.add(this.showDirection);
      this.allMods.add(this.showFPS);
      this.allMods.add(this.showPing);
      this.allMods.add(this.showTps);
      this.allMods.add(this.showProtection);
      this.allMods.add(this.showItemInfo);
      this.allMods.add(this.stopwatch);
      this.allMods.add(this.toggleSneak);
      this.allMods.add(this.toggleSprint);
      this.allMods.add(this.timeChanger);
      this.allMods.add(this.weatherChanger);
      this.allMods.add(this.saturation);
      this.allMods.add(this.crosshair);
      this.allMods.add(this.fovChanger);
      this.allMods.add(this.itemCounter);
      this.allMods.add(this.waypoints);
      this.allMods.add(this.chat);
      this.allMods.add(this.bossBar);
      this.allMods.add(this.zoom);
      this.allMods.add(this.autoText);
      this.allMods.add(this.reachDisplay);
      this.allMods.add(this.showUsersLeft);
      this.allMods.add(this.showUsersRight);
      this.allMods.add(this.timers);
      this.allMods.add(this.schematica);
      this.allMods.add(this.teamSpeak);
      this.allMods.add(this.mlgCobweb);
      this.allMods.add(this.mumbleLink);
      this.allMods.add(this.replay);
      this.allMods.add(this.motionBlur);
      this.allMods.add(this.inventoryBlur);
      this.allMods.add(this.sponsoredBy);
      this.allMods.add(this.memoryDisplay);
      this.allMods.add(this.comboCounter);
      this.allMods.add(this.serverAddress);
      this.allMods.add(this.clock);
      this.allMods.add(this.resourcePackDisplay);
      this.allMods.add(this.hitColor);
      this.allMods.add(this.chunkBorders);
      this.allMods.add(this.clearGlass);
      this.allMods.add(this.nameHistory);
      this.allMods.add(this.playerCounter);
      this.allMods.add(this.blockInfo);
      this.allMods.add(this.justEnoughItems);
      this.allMods.add(this.packTweaks);
      this.allMods.add(this.itemTracker);
      this.allMods.add(this.worldEditCUI);
      this.allMods.add(this.colorSaturation);
      this.allMods.add(this.tntTime);
      this.allMods.add(this.uptime);
      this.allMods.add(db.iS);
      this.allMods.add(this.playerList);
      this.allMods.add(this.nameTags);
      this.allMods.add(this.heightLimitBlockOverlay);
      this.allMods.add(this.blockCounter);
      this.allMods.add(this.oofMod);
      this.allMods.add(this.damageTint);
      this.allMods.add(this.guiMod);
      this.allMods.add(this.mouse);
      this.allMods.add(this.lightOverlay);
      this.allMods.add(this.tacticalMarkers);
      this.allMods.add(this.scoreboard);
      this.allMods.add(this.teamMarker);
      this.allMods.add(this.skinsMod);
      this.allMods.add(this.afkDetector);
      this.allMods.add(this.voiceMod);
      this.allMods.add(this.itemSize);
      this.allMods.add(this.soundsMod);
      this.allMods.add(this.fogCustomizer);
      this.allMods.add(this.bedwarsTeams);
      this.allMods.add(this.serversMod);
      this.allMods.add(this.debugOverlayMod);
      this.allMods.add(this.speedrun);
      aBS var1 = db.getInstance().fr();
      if (var1 != aBS.v1_7) {
         this.allMods.add(this.cwModToggle);
         this.allMods.add(this.skyblockAddons);
         this.skyblockAddons.M(this.allMods);
         this.allMods.add(this.nickHider);
         this.allMods.add(this.toggleChat);
         this.allMods.add(this.autoGG);
         this.allMods.add(this.autoGL);
         this.allMods.add(this.autoFriend);
         this.allMods.add(this.hypixelUtils);
         this.allMods.add(this.quickPlay);
         this.quickPlay.M(this.allMods);
         this.allMods.add(this.bedwarsDisplay);
         this.allMods.add(this.animations);
         this.allMods.add(this.bedwarsDisplayMod);
         this.allMods.add(this.autoWho);
      }

      if (var1 == aBS.v1_7) {
         this.allMods.add(this.tcpNoDelay);
      }

      if (var1 == aBS.v1_8) {
         this.allMods.add(this.bedwarsBeds);
         this.allMods.add(this.bedwarsTweaks);
         this.allMods.add(this.pvpInfo);
      }

      this.allMods.add(this.showTimeIcon);
      this.allMods.add(this.speedometer);
      if (var1.is1_18AndUp()) {
         this.allMods.add(this.shaders);
      }

      if (var1.is1_17AndUp()) {
         this.allMods.add(this.survival);
         this.survival.M(this.allMods);
      }

      if (var1.is1_20AndUp()) {
         this.allMods.add(this.distantHorizons);
      }
   }

   public void activate() {
      Iterator var1 = this.boxes.iterator();

      while (var1.hasNext()) {
         if (var1.next() == null) {
            var1.remove();
         }
      }

      this.registeredEvents = new EnumMap<>(net.badlion.clientcommon.event.a.class);
      this.betterframesConfig.init();
      db.jI.clear();
      Yr var2 = new Yr(db.jI);
      this.friendSettings.registerKeybinds(var2);
      this.slideoutSettings.registerKeybinds(var2);
      this.emoteSettings.registerKeybinds(var2);
      this.spraySettings.registerKeybinds(var2);
      this.schematicaSettings.registerKeybinds(var2);
      this.localPartySettings.registerKeybinds(var2);
      this.petEmoteSettings.registerKeybinds(var2);
      db.getInstance().fI().registerKeybinds(var2);

      for (Yq var4 : this.allMods) {
         var4.registerKeybinds(var2);
      }

      db.jp.l(() -> {
         long var1x = System.currentTimeMillis();
         var2.anC();
         LOGGER.error("Registering keybinds took " + (System.currentTimeMillis() - var1x) + " ms");
      });
      HashSet var12 = new HashSet();

      for (Yq var5 : this.allMods) {
         if (var5 instanceof net.badlion.clientcommon.mods.render.aO) {
            var12.add((net.badlion.clientcommon.mods.render.aO)var5);
         }
      }

      for (net.badlion.clientcommon.mods.render.aO var19 : var12) {
         var19.registerChildren();
      }

      for (int var15 = 0; var15 < this.allMods.size(); var15++) {
         Yq var20 = this.allMods.get(var15);

         try {
            var20.init();
         } catch (Exception var11) {
            LOGGER.info("ERROR LOADING MOD init(): " + var20.getDisplayName() + " - " + var11.getMessage());
            LOGGER.catching(var11);
         }
      }

      for (Yq var21 : this.allMods) {
         if (var21.isEnabled() && var21 instanceof net.badlion.clientcommon.mods.render.bF) {
            net.badlion.clientcommon.mods.render.bF var6 = (net.badlion.clientcommon.mods.render.bF)var21;
            if (var6.apH()) {
               Object var7 = var6.mz();
               if (var7 instanceof i) {
                  var7 = ((i)var7).getParent();
               }

               if (var7 != null) {
                  this.registerBox((f)var7);
               }
            }
         }
      }

      this.sortMods();
      ListIterator var17 = this.modProfileInfo.anF().listIterator();

      while (var17.hasNext()) {
         String var22 = (String)var17.next();
         if (var22.equals("PvE")) {
            var17.set("PVE");
         } else if (var22.equals("PvP")) {
            var17.set("PVP");
         } else {
            boolean var24 = false;
            YK[] var26 = YK.class.getEnumConstants();
            int var8 = var26.length;
            int var9 = 0;

            while (true) {
               if (var9 < var8) {
                  YK var10 = var26[var9];
                  if (!var10.getInternalName().equals(var22)) {
                     var9++;
                     continue;
                  }

                  var24 = true;
               }

               if (!var24) {
                  var17.remove();
               }
               break;
            }
         }
      }

      if (db.getInstance().getModProfileManager().aoi() != null) {
         for (Entry var23 : db.getInstance().getModProfileManager().aoi().entrySet()) {
            for (Yq var27 : this.allMods) {
               if (var27.getName().equals(var23.getKey())) {
                  var27.handleDisallowedMods((aGE)var23.getValue());
               }
            }
         }
      }

      db.getInstance().getModProfileManager().aog();
      if (!this.getBetterframesConfig().getWorldOptimization().booleanValue()) {
         db.minecraft.getGameSettings().ef(true);
      }

      net.badlion.clientcommon.util.bs.hB(this.getBetterframesConfig().getUseRawInput().isTrue());
   }

   public void deactivate() {
      for (Yq var2 : this.allMods) {
         var2.clearEvents();
      }

      this.registeredEvents.clear();
      net.badlion.clientcommon.util.bs.hB(false);
   }

   public void registerEvent(Yq var1, net.badlion.clientcommon.event.a var2) {
      Object var3 = this.registeredEvents.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         this.registeredEvents.put(var2, (List<Yq>)var3);
      }

      if (!var3.contains(var1)) {
         var3.add(var1);
      }
   }

   public void unregisterEvent(Yq var1, net.badlion.clientcommon.event.a var2) {
      List var3 = this.registeredEvents.get(var2);
      if (var3 != null) {
         var3.remove(var1);
      }
   }

   public void registerMod(Yq var1) {
      if (!this.allMods.contains(var1)) {
         this.allMods.add(var1);
      }
   }

   public void resetForcableValues() {
      db.getInstance().getModProfileManager().aoj().clear();

      for (Yq var2 : db.getInstance().getActiveModProfile().getAllMods()) {
         var2.setForceDisabled(false);
         var2.resetModServerSettings();

         for (Field var6 : var2.getClass().getDeclaredFields()) {
            try {
               var6.setAccessible(true);
               Object var7 = var6.get(var2);
               if (var7 instanceof net.badlion.clientcommon.util.az) {
                  net.badlion.clientcommon.util.az var8 = (net.badlion.clientcommon.util.az)var7;
                  if (var8.getForceReason() == null) {
                     var8.Z(null);
                  }
               }
            } catch (IllegalAccessException var9) {
               var9.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Yl)) {
         return false;
      } else {
         Yl var2 = (Yl)var1;
         return this.modProfileInfo.getName().equalsIgnoreCase(var2.getModProfileInfo().getName());
      }
   }

   public void sortMods() {
      Collections.sort(this.allMods, new Ym(this));
   }

   public void postTick() {
      this.checkDynamicallyEnabledMods();
   }

   private void checkDynamicallyEnabledMods() {
      for (Yq var2 : this.dynamicallyEnabledMods) {
         boolean var3 = var2.isCurrentlyEnabled();
         boolean var4 = var2.isEnabled();
         if (var3 != var4) {
            var2.setEnabled(var4);
         }
      }
   }

   @aBP
   public void passEvent(Event var1) {
      if (var1 instanceof fy) {
         fy var2 = (fy)var1;
         if (var2.kw().equals(db.minecraft.Vj())) {
            List var3 = db.minecraft.kA() != null ? db.minecraft.kA().getEntities() : null;
            if (var3 != null) {
               for (UI var5 : var3) {
                  if (var5.XG() != null) {
                     var5.XG().invalidate();
                  }
               }
            }
         } else {
            MC var34 = var2.kw().XG();
            if (var34 != null) {
               var34.invalidate();
            }
         }
      }

      boolean var33 = dt.isEnabled();
      if (var33) {
         dt.w("event-" + var1.getEventType().getDescriptor());
      }

      try {
         if (var1 instanceof eV) {
            eV var35 = (eV)var1;
            afR var42 = db.getInstance().fC();
            if (var42.ayv()) {
               String var47 = var42.ayt().azd();
               if (!var47.equals("") && var47.equals(var35.kw().WI().toString())) {
                  var42.wr().q(var35.kw());
                  var42.ayt().ga("");
               }
            }
         }

         if (var1 instanceof eR) {
            if (db.minecraft.UP() != null && db.minecraft.UP().Xs() > 0.0F) {
               int var37 = Math.abs(((int)db.minecraft.UP().lO() >> 4) - ((eR)var1).getX());
               int var44 = Math.abs(((int)db.minecraft.UP().lQ() >> 4) - ((eR)var1).getZ());
               int var49 = Math.min(256, Math.max(var37, var44));
               if (net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE == -1 || var49 < net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE) {
                  net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE = var49;
               }
            }
         } else if (var1 instanceof eQ) {
            int var36 = Math.abs(((int)db.minecraft.UP().lO() >> 4) - ((eQ)var1).getX());
            int var43 = Math.abs(((int)db.minecraft.UP().lQ() >> 4) - ((eQ)var1).getZ());
            int var48 = Math.min(256, Math.max(var36, var43));
            net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE = Math.max(net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE, var48);
         }

         if (var1 instanceof fZ) {
            net.badlion.clientcommon.hooks.m.apd = true;
         }

         if (var1 instanceof fC) {
            eh var38 = this.textModeSettings;
            var38.jJ().awq();
            var38.jj().awq();
            var38.jQ().awq();
            var38.jK().awq();
            var38.jN().awq();
            var38.jM().awq();
            var38.jL().awq();
            dO var45 = this.graphicModeSettings;
            var45.jg().awq();
            var45.ji().awq();
            var45.jj().awq();
            if (db.getInstance().fD().shouldRender()) {
               db.getInstance().fD().render();
            }

            net.badlion.clientcommon.util.aF.setupNormalMatrixForHud();
         }

         if (var1 instanceof fI || var1 instanceof fJ || var1 instanceof fM) {
            this.resetForcableValues();
            db.jD.anD();
         }

         if (var1 instanceof fJ) {
            db.getInstance().fl().Rx().Ro();
            db.getInstance().eZ().cO(((fJ)var1).getServerName());
         }

         if (var1 instanceof fI) {
            db.getInstance().fl().Rx().Rp();
            db.getInstance().eZ().cO("");
         }

         if (var1 instanceof fY) {
            net.badlion.clientcommon.hooks.m.KX();
            db.getInstance().eY().hf(false);
            ais.bhn.cX(db.minecraft.UR().ake());
         }

         if (var1 instanceof fZ) {
            net.badlion.clientcommon.hooks.m.KY();
         }

         if (var1 instanceof fD) {
            KE.apo = -1;
         }

         if (var1 instanceof fr) {
            if (db.minecraft.Vo() != 0) {
               db.jK.Mf();
            }

            KE.Le();
         }

         if (db.getInstance().fI() != null) {
            if (var1 instanceof fY) {
               db.getInstance().eY().bsE().bwA();
            }

            if (db.getInstance().fC().ayv() && this.replay != null) {
               this.replay.onEvent(var1);
               return;
            }

            if (var1 instanceof eS) {
               eS var39 = (eS)var1;
               if (var39.kI() == 0 && db.getInstance().eY().bsE().bwC()) {
                  var39.setCancelled(true);
                  return;
               }
            }

            if (var1 instanceof net.badlion.a.fp) {
               net.badlion.a.fp var40 = (net.badlion.a.fp)var1;
               if (var40.isPressed() && var40.kO() == db.jG.j(Xv.a.KEY_ESCAPE) && db.getInstance().eY().bsE().bwD()) {
                  var1.setCancelled(true);
                  return;
               }
            }

            if (var1 instanceof fM || var1 instanceof fJ || var1 instanceof fI || var1 instanceof fo && ((fo)var1).kw().lb()) {
               db.getInstance().eY().bsE().a(null);
               net.badlion.clientcommon.util.by.update();
               if (!(var1 instanceof fI)) {
                  this.getNewMiniMap().bjz();
               }
            }

            if (var1 instanceof fj) {
               db.getInstance().fl().Ry().a((fj)var1);
            }

            if (var1 instanceof eO && db.getInstance().fl().Ry().Rr()) {
               db.getInstance().fl().Ry().dn(((eO)var1).kE().ajq());
            }

            List var41 = this.registeredEvents.get(var1.getEventType());
            if (var41 != null) {
               if (var1 instanceof fC) {
                  net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
               }

               try {
                  int var46 = 0;

                  for (int var51 = var41.size(); var46 < var51; var46++) {
                     Yq var52 = (Yq)var41.get(var46);
                     if (!var52.isForceDisabled()) {
                        if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME
                           && db.minecraft.getGameSettings().ahg()
                           && var52.doesSupportDisableInF3()) {
                           boolean var53;
                           if (db.eX()) {
                              var53 = this.betterframesConfig.getLiteHideInF3().booleanValue();
                           } else {
                              var53 = var52.getDisableInF3().isSet()
                                 ? var52.getDisableInF3().booleanValue()
                                 : db.getInstance().getWrapper().getActiveModProfile().getHideModsInF3().booleanValue();
                           }

                           if (var53) {
                              continue;
                           }
                        }

                        if (var33) {
                           dt.w("mod-" + var52.getDescriptor());
                        }

                        net.badlion.clientcommon.mods.render.bF var54 = var52 instanceof net.badlion.clientcommon.mods.render.bF
                           ? (net.badlion.clientcommon.mods.render.bF)var52
                           : null;
                        boolean var8 = var54 != null
                           && (
                              var54.aSv() == gb.GRAPHICS && var54.getGraphicModeSettings().jq().isTrue()
                                 || var54.aSv() == gb.TEXT && var54.getTextModeSettings().jq().isTrue()
                           );
                        boolean var9 = db.minecraft.UO().ace();

                        try {
                           db.minecraft.UO().dF(var8);

                           for (aiG.a var13 : aiG.a.VALUES) {
                              var52.onEvent(var1, var13);
                           }
                        } finally {
                           db.minecraft.UO().dF(var9);
                        }

                        if (var33) {
                           dt.x("mod-" + var52.getDescriptor());
                        }
                     }
                  }
               } catch (ConcurrentModificationException var30) {
                  ArrayList var50 = new ArrayList();

                  for (Yq var7 : var41) {
                     var50.add(var7.getName());
                  }

                  db.jZ = "Error looping registered events \nType: " + var1.getEventType().name() + " \nRegistered Mods: " + StringUtils.join(var50, ", ");
                  throw var30;
               } finally {
                  if (var1 instanceof fC) {
                     net.badlion.clientcommon.util.h.cCx = false;
                  }
               }
            }
         }

         if (var1 instanceof fC) {
            db.iW.aea();
            db.iW.adZ();
            db.iW.o(770, 771, 1, 0);
            db.iW.adS();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      } finally {
         if (var33) {
            dt.x("event-" + var1.getEventType().getDescriptor());
         }
      }
   }

   public Yq getModFromName(String var1) {
      for (Yq var3 : this.allMods) {
         if (var3.getName().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public Yq getModFromBox(f var1) {
      for (Yq var3 : this.allMods) {
         if (var3 instanceof aiJ && ((aiJ)var3).getBoxId().equalsIgnoreCase(var1.getIdentifier())) {
            return var3;
         }

         if (var3 instanceof net.badlion.clientcommon.mods.render.aO
            && ((net.badlion.clientcommon.mods.render.aO)var3).getBoxId().equalsIgnoreCase(var1.getIdentifier())) {
            return var3;
         }
      }

      return null;
   }

   public Yq getModFromNameExact(String var1) {
      for (Yq var3 : this.allMods) {
         if (var3.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public f getBoxForName(String var1) {
      for (f var3 : this.boxes) {
         f var4 = var3.matchesIdentifier(var1);
         if (var4 != null) {
            LOGGER.debug("Box found for " + var1);
            return var4;
         }
      }

      LOGGER.debug("No Box found for " + var1);
      return null;
   }

   public f getBoxForMod(net.badlion.clientcommon.mods.render.bF var1) {
      return this.getBoxForName(var1.getBoxId());
   }

   public void registerBox(f var1) {
      if (var1.getIdentifier() != null || var1 instanceof h) {
         if (!(var1 instanceof i)) {
            this.addBox(var1);
            db.getInstance().getModProfileManager().aon().a(var1);
         }
      }
   }

   public void unregisterBox(f var1) {
      db.getInstance().getModProfileManager().aon().b(var1);
   }

   public boolean isBoxRegistered(f var1) {
      return db.getInstance().getModProfileManager().aon().cr().contains(var1);
   }

   public void addBox(f var1) {
      this.boxes.add(var1);
   }

   public void removeBox(f var1) {
      this.boxes.remove(var1);
   }

   public void clearBoxes() {
      this.boxes.clear();
   }

   public List<f> getBoxes() {
      return new ArrayList<>(this.boxes);
   }

   @Deprecated
   public int getLastDisplayWidth() {
      return this.lastDisplayWidth;
   }

   @Deprecated
   public int getLastDisplayHeight() {
      return this.lastDisplayHeight;
   }

   public avQ getNewMiniMap() {
      return this.newMiniMap;
   }

   public net.badlion.clientcommon.mods.render.Z getCoordinates() {
      return this.coordinates;
   }

   public atE getArmorStatus() {
      return this.armorStatus;
   }

   public net.badlion.clientcommon.mods.render.bs getPotionStatus() {
      return this.potionStatus;
   }

   public net.badlion.clientcommon.mods.render.cC getShowFPS() {
      return this.showFPS;
   }

   public net.badlion.clientcommon.mods.render.cr getShowCPS() {
      return this.showCPS;
   }

   @aBP
   public net.badlion.clientcommon.mods.render.aL getFullbright() {
      return this.fullbright;
   }

   public abS getTimeChanger() {
      return this.timeChanger;
   }

   public abU getWeatherChanger() {
      return this.weatherChanger;
   }

   public List<Yq> getAllMods() {
      return this.allMods;
   }

   public net.badlion.clientcommon.mods.render.cJ getShowPing() {
      return this.showPing;
   }

   public net.badlion.clientcommon.mods.render.cN getShowTps() {
      return this.showTps;
   }

   public net.badlion.clientcommon.mods.render.cM getShowProtection() {
      return this.showProtection;
   }

   @aBP
   public dF getBetterframesConfig() {
      return this.betterframesConfig;
   }

   public dG getChatSettings() {
      return this.chatSettingsNew;
   }

   public awy getSaturation() {
      return this.saturation;
   }

   public net.badlion.clientcommon.mods.render.aq getCrosshair() {
      return this.crosshair;
   }

   public aaV getFovChanger() {
      return this.fovChanger;
   }

   public auG getItemCounter() {
      return this.itemCounter;
   }

   public axJ getWaypoints() {
      return this.waypoints;
   }

   public dM getFriendSettings() {
      return this.friendSettings;
   }

   public dQ getLocalPartySettings() {
      return this.localPartySettings;
   }

   public dV getRemotePartySettings() {
      return this.remotePartySettings;
   }

   public dI getEmoteSettings() {
      return this.emoteSettings;
   }

   public ed getSpraySettings() {
      return this.spraySettings;
   }

   public net.badlion.clientcommon.mods.render.I getChat() {
      return this.chat;
   }

   public aaP getBossBar() {
      return this.bossBar;
   }

   public abW getZoom() {
      return this.zoom;
   }

   public net.badlion.clientcommon.mods.render.g getAutoText() {
      return this.autoText;
   }

   public eb getSlideoutSettings() {
      return this.slideoutSettings;
   }

   public dX getSchematicaSettings() {
      return this.schematicaSettings;
   }

   public LinkedList<aCN> getRecentModColors() {
      return this.recentModColors;
   }

   public atU getCWModToggle() {
      return this.cwModToggle;
   }

   public atY getShowUsersLeft() {
      return this.showUsersLeft;
   }

   public atY getShowUsersRight() {
      return this.showUsersRight;
   }

   public atX getShowTimeIcon() {
      return this.showTimeIcon;
   }

   public abO getTcpNoDelay() {
      return this.tcpNoDelay;
   }

   public net.badlion.a.axr getMusic() {
      return this.music;
   }

   public net.badlion.clientcommon.mods.render.b getHitboxes() {
      return this.hitboxes;
   }

   public aak getEnchantGlint() {
      return this.enchantGlint;
   }

   public net.badlion.clientcommon.mods.render.ci getScoreboard() {
      return this.scoreboard;
   }

   public aah getBlockOverlay() {
      return this.blockOverlay;
   }

   public net.badlion.clientcommon.mods.render.a getClearWater() {
      return this.clearWater;
   }

   public aar getPerspective() {
      return this.perspective;
   }

   public net.badlion.clientcommon.mods.render.cq getShinypots() {
      return this.shinypots;
   }

   public net.badlion.clientcommon.mods.render.c getItemPhysic() {
      return this.itemPhysic;
   }

   public avM getLightOverlay() {
      return this.lightOverlay;
   }

   public net.badlion.clientcommon.mods.render.w getBedColorChanger() {
      return this.bedwarsBeds;
   }

   public atV getChooseMap() {
      return this.chooseMap;
   }

   public net.badlion.clientcommon.mods.render.dj getTimers() {
      return this.timers;
   }

   public awE getSchematica() {
      return this.schematica;
   }

   public net.badlion.clientcommon.mods.render.dh getTeamSpeak() {
      return this.teamSpeak;
   }

   public net.badlion.clientcommon.mods.render.be getMlgCobweb() {
      return this.mlgCobweb;
   }

   public abj getMumbleLink() {
      return this.mumbleLink;
   }

   public agf getReplay() {
      return this.replay;
   }

   public ais getSkyblockAddons() {
      return this.skyblockAddons;
   }

   public afn getNickHider() {
      return this.nickHider;
   }

   public awt getMotionBlur() {
      return this.motionBlur;
   }

   public net.badlion.clientcommon.mods.render.aZ getInventoryBlur() {
      return this.inventoryBlur;
   }

   public aaN getAutotip() {
      return this.autotip;
   }

   public net.badlion.clientcommon.mods.render.bc getLevelHead() {
      return this.levelHead;
   }

   public net.badlion.clientcommon.mods.render.f getAnimations() {
      return this.animations;
   }

   public net.badlion.clientcommon.mods.render.M getClock() {
      return this.clock;
   }

   public net.badlion.clientcommon.mods.render.aX getHitColor() {
      return this.hitColor;
   }

   public net.badlion.clientcommon.mods.render.K getChunkBorders() {
      return this.chunkBorders;
   }

   public aaR getClearGlass() {
      return this.clearGlass;
   }

   public net.badlion.a.ava getKeyStroke() {
      return this.keyStroke;
   }

   public aeO getJustEnoughItems() {
      return this.justEnoughItems;
   }

   public net.badlion.clientcommon.mods.render.as getCustomFonts() {
      return this.customFonts;
   }

   public gb getDefaultModMode() {
      return this.defaultModMode;
   }

   public void setDefaultModMode(gb var1) {
      this.defaultModMode = var1;
   }

   public eh getTextModeSettings() {
      return this.textModeSettings;
   }

   public dO getGraphicModeSettings() {
      return this.graphicModeSettings;
   }

   public MutableBoolean getHideModsInF3() {
      return this.hideModsInF3;
   }

   public net.badlion.clientcommon.mods.render.bn getPlayerCounter() {
      return this.playerCounter;
   }

   public net.badlion.clientcommon.util.bn getModCategories() {
      return this.modCategories;
   }

   public abq getPackTweaks() {
      return this.packTweaks;
   }

   public void addDynamicallyEnabledMod(Yq var1) {
      this.dynamicallyEnabledMods.add(var1);
   }

   public afH getQuickPlay() {
      return this.quickPlay;
   }

   public net.badlion.clientcommon.mods.render.d getParticles() {
      return this.particles;
   }

   public auX getItemTracker() {
      return this.itemTracker;
   }

   public atg getWorldEditCUI() {
      return this.worldEditCUI;
   }

   public net.badlion.clientcommon.mods.render.T getColorSaturation() {
      return this.colorSaturation;
   }

   public aKv getHypixelDetector() {
      return db.iS;
   }

   public abF getPlayerList() {
      return this.playerList;
   }

   public afa getNameTags() {
      return this.nameTags;
   }

   public net.badlion.clientcommon.mods.render.aQ getHeightLimitBlockOverlay() {
      return this.heightLimitBlockOverlay;
   }

   public net.badlion.clientcommon.mods.render.z getBlockCounter() {
      return this.blockCounter;
   }

   public afx getOofMod() {
      return this.oofMod;
   }

   public MouseStrokes getMouseStrokes() {
      return this.mouse;
   }

   public net.badlion.clientcommon.mods.render.dg getTntTime() {
      return this.tntTime;
   }

   public axb getShaders() {
      return this.shaders;
   }

   public aaW getGuiMod() {
      return this.guiMod;
   }

   public abo getPvpInfo() {
      return this.pvpInfo;
   }

   public aeR getTacticalMarkers() {
      return this.tacticalMarkers;
   }

   public asQ getSurvival() {
      return this.survival;
   }

   public atn getToggleSprint() {
      return this.toggleSprint;
   }

   public atm getToggleSneak() {
      return this.toggleSneak;
   }

   public abP getTeamMarker() {
      return this.teamMarker;
   }

   public abL getSkinsMod() {
      return this.skinsMod;
   }

   public net.badlion.a.aza getVoiceMod() {
      return this.voiceMod;
   }

   public abh getItemSize() {
      return this.itemSize;
   }

   public asI getSoundsMod() {
      return this.soundsMod;
   }

   public net.badlion.clientcommon.mods.render.aK getFogCustomizer() {
      return this.fogCustomizer;
   }

   public atS getBedwarsTeams() {
      return this.bedwarsTeams;
   }

   public adU getDistantHorizons() {
      return this.distantHorizons;
   }

   public void setRemotePartySettings(dV var1) {
      this.remotePartySettings = var1;
   }

   public void forceAdd(Yq var1) {
      if (!this.allMods.contains(var1)) {
         this.allMods.add(var1);
      }
   }

   public void forceRemove(Yq var1) {
      this.allMods.remove(var1);

      for (List var3 : this.registeredEvents.values()) {
         var3.remove(var1);
      }
   }

   protected void createMods() {
      if (this.armorStatus == null) {
         this.armorStatus = new atE();
      }

      if (this.coordinates == null) {
         this.coordinates = new net.badlion.clientcommon.mods.render.Z();
      }

      if (this.fullbright == null) {
         this.fullbright = new net.badlion.clientcommon.mods.render.aL();
      }

      if (this.keyStroke == null) {
         this.keyStroke = new net.badlion.a.ava();
      }

      if (this.newMiniMap == null) {
         this.newMiniMap = new avQ();
      }

      if (this.potionStatus == null) {
         this.potionStatus = new net.badlion.clientcommon.mods.render.bs();
      }

      if (this.showCPS == null) {
         this.showCPS = new net.badlion.clientcommon.mods.render.cr();
      }

      if (this.showDirection == null) {
         this.showDirection = new net.badlion.clientcommon.mods.render.cz();
      }

      if (this.showFPS == null) {
         this.showFPS = new net.badlion.clientcommon.mods.render.cC();
      }

      if (this.showPing == null) {
         this.showPing = new net.badlion.clientcommon.mods.render.cJ();
      }

      if (this.showTps == null) {
         this.showTps = new net.badlion.clientcommon.mods.render.cN();
      }

      if (this.showProtection == null) {
         this.showProtection = new net.badlion.clientcommon.mods.render.cM();
      }

      if (this.showItemInfo == null) {
         this.showItemInfo = new net.badlion.clientcommon.mods.render.cH();
      }

      if (this.stopwatch == null) {
         this.stopwatch = new net.badlion.clientcommon.mods.render.db();
      }

      if (this.toggleSneak == null) {
         this.toggleSneak = new atm();
      }

      if (this.toggleSprint == null) {
         this.toggleSprint = new atn();
      }

      if (this.timeChanger == null) {
         this.timeChanger = new abS();
      }

      if (this.weatherChanger == null) {
         this.weatherChanger = new abU();
      }

      if (this.saturation == null) {
         this.saturation = new awy();
      }

      if (this.crosshair == null) {
         this.crosshair = new net.badlion.clientcommon.mods.render.aq();
      }

      if (this.fovChanger == null) {
         this.fovChanger = new aaV();
      }

      if (this.itemCounter == null) {
         this.itemCounter = new auG();
      }

      if (this.waypoints == null) {
         this.waypoints = new axJ();
      }

      if (this.chatSettingsNew == null) {
         this.chatSettingsNew = new dG();
      }

      if (this.friendSettings == null) {
         this.friendSettings = new dM();
      }

      if (this.localPartySettings == null) {
         this.localPartySettings = new dQ();
      }

      if (this.remotePartySettings == null) {
         this.remotePartySettings = new dV();
      }

      if (this.emoteSettings == null) {
         this.emoteSettings = new dI();
      }

      if (this.spraySettings == null) {
         this.spraySettings = new ed();
      }

      if (this.petEmoteSettings == null) {
         this.petEmoteSettings = new dU();
      }

      if (this.chat == null) {
         this.chat = new net.badlion.clientcommon.mods.render.I();
      }

      if (this.bossBar == null) {
         this.bossBar = new aaP();
      }

      if (this.zoom == null) {
         this.zoom = new abW();
      }

      if (this.autoText == null) {
         this.autoText = new net.badlion.clientcommon.mods.render.g();
      }

      if (this.autoGG == null) {
         this.autoGG = new aaz();
      }

      if (this.autoGL == null) {
         this.autoGL = new aaL();
      }

      if (this.reachDisplay == null) {
         this.reachDisplay = new net.badlion.clientcommon.mods.render.bC();
      }

      if (this.slideoutSettings == null) {
         this.slideoutSettings = new eb();
      }

      if (this.schematicaSettings == null) {
         this.schematicaSettings = new dX();
      }

      if (this.showUsersLeft == null) {
         this.showUsersLeft = new atZ();
      }

      if (this.showUsersRight == null) {
         this.showUsersRight = new aua();
      }

      if (this.cwModToggle == null) {
         this.cwModToggle = new atU();
      }

      if (this.showTimeIcon == null) {
         this.showTimeIcon = new atX();
      }

      if (this.tcpNoDelay == null) {
         this.tcpNoDelay = new abO();
      }

      if (this.timers == null) {
         this.timers = new net.badlion.clientcommon.mods.render.dj();
      }

      if (this.music == null) {
         this.music = new net.badlion.a.axr();
      }

      if (this.schematica == null) {
         this.schematica = new awE();
      }

      if (this.teamSpeak == null) {
         this.teamSpeak = new net.badlion.clientcommon.mods.render.dh();
      }

      if (this.mlgCobweb == null) {
         this.mlgCobweb = new net.badlion.clientcommon.mods.render.be();
      }

      if (this.mumbleLink == null) {
         this.mumbleLink = new abj();
      }

      if (this.replay == null) {
         this.replay = new agf();
      }

      if (this.skyblockAddons == null) {
         this.skyblockAddons = new ais();
      }

      if (this.nickHider == null) {
         this.nickHider = new afn();
      }

      if (this.motionBlur == null) {
         this.motionBlur = new awt();
      }

      if (this.inventoryBlur == null) {
         this.inventoryBlur = new net.badlion.clientcommon.mods.render.aZ();
      }

      if (this.sponsoredBy == null) {
         this.sponsoredBy = new net.badlion.clientcommon.mods.render.da();
      }

      if (this.clock == null) {
         this.clock = new net.badlion.clientcommon.mods.render.M();
      }

      if (this.memoryDisplay == null) {
         this.memoryDisplay = new net.badlion.clientcommon.mods.render.bh();
      }

      if (this.comboCounter == null) {
         this.comboCounter = new net.badlion.clientcommon.mods.render.W();
      }

      if (this.serverAddress == null) {
         this.serverAddress = new net.badlion.clientcommon.mods.render.cn();
      }

      if (this.resourcePackDisplay == null) {
         this.resourcePackDisplay = new net.badlion.clientcommon.mods.render.bY();
      }

      if (this.animations == null) {
         this.animations = new net.badlion.clientcommon.mods.render.f();
      }

      if (this.hitColor == null) {
         this.hitColor = new net.badlion.clientcommon.mods.render.aX();
      }

      if (this.chunkBorders == null) {
         this.chunkBorders = new net.badlion.clientcommon.mods.render.K();
      }

      if (this.autoFriend == null) {
         this.autoFriend = new aas();
      }

      if (this.nameHistory == null) {
         this.nameHistory = new abk();
      }

      if (this.clearGlass == null) {
         this.clearGlass = new aaR();
      }

      if (this.playerCounter == null) {
         this.playerCounter = new net.badlion.clientcommon.mods.render.bn();
      }

      if (this.toggleChat == null) {
         this.toggleChat = new abT();
      }

      if (this.blockInfo == null) {
         this.blockInfo = new net.badlion.clientcommon.mods.render.D();
      }

      if (this.justEnoughItems == null) {
         this.justEnoughItems = new aeO();
      }

      if (this.customFonts == null) {
         this.customFonts = new net.badlion.clientcommon.mods.render.as();
      }

      if (this.packTweaks == null) {
         this.packTweaks = new abq();
      }

      if (this.quickPlay == null) {
         this.quickPlay = new afH();
      }

      if (this.itemTracker == null) {
         this.itemTracker = new auX();
      }

      if (this.worldEditCUI == null) {
         this.worldEditCUI = new atg();
      }

      if (this.colorSaturation == null) {
         this.colorSaturation = new net.badlion.clientcommon.mods.render.T();
      }

      if (this.tntTime == null) {
         this.tntTime = new net.badlion.clientcommon.mods.render.dg();
      }

      if (this.uptime == null) {
         this.uptime = new net.badlion.clientcommon.mods.render.dm();
      }

      if (this.bedwarsBeds == null) {
         this.bedwarsBeds = new net.badlion.clientcommon.mods.render.w();
      }

      if (this.nameTags == null) {
         this.nameTags = new afa();
      }

      if (this.bedwarsDisplay == null) {
         this.bedwarsDisplay = new auq();
      }

      if (this.playerList == null) {
         this.playerList = new abF();
      }

      if (this.heightLimitBlockOverlay == null) {
         this.heightLimitBlockOverlay = new net.badlion.clientcommon.mods.render.aQ();
      }

      if (this.blockCounter == null) {
         this.blockCounter = new net.badlion.clientcommon.mods.render.z();
      }

      if (this.oofMod == null) {
         this.oofMod = new afx();
      }

      if (this.speedometer == null) {
         this.speedometer = new net.badlion.clientcommon.mods.render.cV();
      }

      if (this.damageTint == null) {
         this.damageTint = new net.badlion.clientcommon.mods.render.aw();
      }

      if (this.mouse == null) {
         this.mouse = new MouseStrokes();
      }

      if (this.shaders == null) {
         this.shaders = new axb();
      }

      if (this.bedwarsDisplayMod == null) {
         this.bedwarsDisplayMod = new net.badlion.clientcommon.mods.render.y();
      }

      if (this.guiMod == null) {
         this.guiMod = new aaW();
      }

      if (this.pvpInfo == null) {
         this.pvpInfo = new abo();
      }

      if (this.tacticalMarkers == null) {
         this.tacticalMarkers = new aeR();
      }

      if (this.lightOverlay == null) {
         this.lightOverlay = new avM();
      }

      if (this.scoreboard == null) {
         this.scoreboard = new net.badlion.clientcommon.mods.render.ci();
      }

      if (this.survival == null) {
         this.survival = new asQ();
      }

      if (this.autoWho == null) {
         this.autoWho = new aaO();
      }

      if (this.teamMarker == null) {
         this.teamMarker = new abP();
      }

      if (this.skinsMod == null) {
         this.skinsMod = new abL();
      }

      if (this.afkDetector == null) {
         this.afkDetector = new atl();
      }

      if (this.levelHead == null) {
         this.levelHead = new net.badlion.clientcommon.mods.render.bc();
      }

      if (this.autotip == null) {
         this.autotip = new aaN();
      }

      if (this.voiceMod == null) {
         this.voiceMod = new net.badlion.a.aza();
      }

      if (this.itemSize == null) {
         this.itemSize = new abh();
      }

      if (this.soundsMod == null) {
         this.soundsMod = new asI();
      }

      if (this.fogCustomizer == null) {
         this.fogCustomizer = new net.badlion.clientcommon.mods.render.aK();
      }

      if (this.serversMod == null) {
         this.serversMod = new ayU();
      }

      if (this.bedwarsTeams == null) {
         this.bedwarsTeams = new atS();
      }

      if (this.shinypots == null) {
         this.shinypots = new net.badlion.clientcommon.mods.render.cq();
      }

      if (this.distantHorizons == null) {
         this.distantHorizons = new adU();
      }

      YI var1 = this.modProvider;
      if (this.hitboxes == null) {
         this.hitboxes = var1.dh();
      }

      if (this.enchantGlint == null) {
         this.enchantGlint = var1.di();
      }

      if (this.blockOverlay == null) {
         this.blockOverlay = var1.dj();
      }

      if (this.clearWater == null) {
         this.clearWater = var1.dk();
      }

      if (this.perspective == null) {
         this.perspective = var1.dl();
      }

      if (this.particles == null) {
         this.particles = var1.dm();
      }

      if (this.particles == null) {
         this.particles = var1.dm();
      }

      if (this.itemPhysic == null) {
         this.itemPhysic = var1.dn();
      }

      if (this.antiXray == null) {
         this.antiXray = var1.do();
      }

      if (this.chooseMap == null) {
         Supplier var2 = var1.dp();
         if (var2 != null) {
            this.chooseMap = (atV)var2.get();
         }
      }

      if (this.bedwarsTweaks == null) {
         this.bedwarsTweaks = new BedwarsTweaks();
      }

      if (this.hypixelUtils == null) {
         this.hypixelUtils = new abf();
      }

      if (this.debugOverlayMod == null) {
         this.debugOverlayMod = new aaU();
      }

      if (this.speedrun == null) {
         this.speedrun = new axf();
      }
   }

   public atl getAFKDetector() {
      return this.afkDetector;
   }

   public dU getPetEmoteSettings() {
      return this.petEmoteSettings;
   }

   public BedwarsTweaks getBedwarsUI() {
      return this.bedwarsTweaks;
   }

   public aaU getDebugOverlayMod() {
      return this.debugOverlayMod;
   }

   public net.badlion.clientcommon.mods.render.bC getReachDisplay() {
      return this.reachDisplay;
   }

   public axf getSpeedrunMod() {
      return this.speedrun;
   }
}
