.class public final Lcom/ironsource/Va;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ra;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/x0;

.field private final b:Lcom/ironsource/n3;

.field private final c:J

.field private final d:J

.field private e:Lcom/ironsource/Sa;

.field private final f:Lcom/ironsource/e3;

.field private final g:Lcom/ironsource/Wf;

.field private final h:Lcom/ironsource/E4;

.field private final i:Z

.field private j:Lcom/ironsource/T0;

.field private k:Lcom/ironsource/H0;

.field private l:Lcom/ironsource/f3;

.field private m:Lcom/ironsource/eb;


# direct methods
.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/n3;JJLcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/Wf;Lcom/ironsource/E4;Z)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerContainer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strategyListener"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bannerAdUnitFactory"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskScheduler"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeProvider"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    .line 3
    iput-object p2, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    .line 4
    iput-wide p3, p0, Lcom/ironsource/Va;->c:J

    .line 5
    iput-wide p5, p0, Lcom/ironsource/Va;->d:J

    .line 6
    iput-object p7, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    .line 7
    iput-object p8, p0, Lcom/ironsource/Va;->f:Lcom/ironsource/e3;

    .line 8
    iput-object p9, p0, Lcom/ironsource/Va;->g:Lcom/ironsource/Wf;

    .line 9
    iput-object p10, p0, Lcom/ironsource/Va;->h:Lcom/ironsource/E4;

    .line 10
    iput-boolean p11, p0, Lcom/ironsource/Va;->i:Z

    .line 11
    new-instance p1, Lcom/ironsource/Va$b;

    invoke-direct {p1, p0}, Lcom/ironsource/Va$b;-><init>(Lcom/ironsource/Va;)V

    iput-object p1, p0, Lcom/ironsource/Va;->j:Lcom/ironsource/T0;

    .line 12
    new-instance p1, Lcom/ironsource/Va$c;

    invoke-direct {p1, p0}, Lcom/ironsource/Va$c;-><init>(Lcom/ironsource/Va;)V

    iput-object p1, p0, Lcom/ironsource/Va;->k:Lcom/ironsource/H0;

    .line 13
    new-instance p1, Lcom/ironsource/Va$a;

    invoke-direct {p1, p0}, Lcom/ironsource/Va$a;-><init>(Lcom/ironsource/Va;)V

    iput-object p1, p0, Lcom/ironsource/Va;->l:Lcom/ironsource/f3;

    .line 14
    new-instance p1, Lcom/ironsource/Wa;

    const/4 p2, 0x2

    const/4 p3, 0x0

    const/4 p4, 0x0

    invoke-direct {p1, p0, p4, p2, p3}, Lcom/ironsource/Wa;-><init>(Lcom/ironsource/Va;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/n3;JJLcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/Wf;Lcom/ironsource/E4;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 14

    and-int/lit8 v0, p12, 0x40

    if-eqz v0, :cond_0

    .line 15
    new-instance v1, Lcom/ironsource/Vf;

    const/4 v5, 0x7

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/Vf;-><init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v11, v1

    :goto_0
    move-object v2, p0

    move-object v3, p1

    move-object/from16 v4, p2

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v12, p10

    move/from16 v13, p11

    goto :goto_1

    :cond_0
    move-object/from16 v11, p9

    goto :goto_0

    .line 16
    :goto_1
    invoke-direct/range {v2 .. v13}, Lcom/ironsource/Va;-><init>(Lcom/ironsource/x0;Lcom/ironsource/n3;JJLcom/ironsource/Sa;Lcom/ironsource/e3;Lcom/ironsource/Wf;Lcom/ironsource/E4;Z)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V
    .locals 6

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 28
    invoke-static/range {v0 .. v5}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;ZILjava/lang/Object;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V
    .locals 2

    .line 22
    iget-object v0, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-static {v0, v1}, Lcom/ironsource/Wg;->a(Landroid/view/View;Landroid/graphics/Rect;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 23
    iget-object p3, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    new-instance v0, Ltl2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Ltl2;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;I)V

    invoke-virtual {p3, v0}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-nez v0, :cond_1

    .line 25
    iget-object p2, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    new-instance v0, Lul2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, Lul2;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;I)V

    invoke-virtual {p2, v0}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    .line 26
    :cond_1
    new-instance v0, Lcom/ironsource/Va$d;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/ironsource/Va$d;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    .line 27
    iget-object p0, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;ZILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x1

    .line 31
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Z)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V
    .locals 1

    .line 29
    new-instance v0, Lcom/ironsource/Ya;

    invoke-direct {v0, p0, p1, p2}, Lcom/ironsource/Ya;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    .line 30
    iput-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-void
.end method

.method private final a(Lcom/ironsource/w3;)V
    .locals 7

    .line 38
    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v1

    .line 39
    invoke-virtual {p1}, Lcom/ironsource/w3;->c()J

    move-result-wide v2

    invoke-virtual {p1}, Lcom/ironsource/w3;->b()J

    move-result-wide v4

    invoke-virtual {p1}, Lcom/ironsource/w3;->a()Ljava/lang/String;

    move-result-object v6

    .line 40
    invoke-virtual/range {v1 .. v6}, Lcom/ironsource/Gg;->a(JJLjava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/x0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    return-object v0
.end method

.method public final a(Lcom/ironsource/C0;Lcom/ironsource/c3;Lcom/ironsource/c3;Lcom/ironsource/w3;ZLjava/lang/Long;)V
    .locals 4

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reloadReason"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    invoke-virtual {v0}, Lcom/ironsource/n3;->getViewBinder()Lcom/ironsource/Sg;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Va;->k:Lcom/ironsource/H0;

    .line 8
    invoke-virtual {p2, v0, v1}, Lcom/ironsource/c3;->a(Lcom/ironsource/Sg;Lcom/ironsource/H0;)V

    .line 9
    invoke-virtual {p1}, Lcom/ironsource/C0;->c()LoN0;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    invoke-interface {v0, p1}, Lcom/ironsource/Sa;->onAdLoaded(LoN0;)V

    goto :goto_0

    .line 10
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    const-string v1, "adInfo is null in handleLoadSuccess"

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    :goto_0
    if-eqz p3, :cond_1

    const/4 p1, 0x0

    .line 11
    invoke-virtual {p3, p1}, Lcom/ironsource/y0;->a(Z)V

    :cond_1
    if-eqz p5, :cond_2

    .line 12
    new-instance p1, Lcom/ironsource/ab;

    invoke-direct {p1, p0, p2}, Lcom/ironsource/ab;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V

    .line 13
    iput-object p1, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-void

    .line 14
    :cond_2
    invoke-virtual {p0, p2, p4, p6}, Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    return-void
.end method

.method public final a(Lcom/ironsource/H0;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/ironsource/Va;->k:Lcom/ironsource/H0;

    return-void
.end method

.method public a(Lcom/ironsource/Sa;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    iput-object p1, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    return-void
.end method

.method public final a(Lcom/ironsource/T0;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Va;->j:Lcom/ironsource/T0;

    return-void
.end method

.method public final a(Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V
    .locals 7

    const-string v0, "currentAdUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reloadReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    new-instance v1, LV5;

    const/16 v6, 0x13

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Lcom/ironsource/c3;Lcom/ironsource/w3;Z)V
    .locals 9

    const-string v0, "currentAdUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reloadReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    iget-object v0, p0, Lcom/ironsource/Va;->f:Lcom/ironsource/e3;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lcom/ironsource/e3;->a(Z)Lcom/ironsource/c3;

    move-result-object v5

    .line 33
    iget-object v0, p0, Lcom/ironsource/Va;->h:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v6

    .line 34
    new-instance v2, Lcom/ironsource/bb;

    move-object v3, p0

    move-object v4, p1

    move v8, p3

    invoke-direct/range {v2 .. v8}, Lcom/ironsource/bb;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/c3;JZ)V

    .line 35
    invoke-direct {p0, p2}, Lcom/ironsource/Va;->a(Lcom/ironsource/w3;)V

    .line 36
    iput-object v2, v3, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    .line 37
    iget-object p1, v3, Lcom/ironsource/Va;->j:Lcom/ironsource/T0;

    invoke-virtual {v5, p1}, Lcom/ironsource/y0;->a(Lcom/ironsource/T0;)V

    return-void
.end method

.method public final a(Lcom/ironsource/eb;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iput-object p1, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-void
.end method

.method public final a(Lcom/ironsource/f3;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iput-object p1, p0, Lcom/ironsource/Va;->l:Lcom/ironsource/f3;

    return-void
.end method

.method public final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/c3;Lcom/ironsource/w3;ZZLjava/lang/Long;)V
    .locals 1

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reloadReason"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    invoke-interface {v0, p1}, Lcom/ironsource/Sa;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    if-eqz p5, :cond_0

    .line 16
    new-instance p1, Lcom/ironsource/ab;

    invoke-direct {p1, p0, p2}, Lcom/ironsource/ab;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V

    .line 17
    iput-object p1, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-void

    :cond_0
    if-eqz p4, :cond_1

    .line 18
    invoke-virtual {p0, p2, p3, p6}, Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    return-void

    .line 19
    :cond_1
    iget-boolean p1, p0, Lcom/ironsource/Va;->i:Z

    .line 20
    invoke-virtual {p0, p2, p3, p1}, Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Z)V

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 2

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    const-string v1, "Banner Reload Strategy - "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/Gg;->f(Ljava/lang/String;)V

    return-void
.end method

.method public b()V
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    invoke-interface {v0}, Lcom/ironsource/eb;->b()V

    return-void
.end method

.method public final b(Lcom/ironsource/Sa;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    return-void
.end method

.method public c()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    invoke-interface {v0}, Lcom/ironsource/eb;->c()V

    return-void
.end method

.method public d()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    invoke-interface {v0}, Lcom/ironsource/eb;->d()V

    return-void
.end method

.method public final e()Lcom/ironsource/f3;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->l:Lcom/ironsource/f3;

    return-object v0
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    invoke-interface {v0}, Lcom/ironsource/eb;->f()V

    return-void
.end method

.method public final g()Lcom/ironsource/T0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->j:Lcom/ironsource/T0;

    return-object v0
.end method

.method public final h()Lcom/ironsource/H0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->k:Lcom/ironsource/H0;

    return-object v0
.end method

.method public final i()Lcom/ironsource/e3;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->f:Lcom/ironsource/e3;

    return-object v0
.end method

.method public final j()Lcom/ironsource/n3;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->b:Lcom/ironsource/n3;

    return-object v0
.end method

.method public final k()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Va;->c:J

    return-wide v0
.end method

.method public final l()Lcom/ironsource/eb;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->m:Lcom/ironsource/eb;

    return-object v0
.end method

.method public final m()Lcom/ironsource/Sa;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->e:Lcom/ironsource/Sa;

    return-object v0
.end method

.method public final n()Lcom/ironsource/Wf;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->g:Lcom/ironsource/Wf;

    return-object v0
.end method

.method public final o()Lcom/ironsource/E4;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Va;->h:Lcom/ironsource/E4;

    return-object v0
.end method

.method public final p()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Va;->d:J

    return-wide v0
.end method

.method public final q()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Va;->a:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    const-string v1, "Banner view is not visible"

    invoke-virtual {v0, v1}, Lcom/ironsource/Gg;->h(Ljava/lang/String;)V

    return-void
.end method
