import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class ef {
   private final Cipher a;
   private byte[] b = new byte[0];
   private byte[] c = new byte[0];

   protected ef(Cipher var1) {
      this.a = snowman;
   }

   private byte[] a(ByteBuf var1) {
      int snowman = snowman.readableBytes();
      if (this.b.length < snowman) {
         this.b = new byte[snowman];
      }

      snowman.readBytes(this.b, 0, snowman);
      return this.b;
   }

   protected ByteBuf a(ChannelHandlerContext var1, ByteBuf var2) throws ShortBufferException {
      int snowman = snowman.readableBytes();
      byte[] snowmanx = this.a(snowman);
      ByteBuf snowmanxx = snowman.alloc().heapBuffer(this.a.getOutputSize(snowman));
      snowmanxx.writerIndex(this.a.update(snowmanx, 0, snowman, snowmanxx.array(), snowmanxx.arrayOffset()));
      return snowmanxx;
   }

   protected void a(ByteBuf var1, ByteBuf var2) throws ShortBufferException {
      int snowman = snowman.readableBytes();
      byte[] snowmanx = this.a(snowman);
      int snowmanxx = this.a.getOutputSize(snowman);
      if (this.c.length < snowmanxx) {
         this.c = new byte[snowmanxx];
      }

      snowman.writeBytes(this.c, 0, this.a.update(snowmanx, 0, snowman, this.c));
   }
}
