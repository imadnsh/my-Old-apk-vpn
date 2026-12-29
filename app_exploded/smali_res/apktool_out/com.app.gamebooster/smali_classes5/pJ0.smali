.class public final LpJ0;
.super Lk91;
.source "SourceFile"


# static fields
.field public static final T:Laa;


# instance fields
.field public R:LnJ0;

.field public S:LoJ0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, LH02;->e()Laa;

    move-result-object v0

    sget-wide v1, Lzz;->e:J

    invoke-virtual {v0, v1, v2}, Laa;->g(J)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Laa;->m(F)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Laa;->n(I)V

    sput-object v0, LpJ0;->T:Laa;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;LnJ0;)V
    .locals 0

    invoke-direct {p0, p1}, Lk91;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object p2, p0, LpJ0;->R:LnJ0;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_0

    new-instance p1, LoJ0;

    invoke-direct {p1, p0}, LoJ0;-><init>(LpJ0;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, LpJ0;->S:LoJ0;

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p1

    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result p1

    and-int/lit16 p1, p1, 0x200

    if-nez p1, :cond_1

    return-void

    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method


# virtual methods
.method public final E(I)I
    .locals 2

    iget-object v0, p0, LpJ0;->R:LnJ0;

    iget-object v1, p0, Lk91;->p:Lk91;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, LnJ0;->minIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final L(I)I
    .locals 2

    iget-object v0, p0, LpJ0;->R:LnJ0;

    iget-object v1, p0, Lk91;->p:Lk91;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, LnJ0;->minIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final N(I)I
    .locals 2

    iget-object v0, p0, LpJ0;->R:LnJ0;

    iget-object v1, p0, Lk91;->p:Lk91;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, LnJ0;->maxIntrinsicWidth(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 2

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    iget-object v0, p0, LpJ0;->R:LnJ0;

    iget-object v1, p0, Lk91;->p:Lk91;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1, p2}, LnJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk91;->n1(LoX0;)V

    invoke-virtual {p0}, Lk91;->e1()V

    return-object p0
.end method

.method public final P0()V
    .locals 1

    iget-object v0, p0, LpJ0;->S:LoJ0;

    if-nez v0, :cond_0

    new-instance v0, LoJ0;

    invoke-direct {v0, p0}, LoJ0;-><init>(LpJ0;)V

    iput-object v0, p0, LpJ0;->S:LoJ0;

    :cond_0
    return-void
.end method

.method public final S0()LaU0;
    .locals 1

    iget-object v0, p0, LpJ0;->S:LoJ0;

    return-object v0
.end method

.method public final U0()Lg11;
    .locals 1

    iget-object v0, p0, LpJ0;->R:LnJ0;

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v0

    return-object v0
.end method

.method public final c(I)I
    .locals 2

    iget-object v0, p0, LpJ0;->R:LnJ0;

    iget-object v1, p0, Lk91;->p:Lk91;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, LnJ0;->maxIntrinsicHeight(LTy0;LSy0;I)I

    move-result p1

    return p1
.end method

.method public final j1(Ltu;Lri0;)V
    .locals 9

    iget-object v0, p0, Lk91;->p:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1, p2}, Lk91;->N0(Ltu;Lri0;)V

    iget-object p2, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {p2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p2

    invoke-interface {p2}, LJj1;->getShowLayoutBounds()Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lk91;->p:Lk91;

    if-eqz p2, :cond_1

    iget-wide v0, p0, Leo1;->c:J

    iget-wide v2, p2, Leo1;->c:J

    invoke-static {v0, v1, v2, v3}, LGx0;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p2, Lk91;->z:J

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, Lyx0;->a(JJ)Z

    move-result p2

    if-nez p2, :cond_1

    :cond_0
    iget-wide v0, p0, Leo1;->c:J

    const/16 p2, 0x20

    shr-long v2, v0, p2

    long-to-int p2, v2

    int-to-float p2, p2

    const/high16 v2, 0x3f000000    # 0.5f

    sub-float v6, p2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int p2, v0

    int-to-float p2, p2

    sub-float v7, p2, v2

    const/high16 v4, 0x3f000000    # 0.5f

    const/high16 v5, 0x3f000000    # 0.5f

    sget-object v8, LpJ0;->T:Laa;

    move-object v3, p1

    invoke-interface/range {v3 .. v8}, Ltu;->t(FFFFLfl1;)V

    :cond_1
    return-void
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Lk91;->k1(JFLkotlin/jvm/functions/Function1;)V

    iget-boolean p1, p0, LYT0;->j:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lk91;->f1()V

    iget-object p1, p0, Lk91;->p:Lk91;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-boolean p2, p0, LYT0;->k:Z

    iput-boolean p2, p1, LYT0;->k:Z

    invoke-virtual {p0}, Lk91;->C0()LoX0;

    move-result-object p2

    invoke-interface {p2}, LoX0;->b()V

    const/4 p2, 0x0

    iput-boolean p2, p1, LYT0;->k:Z

    :goto_0
    return-void
.end method

.method public final u0(LXk0;)I
    .locals 1

    iget-object v0, p0, LpJ0;->S:LoJ0;

    if-eqz v0, :cond_1

    iget-object v0, v0, LaU0;->t:LA31;

    invoke-virtual {v0, p1}, LA31;->d(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    iget-object v0, v0, LA31;->c:[I

    aget p1, v0, p1

    return p1

    :cond_0
    const/high16 p1, -0x80000000

    return p1

    :cond_1
    invoke-static {p0, p1}, Luh0;->f(LYT0;LXk0;)I

    move-result p1

    return p1
.end method

.method public final v1(LnJ0;)V
    .locals 1

    iget-object v0, p0, LpJ0;->R:LnJ0;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/lit16 v0, v0, 0x200

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    iput-object p1, p0, LpJ0;->R:LnJ0;

    return-void
.end method
