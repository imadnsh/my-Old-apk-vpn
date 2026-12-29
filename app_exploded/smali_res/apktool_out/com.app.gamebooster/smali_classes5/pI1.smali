.class public final LpI1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LkI1;
.implements LsL1;
.implements LC50;
.implements LrB2;


# static fields
.field public static e:LpI1;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 7

    iput p1, p0, LpI1;->a:I

    packed-switch p1, :pswitch_data_0

    .line 13
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v0, LFB1;->d:LY92;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 15
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    return-void

    .line 17
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const/4 v2, 0x1

    const-wide/16 v3, 0x1

    const/4 v1, 0x1

    invoke-direct/range {v0 .. v6}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    iput-object v0, p0, LpI1;->b:Ljava/lang/Object;

    return-void

    .line 18
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const/4 v2, 0x1

    const-wide/16 v3, 0x1

    const/4 v1, 0x1

    invoke-direct/range {v0 .. v6}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    iput-object v0, p0, LpI1;->b:Ljava/lang/Object;

    return-void

    .line 19
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 21
    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    return-void

    .line 22
    :pswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 24
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    .line 25
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LpI1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LBx0;[Ljava/util/List;Ljava/lang/reflect/Method;)V
    .locals 1

    const/16 v0, 0xc

    iput v0, p0, LpI1;->a:I

    const-string v0, "argumentRange"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    iput-object p2, p0, LpI1;->c:Ljava/lang/Object;

    iput-object p3, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    const/16 v0, 0x11

    iput v0, p0, LpI1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, LpI1;->d:Ljava/lang/Object;

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    const-string v0, "window"

    invoke-virtual {p1, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LpI1;->a:I

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 46
    iput-object p2, p0, LpI1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/location/LocationManager;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LpI1;->a:I

    .line 47
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 48
    new-instance v0, LW22;

    .line 49
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 50
    iput-object v0, p0, LpI1;->d:Ljava/lang/Object;

    .line 51
    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 52
    iput-object p2, p0, LpI1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LeO0;)V
    .locals 2

    const/4 v0, 0x4

    iput v0, p0, LpI1;->a:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, LZN0;

    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, p1, v1}, LZN0;-><init>(LXN0;Z)V

    .line 11
    iput-object v0, p0, LpI1;->b:Ljava/lang/Object;

    .line 12
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LpI1;->a:I

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    iput-object p2, p0, LpI1;->c:Ljava/lang/Object;

    iput-object p3, p0, LpI1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lmh2;LpI1;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LpI1;->a:I

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    .line 56
    iput-object p2, p0, LpI1;->c:Ljava/lang/Object;

    .line 57
    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LvF;LMp;Ljava/util/ArrayList;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LpI1;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, LpI1;->b:Ljava/lang/Object;

    .line 6
    iput-object p3, p0, LpI1;->c:Ljava/lang/Object;

    .line 7
    new-instance p3, LhJ1;

    invoke-direct {p3, p1, p2}, LhJ1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p3, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([B)V
    .locals 4

    const/16 v0, 0xe

    iput v0, p0, LpI1;->a:I

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_2

    .line 27
    array-length v0, p1

    const/16 v1, 0xc

    if-lt v0, v1, :cond_2

    .line 28
    :try_start_0
    new-array v0, v1, [B

    iput-object v0, p0, LpI1;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 29
    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, [B

    array-length v1, v0

    .line 31
    aget-byte v0, v0, v2

    and-int/lit8 v0, v0, 0xf

    if-lez v0, :cond_0

    mul-int/lit8 v0, v0, 0x4

    .line 32
    new-array v3, v0, [B

    iput-object v3, p0, LpI1;->c:Ljava/lang/Object;

    .line 33
    invoke-static {p1, v1, v3, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v1, v0

    .line 34
    :cond_0
    array-length v0, p1

    if-le v0, v1, :cond_1

    .line 35
    array-length v0, p1

    sub-int/2addr v0, v1

    .line 36
    new-array v3, v0, [B

    iput-object v3, p0, LpI1;->d:Ljava/lang/Object;

    .line 37
    invoke-static {p1, v1, v3, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    .line 38
    :catch_0
    new-instance p1, Lcom/speedchecker/android/sdk/VoIP/Rtp/RealtimeTransportProtocol$RtpException;

    .line 39
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 40
    throw p1

    .line 41
    :cond_2
    new-instance p1, Lcom/speedchecker/android/sdk/VoIP/Rtp/RealtimeTransportProtocol$RtpException;

    .line 42
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 43
    throw p1
.end method

.method public static n(IILandroid/content/Context;Landroid/util/AttributeSet;[I)LpI1;
    .locals 1

    new-instance v0, LpI1;

    invoke-virtual {p2, p3, p4, p0, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p0

    invoke-direct {v0, p2, p0}, LpI1;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    return-object v0
.end method


# virtual methods
.method public a(LDw;Ljava/lang/Throwable;)V
    .locals 0

    iput-object p1, p0, LpI1;->b:Ljava/lang/Object;

    iput-object p2, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public b(LHH;)V
    .locals 1

    new-instance p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    const-string v0, "Non-interactive decryption mode."

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-object v0, p0, LpI1;->b:Ljava/lang/Object;

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public c()LDw;
    .locals 1

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LDw;

    return-object v0
.end method

.method public d()V
    .locals 3

    iget v0, p0, LpI1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llx2;

    iput-object v0, p0, LpI1;->d:Ljava/lang/Object;

    if-eqz v0, :cond_0

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ThreadPoolExecutor;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LBx2;

    iput-object v0, p0, LpI1;->d:Ljava/lang/Object;

    if-eqz v0, :cond_1

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ThreadPoolExecutor;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_0
    .end packed-switch
.end method

.method public e()LEw;
    .locals 1

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, LEw;

    return-object v0
.end method

.method public f(I)Landroid/content/res/ColorStateList;
    .locals 3

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    if-eqz v1, :cond_0

    iget-object v2, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-static {v1, v2}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    return-object p1
.end method

.method public g(LEw;Ljava/lang/Throwable;)V
    .locals 0

    iput-object p1, p0, LpI1;->c:Ljava/lang/Object;

    iput-object p2, p0, LpI1;->d:Ljava/lang/Object;

    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LpI1;->a:I

    sparse-switch v0, :sswitch_data_0

    new-instance v2, LTh1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, LQc1;

    const/16 v0, 0x9

    invoke-direct {v3, v0}, LQc1;-><init>(I)V

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LO02;

    invoke-virtual {v0}, LO02;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LhM1;

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, LOk;

    invoke-virtual {v0}, LOk;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lzk2;

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {v0}, LRQ1;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, LXu2;

    new-instance v1, Lxe2;

    invoke-direct/range {v1 .. v6}, Lxe2;-><init>(LBy;LBy;LhM1;Lzk2;LXu2;)V

    return-object v1

    :sswitch_0
    invoke-static {}, LYI;->g()J

    move-result-wide v0

    sget-wide v2, Lma2;->a:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v2, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LY92;

    invoke-virtual {v2, v0, v1}, LY92;->a(J)I

    move-result v0

    if-ltz v0, :cond_1

    iget-object v1, v2, LY92;->c:[Ljava/lang/Object;

    aget-object v0, v1, v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0

    :sswitch_1
    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v1, Ljavax/inject/Provider;

    invoke-interface {v1}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH20;

    iget-object v2, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v2, LQc1;

    invoke-virtual {v2}, LQc1;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVk;

    new-instance v3, LbB0;

    invoke-direct {v3, v0, v1, v2}, LbB0;-><init>(Landroid/content/Context;LH20;LVk;)V

    return-object v3

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method

.method public getError()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    return-object v0
.end method

.method public h(I)Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    if-eqz v1, :cond_0

    iget-object p1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-static {v1, p1}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method public i(I)Landroid/graphics/drawable/Drawable;
    .locals 4

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {}, Lqf;->a()Lqf;

    move-result-object v0

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lqf;->a:LXH1;

    const/4 v3, 0x1

    invoke-virtual {v2, v1, p1, v3}, LXH1;->d(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public j(IILPf;)Landroid/graphics/Typeface;
    .locals 9

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, LpI1;->d:Ljava/lang/Object;

    check-cast p1, Landroid/util/TypedValue;

    if-nez p1, :cond_1

    new-instance p1, Landroid/util/TypedValue;

    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    :cond_1
    iget-object p1, p0, LpI1;->b:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Landroid/content/Context;

    iget-object p1, p0, LpI1;->d:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Landroid/util/TypedValue;

    sget-object p1, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Landroid/content/Context;->isRestricted()Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x0

    return-object p1

    :cond_2
    const/4 v7, 0x1

    const/4 v8, 0x0

    move v5, p2

    move-object v6, p3

    invoke-static/range {v2 .. v8}, LcI1;->a(Landroid/content/Context;ILandroid/util/TypedValue;ILsh0;ZZ)Landroid/graphics/Typeface;

    move-result-object p1

    return-object p1
.end method

.method public k()Landroid/widget/EditText;
    .locals 2

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LwI;

    const v1, 0x7f0a02cb

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/EditText;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/widget/EditText;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public l()J
    .locals 3

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, [B

    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const/4 v1, 0x4

    const/4 v2, 0x7

    invoke-static {v1, v0, v2}, Lwp2;->d(I[BI)J

    move-result-wide v0

    return-wide v0
.end method

.method public m()Z
    .locals 2

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LpI1;->d:Ljava/lang/Object;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, LpI1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LpI1;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public o(LEN0;)V
    .locals 2

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LTQ1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTQ1;->run()V

    :cond_0
    new-instance v0, LTQ1;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, LZN0;

    invoke-direct {v0, v1, p1}, LTQ1;-><init>(LZN0;LEN0;)V

    iput-object v0, p0, LpI1;->d:Ljava/lang/Object;

    iget-object p1, p0, LpI1;->c:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public p()V
    .locals 1

    iget-object v0, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/TypedArray;

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public q(Ljava/lang/Object;)V
    .locals 5

    invoke-static {}, LYI;->g()J

    move-result-wide v0

    sget-wide v2, Lma2;->a:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iput-object p1, p0, LpI1;->d:Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v2, p0, LpI1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LY92;

    invoke-virtual {v3, v0, v1}, LY92;->a(J)I

    move-result v4

    if-gez v4, :cond_1

    iget-object v4, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3, v0, v1, p1}, LY92;->b(JLjava/lang/Object;)LY92;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    :try_start_1
    iget-object v0, v3, LY92;->c:[Ljava/lang/Object;

    aput-object p1, v0, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    return-void

    :goto_0
    monitor-exit v2

    throw p1
.end method

.method public r()V
    .locals 4

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LO31;

    iget-object v1, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_0

    iget-object v3, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v3, Lte0;

    invoke-interface {v2, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_0
    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    if-eqz v3, :cond_2

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v1, v2}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public s(Landroid/view/MenuItem;Lp52;)V
    .locals 13

    const-string v0, "tabsScreen"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {p2}, Lp52;->getTabTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p2}, Lp52;->getTabTitle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setTitle(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {p2}, Lp52;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p2}, Lp52;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    :cond_1
    iget-object v1, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, LMp;

    invoke-virtual {v1}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v2

    iget-object v1, v1, Lo71;->b:LJp;

    const-string v3, "getMenu(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Li1;

    const/4 v4, 0x2

    invoke-direct {v3, v2, v4}, Li1;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x0

    move v4, v2

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    const/4 v7, -0x1

    if-eqz v5, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    if-ltz v4, :cond_3

    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    invoke-static {}, LUv2;->p0()V

    throw v6

    :cond_4
    move v4, v7

    :goto_1
    invoke-virtual {p2}, Lp52;->getBadgeValue()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_5

    iget-object p1, v1, Lh71;->v:Landroid/util/SparseArray;

    invoke-virtual {p1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOl;

    if-eqz p1, :cond_11

    iget-object p2, p1, LOl;->e:LQl;

    iget-object v0, p2, LQl;->a:LPl;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v1, v0, LPl;->t:Ljava/lang/Boolean;

    iget-object p2, p2, LQl;->b:LPl;

    iput-object v1, p2, LPl;->t:Ljava/lang/Boolean;

    invoke-virtual {p1, v2, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    return-void

    :cond_5
    invoke-static {p1}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, " is not a valid view id"

    if-eq v4, v7, :cond_13

    iget-object v8, v1, Lh71;->v:Landroid/util/SparseArray;

    invoke-virtual {v8, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LOl;

    if-nez v9, :cond_6

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    new-instance v10, LOl;

    invoke-direct {v10, v9, v6}, LOl;-><init>(Landroid/content/Context;LPl;)V

    invoke-virtual {v8, v4, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object v9, v10

    :cond_6
    iget-object v8, v9, LOl;->e:LQl;

    if-eq v4, v7, :cond_12

    iget-object v1, v1, Lh71;->g:[Lg71;

    if-eqz v1, :cond_8

    array-length v5, v1

    move v10, v2

    :goto_2
    if-ge v10, v5, :cond_8

    aget-object v11, v1, v10

    instance-of v12, v11, Ld71;

    if-eqz v12, :cond_7

    check-cast v11, Ld71;

    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v12

    if-ne v12, v4, :cond_7

    goto :goto_3

    :cond_7
    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    :cond_8
    move-object v11, v6

    :goto_3
    if-eqz v11, :cond_9

    invoke-virtual {v11, v9}, Ld71;->setBadge(LOl;)V

    :cond_9
    iget-object v1, v8, LQl;->a:LPl;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v4, v1, LPl;->t:Ljava/lang/Boolean;

    iget-object v1, v8, LQl;->b:LPl;

    iput-object v4, v1, LPl;->t:Ljava/lang/Boolean;

    const/4 v1, 0x1

    invoke-virtual {v9, v1, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    invoke-virtual {v8}, LQl;->a()Z

    move-result v1

    iget-object v4, v8, LQl;->b:LPl;

    iget-object v5, v8, LQl;->a:LPl;

    if-eqz v1, :cond_a

    iput-object v6, v5, LPl;->j:Ljava/lang/String;

    iput-object v6, v4, LPl;->j:Ljava/lang/String;

    invoke-virtual {v9}, LOl;->h()V

    :cond_a
    iget v1, v4, LPl;->k:I

    if-eq v1, v7, :cond_b

    iput v7, v5, LPl;->k:I

    iput v7, v4, LPl;->k:I

    invoke-virtual {v8}, LQl;->a()Z

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {v9}, LOl;->h()V

    :cond_b
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget v1, v4, LPl;->k:I

    if-eq v1, p1, :cond_d

    iput p1, v5, LPl;->k:I

    iput p1, v4, LPl;->k:I

    invoke-virtual {v8}, LQl;->a()Z

    move-result p1

    if-nez p1, :cond_d

    invoke-virtual {v9}, LOl;->h()V

    goto :goto_4

    :cond_c
    const-string v1, ""

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    iget-object v1, v4, LPl;->j:Ljava/lang/String;

    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_d

    iput-object p1, v5, LPl;->j:Ljava/lang/String;

    iput-object p1, v4, LPl;->j:Ljava/lang/String;

    invoke-virtual {v9}, LOl;->h()V

    :cond_d
    :goto_4
    invoke-virtual {p2}, Lp52;->getTabBarItemBadgeTextColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_e

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_5

    :cond_e
    const p1, 0x7f040138

    invoke-virtual {v0, p1}, LhJ1;->l(I)I

    move-result p1

    :goto_5
    iget-object v1, v9, LOl;->c:LD72;

    iget-object v1, v1, LD72;->a:Landroid/text/TextPaint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getColor()I

    move-result v1

    if-eq v1, p1, :cond_f

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, v5, LPl;->c:Ljava/lang/Integer;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, v4, LPl;->c:Ljava/lang/Integer;

    invoke-virtual {v9}, LOl;->j()V

    :cond_f
    invoke-virtual {p2}, Lp52;->getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_6

    :cond_10
    const p1, 0x7f040132

    invoke-virtual {v0, p1}, LhJ1;->l(I)I

    move-result p1

    :goto_6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, v5, LPl;->b:Ljava/lang/Integer;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, v4, LPl;->b:Ljava/lang/Integer;

    iget-object p1, v8, LQl;->b:LPl;

    iget-object p1, p1, LPl;->b:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    iget-object p2, v9, LOl;->b:LRW0;

    iget-object v0, p2, LRW0;->b:LPW0;

    iget-object v0, v0, LPW0;->c:Landroid/content/res/ColorStateList;

    if-eq v0, p1, :cond_11

    invoke-virtual {p2, p1}, LRW0;->q(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v9}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_11
    return-void

    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-static {v4, v5}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-static {v4, v5}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public t(Lj52;)V
    .locals 14

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, LMp;

    invoke-virtual {p1}, Lj52;->getTabBarHidden()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/16 v2, 0x8

    :goto_0
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p1}, Lj52;->getTabBarBackgroundColor()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1

    :cond_1
    const v2, 0x7f04015c

    invoke-virtual {v0, v2}, LhJ1;->l(I)I

    move-result v2

    :goto_1
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    const v2, -0x10100a0

    filled-new-array {v2}, [I

    move-result-object v2

    const v4, 0x10100a0

    filled-new-array {v4}, [I

    move-result-object v4

    filled-new-array {v2, v4}, [[I

    move-result-object v2

    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontColor()Ljava/lang/Integer;

    move-result-object v4

    const v5, 0x7f040145

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v5}, LhJ1;->l(I)I

    move-result v4

    :goto_2
    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontColorActive()Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_3

    :goto_3
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_4

    :cond_3
    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontColor()Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_4

    goto :goto_3

    :cond_4
    const v6, 0x7f040155

    invoke-virtual {v0, v6}, LhJ1;->l(I)I

    move-result v6

    :goto_4
    filled-new-array {v4, v6}, [I

    move-result-object v4

    new-instance v6, Landroid/content/res/ColorStateList;

    invoke-direct {v6, v2, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    invoke-virtual {v1, v6}, Lo71;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p1}, Lj52;->getTabBarItemIconColor()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_5

    :cond_5
    invoke-virtual {v0, v5}, LhJ1;->l(I)I

    move-result v4

    :goto_5
    invoke-virtual {p1}, Lj52;->getTabBarItemIconColorActive()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_6

    :goto_6
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_7

    :cond_6
    invoke-virtual {p1}, Lj52;->getTabBarItemIconColor()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_7

    goto :goto_6

    :cond_7
    const v5, 0x7f040140

    invoke-virtual {v0, v5}, LhJ1;->l(I)I

    move-result v5

    :goto_7
    filled-new-array {v4, v5}, [I

    move-result-object v4

    new-instance v5, Landroid/content/res/ColorStateList;

    invoke-direct {v5, v2, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    invoke-virtual {v1, v5}, Lo71;->setItemIconTintList(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p1}, Lj52;->getTabBarItemLabelVisibilityMode()Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x2

    if-eqz v2, :cond_d

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    const v6, -0x3c4616d

    if-eq v5, v6, :cond_b

    const v6, 0x4705f29b

    if-eq v5, v6, :cond_a

    const v6, 0x6243a1da

    if-eq v5, v6, :cond_8

    goto :goto_8

    :cond_8
    const-string v5, "unlabeled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_8

    :cond_9
    move v2, v4

    goto :goto_9

    :cond_a
    const-string v5, "selected"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    move v2, v3

    goto :goto_9

    :cond_b
    const-string v5, "labeled"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_8

    :cond_c
    const/4 v2, 0x1

    goto :goto_9

    :cond_d
    :goto_8
    const/4 v2, -0x1

    :goto_9
    invoke-virtual {v1, v2}, Lo71;->setLabelVisibilityMode(I)V

    invoke-virtual {p1}, Lj52;->getTabBarItemRippleColor()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_e

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_a

    :cond_e
    const v2, 0x7f0402e8

    invoke-virtual {v0, v2}, LhJ1;->l(I)I

    move-result v2

    :goto_a
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v1, v2}, Lo71;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p1}, Lj52;->getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_b

    :cond_f
    const v2, 0x7f040156

    invoke-virtual {v0, v2}, LhJ1;->l(I)I

    move-result v2

    :goto_b
    iget-object v5, p1, Lj52;->q:Li52;

    sget-object v6, Lj52;->F:[LqF0;

    aget-object v4, v6, v4

    invoke-virtual {v5, p1, v4}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-virtual {v1, v4}, Lo71;->setItemActiveIndicatorEnabled(Z)V

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v1, v2}, Lo71;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    iget-object v2, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v2, LMp;

    invoke-virtual {v2}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v4

    const-string v5, "getMenu(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v4}, Landroid/view/Menu;->size()I

    move-result v4

    iget-object v6, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-eq v4, v7, :cond_10

    invoke-virtual {v2}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/Menu;->clear()V

    :cond_10
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v6, v3

    :goto_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_14

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v9, v6, 0x1

    if-ltz v6, :cond_13

    check-cast v7, Lt52;

    invoke-virtual {v2}, Lo71;->getMenu()Landroid/view/Menu;

    move-result-object v8

    invoke-static {v8, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, v7, Lt52;->a:Lp52;

    invoke-interface {v8, v6}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v11

    if-nez v11, :cond_11

    invoke-virtual {v10}, Lp52;->getTabTitle()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v8, v3, v6, v3, v10}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object v11

    const-string v8, "add(...)"

    invoke-static {v11, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_11
    invoke-interface {v11}, Landroid/view/MenuItem;->getItemId()I

    move-result v8

    if-ne v8, v6, :cond_12

    iget-object v6, v7, Lt52;->a:Lp52;

    invoke-virtual {p0, v11, v6}, LpI1;->s(Landroid/view/MenuItem;Lp52;)V

    move v6, v9

    goto :goto_c

    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Illegal state: menu items are shuffled"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    invoke-static {}, LUv2;->p0()V

    throw v8

    :cond_14
    iget-object v0, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v0, LvF;

    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/view/ViewGroup;

    move v2, v3

    :goto_d
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    if-ge v2, v4, :cond_1d

    add-int/lit8 v4, v2, 0x1

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_1c

    const v5, 0x7f0a024e

    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    const v6, 0x7f0a024f

    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontStyle()Ljava/lang/String;

    move-result-object v6

    const-string v7, "italic"

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontWeight()Ljava/lang/String;

    move-result-object v7

    const-string v9, "bold"

    invoke-static {v7, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_15

    const/16 v7, 0x2bc

    goto :goto_e

    :cond_15
    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontWeight()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_16

    invoke-static {v7}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_16

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_e

    :cond_16
    const/16 v7, 0x190

    :goto_e
    sget-object v9, Lxz1;->e:Lxz1;

    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontFamily()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_17

    const-string v10, ""

    :cond_17
    invoke-virtual {v0}, LvF;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v11

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v12, Lwz1;

    invoke-direct {v12, v7, v6}, Lwz1;-><init>(IZ)V

    invoke-virtual {v9, v10, v12, v11}, Lxz1;->a(Ljava/lang/String;Lwz1;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v6

    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontSize()Ljava/lang/Float;

    move-result-object v7

    const/high16 v9, 0x7fc00000    # Float.NaN

    const v10, 0x7f070078

    const/4 v11, 0x0

    if-eqz v7, :cond_19

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v12

    cmpl-float v12, v12, v11

    if-lez v12, :cond_18

    goto :goto_f

    :cond_18
    move-object v7, v8

    :goto_f
    if-eqz v7, :cond_19

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v7, v9}, Lth0;->Y(FF)F

    move-result v7

    goto :goto_10

    :cond_19
    invoke-virtual {v0}, LvF;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v7

    :goto_10
    invoke-virtual {p1}, Lj52;->getTabBarItemTitleFontSizeActive()Ljava/lang/Float;

    move-result-object v12

    if-eqz v12, :cond_1b

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v13

    cmpl-float v11, v13, v11

    if-lez v11, :cond_1a

    goto :goto_11

    :cond_1a
    move-object v12, v8

    :goto_11
    if-eqz v12, :cond_1b

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v10

    invoke-static {v10, v9}, Lth0;->Y(FF)F

    move-result v9

    goto :goto_12

    :cond_1b
    invoke-virtual {v0}, LvF;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v9

    :goto_12
    invoke-virtual {v2, v3, v7}, Landroid/widget/TextView;->setTextSize(IF)V

    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    invoke-virtual {v5, v3, v9}, Landroid/widget/TextView;->setTextSize(IF)V

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    move v2, v4

    goto/16 :goto_d

    :cond_1c
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1

    :cond_1d
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    iget v0, p0, LpI1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RtpPacket [getPayloadType()="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    const/4 v2, 0x1

    aget-byte v1, v1, v2

    and-int/lit8 v1, v1, 0x7f

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/PayloadType;->getByCodecValue(I)Lcom/speedchecker/android/sdk/Public/PayloadType;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", hasMarker()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    aget-byte v1, v1, v2

    shr-int/lit8 v1, v1, 0x7

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", getVersion()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    aget-byte v1, v1, v3

    shr-int/lit8 v1, v1, 0x6

    const/4 v4, 0x3

    and-int/2addr v1, v4

    const/4 v5, 0x4

    invoke-static {v5}, LLz;->B(I)[I

    move-result-object v6

    array-length v7, v6

    move v8, v3

    :goto_1
    if-ge v8, v7, :cond_6

    aget v9, v6, v8

    const/4 v10, 0x1

    if-eq v9, v10, :cond_3

    const/4 v11, 0x2

    if-eq v9, v11, :cond_4

    const/4 v10, 0x3

    if-eq v9, v10, :cond_2

    const/4 v10, 0x4

    if-ne v9, v10, :cond_1

    const/4 v10, -0x1

    goto :goto_2

    :cond_1
    const/4 v0, 0x0

    throw v0

    :cond_2
    move v10, v11

    goto :goto_2

    :cond_3
    const/4 v10, 0x0

    :cond_4
    :goto_2
    if-ne v10, v1, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_6
    move v9, v5

    :goto_3
    const/4 v1, 0x1

    if-eq v9, v1, :cond_a

    const/4 v1, 0x2

    if-eq v9, v1, :cond_9

    const/4 v1, 0x3

    if-eq v9, v1, :cond_8

    const/4 v1, 0x4

    if-eq v9, v1, :cond_7

    const-string v1, "null"

    goto :goto_4

    :cond_7
    const-string v1, "UNKNOWN"

    goto :goto_4

    :cond_8
    const-string v1, "VER2"

    goto :goto_4

    :cond_9
    const-string v1, "VER1"

    goto :goto_4

    :cond_a
    const-string v1, "VER0"

    :goto_4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", getCsrcCount()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    aget-byte v1, v1, v3

    and-int/lit8 v1, v1, 0xf

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", getCsrcIdentifiersAsLong()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v1, [B

    if-eqz v1, :cond_b

    array-length v6, v1

    if-lez v6, :cond_b

    array-length v6, v1

    div-int/2addr v6, v5

    new-array v7, v6, [J

    move v8, v3

    :goto_5
    if-ge v8, v6, :cond_c

    mul-int/lit8 v9, v8, 0x4

    add-int/lit8 v10, v9, 0x3

    sget-object v11, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-static {v9, v1, v10}, Lwp2;->d(I[BI)J

    move-result-wide v9

    aput-wide v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_b
    new-array v7, v3, [J

    :cond_c
    invoke-static {v7}, Ljava/util/Arrays;->toString([J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", hasPadding()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    aget-byte v1, v1, v3

    shr-int/lit8 v1, v1, 0x5

    if-ne v1, v2, :cond_d

    move v1, v2

    goto :goto_6

    :cond_d
    move v1, v3

    :goto_6
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", hasExtension()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    aget-byte v1, v1, v3

    shr-int/2addr v1, v5

    if-ne v1, v2, :cond_e

    goto :goto_7

    :cond_e
    move v2, v3

    :goto_7
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", getSequnceNumber()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    sget-object v2, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    const/4 v2, 0x2

    invoke-static {v2, v1, v4}, Lwp2;->d(I[BI)J

    move-result-wide v1

    long-to-int v1, v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", getTimestamp()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LpI1;->l()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", getSsrc()="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, [B

    const/16 v2, 0x8

    const/16 v3, 0xb

    invoke-static {v2, v1, v3}, Lwp2;->d(I[BI)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_0
    .end packed-switch
.end method

.method public u()V
    .locals 4

    const-string v0, "HsdpLoadingPanel"

    const-string v1, "try to hideLoading"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    new-instance v2, Lhy2;

    const/16 v3, 0xb

    invoke-direct {v2, v3, p0, v0}, Lhy2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public v()Z
    .locals 2

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public zza()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LpI1;->b:Ljava/lang/Object;

    check-cast v0, LrB2;

    invoke-interface {v0}, LrB2;->zza()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LpI1;->c:Ljava/lang/Object;

    check-cast v1, LrB2;

    invoke-interface {v1}, LrB2;->zza()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLB2;

    iget-object v1, p0, LpI1;->d:Ljava/lang/Object;

    check-cast v1, LDh2;

    iget-object v1, v1, LDh2;->a:Ljava/lang/Object;

    check-cast v1, Liw;

    iget-object v1, v1, Liw;->a:Landroid/content/Context;

    new-instance v2, LZB2;

    check-cast v0, LrC2;

    invoke-direct {v2, v0, v1}, LZB2;-><init>(LrC2;Landroid/content/Context;)V

    return-object v2
.end method
