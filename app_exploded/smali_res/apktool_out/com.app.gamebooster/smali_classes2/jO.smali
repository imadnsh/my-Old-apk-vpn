.class public final LjO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls50;


# static fields
.field public static final e:[I

.field public static final f:LHw0;

.field public static final g:LHw0;


# instance fields
.field public a:LgG1;

.field public b:Z

.field public c:LRP;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x15

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LjO;->e:[I

    new-instance v0, LHw0;

    new-instance v1, LSM;

    const/16 v2, 0x1b

    invoke-direct {v1, v2}, LSM;-><init>(I)V

    invoke-direct {v0, v1}, LHw0;-><init>(LSM;)V

    sput-object v0, LjO;->f:LHw0;

    new-instance v0, LHw0;

    new-instance v1, LSM;

    const/16 v2, 0x1c

    invoke-direct {v1, v2}, LSM;-><init>(I)V

    invoke-direct {v0, v1}, LHw0;-><init>(LSM;)V

    sput-object v0, LjO;->g:LHw0;

    return-void

    :array_0
    .array-data 4
        0x5
        0x4
        0xc
        0x8
        0x3
        0xa
        0x9
        0xb
        0x6
        0x2
        0x0
        0x1
        0x7
        0x10
        0xf
        0xe
        0x11
        0x12
        0x13
        0x14
        0x15
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LRP;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LRP;-><init>(I)V

    iput-object v0, p0, LjO;->c:LRP;

    const/4 v0, 0x1

    iput-boolean v0, p0, LjO;->b:Z

    return-void
.end method


# virtual methods
.method public final a(ILjava/util/ArrayList;)V
    .locals 9

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    goto :goto_0

    :pswitch_1
    new-instance p1, Lkl;

    invoke-direct {p1, v2}, Lkl;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_2
    new-instance p1, Lkl;

    invoke-direct {p1, v1}, Lkl;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_3
    new-instance p1, Ljp;

    invoke-direct {p1, v2, v2}, Ljp;-><init>(IB)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_4
    new-instance p1, Lkl;

    invoke-direct {p1, v0}, Lkl;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_5
    new-instance p1, Ljp;

    invoke-direct {p1, v1, v2}, Ljp;-><init>(IB)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_6
    new-instance p1, Lhl;

    iget-boolean v0, p0, LjO;->b:Z

    xor-int/2addr v0, v1

    iget-object v1, p0, LjO;->c:LRP;

    invoke-direct {p1, v0, v1}, Lhl;-><init>(ILRP;)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_7
    sget-object p1, LjO;->g:LHw0;

    new-array v0, v2, [Ljava/lang/Object;

    invoke-virtual {p1, v0}, LHw0;->C([Ljava/lang/Object;)Lo50;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    :goto_0
    return-void

    :pswitch_8
    new-instance p1, Ljp;

    iget v0, p0, LjO;->d:I

    invoke-direct {p1, v0}, Ljp;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_9
    new-instance p1, Lcr2;

    invoke-direct {p1}, Lcr2;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_a
    iget-object p1, p0, LjO;->a:LgG1;

    if-nez p1, :cond_1

    sget-object p1, Lns0;->b:Ljs0;

    sget-object p1, LgG1;->e:LgG1;

    iput-object p1, p0, LjO;->a:LgG1;

    :cond_1
    new-instance v3, Laf2;

    iget-boolean p1, p0, LjO;->b:Z

    xor-int/lit8 v5, p1, 0x1

    iget-object v6, p0, LjO;->c:LRP;

    new-instance v7, Landroidx/media3/common/util/TimestampAdjuster;

    const-wide/16 v0, 0x0

    invoke-direct {v7, v0, v1}, Landroidx/media3/common/util/TimestampAdjuster;-><init>(J)V

    new-instance v8, LpQ;

    iget-object p1, p0, LjO;->a:LgG1;

    invoke-direct {v8, v2, p1}, LpQ;-><init>(ILjava/util/List;)V

    const/4 v4, 0x1

    invoke-direct/range {v3 .. v8}, Laf2;-><init>(IILRP;Landroidx/media3/common/util/TimestampAdjuster;LpQ;)V

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_b
    new-instance p1, Liv1;

    invoke-direct {p1}, Liv1;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_c
    new-instance p1, Lzd1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_d
    new-instance p1, LNd0;

    iget-object v0, p0, LjO;->c:LRP;

    iget-boolean v1, p0, LjO;->b:Z

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_1

    :cond_2
    const/16 v1, 0x20

    :goto_1
    invoke-direct {p1, v1, v0}, LNd0;-><init>(ILRP;)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Lx21;

    iget-object v0, p0, LjO;->c:LRP;

    iget-boolean v1, p0, LjO;->b:Z

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    const/16 v2, 0x10

    :goto_2
    invoke-direct {p1, v2, v0}, Lx21;-><init>(ILRP;)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_e
    new-instance p1, Lv21;

    invoke-direct {p1, v2}, Lv21;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_f
    new-instance p1, LZW0;

    iget-object v1, p0, LjO;->c:LRP;

    iget-boolean v3, p0, LjO;->b:Z

    if-eqz v3, :cond_4

    move v0, v2

    :cond_4
    invoke-direct {p1, v0, v1}, LZW0;-><init>(ILRP;)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_10
    new-instance p1, LEa0;

    invoke-direct {p1}, LEa0;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LjO;->f:LHw0;

    invoke-virtual {v0, p1}, LHw0;->C([Ljava/lang/Object;)Lo50;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_5
    new-instance p1, LD80;

    invoke-direct {p1}, LD80;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_12
    new-instance p1, LB7;

    invoke-direct {p1}, LB7;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_13
    new-instance p1, LA6;

    invoke-direct {p1, v2}, LA6;-><init>(I)V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_14
    new-instance p1, Lu2;

    invoke-direct {p1}, Lu2;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_15
    new-instance p1, Lr2;

    invoke-direct {p1}, Lr2;-><init>()V

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final declared-synchronized b(Landroid/net/Uri;Ljava/util/Map;)[Lo50;
    .locals 6

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    sget-object v1, LjO;->e:[I

    const/16 v2, 0x15

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-static {p2}, Landroidx/media3/common/FileTypes;->inferFileTypeFromResponseHeaders(Ljava/util/Map;)I

    move-result p2

    const/4 v3, -0x1

    if-eq p2, v3, :cond_0

    invoke-virtual {p0, p2, v0}, LjO;->a(ILjava/util/ArrayList;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    :goto_0
    invoke-static {p1}, Landroidx/media3/common/FileTypes;->inferFileTypeFromUri(Landroid/net/Uri;)I

    move-result p1

    if-eq p1, v3, :cond_1

    if-eq p1, p2, :cond_1

    invoke-virtual {p0, p1, v0}, LjO;->a(ILjava/util/ArrayList;)V

    :cond_1
    const/4 v3, 0x0

    move v4, v3

    :goto_1
    if-ge v4, v2, :cond_3

    aget v5, v1, v4

    if-eq v5, p2, :cond_2

    if-eq v5, p1, :cond_2

    invoke-virtual {p0, v5, v0}, LjO;->a(ILjava/util/ArrayList;)V

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array p1, p1, [Lo50;

    :goto_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-ge v3, p2, :cond_5

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lo50;

    iget-boolean v1, p0, LjO;->b:Z

    if-eqz v1, :cond_4

    invoke-interface {p2}, Lo50;->e()Lo50;

    move-result-object v1

    instance-of v1, v1, LNd0;

    if-nez v1, :cond_4

    invoke-interface {p2}, Lo50;->e()Lo50;

    move-result-object v1

    instance-of v1, v1, Lx21;

    if-nez v1, :cond_4

    invoke-interface {p2}, Lo50;->e()Lo50;

    move-result-object v1

    instance-of v1, v1, Laf2;

    if-nez v1, :cond_4

    invoke-interface {p2}, Lo50;->e()Lo50;

    move-result-object v1

    instance-of v1, v1, Lhl;

    if-nez v1, :cond_4

    invoke-interface {p2}, Lo50;->e()Lo50;

    move-result-object v1

    instance-of v1, v1, LZW0;

    if-nez v1, :cond_4

    new-instance v1, LY22;

    iget-object v2, p0, LjO;->c:LRP;

    invoke-direct {v1, p2, v2}, LY22;-><init>(Lo50;LRP;)V

    move-object p2, v1

    :cond_4
    aput-object p2, p1, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_5
    monitor-exit p0

    return-object p1

    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized e()[Lo50;
    .locals 2

    monitor-enter p0

    :try_start_0
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p0, v0, v1}, LjO;->b(Landroid/net/Uri;Ljava/util/Map;)[Lo50;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
