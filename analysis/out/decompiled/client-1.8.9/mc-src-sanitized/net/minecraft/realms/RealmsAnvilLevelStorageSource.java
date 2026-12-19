package net.minecraft.realms;

import com.google.common.collect.Lists;
import java.util.List;

public class RealmsAnvilLevelStorageSource {
   private atr levelStorageSource;

   public RealmsAnvilLevelStorageSource(atr var1) {
      this.levelStorageSource = snowman;
   }

   public String getName() {
      return this.levelStorageSource.a();
   }

   public boolean levelExists(String var1) {
      return this.levelStorageSource.f(snowman);
   }

   public boolean convertLevel(String var1, nu var2) {
      return this.levelStorageSource.a(snowman, snowman);
   }

   public boolean requiresConversion(String var1) {
      return this.levelStorageSource.b(snowman);
   }

   public boolean isNewLevelIdAcceptable(String var1) {
      return this.levelStorageSource.d(snowman);
   }

   public boolean deleteLevel(String var1) {
      return this.levelStorageSource.e(snowman);
   }

   public boolean isConvertible(String var1) {
      return this.levelStorageSource.a(snowman);
   }

   public void renameLevel(String var1, String var2) {
      this.levelStorageSource.a(snowman, snowman);
   }

   public void clearAll() {
      this.levelStorageSource.d();
   }

   public List<RealmsLevelSummary> getLevelList() throws atq {
      List<RealmsLevelSummary> snowman = Lists.newArrayList();

      for (ats snowmanx : this.levelStorageSource.b()) {
         snowman.add(new RealmsLevelSummary(snowmanx));
      }

      return snowman;
   }
}
