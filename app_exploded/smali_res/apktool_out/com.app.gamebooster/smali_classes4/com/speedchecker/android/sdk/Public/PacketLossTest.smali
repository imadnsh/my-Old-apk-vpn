.class public Lcom/speedchecker/android/sdk/Public/PacketLossTest;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final cloudFlareServerUrl:Ljava/lang/String; = "loadingtest.com"

.field private static maxPacketsCount:I = 0xfa

.field private static packetClientReceivedCount:I

.field private static packetClientSendCount:I

.field private static packetNumbers:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static packetServerReceivedCount:I

.field private static packetServerSendCount:I

.field private static port:Ljava/lang/Integer;

.field private static receiverThread:Lhk1;

.field private static senderThread:Lik1;

.field private static serverAddress:Ljava/net/InetAddress;

.field private static socket:Ljava/net/DatagramSocket;

.field private static testServerUrl:Ljava/lang/String;

.field private static testUUID:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetNumbers:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic access$1000()Ljava/util/ArrayList;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetNumbers:Ljava/util/ArrayList;

    return-object v0
.end method

.method public static synthetic access$1108()I
    .locals 2

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientReceivedCount:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientReceivedCount:I

    return v0
.end method

.method public static synthetic access$200()I
    .locals 1

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->maxPacketsCount:I

    return v0
.end method

.method public static synthetic access$300()Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->testUUID:Ljava/lang/String;

    return-object v0
.end method

.method public static synthetic access$400()Ljava/net/InetAddress;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->serverAddress:Ljava/net/InetAddress;

    return-object v0
.end method

.method public static synthetic access$500()Ljava/lang/Integer;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->port:Ljava/lang/Integer;

    return-object v0
.end method

.method public static synthetic access$600()Ljava/net/DatagramSocket;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->socket:Ljava/net/DatagramSocket;

    return-object v0
.end method

.method public static synthetic access$708()I
    .locals 2

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    add-int/lit8 v1, v0, 0x1

    sput v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    return v0
.end method

.method public static synthetic access$802(I)I
    .locals 0

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerReceivedCount:I

    return p0
.end method

.method public static synthetic access$902(I)I
    .locals 0

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerSendCount:I

    return p0
.end method

.method public static getPacketLoss()Lcom/speedchecker/android/sdk/Models/PacketLossResult;
    .locals 11

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->testServerUrl:Ljava/lang/String;

    const-string v1, "loadingtest.com"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Models/PacketLossResult;-><init>()V

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->getPacketLossDL()Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossDL:Ljava/lang/Double;

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->getPacketLossUL()Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossUL:Ljava/lang/Double;

    iget-object v2, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossDL:Ljava/lang/Double;

    if-eqz v2, :cond_1

    if-eqz v1, :cond_1

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    iget-object v3, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLossUL:Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    add-double/2addr v3, v1

    const-wide/high16 v1, 0x4000000000000000L    # 2.0

    div-double/2addr v3, v1

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetLoss:Ljava/lang/Double;

    :cond_1
    sget-object v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetNumbers:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    move v5, v4

    move v6, v5

    move v7, v6

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v9

    const/4 v10, 0x1

    if-eq v9, v4, :cond_4

    add-int/lit8 v3, v3, 0x1

    if-le v7, v10, :cond_3

    if-ge v7, v6, :cond_2

    goto :goto_1

    :cond_2
    if-nez v6, :cond_3

    :goto_1
    move v6, v7

    :cond_3
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v4

    move v7, v2

    goto :goto_2

    :cond_4
    add-int/lit8 v7, v7, 0x1

    :goto_2
    add-int/2addr v4, v10

    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    goto :goto_0

    :cond_5
    sget v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    sget-object v4, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetNumbers:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v1, v4

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    sub-int/2addr v3, v1

    if-gez v3, :cond_6

    goto :goto_3

    :cond_6
    move v2, v3

    :goto_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetsOutOfOrder:Ljava/lang/Integer;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->maxSequential:Ljava/lang/Integer;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->minSequential:Ljava/lang/Integer;

    add-int/2addr v2, v1

    int-to-double v1, v2

    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    mul-double/2addr v1, v3

    sget v3, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    int-to-double v3, v3

    div-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Models/PacketLossResult;->packetDiscard:Ljava/lang/Double;

    return-object v0
.end method

.method public static getPacketLossDL()Ljava/lang/Double;
    .locals 8

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientReceivedCount:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    sget v2, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerSendCount:I

    sub-int/2addr v2, v0

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v0

    int-to-double v2, v0

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    mul-double/2addr v2, v4

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerSendCount:I

    int-to-double v6, v0

    div-double/2addr v2, v6

    cmpl-double v0, v2, v4

    if-lez v0, :cond_1

    return-object v1

    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public static getPacketLossUL()Ljava/lang/Double;
    .locals 8

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientReceivedCount:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    sget v2, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerReceivedCount:I

    sub-int/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    int-to-double v2, v0

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    mul-double/2addr v2, v4

    sget v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    int-to-double v6, v0

    div-double/2addr v2, v6

    cmpl-double v0, v2, v4

    if-lez v0, :cond_1

    return-object v1

    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public static startTest(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetNumbers:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p0

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->maxPacketsCount:I

    sput-object p1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->testServerUrl:Ljava/lang/String;

    const-string p0, "loadingtest.com"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_1

    :goto_0
    return-void

    :cond_1
    sput-object p3, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->port:Ljava/lang/Integer;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->testUUID:Ljava/lang/String;

    const/4 p0, 0x0

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientReceivedCount:I

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerReceivedCount:I

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetServerSendCount:I

    sput p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->packetClientSendCount:I

    sget-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->socket:Ljava/net/DatagramSocket;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/net/DatagramSocket;->close()V

    :cond_2
    sget-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->senderThread:Lik1;

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :cond_3
    sget-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->receiverThread:Lhk1;

    if-eqz p0, :cond_4

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :cond_4
    :try_start_0
    new-instance p0, Ljava/net/DatagramSocket;

    invoke-direct {p0}, Ljava/net/DatagramSocket;-><init>()V

    sput-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->socket:Ljava/net/DatagramSocket;

    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p0

    sput-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->serverAddress:Ljava/net/InetAddress;

    new-instance p0, Lik1;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    sput-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->senderThread:Lik1;

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    new-instance p0, Lhk1;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    sput-object p0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->receiverThread:Lhk1;

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public static stopTest()V
    .locals 2

    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->senderThread:Lik1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->senderThread:Lik1;

    :cond_0
    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->receiverThread:Lhk1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->receiverThread:Lhk1;

    :cond_1
    sget-object v0, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->socket:Ljava/net/DatagramSocket;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    sput-object v1, Lcom/speedchecker/android/sdk/Public/PacketLossTest;->socket:Ljava/net/DatagramSocket;

    :cond_2
    return-void
.end method
