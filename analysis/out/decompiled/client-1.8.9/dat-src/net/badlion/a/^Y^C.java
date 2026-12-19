package net.badlion.a;

import com.google.common.base.Supplier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class YC {
   public static final String aRp = "load-initial-profile";
   private static final Logger LOGGER = LogManager.getLogger(YC.class);
   private static final String aRq = "New Profile ";
   private static final String aRr = "Cloned Profile ";
   private static final String aRs = "Imported Profile ";
   private final YI modProvider;
   private final Gson ce;
   private final File aRt;
   private final List<String> aRu = new ArrayList<>();
   private final ScheduledExecutorService aRv = Executors.newSingleThreadScheduledExecutor(var0 -> new Thread(var0, "Config Saving Thread"));
   private final Set<UUID> aRw = Collections.synchronizedSet(new HashSet<>());
   private boolean aRx = false;
   private Yl aRy;
   private YC.a aRz;
   private final List<YB> profiles = Collections.synchronizedList(new ArrayList<>());
   private final Map<String, YB> aRA = Collections.synchronizedMap(new HashMap<>());
   private final List<YB> aRB = Collections.synchronizedList(new ArrayList<>());
   private final Map<String, YB> aRC = Collections.synchronizedMap(new HashMap<>());
   private Map<String, aGE> aRD;
   private final Map<String, JsonElement> aRE = new HashMap<>();
   private final Map<Integer, List<ZR>> aRF = new HashMap<>();
   private final Map<Integer, List<ZS>> aRG = new HashMap<>();
   private final net.badlion.a.a aRH = new net.badlion.a.a();
   private final Map<Class<? extends Yq>, String> aRI = new HashMap<>();
   private final Map<Class<? extends Yq>, Map<String, String>> aRJ = new HashMap<>();
   private String aRK = null;
   public static boolean aRL;
   private final net.badlion.clientcommon.mods.importer.a aRM;
   private final Lock aRN = new ReentrantLock();
   private WatchService PN;

   public YC(YI var1) {
      this.modProvider = var1;
      this.aRt = new File(db.minecraft.UE(), "BLClient-Mod-Profiles/");
      this.aRG.put(5, Collections.singletonList(new aac()));
      this.aRF.put(6, Collections.singletonList(new ZX()));
      this.aRF.put(7, Arrays.asList(new aaa(), new net.badlion.a.aab(), new ZY(), new ZZ()));
      this.aRG
         .put(
            9,
            Arrays.asList(
               new aad(var0 -> var0.getSkyblockAddons().aDl()).y(132.0),
               new aad(var0 -> var0.getSkyblockAddons().aDk()),
               new aad(var0 -> var0.getSkyblockAddons().aCM()).y(105.0),
               new aad(var0 -> var0.getSkyblockAddons().aDb()).y(374.0),
               new aad(Yl::getNewMiniMap).y(102.0)
            )
         );
      this.aRF.put(9, Collections.singletonList(new ZW()));
      this.aRG.put(11, Arrays.asList(new aad(Yl::getToggleSprint).y(205.0), new aad(Yl::getToggleSneak).y(205.0)));
      this.aRG.put(12, Collections.singletonList(new aad(var0 -> var0.getSkyblockAddons().aDk())));
      this.aRu.add("Default.zip");
      this.aRu.add("Survival.zip");
      this.aRu.add("PvP.zip");
      this.aRu.add("Bedwars.zip");
      this.aRu.add("Minigames.zip");
      this.aRu.add("Skyblock.zip");
      this.aRu.add("Survival_Games.zip");
      GsonBuilder var2 = net.badlion.clientcommon.util.aO.bBC();
      var2.registerTypeAdapter(net.badlion.clientcommon.mods.render.b.class, (InstanceCreator)var1x -> var1.dh());
      var2.registerTypeAdapter(aak.class, (InstanceCreator)var1x -> var1.di());
      var2.registerTypeAdapter(aah.class, (InstanceCreator)var1x -> var1.dj());
      var2.registerTypeAdapter(net.badlion.clientcommon.mods.render.a.class, (InstanceCreator)var1x -> var1.dk());
      var2.registerTypeAdapter(aar.class, (InstanceCreator)var1x -> var1.dl());
      var2.registerTypeAdapter(net.badlion.clientcommon.mods.render.d.class, (InstanceCreator)var1x -> var1.dm());
      var2.registerTypeAdapter(net.badlion.clientcommon.mods.render.c.class, (InstanceCreator)var1x -> var1.dn());
      var2.registerTypeAdapter(aag.class, (InstanceCreator)var1x -> var1.do());
      var2.registerTypeAdapter(Yl.class, (InstanceCreator)var1x -> new Yl(var1));
      Supplier var3 = var1.dp();
      if (var3 != null) {
         var2.registerTypeAdapter(atV.class, (InstanceCreator)var1x -> (atV)var3.get());
      }

      this.ce = var2.create();
      this.aRM = new net.badlion.clientcommon.mods.importer.a(this);

      try {
         LOGGER.info("Setting up watch service for mod profiles");
         this.PN = FileSystems.getDefault().newWatchService();
         this.xk();
      } catch (Exception var5) {
         LOGGER.error("Failed setting up watch service for mod profiles!");
         LOGGER.catching(var5);
      }
   }

   private void xk() {
      Path var1 = this.aRt.toPath();

      try {
         LOGGER.info("Setting up watch key for path " + var1);
         WatchKey var2 = var1.register(
            this.PN,
            StandardWatchEventKinds.ENTRY_CREATE,
            StandardWatchEventKinds.ENTRY_DELETE,
            StandardWatchEventKinds.ENTRY_MODIFY,
            StandardWatchEventKinds.OVERFLOW
         );
         this.aRv.scheduleAtFixedRate(() -> db.jp.m(() -> {
            if (this.aRN.tryLock()) {
               try {
                  List var2x = var2.pollEvents();
                  if (!var2x.isEmpty()) {
                     this.anV();
                     qW var3x = db.getInstance().fI().r(qW.rb());
                     if (var3x != null) {
                        var3x.sF();
                     }
                  }
               } finally {
                  this.aRN.unlock();
               }
            }
         }), 0L, 1L, TimeUnit.SECONDS);
      } catch (Exception var3) {
         LOGGER.error("Failed setting up watch key for mod profiles!");
         LOGGER.catching(var3);
      }
   }

   public void xl() {
      try {
         LOGGER.error("Closing watch service for mod profiles!");
         if (this.PN != null) {
            this.PN.close();
            this.PN = null;
         }
      } catch (Exception var2) {
         LOGGER.error("Failed to close watch service for mod profiles!");
         LOGGER.catching(var2);
      }
   }

   public void anV() {
      File[] var1 = this.aRt.listFiles();
      if (var1 != null) {
         String var2 = this.aRy.getModProfileInfo().getName();
         Arrays.stream(var1).filter(var2x -> {
            String var3x = var2x.getName();
            String var4 = var3x.replace(".zip", "");
            return var4.equals(var2) ? false : var3x.endsWith(".zip") && !this.aRA.containsKey(var4);
         }).forEach(var1x -> {
            try {
               this.n(var1x);
            } catch (IOException var3x) {
            }
         });
         ArrayList var3 = new ArrayList();
         this.aRA.entrySet().stream().filter(var2x -> {
            String var3x = var2x.getKey();
            return var3x.equals(var2) ? false : Arrays.stream(var1).noneMatch(var1xx -> var1xx.getName().replace(".zip", "").equals(var3x));
         }).forEach(var1x -> var3.add(var1x.getValue()));
         var3.forEach(this::l);
         this.anX();
      }
   }

   public void anW() {
      if (!this.aRt.exists() && !this.aRt.mkdir()) {
         LOGGER.error("Failed to make mod profiles dir!");
      }

      dE var1 = db.getInstance().fu();
      YC.a var2 = new YC.a(null);
      this.aRz = var2;
      var2.aRY = var1.hN().toLowerCase(Locale.ROOT) + ".zip";
      File[] var3 = this.aRt.listFiles();
      if (var3 != null) {
         for (File var7 : var3) {
            String var8 = var7.getName().toLowerCase(Locale.ROOT);
            if (var8.endsWith(".json.old")) {
               var2.aRV.add(var7);
            } else if (var8.endsWith(".json")) {
               var2.Dv.add(var7);
            } else if (var8.endsWith(".zip")) {
               var2.aRW.add(var7);
               if (var8.equals(var2.aRY)) {
                  var2.aRX = var7;
               }
            }
         }
      }

      for (File var12 : var2.Dv) {
         String var13 = var12.getName().replace(".json", "");

         for (File var15 : var2.aRW) {
            String var9 = var15.getName().toLowerCase(Locale.ROOT).replace(".zip", "");
            if (var13.toLowerCase(Locale.ROOT).equals(var9)) {
               var2.Dv.remove(var12);
               File var10 = new File(var12.getParent(), var13 + " - old.json");
               if (var12.renameTo(var10)) {
                  var2.Dv.add(var10);
               } else {
                  LOGGER.error("Failed to rename old profile with same name as existing profile (" + var15.getName() + ")");
               }
            }
         }
      }

      this.b(var2.Dv, var2.aRV, var2.aRW);
      db.jp.a(() -> {
         List var3x = var2.aRW;
         LOGGER.debug("Mod Profile Manager loading {} {}", var3x.size(), var2.aRY);

         Yl var2x;
         while (true) {
            if (var3x.isEmpty()) {
               LOGGER.info("Activating default profile");
               var2x = this.anZ();
               var2.aSa = true;
               break;
            }

            if (var2.aRX == null) {
               String var4 = var2.aRY;
               if (var4 != null) {
                  for (File var6 : var3x) {
                     String var7x = var6.getName().toLowerCase(Locale.ROOT);
                     if (var7x.startsWith(var4)) {
                        var2.aRX = var6;
                        break;
                     }
                  }
               }

               if (var2.aRX == null) {
                  File var10x = (File)var3x.get(0);
                  var2.aRX = var10x;
                  LOGGER.info("Activating fallback profile " + var10x.getName());
               }
            }

            try {
               File var9x = var2.aRX;
               var3x.remove(var9x);
               long var11 = System.currentTimeMillis();
               YB var12x = this.n(var9x);
               if (var12x != null) {
                  var2x = this.i(var12x);
                  LOGGER.info("Loaded initial profile in {} ms", System.currentTimeMillis() - var11);
                  if (var2x != null) {
                     break;
                  }
               }
            } catch (Exception var8x) {
               LOGGER.catching(var8x);
               var2.aRW.remove(var2.aRX);
            }

            var2.aRY = null;
            var2.aRX = null;
         }

         var2.aRZ = var2x;
         this.a(var2);
         return var2x;
      }, "load-initial-profile");
   }

   public void fw() {
      YC.a var1 = Objects.requireNonNull(this.aRz, "Called before loading has began!");
      db.jp.cU("load-initial-profile");
      this.aRz = null;
      if (var1.aRZ == null) {
         if (this.aRy != null) {
            var1.aRZ = this.aRy;
         } else if (this.profiles.isEmpty()) {
            var1.aRZ = this.anZ();
         } else {
            var1.aRZ = this.i(this.profiles.get(0));
         }

         LOGGER.warn("Active profile '{}' was null after loading", var1.aRY);
      }

      if (var1.aRZ == null) {
         var1.aRZ = this.anZ();
      }

      Yl var2 = var1.aRZ;
      this.j(var2);
      boolean var3 = var1.aSa;
      if (var3) {
         this.k(var2.getModProfileInfo());
      }

      db.jp.l(() -> {
         this.C(var2);

         for (Yq var3x : var2.getAllMods()) {
            if (var3x instanceof Yt) {
               db.jD.t(var3x);
            }
         }

         this.aRM.aoY();
         dF var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         MutableBoolean var5 = db.getInstance().fu().is();
         if (var5.booleanValue()) {
            var4.getFpsBoost().setValue(true);
            var4.getWorldOptimization().setValue(true);
            var4.getAdvancedFpsBoost().setValue(true);
            var4.getMultiCoreOptimization().setValue(true);
            var5.setValue(false);
         }
      });
   }

   private void a(YC.a var1) {
      db.jp.l(() -> {
         for (File var3 : var1.aRW) {
            try {
               this.n(var3);
            } catch (Exception var5) {
               LOGGER.error("Failed to load profile " + var3.getName());
               LOGGER.catching(var5);
            }
         }

         LOGGER.info("Loaded " + this.profiles.size() + " profiles");
         this.anX();
      });
   }

   private YB n(File var1) {
      if (this.aRN.tryLock()) {
         YB var5;
         try (ZipFile var2 = new ZipFile(var1)) {
            YB var4 = this.a(var1, var2);
            if (var4 != null) {
               this.k(var4);
            }

            var5 = var4;
         } finally {
            this.aRN.unlock();
         }

         return var5;
      } else {
         return null;
      }
   }

   public void anX() {
      this.profiles.sort(Comparator.comparing(YB::getName));
   }

   public Yl i(JsonObject var1) {
      return (Yl)this.ce.fromJson(var1, Yl.class);
   }

   public Yl d(Reader var1) {
      return (Yl)this.ce.fromJson(var1, Yl.class);
   }

   public Yl i(YB var1) {
      if (this.aRy != null && var1.getName().equals(this.aRy.getModProfileInfo().getName())) {
         return null;
      } else {
         String var2 = var1.getName() + ".zip";
         this.aRN.lock();

         Object var6;
         try (ZipFile var3 = new ZipFile(new File(this.aRt, FilenameUtils.getName(var2)))) {
            Yl var5 = this.a(var3, var1);
            if (var5 != null) {
               var5.setModProfileInfo(var1);
               return var5;
            }

            var6 = null;
         } catch (IOException var28) {
            LOGGER.catching(var28);
            return null;
         } finally {
            this.aRN.unlock();
         }

         return (Yl)var6;
      }
   }

   public boolean j(YB var1) {
      Yl var2 = this.i(var1);
      if (var2 == null) {
         return false;
      } else {
         this.j(var2);
         return true;
      }
   }

   public void anY() {
      this.aRB.clear();
      this.aRC.clear();
      ArrayList var1 = new ArrayList();

      for (String var3 : this.aRu) {
         var1.add(db.jp.l(new YD(this, var3)));
      }

      net.badlion.clientcommon.util.aC.w(var1).U(new YE(this));
   }

   private Yl anZ() {
      try {
         return Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, "Vanilla");
      } catch (Exception var2) {
         LOGGER.error("Something goes horribly wrong!", var2);
         return null;
      }
   }

   public void aoa() {
      Yl var1 = this.anZ();
      if (var1 != null) {
         this.j(var1);
         this.k(var1.getModProfileInfo());
      }
   }

   public void k(YB var1) {
      this.profiles.add(var1);
      this.aRA.put(var1.getName(), var1);
   }

   public void j(Yl var1) {
      synchronized (this) {
         if (this.aRy != null) {
            this.aRy.deactivate();
            if (!this.aRx) {
               this.c(this.aRy.getModProfileInfo(), this.aRy);
            }

            this.aRH.aF();
            db.jn.clearCache();
            db.customFontManager.clearCache();
         }

         var1.registerMods();
         Yl var3 = this.aRy;
         this.aRy = var1;
         this.a(var3, var1);
         var1.activate();
         db var4 = db.getInstance();
         var4.fu().Q(var1.getModProfileInfo().getName());
         var4.fB();
      }

      net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(db.minecraft.UH(), db.minecraft.UI());
   }

   public void a(Yl var1, Yl var2) {
      if (var1 != null && var2 != null) {
         dF var3 = var1.getBetterframesConfig();
         dF var4 = var2.getBetterframesConfig();
         if (var3.getItemStitching().getValue() != var4.getItemStitching().getValue()) {
            db.minecraft.q(() -> db.jg.cT());
         }

         if (var3.getMultiCoreOptimization().getValue() != var4.getMultiCoreOptimization().getValue()) {
            db.minecraft.q(() -> {
               if (net.badlion.clientcommon.redirect.e.cpU != null) {
                  net.badlion.clientcommon.redirect.e.cpU.boT();
               }
            });
         }
      }
   }

   public void a(YB var1, Yl var2) {
      this.k(var1);
      this.anX();
      this.j(var2);
   }

   public void aob() {
      try {
         int var2 = 1;

         String var1;
         while (new File(this.aRt, (var1 = "New Profile " + var2) + ".zip").exists() || this.aRA.containsKey(var1)) {
            var2++;
         }

         Yl var3 = Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, var1);
         YB var4 = var3.getModProfileInfo();
         this.k(var4);
         this.j(var3);
         this.anX();
      } catch (NoSuchMethodException | InstantiationException | InvocationTargetException | IllegalAccessException var5) {
         LOGGER.catching(var5);
      }
   }

   public Yl aoc() {
      try {
         int var2 = 1;

         String var1;
         while (new File(this.aRt, (var1 = "Imported Profile " + var2) + ".zip").exists() || this.aRA.containsKey(var1)) {
            var2++;
         }

         return Yl.class.getConstructor(YI.class, String.class).newInstance(this.modProvider, var1);
      } catch (Exception var3) {
         LOGGER.debug("Failed to create default profile for importing", var3);
         return null;
      }
   }

   public void aod() {
      this.b(this.aRy.getModProfileInfo(), this.aRy);
   }

   public Yl b(YB var1, Yl var2) {
      return this.a(var1, var2, null);
   }

   public Yl a(YB var1, Yl var2, net.badlion.clientcommon.util.ac<Yl> var3) {
      String var5 = "Cloned Profile ";
      if (var1.isPreset()) {
         var5 = var1.getName();
      }

      int var6 = 0;

      String var4;
      while (this.aRA.containsKey(var4 = var5 + (var6 == 0 ? "" : " (" + var6 + ")"))) {
         var6++;
      }

      Yl var7 = null;

      try {
         if (var2 != null) {
            if (var1.getName().equals(this.aRy.getModProfileInfo().getName())) {
               var7 = this.aRy;
            } else {
               var7 = var2;
            }

            JsonElement var86 = this.ce.toJsonTree(var7);
            var7 = (Yl)this.ce.fromJson(var86, Yl.class);
            var1 = var7.getModProfileInfo();
         } else if (var1.isPreset()) {
            String var85 = var1.getName().replace(" ", "_") + ".zip";

            try (InputStream var88 = net.badlion.clientcommon.util.x.getResourceAsStream("/assets/minecraft/blc/modprofiles/" + var85)) {
               if (var88 != null) {
                  try (ZipInputStream var11 = new ZipInputStream(var88, StandardCharsets.UTF_8)) {
                     ZipEntry var13 = var11.getNextEntry();

                     while (var13 != null && !"data.json".equals(var13.getName())) {
                        var13 = var11.getNextEntry();
                     }

                     if (var13 != null) {
                        var7 = this.a(var11, Yl.class);
                     }
                  }
               }
            }
         } else {
            String var8 = var1.getName() + ".zip";
            this.aRN.lock();

            try (ZipFile var9 = new ZipFile(new File(this.aRt, FilenameUtils.getName(var8)))) {
               var7 = this.a(var9, var1);
            } finally {
               this.aRN.unlock();
            }
         }

         if (var7 != null) {
            YB var87 = new YB();
            var87.h(var1);
            var87.setName(var4);
            var7.setModProfileInfo(var87);
            this.b(var87, var7, var3);
            this.k(var87);
            this.anX();
         }
      } catch (Exception var84) {
         LOGGER.error("Failed to clone Badlion Client Mod Profile: " + var1.getName());
         LOGGER.catching(var84);
      }

      return var7;
   }

   public void a(Executor var1) {
      this.a(this.aRy.getModProfileInfo(), this.aRy, var1, null);
   }

   public void aoe() {
      this.c(this.aRy.getModProfileInfo(), this.aRy);
   }

   public void a(YB var1, Yl var2, Executor var3, net.badlion.clientcommon.util.ac<Yl> var4) {
      if (!var1.isPreset()) {
         if (var1.getName() == null) {
            LOGGER.catching(new RuntimeException("Null profile"));
         }

         var3.execute(new YG(this, var1, var2, var4));
      }
   }

   public void c(YB var1, Yl var2) {
      this.b(var1, var2, (net.badlion.clientcommon.util.ac<Yl>)null);
   }

   public void b(YB var1, Yl var2, net.badlion.clientcommon.util.ac<Yl> var3) {
      this.a(var1, var2, this.aRv, var3);
   }

   public void shutdown() {
      this.xl();
      this.aRv.shutdown();

      try {
         if (!this.aRv.awaitTermination(1L, TimeUnit.MINUTES)) {
            LOGGER.error("Config save thread failed to finish in time");
         }
      } catch (InterruptedException var2) {
      }
   }

   public void b(YB var1, String var2) {
      if (!var2.equals(var1.getName())) {
         if (!new File(this.aRt, FilenameUtils.getName(var1.getName() + ".zip")).renameTo(new File(this.aRt, FilenameUtils.getName(var2 + ".zip")))) {
            LOGGER.error("Failed to move profile for rename!");
         }

         File var3 = new File(this.aRt, FilenameUtils.getName(var1.getName() + ".png"));
         if (var3.isFile() && !var3.renameTo(new File(this.aRt, FilenameUtils.getName(var2 + ".png")))) {
            LOGGER.error("Failed to move image for rename!");
         }

         this.aRA.remove(var1.getName());
         var1.setName(var2);
         this.aRA.put(var2, var1);
         this.c(var1, null);
         this.anX();
      }
   }

   public void l(YB var1) {
      String var2 = var1.getName();
      if (var2.equals(this.aRy.getModProfileInfo().getName())) {
         try {
            this.aRx = true;
            this.aof();
         } finally {
            this.aRx = false;
         }
      } else {
         this.profiles.remove(var1);
         this.aRA.remove(var2);
         if (!new File(this.aRt, FilenameUtils.getName(var2 + ".zip")).delete()) {
            LOGGER.error("Failed to delete mod profile zip file for profile: {}", var1.getName());
         }

         if (!new File(this.aRt, FilenameUtils.getName(var2 + ".png")).delete()) {
            LOGGER.error("Failed to delete mod profile icon for profile: {}", var1.getName());
         }

         this.anX();
      }
   }

   public void aof() {
      Yl var1 = this.aRy;
      YB var2 = var1.getModProfileInfo();
      String var3 = var2.getName();
      YB var4 = null;

      for (YB var6 : this.profiles) {
         if (!var6.getName().equals(var3)) {
            var4 = var6;
            break;
         }
      }

      if (var4 != null) {
         boolean var7 = this.j(var4);
         if (!var7) {
            if (db.jl != null) {
               db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Mod Profiles")).lN("Failed to delete mod profile!").byS());
            }

            return;
         }

         this.profiles.remove(var2);
         this.aRA.remove(var3);
      } else {
         this.profiles.remove(var2);
         this.aRA.remove(var3);
         this.aoa();
      }

      if (!new File(this.aRt, FilenameUtils.getName(var3 + ".zip")).delete()) {
         LOGGER.error("Failed to delete active mod profile zip file: {}", var3);
      }

      if (!new File(this.aRt, FilenameUtils.getName(var3 + ".png")).delete()) {
         LOGGER.error("Failed to delete active mod profile icon: {}", var3);
      }

      this.anX();
   }

   public String m(YB var1) {
      String var2 = var1.getName();
      if (!this.aRA.containsKey(var2)) {
         return var2;
      } else {
         int var3 = 1;

         while (this.aRA.containsKey(var2 + " " + var3)) {
            var3++;
         }

         return var2 + " " + var3;
      }
   }

   @aBP
   public static void callRenderGame() {
      aRL = true;
      boolean var0 = db.getInstance().fr().ordinal() < aBS.v1_16_5.ordinal();
      if (var0) {
         db.iW.aep();
         db.iW.adX();
      }

      boolean var1 = db.getInstance().fr().is1_21_6AndUp();
      if (var1) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.identity();
      }

      db.jn.b(net.badlion.clientcommon.util.bk.b.GUI_INGAME_BLUR);
      if (var1) {
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }

      yM var2 = db.getInstance().fI().Ac();
      if (var2 != null) {
         var2.aE(true);
      }

      db.iY.afs().bCq();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 900.0F);
      fC var3 = new fC();
      db.getInstance().getWrapper().getActiveModProfile().passEvent(var3);
      db.iW.aeq();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -900.0F);
      db.iW.adT();
      net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
      db.jn.b(net.badlion.clientcommon.util.bk.b.GUI_INGAME);
      net.badlion.clientcommon.util.h.cCx = false;
      db.iW.adY();
      KE.Lf();
      if (var0) {
         db.iW.aeo();
      }

      aRL = false;
      aaU var4 = db.getInstance().getWrapper().getActiveModProfile().getDebugOverlayMod();
      if (var4.isEnabled() && var4.apU()) {
         var4.apT();
      }

      if (db.getInstance().fr().is1_21AndUp()) {
         db.iW.aea();
      }
   }

   public void a(YB var1, BufferedImage var2) {
      try (FileOutputStream var3 = new FileOutputStream(new File(this.aRt, FilenameUtils.getName(var1.getName() + ".png")))) {
         ImageIO.write(var2, "png", var3);
      } catch (Exception var16) {
         LOGGER.warn("Failed to save mod profile icon for '" + var1.getName() + "' : " + var16.getMessage(), var16);
      }
   }

   public void n(YB var1) {
      if (var1.kr() == null) {
         String var2 = "mod-profile-" + var1.randomUUID();
         if (db.jl.md(var2)) {
            var1.fb(var2);
         } else {
            File var3 = new File(this.aRt, FilenameUtils.getName(var1.getName() + ".png"));
            if (var3.isFile()) {
               try {
                  BufferedImage var4 = ImageIO.read(var3);
                  if (var4 != null) {
                     db.jl.e(var2, var4);
                     var1.fb(var2);
                     return;
                  }
               } catch (Exception var5) {
                  LOGGER.catching(var5);
               }
            }

            if (var1.anR() != null) {
               db.jl.d(var2, var1.anR(), true);
               var1.fb(var2);
            } else {
               var1.fb(gP.wE.nz());
            }
         }
      }
   }

   public void a(File var1, String var2, String var3) {
      this.aRN.lock();
      File var4 = null;

      try {
         if (var1.isFile()) {
            var4 = new File(this.aRt, FilenameUtils.getName(var1.getName() + ".BACKUP"));
            if (var4.exists()) {
               var4.delete();
            }

            Files.copy(var1.toPath(), var4.toPath());
         }

         HashMap var5 = new HashMap();
         var5.put("create", "true");
         URI var6 = new URI("jar:file", null, "//" + net.badlion.clientcommon.util.cE.u(var1.getAbsolutePath(), false), null);

         try (FileSystem var7 = FileSystems.newFileSystem(var6, var5)) {
            if (var2 != null) {
               Path var9 = var7.getPath("/info.json");
               Files.write(var9, var2.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }

            if (var3 != null) {
               Path var30 = var7.getPath("/data.json");
               Files.write(var30, var3.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }
         } catch (Throwable var28) {
            if (var4 != null) {
               Files.copy(var4.toPath(), var1.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            throw new Exception("Failed to write to zip file, Mostly likely it got corrupted", var28);
         }
      } finally {
         this.aRN.unlock();
         if (var4 != null) {
            Files.delete(var4.toPath());
         }
      }
   }

   public YB a(File var1, ZipFile var2) {
      try {
         ZipEntry var3 = var2.getEntry("info.json");

         YB var4;
         try (InputStream var5 = var2.getInputStream(var3)) {
            var4 = this.a(var5, YB.class);
         }

         if (var4 != null) {
            if (!var1.getName().equals(var4.getName() + ".zip")) {
               dE var19 = db.getInstance().fu();
               boolean var20 = var19.hN().equals(var4.getName());
               var4.setName(var1.getName().replace(".zip", ""));
               if (var20) {
                  var19.Q(var4.getName());
                  db.getInstance().fB();
               }

               this.c(var4, null);
            }

            return var4;
         }
      } catch (Exception var18) {
         LOGGER.error("Failed to read " + var2.getName());
      }

      return null;
   }

   public Yl a(ZipFile var1, YB var2) {
      try {
         ZipEntry var3 = var1.getEntry("data.json");

         Object var8;
         try (InputStream var4 = var1.getInputStream(var3)) {
            if (var2.anI() == 12) {
               return this.a(var4, Yl.class);
            }

            JsonObject var6 = this.a(var4, JsonObject.class);
            Pair var7 = this.a(null, var6, var2);
            if ((Boolean)var7.getA()) {
               boolean var26 = false;
               if (var7.getB() != null) {
                  var6 = (JsonObject)var7.getB();
                  var26 = true;
               }

               Yl var9 = (Yl)this.ce.fromJson(var6, Yl.class);
               if (var26) {
                  var2.k(12);
                  this.c(var2, var9);
               }

               return var9;
            }

            LOGGER.error("Failed to migrate " + var1.getName());
            var8 = null;
         }

         return (Yl)var8;
      } catch (Exception var24) {
         LOGGER.error("Failed to read " + var1.getName(), var24);
         return null;
      }
   }

   public <T> T a(InputStream var1, Class<T> var2) {
      return (T)this.ce.fromJson(net.badlion.clientcommon.util.x.j(var1), var2);
   }

   private String k(Yl var1) {
      try {
         return this.ce.toJson(var1);
      } catch (Exception var7) {
         LOGGER.error("Could not serialize mod profile");
         LOGGER.catching(var7);
         if (var7 instanceof IllegalArgumentException && var7.getMessage().contains("NaN")) {
            for (f var4 : var1.getBoxes()) {
               try {
                  LOGGER.warn("NAN DEBUG > " + var4.getIdentifier() + " > " + this.ce.toJson(var4));
               } catch (Exception var6) {
                  LOGGER.error("NaN debug failed: " + var4.getIdentifier() + " > " + var6.getMessage(), var6);
               }
            }
         }

         return null;
      }
   }

   public void fd(String var1) {
      try {
         JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
         ArrayList var3 = new ArrayList();
         this.aRy.resetForcableValues();

         for (Entry var5 : var2.entrySet()) {
            String var6 = (String)var5.getKey();
            String var7 = ZW.aSQ.get(var6);
            if (var7 != null) {
               var6 = var7;
            }

            this.aRE.put(var6, (JsonElement)var5.getValue());

            for (Yq var9 : this.getActiveModProfile().getAllMods()) {
               if (var9.getName().equalsIgnoreCase(var6)) {
                  JsonObject var10 = ((JsonElement)var5.getValue()).getAsJsonObject();
                  if (var10.has("disabled") && var10.get("disabled").getAsBoolean()) {
                     var9.setForceDisabled(true);
                     var3.add(var9.getDisplayName());
                  }

                  if (var10.has("extra_data")) {
                     for (Entry var12 : var10.getAsJsonObject("extra_data").entrySet()) {
                        JsonObject var13 = ((JsonElement)var12.getValue()).getAsJsonObject();
                        if (var13.has("disabled") && var13.get("disabled").getAsBoolean()) {
                           var9.handleForce((String)var12.getKey(), false);
                        } else if (var13.has("forced") && var13.get("forced").getAsBoolean()) {
                           var9.handleForce((String)var12.getKey(), true);
                        }
                     }
                  }

                  if (var10.has("settings")) {
                     for (Entry var17 : var10.getAsJsonObject("settings").entrySet()) {
                        var9.handleModServerSetting((String)var17.getKey(), (JsonElement)var17.getValue(), true);
                     }
                  }
                  break;
               }
            }
         }

         if (var3.size() > 0) {
            try {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Disabled Mods"))
                        .lN(LC.b("The following mods are disabled on this server: {0}", StringUtils.join(var3, ", ")))
                        .a(aHH.a.INFO)
                        .byS()
                  );
            } catch (Exception var14) {
            }
         }
      } catch (Exception var15) {
         LOGGER.error("Failed to parse disabled mods: " + var15.getMessage(), var15);
      }
   }

   public void aog() {
      if (!this.aRE.isEmpty()) {
         for (Entry var2 : this.aRE.entrySet()) {
            this.aRE.put((String)var2.getKey(), (JsonElement)var2.getValue());
            String var3 = (String)var2.getKey();

            for (Yq var5 : this.getActiveModProfile().getAllMods()) {
               if (var5.getName().equalsIgnoreCase(var3)) {
                  JsonObject var6 = ((JsonElement)var2.getValue()).getAsJsonObject();
                  if (var6.has("disabled") && var6.get("disabled").getAsBoolean()) {
                     var5.setForceDisabled(true);
                  }

                  if (var6.has("extra_data")) {
                     for (Entry var8 : var6.getAsJsonObject("extra_data").entrySet()) {
                        JsonObject var9 = ((JsonElement)var8.getValue()).getAsJsonObject();
                        if (var9.has("disabled") && var9.get("disabled").getAsBoolean()) {
                           var5.handleForce((String)var8.getKey(), false);
                        } else if (var9.has("forced") && var9.get("forced").getAsBoolean()) {
                           var5.handleForce((String)var8.getKey(), true);
                        }
                     }
                  }

                  if (var6.has("settings")) {
                     for (Entry var11 : var6.getAsJsonObject("settings").entrySet()) {
                        var5.handleModServerSetting((String)var11.getKey(), (JsonElement)var11.getValue(), false);
                     }
                  }
                  break;
               }
            }
         }
      }
   }

   public void aoh() {
      if (this.aRD != null) {
         this.aRD = null;

         for (Yq var2 : this.getActiveModProfile().getAllMods()) {
            var2.handleDisallowedMods(null);
         }
      }
   }

   public Map<String, aGE> aoi() {
      return this.aRD;
   }

   public void i(Map<String, aGE> var1) {
      this.aRD = var1;
   }

   public Map<String, JsonElement> aoj() {
      return this.aRE;
   }

   private void b(List<File> var1, List<File> var2, List<File> var3) {
      ArrayList var4 = new ArrayList();

      for (File var6 : var1) {
         var4.add(db.jp.b(new YH(this, var6, var2)));
      }

      for (Future var15 : var4) {
         try {
            Yl var7 = (Yl)var15.get();
            if (var7 != null) {
               YB var8 = var7.getModProfileInfo();
               File var9 = new File(this.aRt, FilenameUtils.getName(var8.getName() + ".zip"));
               this.a(var9, this.ce.toJson(var8), this.ce.toJson(var7));
               File var10 = new File(this.aRt, FilenameUtils.getName(var8.getName() + ".json"));
               File var11 = new File(this.aRt, FilenameUtils.getName(var10.getName() + ".MIGRATED"));
               boolean var12 = var10.renameTo(var11);
               if (!var12) {
                  LOGGER.error("Failed to move migrated json");
               } else {
                  var3.add(var9);
               }
            }
         } catch (Exception var13) {
            LOGGER.warn("Error loading mod profile async");
            LOGGER.catching(var13);
         }
      }
   }

   private Pair<Boolean, Yl> o(File var1) {
      JsonObject var2;
      YB var3;
      try (BufferedReader var4 = net.badlion.clientcommon.util.x.w(var1)) {
         LOGGER.error("Loading from file the following profile: " + var1.getName());
         var2 = (JsonObject)this.ce.fromJson(var4, JsonObject.class);
         var3 = (YB)this.ce.fromJson(var2, YB.class);
      } catch (Exception var19) {
         LOGGER.error("Failed to load Badlion Client Mod Profile: " + var1.getName());
         LOGGER.catching(var19);
         return new Pair<>(Boolean.FALSE, null);
      }

      try {
         Pair var20 = this.a(var1, var2, var3);
         if (!(Boolean)var20.getA()) {
            return Pair.of(Boolean.FALSE, null);
         } else {
            boolean var21 = false;
            if (var20.getB() != null) {
               var2 = (JsonObject)var20.getB();
               var21 = true;
            }

            Yl var6 = (Yl)this.ce.fromJson(var2, Yl.class);
            var6.setModProfileInfo(var3);
            if (var21) {
               var3.k(12);
            }

            var3.setName(var1.getName().replace(".json", "").replace(".backup", ""));
            return new Pair<>(Boolean.TRUE, var6);
         }
      } catch (Exception var16) {
         LOGGER.error("Failed to load migrated Badlion Client Mod Profile: " + var1.getName());
         LOGGER.catching(var16);
         return new Pair<>(Boolean.FALSE, null);
      }
   }

   public Pair<Boolean, JsonObject> a(File var1, JsonObject var2, YB var3) {
      int var4 = 1;
      int var5 = 3;
      if (var3.anI() != null) {
         var4 = var3.anI();
      }

      if (var3.anJ() != null) {
         var5 = var3.anJ();
      }

      if (var4 < 3) {
         if (var1 != null && !var1.renameTo(new File(this.aRt, FilenameUtils.getName(var1.getName() + ".OUTDATED")))) {
            LOGGER.error("Failed to rename profile to outdated!");
         }

         return Pair.of(Boolean.FALSE, null);
      } else if (var4 > 12 && var5 > 12) {
         if (var1 != null) {
            LOGGER.error(var1.getName() + " is made for a newer version!");
         }

         return Pair.of(Boolean.FALSE, null);
      } else if (var4 < 12) {
         if (var1 != null) {
            LOGGER.info(var1.getName() + " is outdated and will be migrated");
         }

         for (int var6 = var4 + 1; var6 <= 12; var6++) {
            var2 = this.a(var6, var2);
            if (var2 == null) {
               return new Pair<>(Boolean.FALSE, null);
            }
         }

         return Pair.of(Boolean.TRUE, var2);
      } else {
         return Pair.of(Boolean.TRUE, null);
      }
   }

   private JsonObject a(int var1, JsonObject var2) {
      LOGGER.info("Migrate to version " + var1);
      List var3 = this.aRF.get(var1);
      if (var3 != null) {
         for (ZR var5 : var3) {
            var2 = var5.j(var2);
         }
      }

      Yl var8 = (Yl)this.ce.fromJson(var2, Yl.class);
      List var9 = this.aRG.get(var1);
      if (var9 != null) {
         for (ZS var7 : var9) {
            var8 = var7.r(var8);
         }
      }

      return !this.a(var8, var1) ? null : (JsonObject)this.ce.toJsonTree(var8);
   }

   private boolean a(Object var1, int var2) {
      if (var1.getClass() != null && var1.getClass().getPackage() != null && var1.getClass().getPackage().getName().contains("net.badlion")) {
         boolean var3 = true;

         try {
            Class var4 = var1.getClass();
            if (var4.equals(Yl.class)) {
               var4 = var1.getClass().getSuperclass();
            }

            if (var4.isEnum()) {
               return true;
            } else {
               for (Field var8 : var4.getDeclaredFields()) {
                  if (!Modifier.isStatic(var8.getModifiers()) && !Modifier.isTransient(var8.getModifiers())) {
                     if (!var8.isAccessible()) {
                        var8.setAccessible(true);
                     }

                     Object var9 = var8.get(var1);
                     if (!var8.isAnnotationPresent(ZU.class)) {
                        if (var9 instanceof Collection) {
                           for (Object var20 : (Collection)var9) {
                              var3 = this.a(var20, var2);
                              if (!var3) {
                                 break;
                              }
                           }
                        } else if (var9 != null) {
                           var3 = this.a(var9, var2);
                        }
                     } else {
                        ZU var10 = var8.getAnnotation(ZU.class);
                        if (var10.apb() == var2) {
                           Object[] var11 = new Object[var10.apd().length];
                           int var12 = 0;

                           for (String var16 : var10.apd()) {
                              Field var17 = var1.getClass().getDeclaredField(var16);
                              if (!var17.isAccessible()) {
                                 var17.setAccessible(true);
                              }

                              var11[var12++] = var17.get(var1);
                           }

                           var8.set(var1, var10.apc().migration().e(var11));
                        }
                     }

                     if (!var3) {
                        break;
                     }
                  }
               }

               return var3;
            }
         } catch (Exception var18) {
            LOGGER.catching(var18);
            return false;
         }
      } else {
         return true;
      }
   }

   public boolean C(Object var1) {
      if (var1.getClass() == null || var1.getClass().getPackage() == null || !var1.getClass().getPackage().getName().contains("net.badlion")) {
         return true;
      } else if (this.aRy == null) {
         return true;
      } else {
         boolean var2 = true;

         try {
            Class var3 = var1.getClass();
            if (var3.equals(Yl.class)) {
               var3 = var1.getClass().getSuperclass();
            }

            if (var3.isEnum()) {
               return true;
            }

            if (var3.isAnnotationPresent(aBX.class)) {
               aBX var4 = var3.getAnnotation(aBX.class);
               if (var4.bpW().startsWith("4.4")) {
                  this.aRI.put(var3, var4.bpW());
               }
            }

            for (Field var7 : var3.getDeclaredFields()) {
               if (!Modifier.isStatic(var7.getModifiers()) && !Modifier.isTransient(var7.getModifiers())) {
                  if (!var7.isAccessible()) {
                     var7.setAccessible(true);
                  }

                  Object var8 = var7.get(var1);
                  if (var7.isAnnotationPresent(aBX.class)) {
                     aBX var9 = var7.getAnnotation(aBX.class);
                     if (var9.bpW().startsWith("4.4")) {
                        Object var10 = this.aRJ.get(var3);
                        if (var10 == null) {
                           this.aRJ.put(var3, (Map<String, String>)(var10 = new HashMap()));
                        }

                        if (!var9.bpX().isEmpty()) {
                           Field var11 = var3.getDeclaredField(var9.bpX());
                           var11.setAccessible(true);
                           Object var12 = var11.get(var1);
                           if (var12 instanceof MutableBoolean) {
                              MutableBoolean var13 = (MutableBoolean)var12;
                              if (var13.isFalse()) {
                                 continue;
                              }
                           }
                        }

                        var10.put(var7.getName(), var9.bpW());
                     }
                  } else if (var8 instanceof Collection) {
                     for (Object var17 : (Collection)var8) {
                        var2 = this.C(var17);
                        if (!var2) {
                           break;
                        }
                     }
                  } else if (var8 != null) {
                     var2 = this.C(var8);
                  }

                  if (!var2) {
                     break;
                  }
               }
            }
         } catch (Exception var14) {
            LOGGER.catching(var14);
         }

         return var2;
      }
   }

   public Map<Class<? extends Yq>, String> aok() {
      return this.aRI;
   }

   public Set<Class<? extends Yq>> aol() {
      String var1 = this.aRK == null ? db.getInstance().fu().gS() : this.aRK;
      boolean var2 = !var1.startsWith("4.4");
      HashSet var3 = new HashSet();

      for (Entry var5 : this.aRI.entrySet()) {
         if (var2 || net.badlion.clientcommon.util.cy.ag(var1, (String)var5.getValue())) {
            var3.add(var5.getKey());
         }
      }

      for (Entry var10 : this.aRJ.entrySet()) {
         if (!((Map)var10.getValue()).isEmpty()) {
            boolean var6 = var2;
            if (!var2) {
               for (Entry var8 : ((Map)var10.getValue()).entrySet()) {
                  if (net.badlion.clientcommon.util.cy.ag(var1, (String)var8.getValue())) {
                     var6 = true;
                     break;
                  }
               }
            }

            if (var6) {
               var3.add(var10.getKey());
            }
         }
      }

      return var3;
   }

   public Map<Class<? extends Yq>, Map<String, String>> aom() {
      return this.aRJ;
   }

   public boolean v(Class<? extends Yq> var1) {
      Map var2 = this.aRJ.get(var1);
      return var2 != null && !var2.isEmpty();
   }

   public net.badlion.a.a aon() {
      return this.aRH;
   }

   public File aoo() {
      return this.aRt;
   }

   public Yl getActiveModProfile() {
      return this.aRy;
   }

   public List<YB> wa() {
      return this.profiles;
   }

   public List<YB> aop() {
      return this.aRB;
   }

   public Gson aoq() {
      return this.ce;
   }

   public void fe(String var1) {
      this.aRK = var1;
   }

   private static final class a {
      final List<File> aRV = new ArrayList<>();
      final List<File> Dv = new ArrayList<>();
      final List<File> aRW = new ArrayList<>();
      File aRX;
      String aRY;
      volatile Yl aRZ;
      volatile boolean aSa;

      private a() {
      }
   }
}
