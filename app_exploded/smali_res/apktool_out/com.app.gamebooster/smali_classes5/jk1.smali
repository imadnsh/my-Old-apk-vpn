.class public final synthetic Ljk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Integer;

.field public final synthetic b:I

.field public final synthetic c:Ljava/net/InetAddress;

.field public final synthetic d:Ljava/lang/Integer;

.field public final synthetic e:Ljava/net/DatagramSocket;

.field public final synthetic f:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic g:Ljava/lang/Long;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Integer;ILjava/net/InetAddress;Ljava/lang/Integer;Ljava/net/DatagramSocket;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Long;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljk1;->a:Ljava/lang/Integer;

    iput p2, p0, Ljk1;->b:I

    iput-object p3, p0, Ljk1;->c:Ljava/net/InetAddress;

    iput-object p4, p0, Ljk1;->d:Ljava/lang/Integer;

    iput-object p5, p0, Ljk1;->e:Ljava/net/DatagramSocket;

    iput-object p6, p0, Ljk1;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p7, p0, Ljk1;->g:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v5, p0, Ljk1;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v6, p0, Ljk1;->g:Ljava/lang/Long;

    iget-object v0, p0, Ljk1;->a:Ljava/lang/Integer;

    iget v1, p0, Ljk1;->b:I

    iget-object v2, p0, Ljk1;->c:Ljava/net/InetAddress;

    iget-object v3, p0, Ljk1;->d:Ljava/lang/Integer;

    iget-object v4, p0, Ljk1;->e:Ljava/net/DatagramSocket;

    invoke-static/range {v0 .. v6}, Lcom/speedchecker/android/sdk/Public/PacketLossTwamp;->a(Ljava/lang/Integer;ILjava/net/InetAddress;Ljava/lang/Integer;Ljava/net/DatagramSocket;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Long;)V

    return-void
.end method
