.class public LO5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LCa2;
.implements Lcom/adjust/sdk/OnAmazonAdIdReadListener;
.implements Luc;
.implements LW01;
.implements Lyi;
.implements LXy;
.implements LSE;
.implements LfZ0;
.implements LCs1;
.implements Lfk1;
.implements LDO1;


# static fields
.field public static final c:LO5;

.field public static final d:[Ljava/lang/String;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    const/16 v0, 0x9

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    new-instance v1, LO5;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LO5;-><init>(Ljava/lang/Object;I)V

    sput-object v1, LO5;->c:LO5;

    const-string v0, "_data"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LO5;->d:[Ljava/lang/String;

    return-void

    :array_0
    .array-data 4
        0x3f652546    # 0.8951f
        -0x40bff2e5    # -0.7502f
        0x3d1f559b    # 0.0389f
        0x3e886595    # 0.2664f
        0x3fdb53f8    # 1.7135f
        -0x4273b646    # -0.0685f
        -0x41dab9f5    # -0.1614f
        0x3d1652bd    # 0.0367f
        0x3f83c9ef    # 1.0296f
    .end array-data
.end method

.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LO5;->a:I

    const/4 v0, 0x0

    sparse-switch p1, :sswitch_data_0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, LZ2;

    .line 10
    invoke-direct {p1, p0}, LZ2;-><init>(LO5;)V

    .line 11
    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 12
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 14
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance p1, LR71;

    invoke-direct {p1, v0}, LR71;-><init>(I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 16
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 18
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {p1}, Lpe0;->n(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 20
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 p1, 0x800

    .line 21
    new-array p1, p1, [B

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    .line 22
    :sswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    sget-object p1, Lfl2;->a:[C

    .line 24
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1, v0}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 25
    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x8 -> :sswitch_5
        0xc -> :sswitch_4
        0xd -> :sswitch_3
        0x11 -> :sswitch_2
        0x16 -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(LU81;)V
    .locals 2

    const/16 p1, 0xe

    iput p1, p0, LO5;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    new-instance v0, LiU;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LiU;-><init>(Ljava/lang/Object;I)V

    .line 7
    iput-object v0, p0, LO5;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/ClipData;I)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LO5;->a:I

    .line 47
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 48
    invoke-static {p1, p2}, LRE;->q(Landroid/content/ClipData;I)Landroid/view/ContentInfo$Builder;

    move-result-object p1

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Ljava/util/concurrent/Executor;LK8;)V
    .locals 4

    const/4 v0, 0x7

    iput v0, p0, LO5;->a:I

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p2, :cond_1

    .line 50
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    .line 51
    invoke-interface {p1}, Luo2;->getViewModelStore()Lto2;

    move-result-object v1

    .line 52
    invoke-interface {p1}, Lxj0;->getDefaultViewModelProviderFactory()Lro2;

    move-result-object v2

    .line 53
    invoke-interface {p1}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object p1

    .line 54
    const-string v3, "store"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "factory"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "defaultCreationExtras"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    new-instance v3, LRQ1;

    invoke-direct {v3, v1, v2, p1}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    .line 56
    const-class p1, Lpo;

    .line 57
    invoke-static {p1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object p1

    .line 58
    invoke-interface {p1}, LXD0;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 59
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 60
    invoke-virtual {v3, v1, p1}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object p1

    .line 61
    check-cast p1, Lpo;

    .line 62
    iput-object v0, p0, LO5;->b:Ljava/lang/Object;

    .line 63
    iput-object p2, p1, Lpo;->a:Ljava/util/concurrent/Executor;

    .line 64
    iput-object p3, p1, Lpo;->b:LK8;

    return-void

    .line 65
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 66
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Executor must not be null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LO5;->a:I

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, LO5;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LO5;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([J)V
    .locals 5

    const/16 v0, 0x1d

    iput v0, p0, LO5;->a:I

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_4

    .line 27
    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object p1

    .line 28
    new-instance v0, Lv31;

    array-length v1, p1

    invoke-direct {v0, v1}, Lv31;-><init>(I)V

    .line 29
    iget v1, v0, Lv31;->b:I

    if-ltz v1, :cond_3

    .line 30
    array-length v2, p1

    if-nez v2, :cond_0

    goto :goto_0

    .line 31
    :cond_0
    array-length v2, p1

    add-int/2addr v2, v1

    .line 32
    iget-object v3, v0, Lv31;->a:[J

    .line 33
    array-length v4, v3

    if-ge v4, v2, :cond_1

    .line 34
    array-length v4, v3

    mul-int/lit8 v4, v4, 0x3

    div-int/lit8 v4, v4, 0x2

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 35
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v2

    const-string v3, "copyOf(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v2, v0, Lv31;->a:[J

    .line 36
    :cond_1
    iget-object v2, v0, Lv31;->a:[J

    .line 37
    iget v3, v0, Lv31;->b:I

    if-eq v1, v3, :cond_2

    .line 38
    array-length v4, p1

    add-int/2addr v4, v1

    .line 39
    invoke-static {v2, v2, v4, v1, v3}, Lli;->i0([J[JIII)V

    :cond_2
    const/4 v3, 0x0

    .line 40
    array-length v4, p1

    .line 41
    invoke-static {p1, v2, v1, v3, v4}, Lli;->i0([J[JIII)V

    .line 42
    iget v1, v0, Lv31;->b:I

    array-length p1, p1

    add-int/2addr v1, p1

    iput v1, v0, Lv31;->b:I

    goto :goto_0

    .line 43
    :cond_3
    const-string p1, ""

    invoke-static {p1}, LFB1;->G0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    .line 44
    :cond_4
    new-instance v0, Lv31;

    const/16 p1, 0x10

    .line 45
    invoke-direct {v0, p1}, Lv31;-><init>(I)V

    .line 46
    :goto_0
    iput-object v0, p0, LO5;->b:Ljava/lang/Object;

    return-void
.end method

.method public static p(IILjava/lang/String;)Ljava/lang/String;
    .locals 1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p0, 0x2d

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static v(LO5;Ljava/lang/String;Landroid/net/Network;LAF;I)Ljava/lang/Object;
    .locals 6

    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_0

    const/4 p2, 0x0

    :cond_0
    move-object v1, p2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    new-instance v0, LU71;

    const/4 v5, 0x0

    const/16 v2, 0x3e8

    move-object v4, p0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, LU71;-><init>(Landroid/net/Network;ILjava/lang/String;LO5;LyF;)V

    invoke-static {p2, v0, p3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public C(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, LO5;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public E(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, LO5;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public G(LTs;)LV01;
    .locals 2

    new-instance p1, Lzi;

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/AssetManager;

    const/4 v1, 0x0

    invoke-direct {p1, v1, v0, p0}, Lzi;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public a(Landroid/net/Uri;)V
    .locals 1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo$Builder;

    invoke-static {v0, p1}, LRE;->y(Landroid/view/ContentInfo$Builder;Landroid/net/Uri;)V

    return-void
.end method

.method public b(Landroid/net/Uri;)Landroid/database/Cursor;
    .locals 7

    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/content/ContentResolver;

    sget-object v2, Landroid/provider/MediaStore$Video$Thumbnails;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    sget-object v3, LO5;->d:[Ljava/lang/String;

    const-string v4, "kind = 1 AND video_id = ?"

    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public build()LVE;
    .locals 3

    new-instance v0, LVE;

    new-instance v1, LT41;

    iget-object v2, p0, LO5;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/ContentInfo$Builder;

    invoke-static {v2}, Li8;->f(Landroid/view/ContentInfo$Builder;)Landroid/view/ContentInfo;

    move-result-object v2

    invoke-direct {v1, v2}, LT41;-><init>(Landroid/view/ContentInfo;)V

    invoke-direct {v0, v1}, LVE;-><init>(LUE;)V

    return-object v0
.end method

.method public c(Z)V
    .locals 2

    new-instance v0, Ln;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, v1}, Ln;-><init>(Ljava/lang/Object;ZI)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public d(LBT1;Ljava/lang/Throwable;)V
    .locals 2

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "reference"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LBT1;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "<value is null>"

    :goto_0
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    if-nez p2, :cond_1

    const-string p2, ""

    goto :goto_1

    :cond_1
    invoke-static {p2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    :goto_1
    filled-new-array {v1, p1, v0, p2}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "Fresco"

    const-string v0, "Finalized without closing: %x %x (type = %s).\nStack:\n%s"

    invoke-static {p2, v0, p1}, Lv50;->u(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public e(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LOs;

    iget-object p1, p0, LO5;->b:Ljava/lang/Object;

    check-cast p1, LX81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public f(I)V
    .locals 1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo$Builder;

    invoke-static {v0, p1}, LRE;->x(Landroid/view/ContentInfo$Builder;I)V

    return-void
.end method

.method public g(LCc;Landroid/graphics/Rect;)Ltc;
    .locals 4

    new-instance v0, Ltc;

    iget-object v1, p0, LO5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    iget-object v2, v1, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->g:LZ81;

    if-nez v2, :cond_0

    new-instance v2, LZ81;

    const/16 v3, 0xb

    invoke-direct {v2, v3}, LZ81;-><init>(I)V

    iput-object v2, v1, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->g:LZ81;

    :cond_0
    iget-object v2, v1, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->g:LZ81;

    iget-boolean v1, v1, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->d:Z

    invoke-direct {v0, v2, p1, p2, v1}, Ltc;-><init>(LZ81;LCc;Landroid/graphics/Rect;Z)V

    return-object v0
.end method

.method public h()V
    .locals 1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public i(Landroid/content/res/AssetManager;Ljava/lang/String;)LyJ;
    .locals 2

    new-instance v0, LV60;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, LV60;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;I)V

    return-object v0
.end method

.method public j(ILY2;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public k(Llo;LTs;)V
    .locals 8

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    const-string v1, "BiometricPromptCompat"

    if-nez v0, :cond_0

    const-string p1, "Unable to start authentication. Client fragment manager was null."

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/x;->Q()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "Unable to start authentication. Called after onSaveInstanceState()."

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    const-string v1, "androidx.biometric.BiometricFragment"

    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v2

    check-cast v2, Lfo;

    const/4 v3, 0x1

    if-nez v2, :cond_2

    new-instance v2, Lfo;

    invoke-direct {v2}, Lfo;-><init>()V

    new-instance v4, Landroidx/fragment/app/a;

    invoke-direct {v4, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5, v2, v1, v3}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    invoke-virtual {v4, v3, v3}, Landroidx/fragment/app/a;->h(ZZ)I

    invoke-virtual {v0, v3}, Landroidx/fragment/app/x;->z(Z)Z

    invoke-virtual {v0}, Landroidx/fragment/app/x;->G()V

    :cond_2
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_3

    const-string p1, "BiometricFragment"

    const-string p2, "Not launching prompt. Client activity was null."

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    iget-object v1, v2, Lfo;->b:Lpo;

    iput-object p1, v1, Lpo;->c:Llo;

    iget p1, p1, Llo;->f:I

    const/16 v4, 0xff

    const/16 v5, 0xf

    if-eqz p1, :cond_4

    goto :goto_0

    :cond_4
    if-eqz p2, :cond_5

    move p1, v5

    goto :goto_0

    :cond_5
    move p1, v4

    :goto_0
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1e

    if-ge v6, v7, :cond_6

    if-ne p1, v5, :cond_6

    if-nez p2, :cond_6

    invoke-static {}, Lpe0;->o()LTs;

    move-result-object p1

    iput-object p1, v1, Lpo;->d:LTs;

    goto :goto_1

    :cond_6
    iput-object p2, v1, Lpo;->d:LTs;

    :goto_1
    invoke-virtual {v2}, Lfo;->j()Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, v2, Lfo;->b:Lpo;

    const p2, 0x7f1300ab

    invoke-virtual {v2, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lpo;->h:Ljava/lang/String;

    goto :goto_2

    :cond_7
    iget-object p1, v2, Lfo;->b:Lpo;

    const/4 p2, 0x0

    iput-object p2, p1, Lpo;->h:Ljava/lang/String;

    :goto_2
    invoke-virtual {v2}, Lfo;->j()Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object p1

    invoke-virtual {p1, v4}, LHS;->p(I)I

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, v2, Lfo;->b:Lpo;

    iput-boolean v3, p1, Lpo;->k:Z

    invoke-virtual {v2}, Lfo;->l()V

    return-void

    :cond_8
    iget-object p1, v2, Lfo;->b:Lpo;

    iget-boolean p1, p1, Lpo;->m:Z

    if-eqz p1, :cond_9

    iget-object p1, v2, Lfo;->a:Landroid/os/Handler;

    new-instance p2, Leo;

    invoke-direct {p2, v2}, Leo;-><init>(Lfo;)V

    const-wide/16 v0, 0x258

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_9
    invoke-virtual {v2}, Lfo;->q()V

    return-void
.end method

.method public l()V
    .locals 3

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    const-string v1, "BiometricPromptCompat"

    if-nez v0, :cond_0

    const-string v0, "Unable to start authentication. Client fragment manager was null."

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const-string v2, "androidx.biometric.BiometricFragment"

    invoke-virtual {v0, v2}, Landroidx/fragment/app/x;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    check-cast v0, Lfo;

    if-nez v0, :cond_1

    const-string v0, "Unable to cancel authentication. BiometricFragment not found."

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lfo;->h(I)V

    return-void
.end method

.method public m(I)LY2;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public n(I)LY2;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public o(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, LS71;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LS71;

    iget v1, v0, LS71;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LS71;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LS71;

    invoke-direct {v0, p0, p2}, LS71;-><init>(LO5;LAF;)V

    :goto_0
    iget-object p2, v0, LS71;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LS71;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LO5;->b:Ljava/lang/Object;

    check-cast p2, Lv42;

    invoke-virtual {p2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/marsounjan/icmp4a/b;

    iput v3, v0, LS71;->h:I

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LDp0;

    invoke-direct {v2, p1}, LDp0;-><init>(Ljava/lang/String;)V

    new-instance p1, Ljava/lang/Integer;

    invoke-direct {p1, v3}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-lez v3, :cond_6

    new-instance v3, Lcom/marsounjan/icmp4a/a;

    const/4 v4, 0x0

    invoke-direct {v3, v2, p2, p1, v4}, Lcom/marsounjan/icmp4a/a;-><init>(LDp0;Lcom/marsounjan/icmp4a/b;Ljava/lang/Integer;LyF;)V

    new-instance p1, Lst;

    const/4 p2, -0x2

    sget-object v2, Lcr;->a:Lcr;

    sget-object v4, Lp00;->a:Lp00;

    invoke-direct {p1, v3, v4, p2, v2}, Lst;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    invoke-static {p1, p2}, LC90;->G(Ly90;LHG;)Ly90;

    move-result-object p1

    invoke-static {p1, v0}, LC90;->C(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, LCp0;

    iget-object p1, p2, LCp0;->f:LCg2;

    instance-of p2, p1, LBp0;

    if-eqz p2, :cond_4

    check-cast p1, LBp0;

    iget-wide p1, p1, LBp0;->i:J

    long-to-double p1, p1

    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    mul-double/2addr p1, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->rint(D)D

    move-result-wide p1

    div-double/2addr p1, v0

    new-instance v0, Ljava/lang/Double;

    invoke-direct {v0, p1, p2}, Ljava/lang/Double;-><init>(D)V

    return-object v0

    :cond_4
    instance-of p2, p1, LAp0;

    if-eqz p2, :cond_5

    new-instance p2, Ljava/lang/Exception;

    check-cast p1, LAp0;

    invoke-virtual {p1}, LAp0;->t0()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Ping failed: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "packet count must be null (infinite ping) or > 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public onAmazonAdIdRead(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public q(IILandroid/os/Bundle;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public declared-synchronized r(LCg0;)V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p1, LCg0;->b:Ljava/nio/ByteBuffer;

    iput-object v0, p1, LCg0;->c:LBg0;

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public s(Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, LT71;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LT71;

    iget v1, v0, LT71;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT71;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LT71;

    invoke-direct {v0, p0, p3}, LT71;-><init>(LO5;LAF;)V

    :goto_0
    iget-object p3, v0, LT71;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LT71;->j:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-boolean p2, v0, LT71;->g:Z

    iget-object p1, v0, LT71;->f:Ljava/lang/String;

    :try_start_1
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    if-nez p2, :cond_5

    :try_start_2
    iput-object p1, v0, LT71;->f:Ljava/lang/String;

    iput-boolean p2, v0, LT71;->g:Z

    iput v5, v0, LT71;->j:I

    invoke-virtual {p0, p1, v0}, LO5;->o(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_1
    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    const-string p3, "ICMP"

    new-instance v2, Lel0;

    invoke-direct {v2, v5, v6, p3}, Lel0;-><init>(DLjava/lang/String;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    return-object v2

    :goto_2
    throw p1

    :catch_2
    :cond_5
    :try_start_3
    iput-object v3, v0, LT71;->f:Ljava/lang/String;

    iput-boolean p2, v0, LT71;->g:Z

    iput v4, v0, LT71;->j:I

    const/16 p2, 0xe

    invoke-static {p0, p1, v3, v0, p2}, LO5;->v(LO5;Ljava/lang/String;Landroid/net/Network;LAF;I)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_6

    :goto_3
    return-object v1

    :cond_6
    :goto_4
    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p1

    const-string p3, "TCP"

    new-instance v0, Lel0;

    invoke-direct {v0, p1, p2, p3}, Lel0;-><init>(DLjava/lang/String;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    move-object v3, v0

    :catch_3
    return-object v3

    :goto_5
    throw p1
.end method

.method public setExtras(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ContentInfo$Builder;

    invoke-static {v0, p1}, LRE;->z(Landroid/view/ContentInfo$Builder;Landroid/os/Bundle;)V

    return-void
.end method

.method public declared-synchronized t(I)Z
    .locals 6

    monitor-enter p0

    const/4 v0, 0x0

    if-gez p1, :cond_0

    monitor-exit p0

    return v0

    :cond_0
    :try_start_0
    div-int/lit8 v1, p1, 0x8

    rem-int/lit8 p1, p1, 0x8

    const/4 v2, 0x1

    shl-int p1, v2, p1

    iget-object v3, p0, LO5;->b:Ljava/lang/Object;

    check-cast v3, [B

    aget-byte v4, v3, v1

    and-int v5, v4, p1

    if-nez v5, :cond_1

    or-int/2addr p1, v4

    int-to-byte p1, p1

    aput-byte p1, v3, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v2

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    monitor-exit p0

    return v0

    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LO5;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "Bradford"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public declared-synchronized u(I)I
    .locals 4

    monitor-enter p0

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    const/16 v2, 0x4000

    if-ge v1, v2, :cond_1

    :try_start_0
    invoke-virtual {p0, p1}, LO5;->t(I)Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    monitor-exit p0

    return p1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    :try_start_1
    rem-int/2addr p1, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    monitor-enter p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move v1, v0

    :goto_1
    :try_start_2
    iget-object v2, p0, LO5;->b:Ljava/lang/Object;

    check-cast v2, [B

    array-length v3, v2

    if-ge v1, v3, :cond_2

    aput-byte v0, v2, v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    :try_start_3
    monitor-exit p0

    invoke-virtual {p0, p1}, LO5;->t(I)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return p1

    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    throw p1

    :goto_3
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method
