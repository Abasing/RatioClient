package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public class anN {
   private static final anI bCi = aQu();
   private static Map<String, anN> bCj = null;
   private final String bCk;
   private final String petName;
   private final anM bCl;
   private final int bCm;
   private final float bCn;

   private anN(String var1, anM var2) {
      this.bCk = var1;
      this.petName = if(var1);
      this.bCl = var2;
      this.bCm = ig(var1);
      this.bCn = ih(var1);
   }

   private static String if(String var0) {
      return bCi.bBG.getOrDefault(var0, net.badlion.clientcommon.util.cm.toTitleCase(var0.replace("_", " ").toLowerCase()));
   }

   private static int ig(String var0) {
      anI.a var1 = bCi.bBE.get(var0);
      return var1 != null && var1.bBJ != null ? var1.bBJ : 100;
   }

   private static float ih(String var0) {
      anI.a var1 = bCi.bBE.get(var0);
      return var1 != null && var1.bBK != null ? var1.bBK : 1.0F;
   }

   public static synchronized void aQs() {
      if (!isLoaded() && ais.bhx.aGh()) {
         bCj = a(bCi);
      }
   }

   public static boolean isLoaded() {
      return bCj != null;
   }

   public static anN[] aQt() {
      return bCj.values().toArray(new anN[0]);
   }

   public static Optional<anN> ofId(String var0) {
      return Optional.ofNullable(bCj.get(var0));
   }

   public static Optional<anN> ii(String var0) {
      return Arrays.stream(aQt()).filter(var1 -> var1.getName().equalsIgnoreCase(var0)).findAny();
   }

   public static Optional<anN> ij(String var0) {
      return Arrays.stream(aQt()).filter(var1 -> var1.getName().equals(var0)).findAny();
   }

   private static Map<String, anN> a(anI var0) {
      HashMap var1 = new HashMap(var0.bBF.size());

      for (Entry var3 : var0.bBF.entrySet()) {
         var1.put(var3.getKey(), new anN((String)var3.getKey(), anM.ie((String)var3.getValue())));
      }

      Map var8 = ais.bhx.aFK();

      for (aoH var4 : var8.values()) {
         Vg var5 = var4.BB();
         List var6 = var5.dB(false);
         String var7 = var4.getInternalName().split(";")[0];
         if (var5.getDisplayName().contains("[Lvl ") && var6.size() > 0 && !((String)var6.get(0)).contains("Pet") && !var1.containsKey(var7)) {
            var1.put(var7, new anN(var7, anM.aQr()));
         }
      }

      return Collections.unmodifiableMap(var1);
   }

   private static anI aQu() {
      InputStream var0 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/pets.json");
      if (var0 != null) {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.j(var0)) {
            return (anI)db.iQ.fromJson(var1, anI.class);
         } catch (Exception var15) {
            throw new IllegalStateException("Unable to load the pet data file!", var15);
         }
      } else {
         throw new IllegalStateException("Unable to load the pet data file!");
      }
   }

   public boolean gS(String var1) {
      return this.getId().equals(var1);
   }

   public String getId() {
      return this.bCk;
   }

   public String getName() {
      return this.petName;
   }

   public boolean d(ajX var1) {
      return this.bCl.b(var1);
   }

   public boolean e(ajX var1) {
      return this.bCl.c(var1);
   }

   public int aQv() {
      return this.bCm;
   }

   public float aQw() {
      return this.bCn;
   }
}
