import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class en extends ByteToMessageDecoder {
   private static final Logger a = LogManager.getLogger();
   private static final Marker b = MarkerManager.getMarker("PACKET_RECEIVED", ek.b);
   private final fg c;

   public en(fg var1) {
      this.c = snowman;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (snowman.readableBytes() != 0) {
         em snowman = new em(snowman);
         int snowmanx = snowman.e();
         ff snowmanxx = ((el)snowman.channel().attr(ek.c).get()).a(this.c, snowmanx);
         if (snowmanxx == null) {
            throw new IOException("Bad packet id " + snowmanx);
         } else {
            snowmanxx.a(snowman);
            if (snowman.readableBytes() > 0) {
               throw new IOException(
                  "Packet "
                     + ((el)snowman.channel().attr(ek.c).get()).a()
                     + "/"
                     + snowmanx
                     + " ("
                     + snowmanxx.getClass().getSimpleName()
                     + ") was larger than I expected, found "
                     + snowman.readableBytes()
                     + " bytes extra whilst reading packet "
                     + snowmanx
               );
            } else {
               snowman.add(snowmanxx);
               if (a.isDebugEnabled()) {
                  a.debug(b, " IN: [{}:{}] {}", new Object[]{snowman.channel().attr(ek.c).get(), snowmanx, snowmanxx.getClass().getName()});
               }
            }
         }
      }
   }
}
