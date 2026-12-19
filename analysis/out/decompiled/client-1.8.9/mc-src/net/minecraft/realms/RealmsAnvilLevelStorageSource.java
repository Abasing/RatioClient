package net.minecraft.realms;

import com.google.common.collect.Lists;
import java.util.List;

public class RealmsAnvilLevelStorageSource {
   private atr levelStorageSource;

   public RealmsAnvilLevelStorageSource(atr var1) {
      this.levelStorageSource = ☃;
   }

   public String getName() {
      return this.levelStorageSource.a();
   }

   public boolean levelExists(String var1) {
      return this.levelStorageSource.f(☃);
   }

   public boolean convertLevel(String var1, nu var2) {
      return this.levelStorageSource.a(☃, ☃);
   }

   public boolean requiresConversion(String var1) {
      return this.levelStorageSource.b(☃);
   }

   public boolean isNewLevelIdAcceptable(String var1) {
      return this.levelStorageSource.d(☃);
   }

   public boolean deleteLevel(String var1) {
      return this.levelStorageSource.e(☃);
   }

   public boolean isConvertible(String var1) {
      return this.levelStorageSource.a(☃);
   }

   public void renameLevel(String var1, String var2) {
      this.levelStorageSource.a(☃, ☃);
   }

   public void clearAll() {
      this.levelStorageSource.d();
   }

   public List<RealmsLevelSummary> getLevelList() throws atq {
      List<RealmsLevelSummary> ☃ = Lists.newArrayList();

      for (ats ☃x : this.levelStorageSource.b()) {
         ☃.add(new RealmsLevelSummary(☃x));
      }

      return ☃;
   }
}
