.class public final LQu;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:I

.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/net/URL;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LQu;->b:I

    iput-object p2, p0, LQu;->c:Ljava/lang/Object;

    iput-wide p3, p0, LQu;->a:J

    return-void
.end method


# virtual methods
.method public a(JJZ)V
    .locals 6

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    if-nez p5, :cond_1

    sget-object p5, Lcom/facebook/react/modules/network/NetworkingModule;->Companion:Lu81;

    iget-wide v2, p0, LQu;->a:J

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p5, 0x5f5e100

    int-to-long v4, p5

    add-long/2addr v2, v4

    cmp-long p5, v2, v0

    if-gez p5, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object p5, p0, LQu;->c:Ljava/lang/Object;

    check-cast p5, Lcom/facebook/react/bridge/ReactApplicationContext;

    iget v2, p0, LQu;->b:I

    if-eqz p5, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    const-string v4, "createArray(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/facebook/react/bridge/ReadableArrayBuilder;

    invoke-direct {v4, v3}, Lcom/facebook/react/bridge/ReadableArrayBuilder;-><init>(Lcom/facebook/react/bridge/WritableArray;)V

    invoke-virtual {v4, v2}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    long-to-int p1, p1

    invoke-virtual {v4, p1}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    long-to-int p1, p3

    invoke-virtual {v4, p1}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    const-string p1, "didSendNetworkData"

    invoke-virtual {p5, p1, v3}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    iput-wide v0, p0, LQu;->a:J

    return-void
.end method
