import com.google.common.collect.Queues;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class ek extends SimpleChannelInboundHandler<ff> {
   private static final Logger g = LogManager.getLogger();
   public static final Marker a = MarkerManager.getMarker("NETWORK");
   public static final Marker b = MarkerManager.getMarker("NETWORK_PACKETS", a);
   public static final AttributeKey<el> c = AttributeKey.valueOf("protocol");
   public static final no<NioEventLoopGroup> d = new no<NioEventLoopGroup>() {
      protected NioEventLoopGroup a() {
         return new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Client IO #%d").setDaemon(true).build());
      }
   };
   public static final no<EpollEventLoopGroup> e = new no<EpollEventLoopGroup>() {
      protected EpollEventLoopGroup a() {
         return new EpollEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build());
      }
   };
   public static final no<LocalEventLoopGroup> f = new no<LocalEventLoopGroup>() {
      protected LocalEventLoopGroup a() {
         return new LocalEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Local Client IO #%d").setDaemon(true).build());
      }
   };
   private final fg h;
   private final Queue<ek.a> i = Queues.newConcurrentLinkedQueue();
   private final ReentrantReadWriteLock j = new ReentrantReadWriteLock();
   private Channel k;
   private SocketAddress l;
   private ep m;
   private eu n;
   private boolean o;
   private boolean p;

   public ek(fg var1) {
      this.h = snowman;
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      super.channelActive(snowman);
      this.k = snowman.channel();
      this.l = this.k.remoteAddress();

      try {
         this.a(el.a);
      } catch (Throwable var3) {
         g.fatal(var3);
      }
   }

   public void a(el var1) {
      this.k.attr(c).set(snowman);
      this.k.config().setAutoRead(true);
      g.debug("Enabled auto read");
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.a(new fb("disconnect.endOfStream"));
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      fb snowman;
      if (snowman instanceof TimeoutException) {
         snowman = new fb("disconnect.timeout");
      } else {
         snowman = new fb("disconnect.genericReason", "Internal Exception: " + snowman);
      }

      this.a(snowman);
   }

   protected void a(ChannelHandlerContext var1, ff var2) throws Exception {
      if (this.k.isOpen()) {
         try {
            snowman.a(this.m);
         } catch (ki var4) {
         }
      }
   }

   public void a(ep var1) {
      Validate.notNull(snowman, "packetListener", new Object[0]);
      g.debug("Set listener of {} to {}", new Object[]{this, snowman});
      this.m = snowman;
   }

   public void a(ff var1) {
      if (this.g()) {
         this.m();
         this.a(snowman, null);
      } else {
         this.j.writeLock().lock();

         try {
            this.i.add(new ek.a(snowman, null));
         } finally {
            this.j.writeLock().unlock();
         }
      }
   }

   public void a(ff var1, GenericFutureListener<? extends Future<? super Void>> var2, GenericFutureListener<? extends Future<? super Void>>... var3) {
      if (this.g()) {
         this.m();
         this.a(snowman, (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(snowman, 0, snowman));
      } else {
         this.j.writeLock().lock();

         try {
            this.i.add(new ek.a(snowman, (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(snowman, 0, snowman)));
         } finally {
            this.j.writeLock().unlock();
         }
      }
   }

   private void a(final ff var1, final GenericFutureListener<? extends Future<? super Void>>[] var2) {
      final el snowman = el.a(snowman);
      final el snowmanx = (el)this.k.attr(c).get();
      if (snowmanx != snowman) {
         g.debug("Disabled auto read");
         this.k.config().setAutoRead(false);
      }

      if (this.k.eventLoop().inEventLoop()) {
         if (snowman != snowmanx) {
            this.a(snowman);
         }

         ChannelFuture snowmanxx = this.k.writeAndFlush(snowman);
         if (snowman != null) {
            snowmanxx.addListeners(snowman);
         }

         snowmanxx.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
      } else {
         this.k.eventLoop().execute(new Runnable() {
            @Override
            public void run() {
               if (snowman != snowman) {
                  ek.this.a(snowman);
               }

               ChannelFuture snowmanxx = ek.this.k.writeAndFlush(snowman);
               if (snowman != null) {
                  snowmanxx.addListeners(snowman);
               }

               snowmanxx.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
            }
         });
      }
   }

   private void m() {
      if (this.k != null && this.k.isOpen()) {
         this.j.readLock().lock();

         try {
            while (!this.i.isEmpty()) {
               ek.a snowman = this.i.poll();
               this.a(snowman.a, snowman.b);
            }
         } finally {
            this.j.readLock().unlock();
         }
      }
   }

   public void a() {
      this.m();
      if (this.m instanceof km) {
         ((km)this.m).c();
      }

      this.k.flush();
   }

   public SocketAddress b() {
      return this.l;
   }

   public void a(eu var1) {
      if (this.k.isOpen()) {
         this.k.close().awaitUninterruptibly();
         this.n = snowman;
      }
   }

   public boolean c() {
      return this.k instanceof LocalChannel || this.k instanceof LocalServerChannel;
   }

   public static ek a(InetAddress var0, int var1, boolean var2) {
      final ek snowman = new ek(fg.b);
      Class<? extends SocketChannel> snowmanx;
      no<? extends EventLoopGroup> snowmanxx;
      if (Epoll.isAvailable() && snowman) {
         snowmanx = EpollSocketChannel.class;
         snowmanxx = e;
      } else {
         snowmanx = NioSocketChannel.class;
         snowmanxx = d;
      }

      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(snowmanxx.c()))
               .handler(
                  new ChannelInitializer<Channel>() {
                     protected void initChannel(Channel var1) throws Exception {
                        try {
                           snowman.config().setOption(ChannelOption.TCP_NODELAY, true);
                        } catch (ChannelException var3x) {
                        }

                        snowman.pipeline()
                           .addLast("timeout", new ReadTimeoutHandler(30))
                           .addLast("splitter", new eq())
                           .addLast("decoder", new en(fg.b))
                           .addLast("prepender", new er())
                           .addLast("encoder", new eo(fg.a))
                           .addLast("packet_handler", snowman);
                     }
                  }
               ))
            .channel(snowmanx))
         .connect(snowman, snowman)
         .syncUninterruptibly();
      return snowman;
   }

   public static ek a(SocketAddress var0) {
      final ek snowman = new ek(fg.b);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)f.c())).handler(new ChannelInitializer<Channel>() {
         protected void initChannel(Channel var1x) throws Exception {
            snowman.pipeline().addLast("packet_handler", snowman);
         }
      })).channel(LocalChannel.class)).connect(snowman).syncUninterruptibly();
      return snowman;
   }

   public void a(SecretKey var1) {
      this.o = true;
      this.k.pipeline().addBefore("splitter", "decrypt", new eg(ng.a(2, snowman)));
      this.k.pipeline().addBefore("prepender", "encrypt", new eh(ng.a(1, snowman)));
   }

   public boolean f() {
      return this.o;
   }

   public boolean g() {
      return this.k != null && this.k.isOpen();
   }

   public boolean h() {
      return this.k == null;
   }

   public ep i() {
      return this.m;
   }

   public eu j() {
      return this.n;
   }

   public void k() {
      this.k.config().setAutoRead(false);
   }

   public void a(int var1) {
      if (snowman >= 0) {
         if (this.k.pipeline().get("decompress") instanceof ei) {
            ((ei)this.k.pipeline().get("decompress")).a(snowman);
         } else {
            this.k.pipeline().addBefore("decoder", "decompress", new ei(snowman));
         }

         if (this.k.pipeline().get("compress") instanceof ej) {
            ((ej)this.k.pipeline().get("decompress")).a(snowman);
         } else {
            this.k.pipeline().addBefore("encoder", "compress", new ej(snowman));
         }
      } else {
         if (this.k.pipeline().get("decompress") instanceof ei) {
            this.k.pipeline().remove("decompress");
         }

         if (this.k.pipeline().get("compress") instanceof ej) {
            this.k.pipeline().remove("compress");
         }
      }
   }

   public void l() {
      if (this.k != null && !this.k.isOpen()) {
         if (!this.p) {
            this.p = true;
            if (this.j() != null) {
               this.i().a(this.j());
            } else if (this.i() != null) {
               this.i().a(new fa("Disconnected"));
            }
         } else {
            g.warn("handleDisconnection() called twice");
         }
      }
   }

   static class a {
      private final ff a;
      private final GenericFutureListener<? extends Future<? super Void>>[] b;

      public a(ff var1, GenericFutureListener<? extends Future<? super Void>>... var2) {
         this.a = snowman;
         this.b = snowman;
      }
   }
}
