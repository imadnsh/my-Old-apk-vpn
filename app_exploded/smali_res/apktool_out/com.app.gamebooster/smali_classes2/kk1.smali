.class public final synthetic Lkk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:J

.field public final synthetic c:Ljava/net/DatagramSocket;

.field public final synthetic d:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(JJLjava/net/DatagramSocket;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lkk1;->a:J

    iput-wide p3, p0, Lkk1;->b:J

    iput-object p5, p0, Lkk1;->c:Ljava/net/DatagramSocket;

    iput-object p6, p0, Lkk1;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p7, p0, Lkk1;->e:Ljava/util/ArrayList;

    iput-object p8, p0, Lkk1;->f:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v6, p0, Lkk1;->e:Ljava/util/ArrayList;

    iget-object v7, p0, Lkk1;->f:Ljava/util/ArrayList;

    iget-wide v0, p0, Lkk1;->a:J

    iget-wide v2, p0, Lkk1;->b:J

    iget-object v4, p0, Lkk1;->c:Ljava/net/DatagramSocket;

    iget-object v5, p0, Lkk1;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static/range {v0 .. v7}, Lcom/speedchecker/android/sdk/Public/PacketLossTwamp;->b(JJLjava/net/DatagramSocket;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    return-void
.end method
