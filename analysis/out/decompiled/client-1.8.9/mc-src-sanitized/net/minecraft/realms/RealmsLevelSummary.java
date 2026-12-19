package net.minecraft.realms;

public class RealmsLevelSummary implements Comparable<RealmsLevelSummary> {
   private ats levelSummary;

   public RealmsLevelSummary(ats var1) {
      this.levelSummary = snowman;
   }

   public int getGameMode() {
      return this.levelSummary.f().a();
   }

   public String getLevelId() {
      return this.levelSummary.a();
   }

   public boolean hasCheats() {
      return this.levelSummary.h();
   }

   public boolean isHardcore() {
      return this.levelSummary.g();
   }

   public boolean isRequiresConversion() {
      return this.levelSummary.d();
   }

   public String getLevelName() {
      return this.levelSummary.b();
   }

   public long getLastPlayed() {
      return this.levelSummary.e();
   }

   public int compareTo(ats var1) {
      return this.levelSummary.a(snowman);
   }

   public long getSizeOnDisk() {
      return this.levelSummary.c();
   }

   public int compareTo(RealmsLevelSummary var1) {
      if (this.levelSummary.e() < snowman.getLastPlayed()) {
         return 1;
      } else {
         return this.levelSummary.e() > snowman.getLastPlayed() ? -1 : this.levelSummary.a().compareTo(snowman.getLevelId());
      }
   }
}
