.class public abstract LaU0;
.super LYT0;
.source "SourceFile"

# interfaces
.implements LiX0;


# instance fields
.field public final o:Lk91;

.field public p:J

.field public q:Ljava/util/LinkedHashMap;

.field public final r:LbU0;

.field public s:LoX0;

.field public final t:LA31;


# direct methods
.method public constructor <init>(Lk91;)V
    .locals 2

    invoke-direct {p0}, LYT0;-><init>()V

    iput-object p1, p0, LaU0;->o:Lk91;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LaU0;->p:J

    new-instance p1, LbU0;

    invoke-direct {p1, p0}, LbU0;-><init>(LaU0;)V

    iput-object p1, p0, LaU0;->r:LbU0;

    sget-object p1, LSc1;->a:LA31;

    new-instance p1, LA31;

    invoke-direct {p1}, LA31;-><init>()V

    iput-object p1, p0, LaU0;->t:LA31;

    return-void
.end method

.method public static final J0(LaU0;LoX0;)V
    .locals 6

    if-eqz p1, :cond_0

    invoke-interface {p1}, LoX0;->getWidth()I

    move-result v0

    invoke-interface {p1}, LoX0;->getHeight()I

    move-result v1

    int-to-long v2, v0

    const/16 v0, 0x20

    shl-long/2addr v2, v0

    int-to-long v0, v1

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    invoke-virtual {p0, v0, v1}, Leo1;->r0(J)V

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, Leo1;->r0(J)V

    :goto_0
    iget-object v0, p0, LaU0;->s:LoX0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    if-eqz p1, :cond_4

    iget-object v0, p0, LaU0;->q:Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    invoke-interface {p1}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    :cond_2
    invoke-interface {p1}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, LaU0;->q:Ljava/util/LinkedHashMap;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, v0, LeU0;->q:LvJ0;

    invoke-virtual {v0}, LvJ0;->f()V

    iget-object v0, p0, LaU0;->q:Ljava/util/LinkedHashMap;

    if-nez v0, :cond_3

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, LaU0;->q:Ljava/util/LinkedHashMap;

    :cond_3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    invoke-interface {p1}, LoX0;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_4
    iput-object p1, p0, LaU0;->s:LoX0;

    return-void
.end method


# virtual methods
.method public final A0()Z
    .locals 1

    iget-object v0, p0, LaU0;->s:LoX0;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final B0()Landroidx/compose/ui/node/LayoutNode;
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    return-object v0
.end method

.method public final C0()LoX0;
    .locals 1

    iget-object v0, p0, LaU0;->s:LoX0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "LookaheadDelegate has not been measured yet when measureResult is requested."

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0
.end method

.method public final D0()LYT0;
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->q:Lk91;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final E0()J
    .locals 2

    iget-wide v0, p0, LaU0;->p:J

    return-wide v0
.end method

.method public final I0()V
    .locals 4

    iget-wide v0, p0, LaU0;->p:J

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual {p0, v0, v1, v2, v3}, LaU0;->q0(JFLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public K0()V
    .locals 1

    invoke-virtual {p0}, LaU0;->C0()LoX0;

    move-result-object v0

    invoke-interface {v0}, LoX0;->b()V

    return-void
.end method

.method public final L0(J)V
    .locals 2

    iget-wide v0, p0, LaU0;->p:J

    invoke-static {v0, v1, p1, p2}, Lyx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    iput-wide p1, p0, LaU0;->p:J

    iget-object p1, p0, LaU0;->o:Lk91;

    iget-object p2, p1, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object p2, p2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p2, p2, LyJ0;->q:LeU0;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, LeU0;->w0()V

    :cond_0
    invoke-static {p1}, LYT0;->G0(Lk91;)V

    :cond_1
    iget-boolean p1, p0, LYT0;->k:Z

    if-nez p1, :cond_2

    invoke-virtual {p0}, LaU0;->C0()LoX0;

    move-result-object p1

    invoke-virtual {p0, p1}, LYT0;->w0(LoX0;)V

    :cond_2
    return-void
.end method

.method public final M0(LaU0;Z)J
    .locals 5

    const-wide/16 v0, 0x0

    move-object v2, p0

    :goto_0
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    iget-boolean v3, v2, LYT0;->i:Z

    if-eqz v3, :cond_0

    if-nez p2, :cond_1

    :cond_0
    iget-wide v3, v2, LaU0;->p:J

    invoke-static {v0, v1, v3, v4}, Lyx0;->c(JJ)J

    move-result-wide v0

    :cond_1
    iget-object v2, v2, LaU0;->o:Lk91;

    iget-object v2, v2, Lk91;->q:Lk91;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lk91;->S0()LaU0;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    return-wide v0
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->d0()F

    move-result v0

    return v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    return-object v0
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LaU0;->L0(J)V

    iget-boolean p1, p0, LYT0;->j:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LaU0;->K0()V

    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->t()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final y0()LYT0;
    .locals 1

    iget-object v0, p0, LaU0;->o:Lk91;

    iget-object v0, v0, Lk91;->p:Lk91;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lk91;->S0()LaU0;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final z()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final z0()LYI0;
    .locals 1

    iget-object v0, p0, LaU0;->r:LbU0;

    return-object v0
.end method
