package net.badlion.a;

final class ayz implements ET {
   @Override
   public boolean a(CharSequence var1) {
      try {
         Integer.parseInt(var1.toString());
         return true;
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   public boolean g(char var1) {
      return Character.isDigit(var1);
   }
}
