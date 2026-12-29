.class public final LLw2;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:Z

.field public final c:Ljava/net/InetAddress;

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(Ljava/net/InetAddress;II)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LLw2;->a:J

    const/4 v0, 0x0

    iput-boolean v0, p0, LLw2;->b:Z

    iput p3, p0, LLw2;->e:I

    iput p2, p0, LLw2;->d:I

    iput-object p1, p0, LLw2;->c:Ljava/net/InetAddress;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, LLw2;->e:I

    :try_start_0
    new-array v1, v0, [B

    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2, v1}, Ljava/util/Random;->nextBytes([B)V

    new-instance v2, Ljava/net/DatagramSocket;

    invoke-direct {v2}, Ljava/net/DatagramSocket;-><init>()V

    new-instance v3, Ljava/net/DatagramPacket;

    iget-object v4, p0, LLw2;->c:Ljava/net/InetAddress;

    iget v5, p0, LLw2;->d:I

    invoke-direct {v3, v1, v0, v4, v5}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    :goto_0
    iget-boolean v4, p0, LLw2;->b:Z

    if-nez v4, :cond_0

    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    invoke-virtual {v4, v1}, Ljava/util/Random;->nextBytes([B)V

    invoke-virtual {v3, v1}, Ljava/net/DatagramPacket;->setData([B)V

    invoke-virtual {v2, v3}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    iget-wide v4, p0, LLw2;->a:J

    int-to-long v6, v0

    add-long/2addr v4, v6

    iput-wide v4, p0, LLw2;->a:J

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method
