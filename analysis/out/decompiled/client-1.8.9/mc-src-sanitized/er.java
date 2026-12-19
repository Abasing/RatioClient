import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class er extends MessageToByteEncoder<ByteBuf> {
   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      int snowman = snowman.readableBytes();
      int snowmanx = em.a(snowman);
      if (snowmanx > 3) {
         throw new IllegalArgumentException("unable to fit " + snowman + " into " + 3);
      } else {
         em snowmanxx = new em(snowman);
         snowmanxx.ensureWritable(snowmanx + snowman);
         snowmanxx.b(snowman);
         snowmanxx.writeBytes(snowman, snowman.readerIndex(), snowman);
      }
   }
}
