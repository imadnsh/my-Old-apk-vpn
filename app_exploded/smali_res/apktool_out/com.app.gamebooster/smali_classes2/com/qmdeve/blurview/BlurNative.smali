.class public Lcom/qmdeve/blurview/BlurNative;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/qmdeve/blurview/Blur;


# static fields
.field private static final COPY_SRC_PAINT:Landroid/graphics/Paint;

.field private static DEBUG:Ljava/lang/Boolean; = null

.field private static final EXECUTOR:Ljava/util/concurrent/ExecutorService;

.field private static final MAX_RADIUS:I = 0x64

.field private static final MIN_RADIUS:I = 0x2

.field private static final THREAD_COUNT:I


# instance fields
.field private blurRounds:I

.field private final isBlurring:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private radius:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    move-result v0

    const/4 v1, 0x5

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v1, 0x2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    sput v0, Lcom/qmdeve/blurview/BlurNative;->THREAD_COUNT:I

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    new-instance v2, LcD;

    const/4 v3, 0x3

    invoke-direct {v2, v3, v1}, LcD;-><init>(ILjava/io/Serializable;)V

    invoke-static {v0, v2}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lcom/qmdeve/blurview/BlurNative;->EXECUTOR:Ljava/util/concurrent/ExecutorService;

    const-string v0, "QmBlur"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    sput-object v0, Lcom/qmdeve/blurview/BlurNative;->COPY_SRC_PAINT:Landroid/graphics/Paint;

    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v1, v2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    const/4 v0, 0x0

    sput-object v0, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/qmdeve/blurview/BlurNative;->isBlurring:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/high16 v0, 0x42c80000    # 100.0f

    iput v0, p0, Lcom/qmdeve/blurview/BlurNative;->radius:F

    const/4 v0, 0x2

    iput v0, p0, Lcom/qmdeve/blurview/BlurNative;->blurRounds:I

    return-void
.end method

.method public static synthetic a(Ljava/lang/Runnable;)V
    .locals 0

    invoke-static {p0}, Lcom/qmdeve/blurview/BlurNative;->lambda$static$0(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic b(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    invoke-static {p0, p1}, Lcom/qmdeve/blurview/BlurNative;->lambda$static$1(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Runnable;)Ljava/lang/Thread;

    move-result-object p0

    return-object p0
.end method

.method public static native blur(Ljava/lang/Object;IIIII)V
.end method

.method public static synthetic c(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/qmdeve/blurview/BlurNative;->lambda$doBlurRound$2(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V

    return-void
.end method

.method private static clamp(F)F
    .locals 1

    const/high16 v0, 0x42c80000    # 100.0f

    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    move-result p0

    const/high16 v0, 0x40000000    # 2.0f

    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    move-result p0

    return p0
.end method

.method private doBlurRound(Landroid/graphics/Bitmap;II)V
    .locals 9

    const/4 v0, 0x1

    if-ne p2, v0, :cond_0

    const-string v1, "BlurNative.passH"

    goto :goto_0

    :cond_0
    const-string v1, "BlurNative.passV"

    :goto_0
    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget v1, p0, Lcom/qmdeve/blurview/BlurNative;->radius:F

    float-to-int v3, v1

    sget v1, Lcom/qmdeve/blurview/BlurNative;->THREAD_COUNT:I

    if-ne v1, v0, :cond_1

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v2, p1

    move v6, p2

    move v7, p3

    invoke-static/range {v2 .. v7}, Lcom/qmdeve/blurview/BlurNative;->blur(Ljava/lang/Object;IIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_1
    move-object v2, p1

    move v6, p2

    move v7, p3

    :try_start_1
    new-instance v8, Ljava/util/concurrent/CountDownLatch;

    sub-int/2addr v1, v0

    invoke-direct {v8, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    move v5, v0

    :goto_1
    sget v4, Lcom/qmdeve/blurview/BlurNative;->THREAD_COUNT:I

    if-ge v5, v4, :cond_2

    sget-object p1, Lcom/qmdeve/blurview/BlurNative;->EXECUTOR:Ljava/util/concurrent/ExecutorService;

    move v4, v3

    move-object v3, v2

    new-instance v2, Ldp;

    invoke-direct/range {v2 .. v8}, Ldp;-><init>(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V

    move-object p2, v2

    move-object v2, v3

    move v3, v4

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/qmdeve/blurview/BlurNative;->blur(Ljava/lang/Object;IIIII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v8}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catch_0
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public static isDebug(Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    if-nez v0, :cond_1

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p0

    iget p0, p0, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 p0, p0, 0x2

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    sput-object p0, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    :cond_1
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v0, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static synthetic lambda$doBlurRound$2(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V
    .locals 6

    :try_start_0
    sget v2, Lcom/qmdeve/blurview/BlurNative;->THREAD_COUNT:I

    move-object v0, p0

    move v1, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-static/range {v0 .. v5}, Lcom/qmdeve/blurview/BlurNative;->blur(Ljava/lang/Object;IIIII)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p5}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p0, v0

    :try_start_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object p2, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_0
    invoke-virtual {p5}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :goto_0
    invoke-virtual {p5}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    throw p0
.end method

.method private static synthetic lambda$static$0(Ljava/lang/Runnable;)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method private static synthetic lambda$static$1(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lk5;

    const/16 v2, 0xc

    invoke-direct {v1, p1, v2}, Lk5;-><init>(Ljava/lang/Object;I)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "NativeBlur-"

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    return-object v0
.end method


# virtual methods
.method public blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 5

    if-eqz p1, :cond_4

    if-eqz p2, :cond_4

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_4

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/BlurNative;->isBlurring:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_4

    :cond_1
    if-eq p1, p2, :cond_2

    .line 3
    :try_start_0
    const-string v0, "BlurNative.copyInput"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :try_start_1
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, p2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    sget-object v3, Lcom/qmdeve/blurview/BlurNative;->COPY_SRC_PAINT:Landroid/graphics/Paint;

    const/4 v4, 0x0

    invoke-virtual {v0, p1, v4, v4, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 5
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :catchall_1
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 6
    throw p1

    .line 7
    :cond_2
    :goto_0
    const-string p1, "BlurNative.blurPass"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    .line 8
    iget p1, p0, Lcom/qmdeve/blurview/BlurNative;->blurRounds:I

    invoke-direct {p0, p2, v2, p1}, Lcom/qmdeve/blurview/BlurNative;->doBlurRound(Landroid/graphics/Bitmap;II)V

    .line 9
    iget p1, p0, Lcom/qmdeve/blurview/BlurNative;->blurRounds:I

    const/4 v0, 0x2

    invoke-direct {p0, p2, v0, p1}, Lcom/qmdeve/blurview/BlurNative;->doBlurRound(Landroid/graphics/Bitmap;II)V

    .line 10
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 11
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/qmdeve/blurview/BlurNative;->isBlurring:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void

    .line 12
    :goto_2
    :try_start_3
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v0, Lcom/qmdeve/blurview/BlurNative;->DEBUG:Ljava/lang/Boolean;

    invoke-virtual {p2, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_1

    .line 13
    :goto_3
    iget-object p2, p0, Lcom/qmdeve/blurview/BlurNative;->isBlurring:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 14
    throw p1

    :cond_4
    :goto_4
    return-void
.end method

.method public getBlurRounds()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/BlurNative;->blurRounds:I

    return v0
.end method

.method public prepare(Landroid/graphics/Bitmap;F)Z
    .locals 0

    invoke-static {p2}, Lcom/qmdeve/blurview/BlurNative;->clamp(F)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/BlurNative;->radius:F

    const/4 p1, 0x1

    return p1
.end method

.method public release()V
    .locals 0

    return-void
.end method

.method public setBlurRounds(I)V
    .locals 1

    const/16 v0, 0xf

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    const/4 v0, 0x1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/BlurNative;->blurRounds:I

    return-void
.end method
