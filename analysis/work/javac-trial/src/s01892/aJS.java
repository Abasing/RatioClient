package net.badlion.a;

public class aJS extends aKa<aJR> {
   @Override
   protected boolean a(aJZ<aJR> var1) {
      return ((aJR)var1.bDJ()).bDG() == aJR.a.OPEN_PARENTHESIS;
   }

   @Override
   protected boolean b(aJZ<aJR> var1) {
      return ((aJR)var1.bDJ()).bDG() == aJR.a.CLOSE_PARENTHESIS;
   }

   @Override
   protected boolean c(aJZ<aJR> var1) {
      return ((aJR)var1.bDJ()).bDG() == aJR.a.COMMA || ((aJR)var1.bDJ()).bDG() == aJR.a.OPERATOR;
   }

   @Override
   protected int d(aJZ<aJR> var1) {
      return ((aJR)var1.bDJ()).bDH();
   }
}
