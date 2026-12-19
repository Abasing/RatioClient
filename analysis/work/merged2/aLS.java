package net.badlion.a;

public enum als {
   NONE,
   SIMPLIFIED,
   LEGAL_MAP;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
