import com.google.common.collect.Lists;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.local.LocalAddress;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ll {
   private static final Logger e = LogManager.getLogger();
   public static final no<NioEventLoopGroup> a = new no<NioEventLoopGroup>() {
      protected NioEventLoopGroup a() {
         return new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Server IO #%d").setDaemon(true).build());
      }
   };
   public static final no<EpollEventLoopGroup> b = new no<EpollEventLoopGroup>() {
      protected EpollEventLoopGroup a() {
         return new EpollEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Server IO #%d").setDaemon(true).build());
      }
   };
   public static final no<LocalEventLoopGroup> c = new no<LocalEventLoopGroup>() {
      protected LocalEventLoopGroup a() {
         return new LocalEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Local Server IO #%d").setDaemon(true).build());
      }
   };
   private final MinecraftServer f;
   public volatile boolean d;
   private final List<ChannelFuture> g = Collections.synchronizedList(Lists.newArrayList());
   private final List<ek> h = Collections.synchronizedList(Lists.newArrayList());

   public ll(MinecraftServer var1) {
      this.f = ☃;
      this.d = true;
   }

   public void a(InetAddress var1, int var2) throws IOException {
      synchronized (this.g) {
         Class<? extends ServerSocketChannel> ☃;
         no<? extends EventLoopGroup> ☃x;
         if (Epoll.isAvailable() && this.f.ai()) {
            ☃ = EpollServerSocketChannel.class;
            ☃x = b;
            e.info("Using epoll channel type");
         } else {
            ☃ = NioServerSocketChannel.class;
            ☃x = a;
            e.info("Using default channel type");
         }

         this.g
            .add(
               ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(☃))
                     .childHandler(
                        new ChannelInitializer<Channel>() {
                           protected void initChannel(Channel var1) throws Exception {
                              try {
                                 ☃.config().setOption(ChannelOption.TCP_NODELAY, true);
                              } catch (ChannelException var3) {
                              }

                              ☃.pipeline()
                                 .addLast("timeout", new ReadTimeoutHandler(30))
                                 .addLast("legacy_query", new lj(ll.this))
                                 .addLast("splitter", new eq())
                                 .addLast("decoder", new en(fg.a))
                                 .addLast("prepender", new er())
                                 .addLast("encoder", new eo(fg.b));
                              ek ☃xx = new ek(fg.a);
                              ll.this.h.add(☃xx);
                              ☃.pipeline().addLast("packet_handler", ☃xx);
                              ☃xx.a(new ln(ll.this.f, ☃xx));
                           }
                        }
                     )
                     .group(☃x.c())
                     .localAddress(☃, ☃))
                  .bind()
                  .syncUninterruptibly()
            );
      }
   }

   public SocketAddress a() {
      ChannelFuture ☃;
      synchronized (this.g) {
         ☃ = ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(LocalServerChannel.class)).childHandler(new ChannelInitializer<Channel>() {
            protected void initChannel(Channel var1) throws Exception {
               ek ☃x = new ek(fg.a);
               ☃x.a(new lk(ll.this.f, ☃x));
               ll.this.h.add(☃x);
               ☃.pipeline().addLast("packet_handler", ☃x);
            }
         }).group((EventLoopGroup)a.c()).localAddress(LocalAddress.ANY)).bind().syncUninterruptibly();
         this.g.add(☃);
      }

      return ☃.channel().localAddress();
   }

   public void b() {
      this.d = false;

      for (ChannelFuture ☃ : this.g) {
         try {
            ☃.channel().close().sync();
         } catch (InterruptedException var4) {
            e.error("Interrupted whilst closing channel");
         }
      }
   }

   public void c() {
      synchronized (this.h) {
         Iterator<ek> ☃ = this.h.iterator();

         while (☃.hasNext()) {
            final ek ☃x = ☃.next();
            if (!☃x.h()) {
               if (!☃x.g()) {
                  ☃.remove();
                  ☃x.l();
               } else {
                  try {
                     ☃x.a();
                  } catch (Exception var8) {
                     if (☃x.c()) {
                        b ☃xx = b.a(var8, "Ticking memory connection");
                        c ☃xxx = ☃xx.a("Ticking connection");
                        ☃xxx.a("Connection", new Callable<String>() {
                           public String a() throws Exception {
                              return ☃.toString();
                           }
                        });
                        throw new e(☃xx);
                     }

                     e.warn("Failed to handle packet for " + ☃x.b(), var8);
                     final fa ☃xx = new fa("Internal server error");
                     ☃x.a(new gh(☃xx), new GenericFutureListener<Future<? super Void>>() {
                        public void operationComplete(Future<? super Void> var1) throws Exception {
                           ☃.a(☃);
                        }
                     });
                     ☃x.k();
                  }
               }
            }
         }
      }
   }

   public MinecraftServer d() {
      return this.f;
   }
}
