package net.badlion.a;

import java.util.ArrayList;

public class aPR implements Wq {
   private final aze cWa;

   public aPR(aze var1) {
      this.cWa = var1;
   }

   @Override
   public Xl[] afH() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.cWa.a.a.length; var2++) {
         var1.add(new aQu(this.cWa.a.a[var2]));
      }

      return var1.toArray(new Xl[0]);
   }

   @Override
   public void a(Xl[] var1) {
      aln var2 = this.cWa.a;

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2.a[var3] = ((aQu)var1[var3]).bJH();
      }

      for (int var4 = 0; var4 < 4; var4++) {
         var2.formattedText[var4] = null;
         var2.unformattedText[var4] = null;
      }
   }

   @Override
   public void do(int var1) {
      this.cWa.a.f = var1;
   }

   @Override
   public int afI() {
      return this.cWa.a.f;
   }

   @Override
   public void close() {
      this.cWa.m();
   }
}
