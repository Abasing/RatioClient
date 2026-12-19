package net.badlion.a;

public enum alq {
   NEVER,
   LEAP_HELD,
   ALWAYS;

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
