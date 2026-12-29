.class public final LRs1;
.super Lokio/ForwardingSource;
.source "SourceFile"


# instance fields
.field public final synthetic b:LSs1;


# direct methods
.method public constructor <init>(Lokio/BufferedSource;LSs1;)V
    .locals 0

    iput-object p2, p0, LRs1;->b:LSs1;

    invoke-direct {p0, p1}, Lokio/ForwardingSource;-><init>(Lokio/Source;)V

    return-void
.end method


# virtual methods
.method public final read(Lokio/Buffer;J)J
    .locals 12

    const-string v0, "sink"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3}, Lokio/ForwardingSource;->read(Lokio/Buffer;J)J

    move-result-wide p1

    const-wide/16 v0, -0x1

    cmp-long p3, p1, v0

    iget-object v0, p0, LRs1;->b:LSs1;

    if-eqz p3, :cond_0

    iget-wide v1, v0, LSs1;->g:J

    add-long/2addr v1, p1

    iput-wide v1, v0, LSs1;->g:J

    :cond_0
    iget-object v1, v0, LSs1;->e:Lz81;

    iget-wide v2, v0, LSs1;->g:J

    iget-object v0, v0, LSs1;->d:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v4

    if-nez p3, :cond_1

    const/4 p3, 0x1

    goto :goto_0

    :cond_1
    const/4 p3, 0x0

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    if-nez p3, :cond_2

    sget-object p3, Lcom/facebook/react/modules/network/NetworkingModule;->Companion:Lu81;

    iget-wide v8, v1, Lz81;->a:J

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p3, 0x5f5e100

    int-to-long v10, p3

    add-long/2addr v8, v10

    cmp-long p3, v8, v6

    if-gez p3, :cond_5

    :cond_2
    iget-object p3, v1, Lz81;->b:Ljava/lang/String;

    const-string v0, "text"

    invoke-virtual {p3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_3

    goto :goto_1

    :cond_3
    iget-object p3, v1, Lz81;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget v0, v1, Lz81;->d:I

    if-eqz p3, :cond_4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v8

    const-string v9, "createArray(...)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, Lcom/facebook/react/bridge/ReadableArrayBuilder;

    invoke-direct {v9, v8}, Lcom/facebook/react/bridge/ReadableArrayBuilder;-><init>(Lcom/facebook/react/bridge/WritableArray;)V

    invoke-virtual {v9, v0}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    long-to-int v0, v2

    invoke-virtual {v9, v0}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    long-to-int v0, v4

    invoke-virtual {v9, v0}, Lcom/facebook/react/bridge/ReadableArrayBuilder;->add(I)V

    const-string v0, "didReceiveNetworkDataProgress"

    invoke-virtual {p3, v0, v8}, Lcom/facebook/react/bridge/ReactContext;->emitDeviceEvent(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_4
    iput-wide v6, v1, Lz81;->a:J

    :cond_5
    :goto_1
    return-wide p1
.end method
