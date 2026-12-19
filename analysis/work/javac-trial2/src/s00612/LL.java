package net.badlion.a;

class LL implements Runnable {
   LL(LJ var1, String var2) {
      this.atq = var1;
      this.aqX = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
   }
}
