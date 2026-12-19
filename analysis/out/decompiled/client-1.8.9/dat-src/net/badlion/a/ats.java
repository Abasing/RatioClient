package net.badlion.a;

class ats implements net.badlion.clientcommon.util.cx<Boolean> {
   ats(atn var1) {
      this.bZf = var1;
   }

   public void f(Boolean var1) {
      atn.a(this.bZf, false);
      atn.a(this.bZf).bcv().setValue(var1);
      atn.c(this.bZf).update(var1);
   }
}
