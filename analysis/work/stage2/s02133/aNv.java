package net.badlion.a;

public enum aNv {
   NONE("none"),
   SHADOW("shadow"),
   SHADOW_COMP("shadowcomp"),
   PREPARE("prepare"),
   GBUFFERS("gbuffers"),
   COMPOSITE("composite"),
   DEFERRED("deferred"),
   FINAL("final");

   public final String key;

   private aNv(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }
}
