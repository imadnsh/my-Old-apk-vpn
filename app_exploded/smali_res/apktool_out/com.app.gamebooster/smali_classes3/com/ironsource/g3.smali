.class public final Lcom/ironsource/g3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/X2;


# instance fields
.field private final a:Lcom/ironsource/da;

.field private final b:Lcom/ironsource/w8;

.field private final c:Lcom/ironsource/o2;

.field private final d:Lcom/ironsource/z1;

.field private final e:Lcom/ironsource/Gc;

.field private final f:Lcom/ironsource/yg;

.field private final g:Lcom/ironsource/c9;

.field private final h:Lcom/ironsource/c9$a;

.field private final i:Z

.field private j:LVl;

.field private k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/h3;",
            ">;"
        }
    .end annotation
.end field

.field private l:Landroid/view/View$OnAttachStateChangeListener;

.field private m:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Lcom/ironsource/P7;)V
    .locals 1

    const-string v0, "adInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "container"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionDataReporter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analytics"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkDestroyAPI"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadManager"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionDepthService"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionDepthServiceEditor"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "epService"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/g3;->a:Lcom/ironsource/da;

    .line 3
    iput-object p2, p0, Lcom/ironsource/g3;->b:Lcom/ironsource/w8;

    .line 4
    iput-object p3, p0, Lcom/ironsource/g3;->c:Lcom/ironsource/o2;

    .line 5
    iput-object p4, p0, Lcom/ironsource/g3;->d:Lcom/ironsource/z1;

    .line 6
    iput-object p5, p0, Lcom/ironsource/g3;->e:Lcom/ironsource/Gc;

    .line 7
    iput-object p6, p0, Lcom/ironsource/g3;->f:Lcom/ironsource/yg;

    .line 8
    iput-object p7, p0, Lcom/ironsource/g3;->g:Lcom/ironsource/c9;

    .line 9
    iput-object p8, p0, Lcom/ironsource/g3;->h:Lcom/ironsource/c9$a;

    .line 10
    invoke-interface {p9}, Lcom/ironsource/F5;->o()Z

    move-result p2

    iput-boolean p2, p0, Lcom/ironsource/g3;->i:Z

    .line 11
    new-instance p2, LVl;

    invoke-virtual {p1}, Lcom/ironsource/da;->f()Ljava/lang/String;

    move-result-object p3

    const-string p4, "getInstanceId(...)"

    invoke-static {p3, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object p4

    const-string p5, "getId(...)"

    invoke-static {p4, p5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p2, p3, p4}, LVl;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ironsource/g3;->j:LVl;

    .line 12
    new-instance p2, Ljava/lang/ref/WeakReference;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lcom/ironsource/g3;->k:Ljava/lang/ref/WeakReference;

    .line 13
    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lcom/ironsource/g3;->m:Ljava/lang/ref/WeakReference;

    .line 14
    new-instance p2, Lcom/ironsource/fd;

    invoke-direct {p2}, Lcom/ironsource/fd;-><init>()V

    .line 15
    invoke-virtual {p1, p2}, Lcom/ironsource/da;->a(Lcom/ironsource/dd;)V

    .line 16
    invoke-virtual {p2, p0}, Lcom/ironsource/fd;->a(Lcom/ironsource/X2;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Lcom/ironsource/P7;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    .line 17
    new-instance v1, Lcom/ironsource/Hc;

    invoke-direct {v1}, Lcom/ironsource/Hc;-><init>()V

    move-object v7, v1

    goto :goto_0

    :cond_0
    move-object/from16 v7, p5

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object/from16 v8, p6

    :goto_1
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_2

    .line 19
    sget-object v1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y7;->s()Lcom/ironsource/c9;

    move-result-object v1

    move-object v9, v1

    goto :goto_2

    :cond_2
    move-object/from16 v9, p7

    :goto_2
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_3

    .line 20
    sget-object v1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v1}, Lcom/ironsource/dc$a;->a()Lcom/ironsource/X7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/X7;->i()Lcom/ironsource/c9$a;

    move-result-object v1

    move-object v10, v1

    goto :goto_3

    :cond_3
    move-object/from16 v10, p8

    :goto_3
    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_4

    .line 21
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v0

    move-object v11, v0

    :goto_4
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object/from16 v6, p4

    goto :goto_5

    :cond_4
    move-object/from16 v11, p9

    goto :goto_4

    .line 22
    :goto_5
    invoke-direct/range {v2 .. v11}, Lcom/ironsource/g3;-><init>(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Lcom/ironsource/P7;)V

    return-void
.end method

.method private final a()Lcom/ironsource/g3$a;
    .locals 1

    .line 4
    new-instance v0, Lcom/ironsource/g3$a;

    invoke-direct {v0, p0}, Lcom/ironsource/g3$a;-><init>(Lcom/ironsource/g3;)V

    return-object v0
.end method

.method public static final synthetic a(Lcom/ironsource/g3;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ironsource/g3;->i:Z

    return p0
.end method

.method private static final b(Lcom/ironsource/g3;)V
    .locals 2

    .line 7
    sget-object v0, Lcom/ironsource/s1$d;->a:Lcom/ironsource/s1$d$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$d$a;->b()Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/g3;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/g3;->e:Lcom/ironsource/Gc;

    iget-object p0, p0, Lcom/ironsource/g3;->a:Lcom/ironsource/da;

    invoke-interface {v0, p0}, Lcom/ironsource/Gc;->a(Lcom/ironsource/da;)V

    return-void
.end method

.method private static final c(Lcom/ironsource/g3;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/ironsource/g3;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ironsource/h3;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/h3;->onBannerAdClicked()V

    :cond_0
    return-void
.end method

.method private static final d(Lcom/ironsource/g3;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/ironsource/g3;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ironsource/h3;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/h3;->onBannerAdShown()V

    :cond_0
    return-void
.end method

.method public static synthetic e(Lcom/ironsource/g3;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/g3;->c(Lcom/ironsource/g3;)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/g3;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/g3;->d(Lcom/ironsource/g3;)V

    return-void
.end method

.method public static synthetic g(Lcom/ironsource/g3;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/g3;->b(Lcom/ironsource/g3;)V

    return-void
.end method


# virtual methods
.method public final a(LVl;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/ironsource/g3;->j:LVl;

    return-void
.end method

.method public final a(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/h3;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/ironsource/g3;->k:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public final b()V
    .locals 6

    .line 6
    iget-object v0, p0, Lcom/ironsource/g3;->f:Lcom/ironsource/yg;

    new-instance v1, Lzz2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lzz2;-><init>(Lcom/ironsource/g3;I)V

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Lcom/ironsource/yg;->a(Lcom/ironsource/yg;Ljava/lang/Runnable;JILjava/lang/Object;)V

    return-void
.end method

.method public final b(Ljava/lang/ref/WeakReference;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;)V"
        }
    .end annotation

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/g3;->l:Landroid/view/View$OnAttachStateChangeListener;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/g3;->m:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/ironsource/g3;->m:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-direct {p0}, Lcom/ironsource/g3;->a()Lcom/ironsource/g3$a;

    move-result-object v0

    .line 4
    iput-object v0, p0, Lcom/ironsource/g3;->l:Landroid/view/View$OnAttachStateChangeListener;

    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_1
    return-void
.end method

.method public final c()LVl;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/g3;->j:LVl;

    return-object v0
.end method

.method public final d()Lcom/ironsource/w8;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/g3;->b:Lcom/ironsource/w8;

    return-object v0
.end method

.method public final e()Ljava/lang/ref/WeakReference;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ironsource/h3;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ironsource/g3;->k:Ljava/lang/ref/WeakReference;

    return-object v0
.end method

.method public final f()Ljava/lang/ref/WeakReference;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/widget/FrameLayout;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ironsource/g3;->m:Ljava/lang/ref/WeakReference;

    return-object v0
.end method

.method public final finalize()V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/g3;->b()V

    return-void
.end method

.method public onBannerClick()V
    .locals 3

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$a$a;->a()Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/g3;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/g3;->f:Lcom/ironsource/yg;

    new-instance v1, Lzz2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lzz2;-><init>(Lcom/ironsource/g3;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onBannerShowSuccess()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/g3;->g:Lcom/ironsource/c9;

    sget-object v1, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {v0, v1}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v0

    sget-object v2, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    new-instance v3, Lcom/ironsource/v1$w;

    invoke-direct {v3, v0}, Lcom/ironsource/v1$w;-><init>(I)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/ironsource/w1;

    const/4 v4, 0x0

    aput-object v3, v0, v4

    invoke-virtual {v2, v0}, Lcom/ironsource/s1$a$a;->f([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/g3;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v2}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/g3;->h:Lcom/ironsource/c9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/c9$a;->b(Lcom/ironsource/mediationsdk/IronSource$a;)V

    iget-object v0, p0, Lcom/ironsource/g3;->c:Lcom/ironsource/o2;

    const-string v1, "onBannerShowSuccess"

    invoke-virtual {v0, v1}, Lcom/ironsource/o2;->b(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/g3;->f:Lcom/ironsource/yg;

    new-instance v1, Lzz2;

    invoke-direct {v1, p0, v4}, Lzz2;-><init>(Lcom/ironsource/g3;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method
