.class public final Lbz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX80;
.implements LdJ;
.implements LGN0;
.implements Lvm;
.implements LUr;
.implements LcF;
.implements LhU;
.implements LCl2;
.implements Lt40;
.implements Lb70;
.implements Lgy0;
.implements LZG;


# static fields
.field public static b:Lbz2;

.field public static final c:LPs;

.field public static final d:[B

.field public static final e:Lbz2;

.field public static final f:Lbz2;

.field public static final g:Lbz2;

.field public static final h:Lbz2;

.field public static final i:Lbz2;

.field public static final j:LqP1;

.field public static final k:LqP1;

.field public static final l:Leu2;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LPs;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, Lbz2;->c:LPs;

    const/16 v0, 0x1c

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, Lbz2;->d:[B

    new-instance v0, Lbz2;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, Lbz2;->e:Lbz2;

    new-instance v0, Lbz2;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, Lbz2;->f:Lbz2;

    new-instance v0, Lbz2;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, Lbz2;->g:Lbz2;

    new-instance v0, Lbz2;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    sput-object v0, Lbz2;->h:Lbz2;

    new-instance v0, Lbz2;

    const/16 v2, 0x8

    invoke-direct {v0, v2}, Lbz2;-><init>(I)V

    sput-object v0, Lbz2;->i:Lbz2;

    new-instance v0, LqP1;

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, Lbz2;->j:LqP1;

    new-instance v0, LqP1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, Lbz2;->k:LqP1;

    new-instance v0, Leu2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lbz2;->l:Leu2;

    return-void

    :array_0
    .array-data 1
        -0x55t
        -0x33t
        0x1t
        0x0t
        0x0t
        0x1t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x6t
        0x67t
        0x6ft
        0x6ft
        0x67t
        0x6ct
        0x65t
        0x3t
        0x63t
        0x6ft
        0x6dt
        0x0t
        0x0t
        0x1t
        0x0t
        0x1t
    .end array-data
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lbz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;
    .locals 1

    invoke-static {p0}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object p0

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/telephony/TelephonyManager;->createForSubscriptionId(I)Landroid/telephony/TelephonyManager;

    move-result-object p0

    return-object p0
.end method

.method public static B()Ljava/lang/Integer;
    .locals 1

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultDataSubscriptionId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public static C(Landroid/content/Context;)Lorg/json/JSONObject;
    .locals 4

    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v2, p0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewState(Landroid/content/Context;)V

    const/4 v3, 0x1

    invoke-virtual {v2, v0, v3}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->fillJson(Lorg/json/JSONObject;Z)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    return-object v0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static D(Lmu1;)LN01;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, -0x1

    goto :goto_0

    :cond_0
    sget-object v0, LUu1;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    :goto_0
    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    sget-object p0, LN01;->b:LN01;

    return-object p0

    :cond_1
    sget-object p0, LN01;->c:LN01;

    return-object p0

    :cond_2
    sget-object p0, LN01;->e:LN01;

    return-object p0

    :cond_3
    sget-object p0, LN01;->d:LN01;

    return-object p0

    :cond_4
    sget-object p0, LN01;->b:LN01;

    return-object p0
.end method

.method public static E(Ljava/lang/String;)Z
    .locals 7

    const-string v0, "DnsUdpProbe"

    :try_start_0
    invoke-static {p0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v1

    new-instance v2, Ljava/net/DatagramSocket;

    invoke-direct {v2}, Ljava/net/DatagramSocket;-><init>()V
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v3, 0x1b58

    :try_start_1
    invoke-virtual {v2, v3}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    new-instance v3, Ljava/net/DatagramPacket;

    sget-object v4, Lbz2;->d:[B

    const/16 v5, 0x1c

    const/16 v6, 0x35

    invoke-direct {v3, v4, v5, v1, v6}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    invoke-virtual {v2, v3}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    const/16 v1, 0x200

    new-array v3, v1, [B

    new-instance v4, Ljava/net/DatagramPacket;

    invoke-direct {v4, v3, v1}, Ljava/net/DatagramPacket;-><init>([BI)V

    invoke-virtual {v2, v4}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V
    :try_end_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const/4 p0, 0x1

    return p0

    :catch_0
    move-exception v1

    goto :goto_0

    :catchall_0
    move-exception v1

    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v2, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v3
    :try_end_4
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DNS UDP probe to "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " failed: "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :catch_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DNS server "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " did not answer within 7000ms"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public static F(LxS0;)I
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    packed-switch p0, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    const/4 p0, 0x7

    return p0

    :pswitch_1
    const/4 p0, 0x6

    return p0

    :pswitch_2
    const/4 p0, 0x5

    return p0

    :pswitch_3
    const/4 p0, 0x4

    return p0

    :pswitch_4
    const/4 p0, 0x3

    return p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static t()Lbz2;
    .locals 3

    sget-object v0, Lbz2;->b:Lbz2;

    if-nez v0, :cond_1

    const-class v0, Lbz2;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lbz2;->b:Lbz2;

    if-nez v1, :cond_0

    new-instance v1, Lbz2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lbz2;-><init>(I)V

    sput-object v1, Lbz2;->b:Lbz2;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    sget-object v0, Lbz2;->b:Lbz2;

    return-object v0
.end method

.method public static u(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object p0

    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getPhoneCount()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public static v(Ljava/util/List;)Z
    .locals 3

    invoke-static {}, Lbz2;->w()Ljava/util/HashSet;

    move-result-object v0

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget v2, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, Ljava/util/Set;->equals(Ljava/lang/Object;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method public static w()Ljava/util/HashSet;
    .locals 2

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultDataSubscriptionId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultSubscriptionId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultSmsSubscriptionId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultVoiceSubscriptionId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, -0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public static x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;
    .locals 1

    const-string v0, "phone"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/telephony/TelephonyManager;

    return-object p0
.end method

.method public static y()Ljava/lang/Integer;
    .locals 1

    invoke-static {}, Landroid/telephony/SubscriptionManager;->getDefaultSubscriptionId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public static z(ILandroid/content/Context;)Lbz2;
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    const-string v3, "Cannot create a CalendarItemStyle with a styleResId of 0"

    invoke-static {v2, v3}, Lqh2;->n(ZLjava/lang/String;)V

    sget-object v2, LRv1;->s:[I

    invoke-virtual {p1, p0, v2}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    invoke-virtual {p0, v1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v2

    const/4 v3, 0x2

    invoke-virtual {p0, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    const/4 v4, 0x3

    invoke-virtual {p0, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v4

    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5, v2, v3, v0, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    const/4 v0, 0x4

    invoke-static {p1, p0, v0}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/16 v0, 0x9

    invoke-static {p1, p0, v0}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/4 v0, 0x7

    invoke-static {p1, p0, v0}, LYI;->k(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    const/16 v0, 0x8

    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    const/4 v0, 0x5

    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    const/4 v2, 0x6

    invoke-virtual {p0, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    invoke-static {p1, v0, v1}, LDS1;->e(Landroid/content/Context;II)LCS1;

    move-result-object p1

    invoke-virtual {p1}, LCS1;->a()LDS1;

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p0, Lbz2;

    const/16 p1, 0xe

    invoke-direct {p0, p1}, Lbz2;-><init>(I)V

    iget p1, v5, Landroid/graphics/Rect;->left:I

    invoke-static {p1}, Lqh2;->p(I)V

    iget p1, v5, Landroid/graphics/Rect;->top:I

    invoke-static {p1}, Lqh2;->p(I)V

    iget p1, v5, Landroid/graphics/Rect;->right:I

    invoke-static {p1}, Lqh2;->p(I)V

    iget p1, v5, Landroid/graphics/Rect;->bottom:I

    invoke-static {p1}, Lqh2;->p(I)V

    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1

    iget v0, p0, Lbz2;->a:I

    packed-switch v0, :pswitch_data_0

    const-class v0, Landroid/os/ParcelFileDescriptor;

    return-object v0

    :pswitch_0
    const-class v0, Ljava/io/InputStream;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->close()V

    return-void
.end method

.method public c(JJ)J
    .locals 4

    const/16 v0, 0x20

    shr-long v1, p3, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p1, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    div-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p3, v2

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    and-long/2addr p1, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    div-float/2addr p3, p1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p3

    int-to-long p3, p3

    shl-long/2addr p1, v0

    and-long/2addr p3, v2

    or-long/2addr p1, p3

    sget p3, LQL1;->a:I

    return-wide p1
.end method

.method public convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    goto :goto_0

    :pswitch_0
    sget-object p1, Lcw0;->o:Lcw0;

    goto :goto_0

    :pswitch_1
    sget-object p1, Lcw0;->n:Lcw0;

    goto :goto_0

    :pswitch_2
    sget-object p1, Lcw0;->m:Lcw0;

    goto :goto_0

    :pswitch_3
    sget-object p1, Lcw0;->l:Lcw0;

    goto :goto_0

    :pswitch_4
    sget-object p1, Lcw0;->k:Lcw0;

    goto :goto_0

    :pswitch_5
    sget-object p1, Lcw0;->j:Lcw0;

    goto :goto_0

    :pswitch_6
    sget-object p1, Lcw0;->i:Lcw0;

    goto :goto_0

    :pswitch_7
    sget-object p1, Lcw0;->h:Lcw0;

    goto :goto_0

    :pswitch_8
    sget-object p1, Lcw0;->g:Lcw0;

    goto :goto_0

    :pswitch_9
    sget-object p1, Lcw0;->f:Lcw0;

    goto :goto_0

    :pswitch_a
    sget-object p1, Lcw0;->e:Lcw0;

    goto :goto_0

    :pswitch_b
    sget-object p1, Lcw0;->d:Lcw0;

    goto :goto_0

    :pswitch_c
    sget-object p1, Lcw0;->c:Lcw0;

    goto :goto_0

    :pswitch_d
    sget-object p1, Lcw0;->b:Lcw0;

    :goto_0
    if-nez p1, :cond_0

    sget-object p1, Lcw0;->p:Lcw0;

    :cond_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(LKF0;)Ljava/io/File;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public e(F)Z
    .locals 1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "not implemented"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f()LRG0;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "not implemented"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public g(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, LjZ0;

    invoke-virtual {p1}, LjZ0;->p()I

    move-result p1

    return p1
.end method

.method public h(F)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public i(LVN0;)V
    .locals 0

    invoke-interface {p1}, LVN0;->onStart()V

    return-void
.end method

.method public isEmpty()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public j(LKF0;LHS;)V
    .locals 0

    return-void
.end method

.method public k([B)Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    return-object v0
.end method

.method public l()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public m(Landroidx/datastore/core/CorruptionException;)Ljava/lang/Object;
    .locals 0

    throw p1
.end method

.method public n(LVN0;)V
    .locals 0

    return-void
.end method

.method public o(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 2

    check-cast p1, Ldx;

    sget v0, LnL0;->p:I

    invoke-interface {p1}, Lzx;->o()Lig2;

    move-result-object p1

    invoke-interface {p1}, Lig2;->b()Ljava/util/Collection;

    move-result-object p1

    const-string v0, "getSupertypes(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p1

    sget-object v0, LC10;->s:LC10;

    invoke-static {p1, v0}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p1

    new-instance v0, Lni;

    const/4 v1, 0x3

    invoke-direct {v0, p1, v1}, Lni;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public p(Ljava/io/File;)Ljava/lang/Object;
    .locals 1

    const/high16 v0, 0x10000000

    invoke-static {p1, v0}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    move-result-object p1

    return-object p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lbz2;->a:I

    packed-switch v0, :pswitch_data_0

    return-object p1

    :pswitch_0
    check-cast p1, [B

    if-eqz p1, :cond_0

    sget-object v0, Lexpo/modules/kotlin/types/folly/FollyDynamicExtensionConverter;->a:Lzb0;

    invoke-virtual {v0, p1}, Lzb0;->put(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public r()F
    .locals 1

    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public s(LCu1;Ljava/lang/String;LKU1;LKU1;)LtI0;
    .locals 1

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flexibleId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lowerBound"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperBound"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlin.jvm.PlatformType"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object p1, LW10;->m:LW10;

    invoke-virtual {p3}, LKU1;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p4}, LKU1;->toString()Ljava/lang/String;

    move-result-object p4

    filled-new-array {p2, p3, p4}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p2, LED0;->g:LRf0;

    invoke-virtual {p1, p2}, LOf0;->j(LRf0;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Lny1;

    invoke-direct {p1, p3, p4}, Lny1;-><init>(LKU1;LKU1;)V

    return-object p1

    :cond_1
    invoke-static {p3, p4}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1
.end method
