.class public abstract Lhl0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lze2;
.implements LXp1;
.implements LNC;


# instance fields
.field public a:LKV;

.field public b:Lpa;

.field public c:Z


# direct methods
.method public constructor <init>(Lpa;LKV;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p2, p0, Lhl0;->a:LKV;

    iput-object p1, p0, Lhl0;->b:Lpa;

    return-void
.end method


# virtual methods
.method public final O()J
    .locals 5

    iget-object v0, p0, Lhl0;->a:LKV;

    if-eqz v0, :cond_0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    sget v2, LDc2;->b:I

    iget v2, v0, LKV;->a:F

    invoke-interface {v1, v2}, LcR;->G(F)I

    move-result v2

    iget v3, v0, LKV;->b:F

    invoke-interface {v1, v3}, LcR;->G(F)I

    move-result v3

    iget v4, v0, LKV;->c:F

    invoke-interface {v1, v4}, LcR;->G(F)I

    move-result v4

    iget v0, v0, LKV;->d:F

    invoke-interface {v1, v0}, LcR;->G(F)I

    move-result v0

    invoke-static {v2, v3, v4, v0}, Ltd1;->h(IIII)J

    move-result-wide v0

    return-wide v0

    :cond_0
    sget-wide v0, LDc2;->a:J

    return-wide v0
.end method

.method public final V()V
    .locals 0

    invoke-virtual {p0}, Lhl0;->v0()V

    return-void
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 1

    sget-object p3, LNp1;->b:LNp1;

    if-ne p2, p3, :cond_2

    iget-object p2, p1, LLp1;->a:Ljava/lang/Object;

    move-object p3, p2

    check-cast p3, Ljava/util/Collection;

    invoke-interface {p3}, Ljava/util/Collection;->size()I

    move-result p3

    const/4 p4, 0x0

    :goto_0
    if-ge p4, p3, :cond_2

    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUp1;

    iget v0, v0, LUp1;->i:I

    invoke-virtual {p0, v0}, Lhl0;->u0(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget p1, p1, LLp1;->f:I

    const/4 p2, 0x4

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lhl0;->c:Z

    invoke-virtual {p0}, Lhl0;->t0()V

    return-void

    :cond_0
    const/4 p2, 0x5

    if-ne p1, p2, :cond_2

    invoke-virtual {p0}, Lhl0;->v0()V

    return-void

    :cond_1
    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final onDetach()V
    .locals 0

    invoke-virtual {p0}, Lhl0;->v0()V

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method

.method public final r0()V
    .locals 2

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Li10;

    invoke-direct {v1, v0}, Li10;-><init>(LYE1;)V

    invoke-static {p0, v1}, LGz0;->c0(Lze2;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lhl0;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lhl0;->b:Lpa;

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, Lhl0;->b:Lpa;

    :cond_1
    invoke-virtual {p0, v0}, Lhl0;->s0(LSp1;)V

    return-void
.end method

.method public abstract s0(LSp1;)V
.end method

.method public final t0()V
    .locals 2

    new-instance v0, LTE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LTE1;->a:Z

    new-instance v1, LMV;

    invoke-direct {v1, v0}, LMV;-><init>(LTE1;)V

    invoke-static {p0, v1}, LGz0;->e0(Lze2;Lkotlin/jvm/functions/Function1;)V

    iget-boolean v0, v0, LTE1;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lhl0;->r0()V

    :cond_0
    return-void
.end method

.method public abstract u0(I)Z
.end method

.method public final v0()V
    .locals 3

    iget-boolean v0, p0, Lhl0;->c:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lhl0;->c:Z

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lr8;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lr8;-><init>(LYE1;I)V

    invoke-static {p0, v1}, LGz0;->c0(Lze2;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lhl0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lhl0;->r0()V

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lhl0;->s0(LSp1;)V

    :cond_1
    return-void
.end method
