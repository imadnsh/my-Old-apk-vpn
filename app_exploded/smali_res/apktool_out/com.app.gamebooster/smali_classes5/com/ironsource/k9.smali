.class public final Lcom/ironsource/k9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/W7;


# instance fields
.field private final a:Lcom/ironsource/P7;

.field private final b:Lcom/ironsource/Kb;

.field private final c:Lcom/ironsource/j9;

.field private d:Z

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;",
            ">;>;"
        }
    .end annotation
.end field

.field private f:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/ironsource/k9;-><init>(Lcom/ironsource/P7;Lcom/ironsource/Kb;Lcom/ironsource/j9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/P7;Lcom/ironsource/Kb;Lcom/ironsource/j9;)V
    .locals 1

    const-string v0, "epService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reporter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/k9;->a:Lcom/ironsource/P7;

    .line 4
    iput-object p2, p0, Lcom/ironsource/k9;->b:Lcom/ironsource/Kb;

    .line 5
    iput-object p3, p0, Lcom/ironsource/k9;->c:Lcom/ironsource/j9;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ironsource/k9;->e:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/P7;Lcom/ironsource/Kb;Lcom/ironsource/j9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 7
    sget-object p1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object p1

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 8
    new-instance p2, Lcom/ironsource/Kb;

    invoke-direct {p2}, Lcom/ironsource/Kb;-><init>()V

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 9
    new-instance p3, Lcom/ironsource/j9;

    const/4 p4, 0x0

    const/4 p5, 0x1

    invoke-direct {p3, p4, p5, p4}, Lcom/ironsource/j9;-><init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/k9;-><init>(Lcom/ironsource/P7;Lcom/ironsource/Kb;Lcom/ironsource/j9;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/k9;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    .line 10
    iget-object v0, p0, Lcom/ironsource/k9;->c:Lcom/ironsource/j9;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/j9;->a(Ljava/lang/Class;)V

    .line 11
    iget-boolean v0, p0, Lcom/ironsource/k9;->d:Z

    if-nez v0, :cond_0

    .line 12
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "removing listener pre-init: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 13
    iget-object p0, p0, Lcom/ironsource/k9;->e:Ljava/util/List;

    new-instance v0, LiX1;

    const/16 v1, 0xf

    invoke-direct {v0, p1, v1}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p0, v0}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 14
    :cond_0
    new-instance p0, Lcom/ironsource/qb;

    invoke-direct {p0, p1}, Lcom/ironsource/qb;-><init>(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    .line 15
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object p1

    invoke-virtual {p1, p0}, Lcom/ironsource/mediationsdk/p;->a(Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/k9;Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/k9;->c:Lcom/ironsource/j9;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/j9;->a(Ljava/lang/String;Ljava/lang/Class;)V

    .line 3
    iget-boolean v0, p0, Lcom/ironsource/k9;->d:Z

    if-nez v0, :cond_0

    .line 4
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "queuing listener pre-init: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 5
    iget-object p0, p0, Lcom/ironsource/k9;->e:Ljava/util/List;

    .line 6
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    invoke-interface {p0, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/k9;->b(Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/k9;Ljava/util/Set;)V
    .locals 2

    .line 17
    iput-object p1, p0, Lcom/ironsource/k9;->f:Ljava/util/Set;

    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lcom/ironsource/k9;->d:Z

    .line 19
    iget-object p1, p0, Lcom/ironsource/k9;->e:Ljava/util/List;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/ironsource/k9;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 21
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    .line 22
    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 23
    check-cast v1, Ljava/lang/String;

    .line 24
    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 25
    check-cast v0, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    .line 26
    invoke-direct {p0, v1, v0}, Lcom/ironsource/k9;->b(Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private static final a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Lkotlin/Pair;)Z
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 28
    invoke-static {p1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private final a(Ljava/lang/String;)Z
    .locals 3

    .line 29
    iget-object v0, p0, Lcom/ironsource/k9;->f:Ljava/util/Set;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 30
    :cond_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public static synthetic b(Lcom/ironsource/k9;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/k9;->a(Lcom/ironsource/k9;Ljava/util/Set;)V

    return-void
.end method

.method private final b(Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    .line 2
    invoke-direct {p0, p1}, Lcom/ironsource/k9;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "subscription denied for: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/k9;->c:Lcom/ironsource/j9;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-direct {p0, p1}, Lcom/ironsource/k9;->a(Ljava/lang/String;)Z

    move-result v1

    invoke-virtual {v0, p1, p2, v1}, Lcom/ironsource/j9;->a(Ljava/lang/String;Ljava/lang/Class;Z)V

    return-void

    .line 5
    :cond_0
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "subscription approved for: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 6
    new-instance p1, Lcom/ironsource/qb;

    invoke-direct {p1, p2}, Lcom/ironsource/qb;-><init>(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    .line 7
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/p;->b(Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;)V

    return-void
.end method

.method private final b(Ljava/lang/String;)Z
    .locals 2

    .line 8
    iget-object v0, p0, Lcom/ironsource/k9;->a:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->J()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ironsource/k9;->f:Ljava/util/Set;

    if-nez v0, :cond_1

    return v1

    .line 10
    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public static synthetic c(Lcom/ironsource/k9;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/k9;->a(Lcom/ironsource/k9;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method

.method public static synthetic d(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Lkotlin/Pair;)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/k9;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Lkotlin/Pair;)Z

    move-result p0

    return p0
.end method

.method public static synthetic e(Lcom/ironsource/k9;Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/k9;->a(Lcom/ironsource/k9;Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/k9;->b:Lcom/ironsource/Kb;

    new-instance v1, Lio/sentry/android/core/J0;

    const/16 v2, 0x12

    invoke-direct {v1, v2, p0, p1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V
    .locals 3

    const-string v0, "subscriberId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/k9;->b:Lcom/ironsource/Kb;

    new-instance v1, LiA2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, LiA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 16
    iget-object v0, p0, Lcom/ironsource/k9;->b:Lcom/ironsource/Kb;

    new-instance v1, Lio/sentry/android/core/J0;

    const/16 v2, 0x13

    invoke-direct {v1, v2, p0, p1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
