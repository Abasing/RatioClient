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
      this.c = ☃;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (☃.readableBytes() != 0) {
         em ☃ = new em(☃);
         int ☃x = ☃.e();
         ff ☃xx = ((el)☃.channel().attr(ek.c).get()).a(this.c, ☃x);
         if (☃xx == null) {
            throw new IOException("Bad packet id " + ☃x);
         } else {
            ☃xx.a(☃);
            if (☃.readableBytes() > 0) {
               throw new IOException(
                  "Packet "
                     + ((el)☃.channel().attr(ek.c).get()).a()
                     + "/"
                     + ☃x
                     + " ("
                     + ☃xx.getClass().getSimpleName()
                     + ") was larger than I expected, found "
                     + ☃.readableBytes()
                     + " bytes extra whilst reading packet "
                     + ☃x
               );
            } else {
               ☃.add(☃xx);
               if (a.isDebugEnabled()) {
                  a.debug(b, " IN: [{}:{}] {}", new Object[]{☃.channel().attr(ek.c).get(), ☃x, ☃xx.getClass().getName()});
               }
            }
         }
      }
   }
}
