package mc;
class bho$2 implements Runnable {
   bho$2(bho var1, bhn var2) {
      this.this$0 = var1;
      this.val$chunkcompiletaskgenerator = var2;
   }

   @Override
   public void run() {
      bho.a(this.this$0).remove(this.val$chunkcompiletaskgenerator);
   }
}
