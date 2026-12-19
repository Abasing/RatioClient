package net.badlion.a;

import java.io.BufferedReader;
import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class dE {
   private static final Logger LOGGER = LogManager.getLogger(dE.class);
   private String latestPatchNotesRead;
   private String lastBlcVersionPopupShown = "";
   private int[] shownStoreItems;
   private boolean convertedToSingleModProfilesFolder;
   private boolean clickedSocialLinks;
   private int timesLaunched;
   private int timesLaunchedLite;
   private final HashSet<String> favoriteSinglePlayerWorlds = new HashSet<>();
   private final HashSet<String> favoriteMultiPlayerWorlds = new HashSet<>();
   private final HashSet<String> favoritePockethostServers = new HashSet<>();
   private final HashSet<String> favoriteBacServers = new HashSet<>();
   private final HashSet<String> favoriteResourcePacks = new HashSet<>();
   private final HashSet<String> favoriteCosmetics = new HashSet<>();
   private final HashSet<String> favoriteCosmeticsIds = new HashSet<>();
   private final Map<String, List<String>> savedResourcePackProfiles = new HashMap<>();
   private String activeResourcePackProfile = "Default Profile";
   private String activeMenuStyle;
   private boolean resetMenuStyleNewUi = false;
   private nd modMenuType = nd.CENTER;
   private yn titleMenuType = yn.MINIMAL;
   private boolean onboarded = true;
   private boolean pickedMenu = false;
   private boolean skippedTutorial = false;
   private boolean hadModWarning = true;
   private boolean had117Warning = false;
   public boolean showedExperimentalFPSBoostPopup = false;
   private String defaultModBackgroundColor = "old-blue";
   private Set<String> viewedPanels = new HashSet<>();
   private final gm globalSearchKey = new gm(Xv.a.KEY_K, true, false, false);
   private final gm reloadStylesKey = new gm(Xv.a.KEY_R, false, true, false);
   private final gm debugUIKey = new gm(Xv.a.KEY_D, false, true, false);
   private aBW serverListView = aBW.ALL;
   public String customHypixelIpRegex = null;
   private uT.a resourcePackSortType = uT.a.NAME_ASC;
   private boolean transparentResourcePacksMenuBackground = false;
   private final MutableBoolean doMemoryDebug = new MutableBoolean(true);
   private Kb uiScaleFactor = Kb.NORMAL;
   private final MutableBoolean showSkyblockInfoBar = new MutableBoolean(true);
   private final MutableBoolean showSkyblockModMenu = new MutableBoolean(true);
   private final Map<String, Integer> viewedInfoPopups = new HashMap<>();
   private final Map<String, Set<String>> viewedModOptions = new HashMap<>();
   private final Map<String, Integer> launchTimes = new HashMap<>();
   private boolean showBLCShadersPopup = true;
   private dS notificationPosition = dS.BOTTOM_RIGHT;
   private final MutableBoolean roundedNotifications = new MutableBoolean(true);
   private final MutableBoolean outlineNotifications = new MutableBoolean(true);
   private final MutableDouble notificationSlideSpeed = new MutableDouble(500.0);
   private final MutableBoolean allowNotificationsFromServers = new MutableBoolean(true);
   private final MutableBoolean menuAnimations = new MutableBoolean(true);
   private final MutableDouble menuAnimationSpeed = new MutableDouble(1.0);
   private final MutableBoolean pmAlerts = new MutableBoolean(true);
   private final MutableBoolean publicChatAlerts = new MutableBoolean(false);
   private final gm openBlcChat = new gm(Xv.a.KEY_L, true, false, false);
   private final MutableBoolean alertOfflineFriendRequest = new MutableBoolean(true);
   private final Set<UUID> pendingFriendRequests = new HashSet<>();
   private final dH dataPackEditorSettings = new dH();
   private final MutableBoolean blcLite = new MutableBoolean(false);
   private final MutableBoolean launchedLite = new MutableBoolean(false);
   private final MutableBoolean interactedLiteTime = new MutableBoolean(false);
   private final MutableBoolean displayLiteProfileIntro = new MutableBoolean(false);
   private final MutableBoolean interactedModFromMenu = new MutableBoolean(false);
   private Long launchedLiteTime = null;
   private final MutableBoolean displayedRawInputPopup = new MutableBoolean(false);
   private final MutableBoolean displayedLitePromoPopup = new MutableBoolean(false);
   private Long checkedAdventTime = null;
   private String activeProfile = "";
   private final MutableBoolean insiderAFKAnimation = new MutableBoolean(true);
   private final MutableDouble insiderTimeToAFKMinutes = new MutableDouble(10.0);
   private final MutableBoolean seenStorePremiumSurvey = new MutableBoolean(false);
   private Long lastViewedEmoteMenu = null;
   private Long lastViewedCloakMenu = null;
   private Long lastViewedUpSellCloak = null;
   private final Set<String> stoppedGlowingButtons = new HashSet<>();
   private boolean showNvidiaDriverPopup = true;
   private final MutableInt userDefinedMipMapLevels = new MutableInt(-1);
   private final Set<String> surveysViewed = new HashSet<>();
   private final Set<String> pollsViewed = new HashSet<>();
   private final MutableBoolean seenBlc4LauncherPopup = new MutableBoolean(false);
   private final MutableBoolean migrateBlc4Settings = new MutableBoolean(true);
   private Map<aNH, Set<Integer>> latestCosmeticStoreIds = new HashMap<>();
   private MutableBoolean autoUpdatePlayerPetSkin = new MutableBoolean(false);
   private MutableBoolean newlySub = null;
   private boolean checkedPerms = false;
   private final gm openDataPackEditor = new gm();

   public void init() {
      this.globalSearchKey.a(Xv.a.KEY_K, true, false, false);
      this.reloadStylesKey.a(Xv.a.KEY_R, false, true, false);
      this.debugUIKey.a(Xv.a.KEY_D, false, true, false);
      this.openBlcChat.a(Xv.a.KEY_L, true, false, false);
      if (!this.resetMenuStyleNewUi) {
         this.activeMenuStyle = "Default";
         this.resetMenuStyleNewUi = true;
         db.getInstance().fB();
      }

      this.ik();
   }

   public void postInit() {
      List var1 = db.getInstance().getWrapper().getPermissions();
      if (!this.checkedPerms) {
         if (var1.contains("insider") || var1.contains("premiumplus")) {
            this.newlySub = new MutableBoolean(false);
         }

         this.checkedPerms = true;
      } else if (this.newlySub == null && (var1.contains("insider") || var1.contains("premiumplus"))) {
         this.newlySub = new MutableBoolean(true);
      }
   }

   public void gO() {
      if (this.favoriteCosmeticsIds.size() == 0 && this.favoriteCosmetics.size() != 0) {
         aCX var1 = db.getInstance().eY();
         net.badlion.clientcommon.type.cosmetics.response.b var2 = var1.bsi();
         if (var2 != null) {
            for (aCU var4 : var2.buK()) {
               if (this.favoriteCosmetics.contains(var4.getName())) {
                  this.favoriteCosmeticsIds.add(var4.brJ());
               }
            }
         }
      }
   }

   public void d(File var1) {
      if (var1.isFile()) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.w(var1)) {
            String var4;
            while ((var4 = var2.readLine()) != null) {
               try {
                  String[] var5 = var4.split(":");
                  if (var5[0].equals("latestPatchNotesRead")) {
                     this.latestPatchNotesRead = var5[1];
                  }
               } catch (Exception var15) {
                  LOGGER.warn("Skipping bad option: " + var4);
               }
            }

            var2.close();
         } catch (Exception var18) {
            LOGGER.error("Failed to load options", var18);
         }
      }
   }

   public MutableInt gP() {
      return this.userDefinedMipMapLevels;
   }

   public boolean a(Yq var1) {
      if (var1 != null && var1.getName() != null) {
         boolean var2 = this.launchTimes.get("4.4.4") >= 5;
         return (var2 || this.gQ().contains(c(var1, null))) && this.c(var1);
      } else {
         return true;
      }
   }

   public void b(Yq var1) {
      if (var1 != null && var1.getName() != null) {
         Set var2 = this.gQ();
         var2.add(c(var1, null));
      }
   }

   public boolean c(Yq var1) {
      Map var2 = db.getInstance().getModProfileManager().aom().get(var1.getClass());
      if (var2 == null) {
         return true;
      } else {
         boolean var3 = this.launchTimes.get("4.4.4") >= 5;

         for (String var5 : var2.values()) {
            boolean var6 = this.a(var1, var5);
            if (!var6) {
               if (!var3) {
                  return false;
               }

               this.b(var1, var5);
            }
         }

         return true;
      }
   }

   public boolean a(Yq var1, String var2) {
      Set var3 = this.gQ();
      boolean var4 = var3.contains(c(var1, var2));
      if (!var4 && this.launchTimes.get("4.4.4") >= 5) {
         this.b(var1, var2);
         return true;
      } else {
         return var4;
      }
   }

   public void b(Yq var1, String var2) {
      Set var3 = this.gQ();
      var3.add(c(var1, var2));
   }

   private Set<String> gQ() {
      String var1 = "4.4";
      if (StringUtils.countMatches(var1, ".") > 1) {
         var1 = var1.substring(0, var1.lastIndexOf(46));
      }

      Object var2 = this.viewedModOptions.get(var1);
      if (var2 == null) {
         this.viewedModOptions.put(var1, (Set<String>)(var2 = new HashSet()));
      }

      return (Set<String>)var2;
   }

   public static String c(Yq var0, String var1) {
      String var2 = "4.4";
      if (StringUtils.countMatches(var2, ".") > 1) {
         var2 = var2.substring(0, var2.lastIndexOf(46));
      }

      String var3 = var0.getName().toLowerCase(Locale.ROOT).replace(" ", "-");
      return var1 == null ? var2 + "-" + var3 : var2 + "-" + var3 + "-" + var1;
   }

   public String gR() {
      return this.latestPatchNotesRead;
   }

   public void D(String var1) {
      this.latestPatchNotesRead = var1;
   }

   public String gS() {
      return this.lastBlcVersionPopupShown;
   }

   public void E(String var1) {
      this.lastBlcVersionPopupShown = var1;
   }

   public int[] gT() {
      return this.shownStoreItems;
   }

   public void b(int[] var1) {
      this.shownStoreItems = var1;
   }

   public boolean gU() {
      return this.convertedToSingleModProfilesFolder;
   }

   public void s(boolean var1) {
      this.convertedToSingleModProfilesFolder = var1;
   }

   public void t(boolean var1) {
      this.clickedSocialLinks = var1;
   }

   public boolean gV() {
      return this.clickedSocialLinks;
   }

   public void u(boolean var1) {
      this.hadModWarning = var1;
   }

   public boolean gW() {
      return this.hadModWarning;
   }

   public void v(boolean var1) {
      this.had117Warning = var1;
   }

   public boolean gX() {
      return this.had117Warning;
   }

   public void gY() {
      this.timesLaunched++;
      if (this.timesLaunched == 1) {
         this.displayLiteProfileIntro.setValue(true);
      }

      if (db.eX()) {
         this.timesLaunchedLite++;
      }

      Integer var1 = this.launchTimes.get("4.4.4");
      if (var1 == null) {
         this.launchTimes.put("4.4.4", 1);
      } else {
         this.launchTimes.put("4.4.4", var1 + 1);
      }
   }

   public int gZ() {
      return this.timesLaunched;
   }

   public int ha() {
      return this.timesLaunchedLite;
   }

   public HashSet<String> hb() {
      return this.favoriteSinglePlayerWorlds;
   }

   public boolean F(String var1) {
      return this.favoriteSinglePlayerWorlds.contains(var1);
   }

   public HashSet<String> hc() {
      return this.favoriteMultiPlayerWorlds;
   }

   public boolean G(String var1) {
      return this.favoriteMultiPlayerWorlds.contains(var1);
   }

   public void H(String var1) {
      if (!this.favoriteMultiPlayerWorlds.remove(var1)) {
         this.favoriteMultiPlayerWorlds.add(var1);
      }
   }

   public HashSet<String> hd() {
      return this.favoritePockethostServers;
   }

   public boolean I(String var1) {
      return this.favoritePockethostServers.contains(var1);
   }

   public void J(String var1) {
      if (!this.favoritePockethostServers.remove(var1)) {
         this.favoritePockethostServers.add(var1);
      }
   }

   public HashSet<String> he() {
      return this.favoriteBacServers;
   }

   public boolean K(String var1) {
      return this.favoriteBacServers.contains(var1);
   }

   public void L(String var1) {
      if (!this.favoriteBacServers.remove(var1)) {
         this.favoriteBacServers.add(var1);
      }
   }

   public HashSet<String> hf() {
      return this.favoriteResourcePacks;
   }

   public boolean M(String var1) {
      return this.favoriteResourcePacks.contains(var1);
   }

   public Map<String, List<String>> hg() {
      return this.savedResourcePackProfiles;
   }

   public String hh() {
      return this.activeResourcePackProfile;
   }

   public void N(String var1) {
      this.activeResourcePackProfile = var1;
   }

   public HashSet<String> hi() {
      return this.favoriteCosmetics;
   }

   public HashSet<String> hj() {
      this.gO();
      return this.favoriteCosmeticsIds;
   }

   public void O(String var1) {
      this.activeMenuStyle = var1;
   }

   public String hk() {
      return this.activeMenuStyle != null ? this.activeMenuStyle : "Dark";
   }

   public nd hl() {
      if (this.modMenuType == nd.SLIDEOUT) {
         this.modMenuType = nd.SLIDEOUT_SQUARE;
      }

      return this.modMenuType;
   }

   public void a(nd var1) {
      this.modMenuType = var1;
   }

   public yn hm() {
      return this.titleMenuType;
   }

   public void a(yn var1) {
      this.titleMenuType = var1;
   }

   public boolean hn() {
      return this.onboarded;
   }

   public void ho() {
      this.onboarded = true;
   }

   public boolean hp() {
      return this.pickedMenu;
   }

   public void w(boolean var1) {
      this.pickedMenu = var1;
   }

   public boolean hq() {
      return this.skippedTutorial;
   }

   public void x(boolean var1) {
      this.skippedTutorial = var1;
   }

   public String hr() {
      return this.defaultModBackgroundColor;
   }

   public void P(String var1) {
      this.defaultModBackgroundColor = var1;
   }

   public void a(Set<String> var1) {
      this.viewedPanels = var1;
   }

   public Set<String> hs() {
      return this.viewedPanels;
   }

   public gm ht() {
      return this.globalSearchKey;
   }

   public gm hu() {
      return this.openBlcChat;
   }

   public gm hv() {
      return this.reloadStylesKey;
   }

   public gm hw() {
      return this.debugUIKey;
   }

   public aBW hx() {
      return this.serverListView;
   }

   public void a(aBW var1) {
      this.serverListView = var1;
   }

   public void a(Kb var1) {
      this.uiScaleFactor = var1;
   }

   public Kb hy() {
      if (this.uiScaleFactor == null) {
         this.uiScaleFactor = Kb.NORMAL;
      }

      return this.uiScaleFactor;
   }

   public MutableBoolean hz() {
      return this.showSkyblockInfoBar;
   }

   public MutableBoolean hA() {
      return this.showSkyblockModMenu;
   }

   public Map<String, Integer> hB() {
      return this.viewedInfoPopups;
   }

   public uT.a hC() {
      return this.resourcePackSortType;
   }

   public void a(uT.a var1) {
      this.resourcePackSortType = var1;
   }

   public boolean hD() {
      return this.transparentResourcePacksMenuBackground;
   }

   public void y(boolean var1) {
      this.transparentResourcePacksMenuBackground = var1;
   }

   public boolean hE() {
      return this.showBLCShadersPopup;
   }

   public void z(boolean var1) {
      this.showBLCShadersPopup = var1;
   }

   public dS hF() {
      return this.notificationPosition;
   }

   public void a(dS var1) {
      this.notificationPosition = var1;
   }

   public MutableBoolean hG() {
      return this.roundedNotifications;
   }

   public MutableBoolean hH() {
      return this.outlineNotifications;
   }

   public MutableDouble hI() {
      return this.notificationSlideSpeed;
   }

   public MutableBoolean hJ() {
      return this.allowNotificationsFromServers;
   }

   public MutableBoolean hK() {
      return this.menuAnimations;
   }

   public MutableDouble hL() {
      return this.menuAnimationSpeed;
   }

   public MutableBoolean hM() {
      return this.doMemoryDebug;
   }

   public String hN() {
      return this.activeProfile;
   }

   public void Q(String var1) {
      this.activeProfile = var1;
   }

   public MutableBoolean hO() {
      return this.pmAlerts;
   }

   public MutableBoolean hP() {
      return this.publicChatAlerts;
   }

   public MutableBoolean hQ() {
      return this.alertOfflineFriendRequest;
   }

   public Set<UUID> hR() {
      return this.pendingFriendRequests;
   }

   public dH hS() {
      return this.dataPackEditorSettings;
   }

   public MutableBoolean hT() {
      return this.launchedLite;
   }

   public Long hU() {
      return this.launchedLiteTime;
   }

   public void a(Long var1) {
      this.launchedLiteTime = var1;
   }

   public Long hV() {
      return this.checkedAdventTime;
   }

   public void b(Long var1) {
      this.checkedAdventTime = var1;
   }

   public MutableBoolean hW() {
      return this.interactedLiteTime;
   }

   public MutableBoolean hX() {
      return this.displayLiteProfileIntro;
   }

   public MutableBoolean hY() {
      return this.displayedRawInputPopup;
   }

   public MutableBoolean hZ() {
      return this.displayedLitePromoPopup;
   }

   public MutableBoolean ia() {
      return this.interactedModFromMenu;
   }

   public MutableBoolean ib() {
      return this.blcLite;
   }

   public MutableBoolean ic() {
      return this.insiderAFKAnimation;
   }

   public MutableDouble ie() {
      return this.insiderTimeToAFKMinutes;
   }

   public MutableBoolean if() {
      return this.seenStorePremiumSurvey;
   }

   public static dE ig() {
      File var0 = new File(db.minecraft.UE(), "badlion_settings.json");
      if (!var0.exists()) {
         return null;
      } else {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.w(var0)) {
            return (dE)db.iQ.fromJson(var1, dE.class);
         } catch (Exception var15) {
            return null;
         }
      }
   }

   public void ih() {
      this.lastViewedEmoteMenu = System.currentTimeMillis();
   }

   public void ii() {
      this.lastViewedCloakMenu = System.currentTimeMillis();
   }

   public void ij() {
      this.lastViewedUpSellCloak = System.currentTimeMillis();
   }

   private void ik() {
      Calendar var1 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      int var2 = var1.get(2);
      if (this.a(this.lastViewedEmoteMenu, var1, var2)) {
         this.lastViewedEmoteMenu = null;
      }

      if (this.a(this.lastViewedCloakMenu, var1, var2)) {
         this.lastViewedCloakMenu = null;
      }

      if (this.a(this.lastViewedUpSellCloak, var1, var2)) {
         this.lastViewedUpSellCloak = null;
      }
   }

   private boolean a(Long var1, Calendar var2, int var3) {
      if (var1 != null) {
         var2.setTime(new Date(var1));
         int var4 = var2.get(2);
         return var3 != var4;
      } else {
         return false;
      }
   }

   public Long il() {
      return this.lastViewedEmoteMenu;
   }

   public Long im() {
      return this.lastViewedCloakMenu;
   }

   public Long in() {
      return this.lastViewedUpSellCloak;
   }

   public boolean R(String var1) {
      return !this.stoppedGlowingButtons.contains(var1);
   }

   public void S(String var1) {
      this.stoppedGlowingButtons.add(var1);
   }

   public boolean io() {
      return this.showNvidiaDriverPopup;
   }

   public void A(boolean var1) {
      this.showNvidiaDriverPopup = var1;
   }

   public Set<String> ip() {
      return this.surveysViewed;
   }

   public Set<String> iq() {
      return this.pollsViewed;
   }

   public MutableBoolean ir() {
      return this.seenBlc4LauncherPopup;
   }

   public MutableBoolean is() {
      return this.migrateBlc4Settings;
   }

   public Map<aNH, Set<Integer>> it() {
      return this.latestCosmeticStoreIds;
   }

   public MutableBoolean iu() {
      return this.autoUpdatePlayerPetSkin;
   }

   public MutableBoolean iv() {
      return this.newlySub;
   }

   public gm iw() {
      return this.openDataPackEditor;
   }
}
