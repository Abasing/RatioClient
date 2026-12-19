package net.badlion.a;

public enum alu {
   LEGAL_MAP,
   HYPIXEL,
   CUSTOM;

   @Override
   public String toString() {
      return net.badlion.clientcommon.util.cm.toTitleCase(this.name().replace("_", " "));
   }
}
