.class public final Lgz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adjust/sdk/OnSdkVersionReadListener;
.implements LRe;
.implements LIX0;
.implements Lyl1;
.implements LhR;
.implements LAi;
.implements LdZ0;
.implements Lb22;
.implements LC50;
.implements Lwc1;


# static fields
.field public static final d:LLf1;

.field public static final e:LKf1;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LLf1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lgz2;->d:LLf1;

    new-instance v0, LKf1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lgz2;->e:LKf1;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    const/4 v0, 0x5

    iput v0, p0, Lgz2;->a:I

    .line 56
    new-instance v0, LPi;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LPi;-><init>(II)V

    new-instance v1, LPi;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, LPi;-><init>(II)V

    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 58
    iput-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    .line 59
    iput-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(IB)V
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p1

    iput v1, v0, Lgz2;->a:I

    sparse-switch v1, :sswitch_data_0

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance v1, Lu31;

    .line 26
    invoke-direct {v1}, LSP0;-><init>()V

    .line 27
    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 28
    new-instance v1, LnS1;

    .line 29
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    .line 31
    sget-object v1, Lgz2;->e:LKf1;

    invoke-virtual {v0, v1}, Lgz2;->q(LMf1;)V

    return-void

    .line 32
    :sswitch_0
    new-instance v2, LXi1;

    .line 33
    sget-object v3, LYi1;->a:LYi1;

    .line 34
    sget-object v4, LUq0;->b:LUq0;

    .line 35
    sget-object v17, LJg1;->c:LJg1;

    const/16 v18, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x19

    const/16 v8, 0x64

    const v9, 0x3f4ccccd    # 0.8f

    const/16 v10, 0x64

    const/16 v11, 0x12c

    .line 36
    sget-object v12, Ls00;->a:Ls00;

    const-string v14, ""

    const/4 v15, 0x1

    const/16 v16, 0x1

    move-object v13, v12

    invoke-direct/range {v2 .. v18}, LXi1;-><init>(LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/List;Ljava/lang/String;ZZLJg1;Z)V

    .line 37
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 38
    invoke-static {v2}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v1

    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 39
    new-instance v2, LuD1;

    invoke-direct {v2, v1}, LuD1;-><init>(Lg02;)V

    .line 40
    iput-object v2, v0, Lgz2;->c:Ljava/lang/Object;

    return-void

    .line 41
    :sswitch_1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 42
    new-instance v1, Lwm2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lwm2;-><init>(I)V

    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 43
    new-instance v1, Lwm2;

    invoke-direct {v1, v2}, Lwm2;-><init>(I)V

    iput-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    return-void

    .line 44
    :sswitch_2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    new-instance v1, LOi0;

    const/4 v2, 0x0

    .line 46
    invoke-direct {v1, v2}, LOi0;-><init>(Lpq1;)V

    .line 47
    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 48
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    return-void

    .line 49
    :sswitch_3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 50
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 51
    new-instance v1, Ljava/lang/ref/WeakReference;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    return-void

    .line 52
    :sswitch_4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v1

    iput-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    .line 54
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    iput-object v1, v0, Lgz2;->c:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_4
        0x4 -> :sswitch_3
        0x10 -> :sswitch_2
        0x18 -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(IC)V
    .locals 0

    .line 1
    iput p1, p0, Lgz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, Lgz2;->a:I

    iput-object p2, p0, Lgz2;->b:Ljava/lang/Object;

    iput-object p3, p0, Lgz2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LDL0;)V
    .locals 1

    const/16 v0, 0x14

    iput v0, p0, Lgz2;->a:I

    .line 65
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 66
    sget-object p1, LSc1;->a:LA31;

    .line 67
    new-instance p1, LA31;

    invoke-direct {p1}, LA31;-><init>()V

    .line 68
    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LL31;Lw2;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lgz2;->a:I

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    iput-object p2, p0, Lgz2;->c:Ljava/lang/Object;

    .line 19
    iget p1, p2, Lw2;->b:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    .line 20
    iget p1, p2, Lw2;->c:I

    if-ne p1, v0, :cond_0

    return-void

    .line 21
    :cond_0
    const-string p1, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but "

    const-string v0, " was passed"

    .line 22
    invoke-static {p1, p2, v0}, LLz;->i(Ljava/lang/String;Lw2;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 23
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public constructor <init>(LOf0;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, Lgz2;->a:I

    .line 72
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 73
    iget-object p1, p1, LOf0;->a:LK60;

    .line 74
    iget-object p1, p1, LK60;->a:LoW1;

    .line 75
    invoke-virtual {p1}, LoW1;->entrySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, LVh;

    invoke-virtual {p1}, LVh;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 76
    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 77
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 78
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map$Entry;

    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;)V
    .locals 3

    const/16 v0, 0xb

    iput v0, p0, Lgz2;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 5
    new-instance v0, LiR;

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p1, v1, v2}, LiR;-><init>(LuJ1;ZI)V

    .line 7
    iput-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V
    .locals 1

    const/16 v0, 0x1d

    iput v0, p0, Lgz2;->a:I

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 70
    invoke-static {p1}, LR81;->m(Ljava/lang/Object;)V

    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 71
    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    iput-object p2, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;)V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, Lgz2;->a:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 10
    new-instance v0, LiR;

    const/4 v1, 0x0

    const/16 v2, 0x8

    .line 11
    invoke-direct {v0, p1, v1, v2}, LiR;-><init>(LuJ1;ZI)V

    .line 12
    iput-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    .line 13
    new-instance v0, Lrv2;

    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, p1, v1}, Lrv2;-><init>(LuJ1;I)V

    return-void
.end method

.method public constructor <init>(Lcs1;)V
    .locals 1

    const/16 v0, 0x1c

    iput v0, p0, Lgz2;->a:I

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 1

    const/16 v0, 0x16

    iput v0, p0, Lgz2;->a:I

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 17
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 2

    const/16 v0, 0x1a

    iput v0, p0, Lgz2;->a:I

    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 61
    new-instance p1, LyR0;

    const-string v0, "Java nullability annotation states"

    invoke-direct {p1, v0}, LyR0;-><init>(Ljava/lang/String;)V

    .line 62
    new-instance v0, LH;

    const/16 v1, 0x17

    invoke-direct {v0, p0, v1}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Lgz2;->a:I

    .line 63
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    .line 64
    new-instance p1, Ltx;

    invoke-direct {p1}, Ltx;-><init>()V

    iput-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public static t(Ljava/io/InputStream;)Lgz2;
    .locals 8

    new-instance v0, Ljava/io/DataInputStream;

    invoke-direct {v0, p0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    move-result p0

    const/4 v1, 0x1

    if-eq p0, v1, :cond_3

    const/4 v1, 0x2

    if-eq p0, v1, :cond_2

    const/4 v1, 0x3

    if-eq p0, v1, :cond_1

    const/4 v1, 0x4

    if-ne p0, v1, :cond_0

    const-string p0, "x86"

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unrecognized arch id: "

    invoke-static {p0, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const-string p0, "x86_64"

    goto :goto_0

    :cond_2
    const-string p0, "armeabi-v7a"

    goto :goto_0

    :cond_3
    const-string p0, "arm64-v8a"

    :goto_0
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    move-result v1

    const v2, 0xffff

    and-int/2addr v1, v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v1, :cond_4

    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    move-result v5

    and-int/2addr v5, v2

    new-array v5, v5, [B

    invoke-virtual {v0, v5}, Ljava/io/DataInputStream;->readFully([B)V

    new-instance v6, Ljava/lang/String;

    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v6, v5, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_4
    new-instance v0, Lgz2;

    invoke-direct {v0, p0, v3}, Lgz2;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-object v0
.end method

.method public static v(LXi1;LUq0;)LXi1;
    .locals 18

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/high16 v0, 0x3f800000    # 1.0f

    :goto_0
    move v8, v0

    goto :goto_1

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    const v0, 0x3f4ccccd    # 0.8f

    goto :goto_0

    :goto_1
    const/16 v16, 0x0

    const v17, 0xffbd

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    invoke-static/range {v1 .. v17}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a(LRq1;)I
    .locals 1

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LdZ0;

    invoke-interface {v0, p1}, LdZ0;->a(LRq1;)I

    move-result p1

    return p1
.end method

.method public b(Lm;)Z
    .locals 1

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LdZ0;

    invoke-interface {v0, p1}, LdZ0;->b(Lm;)Z

    move-result p1

    return p1
.end method

.method public c(LXD0;Ljava/util/ArrayList;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Ltx;

    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v1

    invoke-static {v0, v1}, Lc6;->i(Ltx;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LU31;

    iget-object v1, v0, LU31;->a:Ljava/lang/ref/SoftReference;

    invoke-virtual {v1}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LU31;->a:Ljava/lang/ref/SoftReference;

    invoke-virtual {v1}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_1

    monitor-exit v0

    goto :goto_0

    :cond_1
    :try_start_1
    new-instance v1, Lxl1;

    invoke-direct {v1}, Lxl1;-><init>()V

    new-instance v2, Ljava/lang/ref/SoftReference;

    invoke-direct {v2, v1}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, v0, LU31;->a:Ljava/lang/ref/SoftReference;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    :goto_0
    check-cast v1, Lxl1;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p2, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LzF0;

    new-instance v4, LHF0;

    invoke-direct {v4, v3}, LHF0;-><init>(LzF0;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    iget-object v1, v1, Lxl1;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_4

    :try_start_2
    iget-object v2, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-interface {v2, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LyF0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    new-instance p2, LjI1;

    invoke-direct {p2, p1}, LjI1;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_3

    move-object v2, p2

    goto :goto_3

    :cond_3
    move-object v2, p1

    :cond_4
    :goto_3
    check-cast v2, LjI1;

    iget-object p1, v2, LjI1;->a:Ljava/lang/Object;

    return-object p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1
.end method

.method public call()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 3

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LR20;

    sget v1, LR20;->e:I

    sget-object v1, LQ20;->a:LQ20;

    sget-object v2, LQ20;->c:LQ20;

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Las0;->a:Las0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Las0;

    invoke-direct {v0}, Las0;-><init>()V

    return-object v0

    :cond_1
    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LAi;

    invoke-interface {v0}, LAi;->call()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic d(LHX0;)LJX0;
    .locals 0

    invoke-virtual {p0, p1}, Lgz2;->l(LHX0;)LQi;

    move-result-object p1

    return-object p1
.end method

.method public e(LU4;)V
    .locals 1

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public f(La22;)V
    .locals 8

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LA31;

    invoke-virtual {v0}, LA31;->a()V

    iget-object v1, p1, La22;->b:Ljava/lang/Object;

    check-cast v1, LF31;

    iget-object v2, v1, LF31;->b:[Ljava/lang/Object;

    iget-object v3, v1, LF31;->c:[J

    iget v1, v1, LF31;->e:I

    :goto_0
    const v4, 0x7fffffff

    if-eq v1, v4, :cond_2

    aget-wide v4, v3, v1

    const/16 v6, 0x1f

    shr-long/2addr v4, v6

    const-wide/32 v6, 0x7fffffff

    and-long/2addr v4, v6

    long-to-int v4, v4

    aget-object v1, v2, v1

    iget-object v5, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v5, LDL0;

    invoke-virtual {v5, v1}, LDL0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v5}, LA31;->d(Ljava/lang/Object;)I

    move-result v6

    if-ltz v6, :cond_0

    iget-object v7, v0, LA31;->c:[I

    aget v6, v7, v6

    goto :goto_1

    :cond_0
    const/4 v6, 0x0

    :goto_1
    const/4 v7, 0x7

    if-ne v6, v7, :cond_1

    invoke-virtual {p1, v1}, La22;->remove(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    add-int/lit8 v6, v6, 0x1

    invoke-virtual {v0, v6, v5}, LA31;->g(ILjava/lang/Object;)V

    :goto_2
    move v1, v4

    goto :goto_0

    :cond_2
    return-void
.end method

.method public g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LDL0;

    invoke-virtual {v0, p1}, LDL0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p2}, LDL0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public get(Ljava/lang/Object;)LAN;
    .locals 2

    .line 5
    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LfZ0;

    iget-object v1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LdZ0;

    invoke-interface {v1, p1}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v1

    if-nez v1, :cond_0

    .line 6
    invoke-interface {v0, p1}, LfZ0;->C(Ljava/lang/Object;)V

    return-object v1

    .line 7
    :cond_0
    invoke-interface {v0, p1}, LfZ0;->e(Ljava/lang/Object;)V

    return-object v1
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LF4;

    .line 2
    iget-object v0, v0, LF4;->a:Ljava/lang/Object;

    .line 3
    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Lsr2;

    invoke-virtual {v1}, Lsr2;->get()Ljava/lang/Object;

    move-result-object v1

    .line 4
    new-instance v2, Ld01;

    check-cast v1, LqH;

    invoke-direct {v2, v0, v1}, Ld01;-><init>(Landroid/content/Context;LqH;)V

    return-object v2
.end method

.method public h(Ljava/lang/Object;LAN;)LAN;
    .locals 1

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LfZ0;

    invoke-interface {v0, p1}, LfZ0;->E(Ljava/lang/Object;)V

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LdZ0;

    invoke-interface {v0, p1, p2}, LdZ0;->h(Ljava/lang/Object;LAN;)LAN;

    move-result-object p1

    return-object p1
.end method

.method public i(Ljava/lang/String;)LDy2;
    .locals 6

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Room/AppDatabase_Impl;

    const/4 v1, 0x1

    const-string v2, "SELECT * FROM mlsdata WHERE `key`=?"

    invoke-static {v1, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    invoke-virtual {v2, v1, p1}, LwJ1;->J(ILjava/lang/String;)V

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v0, v2, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v0, "key"

    invoke-static {p1, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v1, "loc"

    invoke-static {p1, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    new-instance v3, LDy2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v5

    if-eqz v5, :cond_0

    iput-object v4, v3, LDy2;->a:Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v3, LDy2;->a:Ljava/lang/String;

    :goto_0
    invoke-interface {p1, v1}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iput-object v4, v3, LDy2;->b:Ljava/lang/String;

    goto :goto_1

    :cond_1
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v3, LDy2;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    move-object v4, v3

    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    return-object v4

    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v2}, LwJ1;->release()V

    throw v0
.end method

.method public j(Ljava/util/List;)LB82;
    .locals 10

    const/4 v1, 0x0

    :try_start_0
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    const/4 v2, 0x0

    move-object v3, v1

    :goto_0
    if-ge v2, v0, :cond_0

    :try_start_1
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LfZ;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    iget-object v3, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, Lbj;

    invoke-interface {v4, v3}, LfZ;->a(Lbj;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    add-int/lit8 v2, v2, 0x1

    move-object v3, v4

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v1, v4

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v1, v3

    goto :goto_2

    :cond_0
    iget-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Lbj;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lwd;

    iget-object p1, p1, Lbj;->f:Ljava/lang/Object;

    check-cast p1, Laj;

    invoke-virtual {p1}, Laj;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lwd;-><init>(Ljava/lang/String;)V

    iget-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Lbj;

    iget v2, p1, Lbj;->b:I

    iget p1, p1, Lbj;->c:I

    invoke-static {v2, p1}, Lbv2;->g(II)J

    move-result-wide v2

    new-instance p1, Lv92;

    invoke-direct {p1, v2, v3}, Lv92;-><init>(J)V

    iget-object v4, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v4, LB82;

    iget-wide v4, v4, LB82;->b:J

    invoke-static {v4, v5}, Lv92;->g(J)Z

    move-result v4

    if-nez v4, :cond_1

    move-object v1, p1

    :cond_1
    if-eqz v1, :cond_2

    iget-wide v1, v1, Lv92;->a:J

    goto :goto_1

    :cond_2
    invoke-static {v2, v3}, Lv92;->e(J)I

    move-result p1

    invoke-static {v2, v3}, Lv92;->f(J)I

    move-result v1

    invoke-static {p1, v1}, Lbv2;->g(II)J

    move-result-wide v1

    :goto_1
    iget-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Lbj;

    invoke-virtual {p1}, Lbj;->c()Lv92;

    move-result-object p1

    new-instance v3, LB82;

    invoke-direct {v3, v0, v1, v2, p1}, LB82;-><init>(Lwd;JLv92;)V

    iput-object v3, p0, Lgz2;->b:Ljava/lang/Object;

    return-object v3

    :catch_2
    move-exception v0

    :goto_2
    new-instance v2, Ljava/lang/RuntimeException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Error while applying EditCommand batch to buffer (length="

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v5, Lbj;

    iget-object v5, v5, Lbj;->f:Ljava/lang/Object;

    check-cast v5, Laj;

    invoke-virtual {v5}, Laj;->n()I

    move-result v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ", composition="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v5, Lbj;

    invoke-virtual {v5}, Lbj;->c()Lv92;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", selection="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v5, Lbj;

    iget v6, v5, Lbj;->b:I

    iget v5, v5, Lbj;->c:I

    invoke-static {v6, v5}, Lbv2;->g(II)J

    move-result-wide v5

    invoke-static {v5, v6}, Lv92;->h(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "):"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0xa

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object v3, p1

    check-cast v3, Ljava/lang/Iterable;

    new-instance v8, Lk0;

    invoke-direct {v8, v1, p0}, Lk0;-><init>(LfZ;Lgz2;)V

    const/16 v9, 0x3c

    const-string v5, "\n"

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v9}, Ltz;->W0(Ljava/lang/Iterable;Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "toString(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public k()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    iput-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    return-void
.end method

.method public l(LHX0;)LQi;
    .locals 6

    const-string v0, "createCodec:"

    iget-object v1, p1, LHX0;->a:LNX0;

    iget-object v1, v1, LNX0;->a:Ljava/lang/String;

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    invoke-static {v1}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    :try_start_1
    iget-object v1, p1, LHX0;->c:Landroidx/media3/common/Format;

    sget v3, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v4, 0x22

    if-ge v3, v4, :cond_0

    goto :goto_0

    :cond_0
    const/16 v4, 0x23

    if-ge v3, v4, :cond_2

    iget-object v1, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v1}, Landroidx/media3/common/MimeTypes;->isVideo(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v1, LSi;

    iget-object v3, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LPi;

    invoke-virtual {v3}, LPi;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/os/HandlerThread;

    invoke-direct {v1, v0, v3}, LSi;-><init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;)V

    const/4 v3, 0x0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_1
    new-instance v1, LCY1;

    invoke-direct {v1, v0}, LCY1;-><init>(Ljava/lang/Object;)V

    const/4 v3, 0x4

    :goto_2
    new-instance v4, LQi;

    iget-object v5, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v5, LPi;

    invoke-virtual {v5}, LPi;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/os/HandlerThread;

    invoke-direct {v4, v0, v5, v1}, LQi;-><init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;LMX0;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :try_start_2
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    iget-object v1, p1, LHX0;->b:Landroid/media/MediaFormat;

    iget-object v2, p1, LHX0;->d:Landroid/view/Surface;

    iget-object p1, p1, LHX0;->e:Landroid/media/MediaCrypto;

    invoke-static {v4, v1, v2, p1, v3}, LQi;->n(LQi;Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    return-object v4

    :catch_1
    move-exception p1

    move-object v2, v4

    goto :goto_3

    :catch_2
    move-exception p1

    move-object v0, v2

    :goto_3
    if-nez v2, :cond_3

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    goto :goto_4

    :cond_3
    invoke-virtual {v2}, LQi;->release()V

    :cond_4
    :goto_4
    throw p1
.end method

.method public m(LRi1;)V
    .locals 21

    move-object/from16 v0, p1

    const-string v1, "intent"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v1, p0

    iget-object v2, v1, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, Lg02;

    :cond_0
    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LXi1;

    sget-object v5, LEi1;->a:LEi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    sget-object v5, LUq0;->c:LUq0;

    invoke-static {v4, v5}, Lgz2;->v(LXi1;LUq0;)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_1
    sget-object v5, Lzi1;->a:Lzi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v5, :cond_5

    iget-object v5, v4, LXi1;->b:LUq0;

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eqz v5, :cond_4

    if-eq v5, v7, :cond_3

    if-ne v5, v6, :cond_2

    sget-object v5, LUq0;->b:LUq0;

    goto :goto_0

    :cond_2
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_3
    sget-object v5, LUq0;->c:LUq0;

    goto :goto_0

    :cond_4
    sget-object v5, LUq0;->c:LUq0;

    :goto_0
    invoke-static {v4, v5}, Lgz2;->v(LXi1;LUq0;)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_5
    instance-of v5, v0, Lxi1;

    if-eqz v5, :cond_a

    iget-object v5, v4, LXi1;->b:LUq0;

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eqz v5, :cond_9

    if-eq v5, v7, :cond_7

    if-ne v5, v6, :cond_6

    sget-object v5, LUq0;->b:LUq0;

    goto :goto_1

    :cond_6
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_7
    move-object v5, v0

    check-cast v5, Lxi1;

    iget-boolean v5, v5, Lxi1;->a:Z

    if-eqz v5, :cond_8

    sget-object v5, LUq0;->a:LUq0;

    goto :goto_1

    :cond_8
    sget-object v5, LUq0;->b:LUq0;

    goto :goto_1

    :cond_9
    sget-object v5, LUq0;->a:LUq0;

    :goto_1
    invoke-static {v4, v5}, Lgz2;->v(LXi1;LUq0;)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_a
    sget-object v5, LAi1;->a:LAi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    sget-object v5, LYi1;->a:LYi1;

    const/16 v19, 0x0

    const v20, 0xfffe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_b
    sget-object v5, LCi1;->a:LCi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    sget-object v5, LYi1;->c:LYi1;

    const/16 v19, 0x0

    const v20, 0xfffe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_c
    sget-object v5, LDi1;->a:LDi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_d

    sget-object v5, LYi1;->b:LYi1;

    const/16 v19, 0x0

    const v20, 0xfffe

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_d
    sget-object v5, LBi1;->a:LBi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    const/16 v19, 0x0

    const v20, 0xfffb

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_e
    sget-object v5, Lyi1;->a:Lyi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_f

    const/16 v19, 0x0

    const v20, 0xfffb

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_f
    sget-object v5, LQi1;->a:LQi1;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    iget-boolean v5, v4, LXi1;->d:Z

    xor-int/lit8 v8, v5, 0x1

    const/16 v19, 0x0

    const v20, 0xfff7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_10
    instance-of v5, v0, LNi1;

    if-eqz v5, :cond_11

    move-object v5, v0

    check-cast v5, LNi1;

    iget-object v5, v5, LNi1;->a:LUq0;

    invoke-static {v4, v5}, Lgz2;->v(LXi1;LUq0;)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_11
    instance-of v5, v0, LLi1;

    if-eqz v5, :cond_12

    move-object v5, v0

    check-cast v5, LLi1;

    iget v5, v5, LLi1;->a:I

    const/4 v6, 0x0

    const/16 v7, 0x64

    invoke-static {v5, v6, v7}, Lfk0;->r(III)I

    move-result v9

    const/16 v19, 0x0

    const v20, 0xffef

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_12
    instance-of v5, v0, LPi1;

    if-eqz v5, :cond_13

    move-object v5, v0

    check-cast v5, LPi1;

    iget v5, v5, LPi1;->a:I

    const/16 v6, 0x50

    const/16 v7, 0xc8

    invoke-static {v5, v6, v7}, Lfk0;->r(III)I

    move-result v10

    const/16 v19, 0x0

    const v20, 0xffdf

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_13
    instance-of v5, v0, LOi1;

    if-eqz v5, :cond_14

    move-object v5, v0

    check-cast v5, LOi1;

    iget v12, v5, LOi1;->a:I

    iget v13, v5, LOi1;->b:I

    const/16 v19, 0x0

    const v20, 0xfe7f

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_14
    instance-of v5, v0, Lwi1;

    if-eqz v5, :cond_16

    iget-boolean v5, v4, LXi1;->d:Z

    if-eqz v5, :cond_15

    goto/16 :goto_2

    :cond_15
    iget v5, v4, LXi1;->h:I

    move-object v6, v0

    check-cast v6, Lwi1;

    iget v7, v6, Lwi1;->a:I

    add-int v12, v5, v7

    iget v5, v4, LXi1;->i:I

    iget v6, v6, Lwi1;->b:I

    add-int v13, v5, v6

    const/16 v19, 0x0

    const v20, 0xfe7f

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_16
    instance-of v5, v0, LJi1;

    if-eqz v5, :cond_17

    move-object v5, v0

    check-cast v5, LJi1;

    iget-object v14, v5, LJi1;->a:Ljava/util/List;

    const/16 v19, 0x0

    const v20, 0xfdff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_17
    instance-of v5, v0, LGi1;

    if-eqz v5, :cond_18

    move-object v5, v0

    check-cast v5, LGi1;

    iget-object v15, v5, LGi1;->a:Ljava/util/ArrayList;

    const/16 v19, 0x0

    const v20, 0xfbff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_18
    instance-of v5, v0, LIi1;

    if-eqz v5, :cond_19

    move-object v5, v0

    check-cast v5, LIi1;

    iget-object v5, v5, LIi1;->a:Ljava/lang/String;

    const/16 v19, 0x0

    const v20, 0xf7ff

    move-object/from16 v16, v5

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto/16 :goto_2

    :cond_19
    instance-of v5, v0, LKi1;

    if-eqz v5, :cond_1a

    move-object v5, v0

    check-cast v5, LKi1;

    const/16 v19, 0x0

    const v20, 0xefff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto :goto_2

    :cond_1a
    instance-of v5, v0, LFi1;

    if-eqz v5, :cond_1b

    move-object v5, v0

    check-cast v5, LFi1;

    iget-boolean v5, v5, LFi1;->a:Z

    const/16 v19, 0x0

    const v20, 0xdfff

    move/from16 v17, v5

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto :goto_2

    :cond_1b
    instance-of v5, v0, LMi1;

    if-eqz v5, :cond_1c

    move-object v5, v0

    check-cast v5, LMi1;

    iget-object v5, v5, LMi1;->a:LJg1;

    const/16 v19, 0x0

    const v20, 0xbfff

    move-object/from16 v18, v5

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    goto :goto_2

    :cond_1c
    instance-of v5, v0, LHi1;

    if-eqz v5, :cond_1d

    move-object v5, v0

    check-cast v5, LHi1;

    iget-boolean v5, v5, LHi1;->a:Z

    const/16 v20, 0x7fff

    move/from16 v19, v5

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v20}, LXi1;->a(LXi1;LYi1;LUq0;ZZIIFIILjava/util/List;Ljava/util/ArrayList;Ljava/lang/String;ZLJg1;ZI)LXi1;

    move-result-object v4

    :goto_2
    invoke-virtual {v2, v3, v4}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    return-void

    :cond_1d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public n(Lpq1;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOi0;

    if-nez v1, :cond_0

    new-instance v1, LOi0;

    invoke-direct {v1, p1}, LOi0;-><init>(Lpq1;)V

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lpq1;->a()V

    :goto_0
    iget-object p1, v1, LOi0;->d:LOi0;

    iget-object v0, v1, LOi0;->c:LOi0;

    iput-object v0, p1, LOi0;->c:LOi0;

    iget-object v0, v1, LOi0;->c:LOi0;

    iput-object p1, v0, LOi0;->d:LOi0;

    iget-object p1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, LOi0;

    iput-object p1, v1, LOi0;->d:LOi0;

    iget-object p1, p1, LOi0;->c:LOi0;

    iput-object p1, v1, LOi0;->c:LOi0;

    iput-object v1, p1, LOi0;->d:LOi0;

    iget-object p1, v1, LOi0;->d:LOi0;

    iput-object v1, p1, LOi0;->c:LOi0;

    iget-object p1, v1, LOi0;->b:Ljava/util/ArrayList;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    if-lez p1, :cond_2

    iget-object v0, v1, LOi0;->b:Ljava/util/ArrayList;

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public o(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 6

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const-string v3, "db.sql.room"

    const-string v4, "androidx.work.impl.model.DependencyDao"

    invoke-interface {v1, v3, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const-string v3, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?"

    const/4 v4, 0x1

    invoke-static {v4, v3}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v3

    if-nez p1, :cond_1

    invoke-virtual {v3, v4}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v4, p1}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v0, v3, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v0, p1}, Landroid/database/Cursor;->isNull(I)Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v5, v2

    goto :goto_3

    :cond_2
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v5

    :goto_3
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    if-eqz v1, :cond_4

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v3}, LwJ1;->release()V

    return-object v4

    :goto_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    if-eqz v1, :cond_5

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v3}, LwJ1;->release()V

    throw p1
.end method

.method public onSdkVersionRead(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v3, "@"

    invoke-static {v2, v3, v1, p1}, LGD0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public p(Ljava/lang/String;)Z
    .locals 5

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.DependencyDao"

    invoke-interface {v1, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"

    const/4 v3, 0x1

    invoke-static {v3, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    if-nez p1, :cond_1

    invoke-virtual {v2, v3}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v3, p1}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v0, v2, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0, p1}, Landroid/database/Cursor;->getInt(I)I

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_2

    goto :goto_2

    :cond_2
    move v3, p1

    :goto_2
    move p1, v3

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    :goto_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    if-eqz v1, :cond_4

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2}, LwJ1;->release()V

    return p1

    :goto_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    if-eqz v1, :cond_5

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v2}, LwJ1;->release()V

    throw p1
.end method

.method public q(LMf1;)V
    .locals 2

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LnS1;

    iget-object v1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, Lu31;

    invoke-virtual {v1, p1}, Lu31;->j(Ljava/lang/Object;)V

    instance-of v1, p1, LLf1;

    if-eqz v1, :cond_0

    check-cast p1, LLf1;

    invoke-virtual {v0, p1}, LnS1;->h(Ljava/lang/Object;)Z

    return-void

    :cond_0
    instance-of v1, p1, LJf1;

    if-eqz v1, :cond_1

    check-cast p1, LJf1;

    iget-object p1, p1, LJf1;->a:Ljava/lang/Throwable;

    invoke-virtual {v0, p1}, LnS1;->i(Ljava/lang/Throwable;)Z

    :cond_1
    return-void
.end method

.method public r(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 13

    new-instance v0, LiE;

    invoke-direct {v0}, LiE;-><init>()V

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_11

    invoke-interface {p2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {p2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    move-result-object v5

    if-eqz v4, :cond_10

    if-nez v5, :cond_0

    goto/16 :goto_c

    :cond_0
    const-string v6, "id"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    const-string v1, "/"

    invoke-virtual {v5, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v3, -0x1

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    const/16 v1, 0x2f

    invoke-virtual {v5, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    add-int/2addr v1, v4

    invoke-virtual {v5, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v1, v6, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    goto :goto_1

    :cond_1
    move v1, v3

    :goto_1
    if-ne v1, v3, :cond_3

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-le v6, v4, :cond_2

    invoke-virtual {v5, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    goto :goto_2

    :cond_2
    const-string v5, "ConstraintLayoutStates"

    const-string v6, "error in parsing id"

    invoke-static {v5, v6}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    :goto_2
    const-string v5, "Error parsing XML resource"

    const-string v6, "ConstraintSet"

    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v7

    const/4 v8, 0x0

    move-object v9, v8

    :goto_3
    if-eq v7, v4, :cond_f

    if-eqz v7, :cond_e

    const/4 v10, 0x3

    const/4 v11, 0x2

    if-eq v7, v11, :cond_7

    if-eq v7, v10, :cond_4

    goto/16 :goto_8

    :cond_4
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v7

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v7, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v12

    sparse-switch v12, :sswitch_data_0

    goto :goto_4

    :sswitch_0
    const-string v12, "constraintset"

    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move v7, v2

    goto :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_9

    :catch_1
    move-exception p1

    goto/16 :goto_a

    :sswitch_1
    const-string v12, "constraintoverride"

    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move v7, v11

    goto :goto_5

    :sswitch_2
    const-string v12, "constraint"

    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move v7, v4

    goto :goto_5

    :sswitch_3
    const-string v12, "guideline"

    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move v7, v10

    goto :goto_5

    :cond_5
    :goto_4
    move v7, v3

    :goto_5
    if-eqz v7, :cond_f

    if-eq v7, v4, :cond_6

    if-eq v7, v11, :cond_6

    if-eq v7, v10, :cond_6

    goto/16 :goto_8

    :cond_6
    iget-object v7, v0, LiE;->c:Ljava/util/HashMap;

    iget v10, v9, LdE;->a:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v7, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v9, v8

    goto/16 :goto_8

    :cond_7
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v12

    sparse-switch v12, :sswitch_data_1

    goto/16 :goto_6

    :sswitch_4
    const-string v10, "Constraint"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    move v10, v2

    goto/16 :goto_7

    :sswitch_5
    const-string v10, "CustomAttribute"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v10, 0x8

    goto :goto_7

    :sswitch_6
    const-string v11, "Barrier"

    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    goto :goto_7

    :sswitch_7
    const-string v10, "CustomMethod"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v10, 0x9

    goto :goto_7

    :sswitch_8
    const-string v10, "Guideline"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    move v10, v11

    goto :goto_7

    :sswitch_9
    const-string v10, "Transform"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/4 v10, 0x5

    goto :goto_7

    :sswitch_a
    const-string v10, "PropertySet"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/4 v10, 0x4

    goto :goto_7

    :sswitch_b
    const-string v10, "ConstraintOverride"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    move v10, v4

    goto :goto_7

    :sswitch_c
    const-string v10, "Motion"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/4 v10, 0x7

    goto :goto_7

    :sswitch_d
    const-string v10, "Layout"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v7, :cond_8

    const/4 v10, 0x6

    goto :goto_7

    :cond_8
    :goto_6
    move v10, v3

    :goto_7
    const-string v7, "XML parser error must be within a Constraint "

    packed-switch v10, :pswitch_data_0

    goto/16 :goto_8

    :pswitch_0
    if-eqz v9, :cond_9

    :try_start_1
    iget-object v7, v9, LdE;->f:Ljava/util/HashMap;

    invoke-static {p1, p2, v7}, LSD;->a(Landroid/content/Context;Landroid/content/res/XmlResourceParser;Ljava/util/HashMap;)V

    goto/16 :goto_8

    :cond_9
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    if-eqz v9, :cond_a

    iget-object v7, v9, LdE;->c:LfE;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v10

    invoke-virtual {v7, p1, v10}, LfE;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto/16 :goto_8

    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    if-eqz v9, :cond_b

    iget-object v7, v9, LdE;->d:LeE;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v10

    invoke-virtual {v7, p1, v10}, LeE;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto/16 :goto_8

    :cond_b
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    if-eqz v9, :cond_c

    iget-object v7, v9, LdE;->e:LhE;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v10

    invoke-virtual {v7, p1, v10}, LhE;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_8

    :cond_c
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_4
    if-eqz v9, :cond_d

    iget-object v7, v9, LdE;->b:LgE;

    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v10

    invoke-virtual {v7, p1, v10}, LgE;->a(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_8

    :cond_d
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_5
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v7

    invoke-static {p1, v7, v2}, LiE;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)LdE;

    move-result-object v9

    iget-object v7, v9, LdE;->d:LeE;

    iput v4, v7, LeE;->h0:I

    goto :goto_8

    :pswitch_6
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v7

    invoke-static {p1, v7, v2}, LiE;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)LdE;

    move-result-object v9

    iget-object v7, v9, LdE;->d:LeE;

    iput-boolean v4, v7, LeE;->a:Z

    goto :goto_8

    :pswitch_7
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v7

    invoke-static {p1, v7, v4}, LiE;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)LdE;

    move-result-object v9

    goto :goto_8

    :pswitch_8
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v7

    invoke-static {p1, v7, v2}, LiE;->d(Landroid/content/Context;Landroid/util/AttributeSet;Z)LdE;

    move-result-object v9

    goto :goto_8

    :cond_e
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    :goto_8
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v7
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_3

    :goto_9
    invoke-static {v6, v5, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_b

    :goto_a
    invoke-static {v6, v5, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_f
    :goto_b
    iget-object p1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p1, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void

    :cond_10
    :goto_c
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_11
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7bb8f310 -> :sswitch_3
        -0xb58ea23 -> :sswitch_2
        0x196d04a9 -> :sswitch_1
        0x7feafd65 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x78c018b6 -> :sswitch_d
        -0x7648542a -> :sswitch_c
        -0x74f4db17 -> :sswitch_b
        -0x4bab3dd3 -> :sswitch_a
        -0x49cf74b4 -> :sswitch_9
        -0x446d330 -> :sswitch_8
        0x15d883d2 -> :sswitch_7
        0x4f5d3b97 -> :sswitch_6
        0x6acd460b -> :sswitch_5
        0x6b78f1fd -> :sswitch_4
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public s(Lpq1;Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOi0;

    if-nez v1, :cond_0

    new-instance v1, LOi0;

    invoke-direct {v1, p1}, LOi0;-><init>(Lpq1;)V

    iput-object v1, v1, LOi0;->d:LOi0;

    iget-object v2, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, LOi0;

    iget-object v3, v2, LOi0;->d:LOi0;

    iput-object v3, v1, LOi0;->d:LOi0;

    iput-object v2, v1, LOi0;->c:LOi0;

    iput-object v1, v2, LOi0;->d:LOi0;

    iget-object v2, v1, LOi0;->d:LOi0;

    iput-object v1, v2, LOi0;->c:LOi0;

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lpq1;->a()V

    :goto_0
    iget-object p1, v1, LOi0;->b:Ljava/util/ArrayList;

    if-nez p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, v1, LOi0;->b:Ljava/util/ArrayList;

    :cond_1
    iget-object p1, v1, LOi0;->b:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget v0, p0, Lgz2;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LCX1;

    const-string v1, "[ "

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    const/16 v2, 0x9

    if-ge v0, v2, :cond_0

    invoke-static {v1}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, LCX1;

    iget-object v2, v2, LCX1;->h:[F

    aget v2, v2, v0

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    const-string v0, "] "

    invoke-static {v1, v0}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LCX1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GroupedLinkedMap( "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LOi0;

    iget-object v2, v1, LOi0;->c:LOi0;

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    const/16 v4, 0x7b

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v4, v2, LOi0;->a:Ljava/lang/Object;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v4, 0x3a

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v4, v2, LOi0;->b:Ljava/util/ArrayList;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    goto :goto_2

    :cond_1
    move v4, v3

    :goto_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "}, "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, LOi0;->c:LOi0;

    const/4 v4, 0x1

    goto :goto_1

    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x2

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_3
    const-string v1, " )"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_2
    iget-object v0, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, LAi;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const-string v2, ")"

    invoke-static {v1, v2, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0xa -> :sswitch_3
        0xd -> :sswitch_2
        0x10 -> :sswitch_1
        0x1c -> :sswitch_0
    .end sparse-switch
.end method

.method public u()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LOi0;

    iget-object v1, v0, LOi0;->d:LOi0;

    :goto_0
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v1, LOi0;->a:Ljava/lang/Object;

    const/4 v4, 0x0

    if-nez v2, :cond_3

    iget-object v2, v1, LOi0;->b:Ljava/util/ArrayList;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    if-lez v2, :cond_1

    iget-object v4, v1, LOi0;->b:Ljava/util/ArrayList;

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v4

    :cond_1
    if-eqz v4, :cond_2

    return-object v4

    :cond_2
    iget-object v2, v1, LOi0;->d:LOi0;

    iget-object v4, v1, LOi0;->c:LOi0;

    iput-object v4, v2, LOi0;->c:LOi0;

    iget-object v4, v1, LOi0;->c:LOi0;

    iput-object v2, v4, LOi0;->d:LOi0;

    iget-object v2, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v3, Lpq1;

    invoke-interface {v3}, Lpq1;->a()V

    iget-object v1, v1, LOi0;->d:LOi0;

    goto :goto_0

    :cond_3
    return-object v4
.end method

.method public w(ILaj;)V
    .locals 8

    iget-object v0, p0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/Iterator;

    :goto_0
    iget-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map$Entry;

    if-eqz v1, :cond_5

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPf0;

    iget v1, v1, LPf0;->a:I

    if-ge v1, p1, :cond_5

    iget-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPf0;

    iget-object v2, p0, Lgz2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LK60;->c:LK60;

    iget-object v3, v1, LPf0;->b:LBu2;

    iget v4, v1, LPf0;->a:I

    iget-boolean v1, v1, LPf0;->c:Z

    const/4 v5, 0x4

    const/4 v6, 0x3

    if-eqz v1, :cond_1

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    sget-object v7, LBu2;->e:Lsu2;

    if-ne v3, v7, :cond_0

    check-cast v2, LD1;

    invoke-virtual {p2, v4, v6}, Laj;->L(II)V

    invoke-virtual {v2, p2}, LD1;->d(Laj;)V

    invoke-virtual {p2, v4, v5}, Laj;->L(II)V

    goto :goto_1

    :cond_0
    iget v7, v3, LBu2;->b:I

    invoke-virtual {p2, v4, v7}, Laj;->L(II)V

    invoke-static {p2, v3, v2}, LK60;->k(Laj;LBu2;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    sget-object v1, LBu2;->e:Lsu2;

    if-ne v3, v1, :cond_2

    check-cast v2, LD1;

    invoke-virtual {p2, v4, v6}, Laj;->L(II)V

    invoke-virtual {v2, p2}, LD1;->d(Laj;)V

    invoke-virtual {p2, v4, v5}, Laj;->L(II)V

    goto :goto_2

    :cond_2
    iget v1, v3, LBu2;->b:I

    invoke-virtual {p2, v4, v1}, Laj;->L(II)V

    invoke-static {p2, v3, v2}, LK60;->k(Laj;LBu2;Ljava/lang/Object;)V

    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    iput-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    goto :goto_0

    :cond_4
    const/4 v1, 0x0

    iput-object v1, p0, Lgz2;->c:Ljava/lang/Object;

    goto/16 :goto_0

    :cond_5
    return-void
.end method
