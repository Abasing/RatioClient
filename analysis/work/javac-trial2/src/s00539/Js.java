package net.badlion.a;

public abstract class Js {
   private transient IR fallback;

   public IR JI() {
      if (this.fallback == null) {
         this.fallback = db.getInstance().fI().zX().HX();
      }

      return this.fallback;
   }
}
