.class public abstract Lk91;
.super LYT0;
.source "SourceFile"

# interfaces
.implements LiX0;
.implements LYI0;
.implements LKj1;


# static fields
.field public static final M:LBI1;

.field public static final N:LMI0;

.field public static final O:[F

.field public static final P:Le91;

.field public static final Q:Lf91;


# instance fields
.field public A:F

.field public B:LN31;

.field public C:LMI0;

.field public D:LAS1;

.field public E:Z

.field public F:Z

.field public G:Lri0;

.field public H:Ltu;

.field public I:Lb7;

.field public final J:Lh91;

.field public K:Z

.field public L:LFj1;

.field public final o:Landroidx/compose/ui/node/LayoutNode;

.field public p:Lk91;

.field public q:Lk91;

.field public r:Z

.field public s:Z

.field public t:Lkotlin/jvm/functions/Function1;

.field public u:LcR;

.field public v:LbJ0;

.field public w:F

.field public x:LoX0;

.field public y:LA31;

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LBI1;

    invoke-direct {v0}, LBI1;-><init>()V

    sput-object v0, Lk91;->M:LBI1;

    new-instance v0, LMI0;

    invoke-direct {v0}, LMI0;-><init>()V

    sput-object v0, Lk91;->N:LMI0;

    invoke-static {}, LVW0;->a()[F

    move-result-object v0

    sput-object v0, Lk91;->O:[F

    new-instance v0, Le91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lk91;->P:Le91;

    new-instance v0, Lf91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lk91;->Q:Lf91;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 2

    invoke-direct {p0}, LYT0;-><init>()V

    iput-object p1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v0, p0, Lk91;->u:LcR;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    iput-object p1, p0, Lk91;->v:LbJ0;

    const p1, 0x3f4ccccd    # 0.8f

    iput p1, p0, Lk91;->w:F

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lk91;->z:J

    sget-object p1, LeM;->d:Lcl0;

    iput-object p1, p0, Lk91;->D:LAS1;

    new-instance p1, Lh91;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lh91;-><init>(Lk91;I)V

    iput-object p1, p0, Lk91;->J:Lh91;

    return-void
.end method

.method public static o1(LYI0;)Lk91;
    .locals 1

    instance-of v0, p0, LbU0;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LbU0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    return-object v0

    :cond_2
    :goto_1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lk91;

    return-object p0
.end method


# virtual methods
.method public final A(LYI0;J)J
    .locals 3

    instance-of v0, p1, LbU0;

    if-eqz v0, :cond_0

    check-cast p1, LbU0;

    iget-object v0, p1, LbU0;->a:LaU0;

    iget-object v0, v0, LaU0;->o:Lk91;

    invoke-virtual {v0}, Lk91;->d1()V

    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long/2addr p2, v0

    invoke-virtual {p1, p0, p2, p3}, LbU0;->A(LYI0;J)J

    move-result-wide p1

    xor-long/2addr p1, v0

    return-wide p1

    :cond_0
    invoke-static {p1}, Lk91;->o1(LYI0;)Lk91;

    move-result-object p1

    invoke-virtual {p1}, Lk91;->d1()V

    invoke-virtual {p0, p1}, Lk91;->Q0(Lk91;)Lk91;

    move-result-object v0

    :goto_0
    if-eq p1, v0, :cond_2

    iget-object v1, p1, Lk91;->L:LFj1;

    if-eqz v1, :cond_1

    const/4 v2, 0x0

    check-cast v1, Lui0;

    invoke-virtual {v1, p2, p3, v2}, Lui0;->c(JZ)J

    move-result-wide p2

    :cond_1
    iget-wide v1, p1, Lk91;->z:J

    invoke-static {p2, p3, v1, v2}, LFB1;->t0(JJ)J

    move-result-wide p2

    iget-object p1, p1, Lk91;->q:Lk91;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v0, p2, p3}, Lk91;->K0(Lk91;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final A0()Z
    .locals 1

    iget-object v0, p0, Lk91;->x:LoX0;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final B0()Landroidx/compose/ui/node/LayoutNode;
    .locals 1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    return-object v0
.end method

.method public final C(LYI0;Z)LiE1;
    .locals 7

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p1}, LYI0;->k()Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LayoutCoordinates "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " is not attached!"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    invoke-static {p1}, Lk91;->o1(LYI0;)Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->d1()V

    invoke-virtual {p0, v0}, Lk91;->Q0(Lk91;)Lk91;

    move-result-object v1

    iget-object v2, p0, Lk91;->B:LN31;

    if-nez v2, :cond_2

    new-instance v2, LN31;

    invoke-direct {v2}, LN31;-><init>()V

    iput-object v2, p0, Lk91;->B:LN31;

    :cond_2
    const/4 v3, 0x0

    iput v3, v2, LN31;->a:F

    iput v3, v2, LN31;->b:F

    invoke-interface {p1}, LYI0;->o()J

    move-result-wide v3

    const/16 v5, 0x20

    shr-long/2addr v3, v5

    long-to-int v3, v3

    int-to-float v3, v3

    iput v3, v2, LN31;->c:F

    invoke-interface {p1}, LYI0;->o()J

    move-result-wide v3

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int p1, v3

    int-to-float p1, p1

    iput p1, v2, LN31;->d:F

    :goto_0
    if-eq v0, v1, :cond_4

    const/4 p1, 0x0

    invoke-virtual {v0, v2, p2, p1}, Lk91;->l1(LN31;ZZ)V

    invoke-virtual {v2}, LN31;->b()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LiE1;->e:LiE1;

    return-object p1

    :cond_3
    iget-object v0, v0, Lk91;->q:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-virtual {p0, v1, v2, p2}, Lk91;->J0(Lk91;LN31;Z)V

    new-instance p1, LiE1;

    iget p2, v2, LN31;->a:F

    iget v0, v2, LN31;->b:F

    iget v1, v2, LN31;->c:F

    iget v2, v2, LN31;->d:F

    invoke-direct {p1, p2, v0, v1, v2}, LiE1;-><init>(FFFF)V

    return-object p1
.end method

.method public final C0()LoX0;
    .locals 2

    iget-object v0, p0, Lk91;->x:LoX0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Asking for measurement result of unmeasured layout modifier"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final D0()LYT0;
    .locals 1

    iget-object v0, p0, Lk91;->q:Lk91;

    return-object v0
.end method

.method public final E0()J
    .locals 2

    iget-wide v0, p0, Lk91;->z:J

    return-wide v0
.end method

.method public final F(J)J
    .locals 1

    invoke-virtual {p0, p1, p2}, Lk91;->W(J)J

    move-result-wide p1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    iget-object v0, v0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-static {p1, p2, v0}, LVW0;->b(J[F)J

    move-result-wide p1

    return-wide p1
.end method

.method public final I0()V
    .locals 4

    iget-wide v0, p0, Lk91;->z:J

    iget v2, p0, Lk91;->A:F

    iget-object v3, p0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p0, v0, v1, v2, v3}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final J0(Lk91;LN31;Z)V
    .locals 7

    if-ne p1, p0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lk91;->q:Lk91;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2, p3}, Lk91;->J0(Lk91;LN31;Z)V

    :cond_1
    iget-wide v0, p0, Lk91;->z:J

    const/16 p1, 0x20

    shr-long v2, v0, p1

    long-to-int v2, v2

    iget v3, p2, LN31;->a:F

    int-to-float v2, v2

    sub-float/2addr v3, v2

    iput v3, p2, LN31;->a:F

    iget v3, p2, LN31;->c:F

    sub-float/2addr v3, v2

    iput v3, p2, LN31;->c:F

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    iget v1, p2, LN31;->b:F

    int-to-float v0, v0

    sub-float/2addr v1, v0

    iput v1, p2, LN31;->b:F

    iget v1, p2, LN31;->d:F

    sub-float/2addr v1, v0

    iput v1, p2, LN31;->d:F

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_4

    check-cast v0, Lui0;

    invoke-virtual {v0}, Lui0;->a()[F

    move-result-object v1

    iget-boolean v0, v0, Lui0;->s:Z

    const/4 v4, 0x0

    if-nez v0, :cond_3

    if-nez v1, :cond_2

    iput v4, p2, LN31;->a:F

    iput v4, p2, LN31;->b:F

    iput v4, p2, LN31;->c:F

    iput v4, p2, LN31;->d:F

    goto :goto_0

    :cond_2
    invoke-static {v1, p2}, LVW0;->c([FLN31;)V

    :cond_3
    :goto_0
    iget-boolean v0, p0, Lk91;->s:Z

    if-eqz v0, :cond_4

    if-eqz p3, :cond_4

    iget-wide v0, p0, Leo1;->c:J

    shr-long v5, v0, p1

    long-to-int p1, v5

    int-to-float p1, p1

    and-long/2addr v0, v2

    long-to-int p3, v0

    int-to-float p3, p3

    invoke-virtual {p2, v4, v4, p1, p3}, LN31;->a(FFFF)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final K([F)V
    .locals 6

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    invoke-static {p0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v1

    invoke-static {v1}, Lk91;->o1(LYI0;)Lk91;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lk91;->r1(Lk91;[F)V

    instance-of v2, v0, LXW0;

    if-eqz v2, :cond_0

    check-cast v0, LXW0;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->p([F)V

    return-void

    :cond_0
    const-wide/16 v2, 0x0

    invoke-virtual {v1, v2, v3}, Lk91;->O(J)J

    move-result-wide v0

    const-wide v2, 0x7fffffff7fffffffL

    and-long/2addr v2, v0

    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v2, v2, v4

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-static {p1, v2, v0}, LVW0;->f([FFF)V

    :cond_1
    return-void
.end method

.method public final K0(Lk91;J)J
    .locals 2

    if-ne p1, p0, :cond_0

    return-wide p2

    :cond_0
    iget-object v0, p0, Lk91;->q:Lk91;

    if-eqz v0, :cond_2

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1, p2, p3}, Lk91;->K0(Lk91;J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Lk91;->R0(J)J

    move-result-wide p1

    return-wide p1

    :cond_2
    :goto_0
    invoke-virtual {p0, p2, p3}, Lk91;->R0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final L0(J)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p1, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-virtual {p0}, Leo1;->l0()I

    move-result v2

    int-to-float v2, v2

    sub-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-virtual {p0}, Leo1;->i0()I

    move-result p2

    int-to-float p2, p2

    sub-float/2addr p1, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr v1, p2

    const/4 v4, 0x0

    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    div-float/2addr p1, p2

    invoke-static {v4, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v4, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long v0, v4, v0

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    return-wide p1
.end method

.method public final M0(JJ)F
    .locals 8

    invoke-virtual {p0}, Leo1;->l0()I

    move-result v0

    int-to-float v0, v0

    const/16 v1, 0x20

    shr-long v2, p3, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    cmpl-float v0, v0, v2

    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    const-wide v3, 0xffffffffL

    if-ltz v0, :cond_0

    invoke-virtual {p0}, Leo1;->i0()I

    move-result v0

    int-to-float v0, v0

    and-long v5, p3, v3

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    cmpl-float v0, v0, v5

    if-ltz v0, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0, p3, p4}, Lk91;->L0(J)J

    move-result-wide p3

    shr-long v5, p3, v1

    long-to-int v0, v5

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    and-long/2addr p3, v3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    shr-long v5, p1, v1

    long-to-int p4, v5

    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    const/4 v5, 0x0

    cmpg-float v6, p4, v5

    if-gez v6, :cond_1

    neg-float p4, p4

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Leo1;->l0()I

    move-result v6

    int-to-float v6, v6

    sub-float/2addr p4, v6

    :goto_0
    invoke-static {v5, p4}, Ljava/lang/Math;->max(FF)F

    move-result p4

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    cmpg-float p2, p1, v5

    if-gez p2, :cond_2

    neg-float p1, p1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Leo1;->i0()I

    move-result p2

    int-to-float p2, p2

    sub-float/2addr p1, p2

    :goto_1
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v6, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long/2addr v6, v1

    and-long/2addr p1, v3

    or-long/2addr p1, v6

    cmpl-float p4, v0, v5

    if-gtz p4, :cond_3

    cmpl-float p4, p3, v5

    if-lez p4, :cond_4

    :cond_3
    shr-long v5, p1, v1

    long-to-int p4, v5

    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    cmpg-float v0, v1, v0

    if-gtz v0, :cond_4

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    cmpg-float p2, p2, p3

    if-gtz p2, :cond_4

    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    mul-float/2addr p2, p2

    mul-float/2addr p1, p1

    add-float/2addr p1, p2

    return p1

    :cond_4
    return v2
.end method

.method public final N0(Ltu;Lri0;)V
    .locals 5

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_1

    check-cast v0, Lui0;

    iget-object v1, v0, Lui0;->m:Lvu;

    invoke-virtual {v0}, Lui0;->f()V

    iget-object v2, v0, Lui0;->a:Lri0;

    iget-object v2, v2, Lri0;->a:Lti0;

    invoke-interface {v2}, Lti0;->L()F

    move-result v2

    const/4 v3, 0x0

    cmpl-float v2, v2, v3

    if-lez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, v0, Lui0;->t:Z

    iget-object v2, v1, Lvu;->b:LHS;

    invoke-virtual {v2, p1}, LHS;->S(Ltu;)V

    iput-object p2, v2, LHS;->b:Ljava/lang/Object;

    iget-object p1, v0, Lui0;->a:Lri0;

    invoke-static {v1, p1}, LHP;->v(LIW;Lri0;)V

    return-void

    :cond_1
    iget-wide v0, p0, Lk91;->z:J

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    int-to-float v0, v0

    invoke-interface {p1, v2, v0}, Ltu;->f(FF)V

    invoke-virtual {p0, p1, p2}, Lk91;->O0(Ltu;Lri0;)V

    neg-float p2, v2

    neg-float v0, v0

    invoke-interface {p1, p2, v0}, Ltu;->f(FF)V

    return-void
.end method

.method public final O(J)J
    .locals 1

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0, p1, p2}, Lk91;->W(J)J

    move-result-wide p1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/platform/AndroidComposeView;->q(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final O0(Ltu;Lri0;)V
    .locals 11

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Lk91;->V0(I)Lg11;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-virtual {p0, p1, p2}, Lk91;->j1(Ltu;Lri0;)V

    return-void

    :cond_0
    iget-object v2, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getSharedDrawScope()LwJ0;

    move-result-object v3

    iget-wide v4, p0, Leo1;->c:J

    invoke-static {v4, v5}, LH02;->c0(J)J

    move-result-wide v5

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    move-object v10, v2

    :goto_0
    if-eqz v1, :cond_8

    instance-of v4, v1, LHW;

    if-eqz v4, :cond_1

    move-object v8, v1

    check-cast v8, LHW;

    move-object v7, p0

    move-object v4, p1

    move-object v9, p2

    invoke-virtual/range {v3 .. v9}, LwJ0;->c(Ltu;JLk91;LHW;Lri0;)V

    goto :goto_4

    :cond_1
    move-object v4, p1

    move-object v9, p2

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result p1

    and-int/2addr p1, v0

    if-eqz p1, :cond_7

    instance-of p1, v1, LLQ;

    if-eqz p1, :cond_7

    move-object p1, v1

    check-cast p1, LLQ;

    iget-object p1, p1, LLQ;->b:Lg11;

    const/4 p2, 0x0

    :goto_1
    const/4 v7, 0x1

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v0

    if-eqz v8, :cond_5

    add-int/lit8 p2, p2, 0x1

    if-ne p2, v7, :cond_2

    move-object v1, p1

    goto :goto_2

    :cond_2
    if-nez v10, :cond_3

    new-instance v10, LX31;

    const/16 v7, 0x10

    new-array v7, v7, [Lg11;

    invoke-direct {v10, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v10, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v2

    :cond_4
    invoke-virtual {v10, p1}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    goto :goto_1

    :cond_6
    if-ne p2, v7, :cond_7

    :goto_3
    move-object p1, v4

    move-object p2, v9

    goto :goto_0

    :cond_7
    :goto_4
    invoke-static {v10}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_3

    :cond_8
    return-void
.end method

.method public abstract P0()V
.end method

.method public final Q()Z
    .locals 1

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lk91;->r:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final Q0(Lk91;)Lk91;
    .locals 5

    iget-object v0, p1, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-ne v0, v1, :cond_2

    invoke-virtual {p1}, Lk91;->U0()Lg11;

    move-result-object v0

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v1

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "visitLocalAncestors called on an unattached node"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_7

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_1

    if-ne v1, v0, :cond_1

    goto :goto_4

    :cond_1
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_2
    :goto_1
    iget v2, v0, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget v3, v1, Landroidx/compose/ui/node/LayoutNode;->q:I

    if-le v2, v3, :cond_3

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    move-object v2, v1

    :goto_2
    iget v3, v2, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget v4, v0, Landroidx/compose/ui/node/LayoutNode;->q:I

    if-le v3, v4, :cond_4

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    :goto_3
    if-eq v0, v2, :cond_6

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v0, :cond_5

    if-eqz v2, :cond_5

    goto :goto_3

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "layouts are not part of the same hierarchy"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    if-ne v2, v1, :cond_8

    :cond_7
    return-object p0

    :cond_8
    iget-object v1, p1, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-ne v0, v1, :cond_9

    :goto_4
    return-object p1

    :cond_9
    iget-object p1, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->d:Ljava/lang/Object;

    check-cast p1, LCw0;

    return-object p1
.end method

.method public final R0(J)J
    .locals 6

    iget-wide v0, p0, Lk91;->z:J

    const/16 v2, 0x20

    shr-long v3, p1, v2

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    shr-long v4, v0, v2

    long-to-int v4, v4

    int-to-float v4, v4

    sub-float/2addr v3, v4

    const-wide v4, 0xffffffffL

    and-long/2addr p1, v4

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    and-long/2addr v0, v4

    long-to-int p2, v0

    int-to-float p2, p2

    sub-float/2addr p1, p2

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v0, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long/2addr v0, v2

    and-long/2addr p1, v4

    or-long/2addr p1, v0

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    check-cast v0, Lui0;

    invoke-virtual {v0, p1, p2, v1}, Lui0;->c(JZ)J

    move-result-wide p1

    :cond_0
    return-wide p1
.end method

.method public abstract S0()LaU0;
.end method

.method public final T()LYI0;
    .locals 4

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    iget-object v1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_0

    const-string v3, "\n|"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " isAttached="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " modifier="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->L:Lh11;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " tail="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {p0}, Lk91;->d1()V

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    iget-object v0, v0, Lk91;->q:Lk91;

    return-object v0
.end method

.method public final T0()J
    .locals 3

    iget-object v0, p0, Lk91;->u:LcR;

    iget-object v1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    invoke-interface {v1}, LBn2;->d()J

    move-result-wide v1

    invoke-interface {v0, v1, v2}, LcR;->m0(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract U0()Lg11;
.end method

.method public final V0(I)Lg11;
    .locals 3

    invoke-static {p1}, Lm91;->h(I)Z

    move-result v0

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lk91;->W0(Z)Lg11;

    move-result-object v0

    :goto_1
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, p1

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/2addr v2, p1

    if-eqz v2, :cond_2

    return-object v0

    :cond_2
    if-eq v0, v1, :cond_3

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_3
    :goto_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final W(J)J
    .locals 5

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lk91;->d1()V

    move-object v0, p0

    :goto_0
    if-eqz v0, :cond_3

    iget-object v1, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    if-ne v0, v2, :cond_1

    iget-boolean v2, v1, Landroidx/compose/ui/node/LayoutNode;->c:Z

    if-nez v2, :cond_1

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getRectManager()LkE1;

    move-result-object v2

    invoke-virtual {v2, v1}, LkE1;->b(Landroidx/compose/ui/node/LayoutNode;)J

    move-result-wide v1

    const-wide v3, 0x7fffffff7fffffffL

    invoke-static {v1, v2, v3, v4}, Lyx0;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {p1, p2, v1, v2}, LFB1;->t0(JJ)J

    move-result-wide p1

    return-wide p1

    :cond_1
    iget-object v1, v0, Lk91;->L:LFj1;

    if-eqz v1, :cond_2

    const/4 v2, 0x0

    check-cast v1, Lui0;

    invoke-virtual {v1, p1, p2, v2}, Lui0;->c(JZ)J

    move-result-wide p1

    :cond_2
    iget-wide v1, v0, Lk91;->z:J

    invoke-static {p1, p2, v1, v2}, LFB1;->t0(JJ)J

    move-result-wide p1

    iget-object v0, v0, Lk91;->q:Lk91;

    goto :goto_0

    :cond_3
    return-wide p1
.end method

.method public final W0(Z)Lg11;
    .locals 2

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v1

    if-ne v1, p0, :cond_0

    iget-object p1, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->g:Ljava/lang/Object;

    check-cast p1, Lg11;

    return-object p1

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    iget-object p1, p0, Lk91;->q:Lk91;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lk91;->U0()Lg11;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v0

    :cond_2
    iget-object p1, p0, Lk91;->q:Lk91;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lk91;->U0()Lg11;

    move-result-object p1

    return-object p1

    :cond_3
    return-object v0
.end method

.method public final X0(Lg11;Lg91;JLkk0;IZ)V
    .locals 8

    if-nez p1, :cond_0

    move-object v0, p0

    move-object v1, p2

    move-wide v2, p3

    move-object v4, p5

    move v5, p6

    move v6, p7

    invoke-virtual/range {v0 .. v6}, Lk91;->a1(Lg91;JLkk0;IZ)V

    return-void

    :cond_0
    move-object v1, p2

    move-wide v2, p3

    move-object v4, p5

    move v5, p6

    move v6, p7

    iget p2, v4, Lkk0;->c:I

    iget-object p3, v4, Lkk0;->a:LE31;

    add-int/lit8 p4, p2, 0x1

    iget p5, p3, LE31;->b:I

    invoke-virtual {v4, p4, p5}, Lkk0;->b(II)V

    iget p4, v4, Lkk0;->c:I

    add-int/lit8 p4, p4, 0x1

    iput p4, v4, Lkk0;->c:I

    invoke-virtual {p3, p1}, LE31;->a(Ljava/lang/Object;)V

    iget-object p3, v4, Lkk0;->b:Lv31;

    const/high16 p4, -0x40800000    # -1.0f

    const/4 p5, 0x0

    invoke-static {p4, v6, p5}, LpY0;->b(FZZ)J

    move-result-wide p4

    invoke-virtual {p3, p4, p5}, Lv31;->a(J)V

    invoke-interface {v1}, Lg91;->c()I

    move-result p3

    invoke-static {p1, p3}, LsC2;->e(LJQ;I)Lg11;

    move-result-object p1

    move-object v0, p0

    move v7, v6

    move v6, v5

    move-object v5, v4

    move-wide v3, v2

    move-object v2, v1

    move-object v1, p1

    invoke-virtual/range {v0 .. v7}, Lk91;->X0(Lg11;Lg91;JLkk0;IZ)V

    move-object v4, v5

    iput p2, v4, Lkk0;->c:I

    return-void
.end method

.method public final Y0(Lg11;Lg91;JLkk0;IZF)V
    .locals 11

    if-nez p1, :cond_0

    move-object v0, p0

    move-object v1, p2

    move-wide v2, p3

    move-object/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    invoke-virtual/range {v0 .. v6}, Lk91;->a1(Lg91;JLkk0;IZ)V

    return-void

    :cond_0
    move-object/from16 v4, p5

    iget v10, v4, Lkk0;->c:I

    iget-object v0, v4, Lkk0;->a:LE31;

    add-int/lit8 v1, v10, 0x1

    iget v2, v0, LE31;->b:I

    invoke-virtual {v4, v1, v2}, Lkk0;->b(II)V

    iget v1, v4, Lkk0;->c:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v4, Lkk0;->c:I

    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    iget-object v0, v4, Lkk0;->b:Lv31;

    const/4 v1, 0x0

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-static {v8, v7, v1}, LpY0;->b(FZZ)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lv31;->a(J)V

    invoke-interface {p2}, Lg91;->c()I

    move-result v0

    invoke-static {p1, v0}, LsC2;->e(LJQ;I)Lg11;

    move-result-object v1

    const/4 v9, 0x1

    move-object v0, p0

    move-object v2, p2

    move/from16 v6, p6

    move-object v5, v4

    move-wide v3, p3

    invoke-virtual/range {v0 .. v9}, Lk91;->i1(Lg11;Lg91;JLkk0;IZFZ)V

    move-object v4, v5

    iput v10, v4, Lkk0;->c:I

    return-void
.end method

.method public final Z0(Lg91;JLkk0;IZ)V
    .locals 14

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    invoke-interface {p1}, Lg91;->c()I

    move-result v0

    invoke-virtual {p0, v0}, Lk91;->V0(I)Lg11;

    move-result-object v1

    invoke-virtual {p0, v3, v4}, Lk91;->u1(J)Z

    move-result v0

    const/4 v8, 0x0

    const/high16 v9, 0x7f800000    # Float.POSITIVE_INFINITY

    const v10, 0x7fffffff

    const/4 v11, 0x1

    if-nez v0, :cond_2

    if-ne v6, v11, :cond_1

    invoke-virtual {p0}, Lk91;->T0()J

    move-result-wide v11

    invoke-virtual {p0, v3, v4, v11, v12}, Lk91;->M0(JJ)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    and-int/2addr v2, v10

    if-ge v2, v9, :cond_1

    iget v2, v5, Lkk0;->c:I

    invoke-static {v5}, LUv2;->H(Ljava/util/List;)I

    move-result v7

    if-ne v2, v7, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0, v8, v8}, LpY0;->b(FZZ)J

    move-result-wide v7

    invoke-virtual {v5}, Lkk0;->a()J

    move-result-wide v9

    invoke-static {v9, v10, v7, v8}, LeM;->q(JJ)I

    move-result v2

    if-lez v2, :cond_1

    :goto_0
    const/4 v7, 0x0

    move-object v2, p1

    move v8, v0

    move-object v0, p0

    invoke-virtual/range {v0 .. v8}, Lk91;->Y0(Lg11;Lg91;JLkk0;IZF)V

    :cond_1
    return-void

    :cond_2
    if-nez v1, :cond_3

    invoke-virtual/range {p0 .. p6}, Lk91;->a1(Lg91;JLkk0;IZ)V

    return-void

    :cond_3
    const/16 v0, 0x20

    shr-long v2, p2, v0

    long-to-int v0, v2

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    const-wide v2, 0xffffffffL

    and-long v2, p2, v2

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v3, 0x0

    cmpl-float v4, v0, v3

    if-ltz v4, :cond_4

    cmpl-float v3, v2, v3

    if-ltz v3, :cond_4

    invoke-virtual {p0}, Leo1;->l0()I

    move-result v3

    int-to-float v3, v3

    cmpg-float v0, v0, v3

    if-gez v0, :cond_4

    invoke-virtual {p0}, Leo1;->i0()I

    move-result v0

    int-to-float v0, v0

    cmpg-float v0, v2, v0

    if-gez v0, :cond_4

    move-object v0, p0

    move-object v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    invoke-virtual/range {v0 .. v7}, Lk91;->X0(Lg11;Lg91;JLkk0;IZ)V

    return-void

    :cond_4
    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    if-ne v6, v11, :cond_5

    invoke-virtual {p0}, Lk91;->T0()J

    move-result-wide v12

    invoke-virtual {p0, v3, v4, v12, v13}, Lk91;->M0(JJ)F

    move-result v2

    goto :goto_1

    :cond_5
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    :goto_1
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    and-int/2addr v7, v10

    if-ge v7, v9, :cond_7

    iget v7, v5, Lkk0;->c:I

    invoke-static {v5}, LUv2;->H(Ljava/util/List;)I

    move-result v9

    if-ne v7, v9, :cond_6

    move/from16 v7, p6

    goto :goto_2

    :cond_6
    move/from16 v7, p6

    invoke-static {v2, v7, v8}, LpY0;->b(FZZ)J

    move-result-wide v9

    invoke-virtual {v5}, Lkk0;->a()J

    move-result-wide v12

    invoke-static {v12, v13, v9, v10}, LeM;->q(JJ)I

    move-result v9

    if-lez v9, :cond_8

    :goto_2
    move v9, v11

    :goto_3
    move-object v0, p0

    move v8, v2

    move-object v2, p1

    goto :goto_4

    :cond_7
    move/from16 v7, p6

    :cond_8
    move v9, v8

    goto :goto_3

    :goto_4
    invoke-virtual/range {v0 .. v9}, Lk91;->i1(Lg11;Lg91;JLkk0;IZFZ)V

    return-void
.end method

.method public a1(Lg91;JLkk0;IZ)V
    .locals 7

    iget-object v0, p0, Lk91;->p:Lk91;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2, p3}, Lk91;->R0(J)J

    move-result-wide v2

    move-object v1, p1

    move-object v4, p4

    move v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Lk91;->Z0(Lg91;JLkk0;IZ)V

    :cond_0
    return-void
.end method

.method public final b1()V
    .locals 1

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LFj1;->invalidate()V

    return-void

    :cond_0
    iget-object v0, p0, Lk91;->q:Lk91;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->b1()V

    :cond_1
    return-void
.end method

.method public final c1()Z
    .locals 2

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_0

    iget v0, p0, Lk91;->w:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v0, p0, Lk91;->q:Lk91;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk91;->c1()Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final d1()V
    .locals 1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    invoke-virtual {v0}, LyJ0;->b()V

    return-void
.end method

.method public final e1()V
    .locals 13

    const/16 v0, 0x80

    invoke-static {v0}, Lm91;->h(I)Z

    move-result v1

    invoke-virtual {p0, v1}, Lk91;->W0(Z)Lg11;

    move-result-object v2

    if-eqz v2, :cond_c

    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, v0

    if-eqz v2, :cond_c

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v5

    if-eqz v1, :cond_1

    :try_start_0
    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v6

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_1
    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v6

    invoke-virtual {v6}, Lg11;->getParent$ui()Lg11;

    move-result-object v6

    if-nez v6, :cond_2

    goto/16 :goto_7

    :cond_2
    :goto_1
    invoke-virtual {p0, v1}, Lk91;->W0(Z)Lg11;

    move-result-object v1

    :goto_2
    if-eqz v1, :cond_b

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v7

    and-int/2addr v7, v0

    if-eqz v7, :cond_b

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v0

    if-eqz v7, :cond_a

    move-object v7, v1

    move-object v8, v3

    :goto_3
    if-eqz v7, :cond_a

    instance-of v9, v7, LTI0;

    if-eqz v9, :cond_3

    check-cast v7, LTI0;

    iget-wide v9, p0, Leo1;->c:J

    invoke-interface {v7, v9, v10}, LTI0;->f(J)V

    goto :goto_6

    :cond_3
    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v0

    if-eqz v9, :cond_9

    instance-of v9, v7, LLQ;

    if-eqz v9, :cond_9

    move-object v9, v7

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    const/4 v10, 0x0

    :goto_4
    const/4 v11, 0x1

    if-eqz v9, :cond_8

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/2addr v12, v0

    if-eqz v12, :cond_7

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v11, :cond_4

    move-object v7, v9

    goto :goto_5

    :cond_4
    if-nez v8, :cond_5

    new-instance v8, LX31;

    const/16 v11, 0x10

    new-array v11, v11, [Lg11;

    invoke-direct {v8, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v7, :cond_6

    invoke-virtual {v8, v7}, LX31;->b(Ljava/lang/Object;)V

    move-object v7, v3

    :cond_6
    invoke-virtual {v8, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_7
    :goto_5
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_4

    :cond_8
    if-ne v10, v11, :cond_9

    goto :goto_3

    :cond_9
    :goto_6
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v7

    goto :goto_3

    :cond_a
    if-eq v1, v6, :cond_b

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_b
    :goto_7
    invoke-static {v2, v5, v4}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :goto_8
    invoke-static {v2, v5, v4}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0

    :cond_c
    return-void
.end method

.method public final f()LYI0;
    .locals 1

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lk91;->d1()V

    iget-object v0, p0, Lk91;->q:Lk91;

    return-object v0
.end method

.method public final f1()V
    .locals 10

    const/high16 v0, 0x400000

    invoke-static {v0}, Lm91;->h(I)Z

    move-result v1

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v2

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_1

    goto/16 :goto_6

    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lk91;->W0(Z)Lg11;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    and-int/2addr v3, v0

    if-eqz v3, :cond_a

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v0

    if-eqz v3, :cond_9

    const/4 v3, 0x0

    move-object v4, v1

    move-object v5, v3

    :goto_2
    if-eqz v4, :cond_9

    instance-of v6, v4, LTI0;

    if-eqz v6, :cond_2

    check-cast v4, LTI0;

    invoke-interface {v4, p0}, LTI0;->N(LYI0;)V

    goto :goto_5

    :cond_2
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v0

    if-eqz v6, :cond_8

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_8

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_7

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v0

    if-eqz v9, :cond_6

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_3

    move-object v4, v6

    goto :goto_4

    :cond_3
    if-nez v5, :cond_4

    new-instance v5, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_5
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_4
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_3

    :cond_7
    if-ne v7, v8, :cond_8

    goto :goto_2

    :cond_8
    :goto_5
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_9
    if-eq v1, v2, :cond_a

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    goto :goto_1

    :cond_a
    :goto_6
    return-void
.end method

.method public final g1()V
    .locals 4

    const/4 v0, 0x1

    iput-boolean v0, p0, Lk91;->r:Z

    iget-object v0, p0, Lk91;->J:Lh91;

    invoke-virtual {v0}, Lh91;->invoke()Ljava/lang/Object;

    invoke-virtual {p0}, Lk91;->m1()V

    iget-wide v0, p0, Lk91;->z:J

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, Lyx0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->P()V

    :cond_0
    return-void
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    return-object v0
.end method

.method public final h1()V
    .locals 10

    const/high16 v0, 0x100000

    invoke-static {v0}, Lm91;->h(I)Z

    move-result v1

    invoke-virtual {p0, v1}, Lk91;->W0(Z)Lg11;

    move-result-object v2

    if-eqz v2, :cond_9

    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, v0

    if-eqz v2, :cond_9

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v2

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_1

    goto/16 :goto_5

    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lk91;->W0(Z)Lg11;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    and-int/2addr v3, v0

    if-eqz v3, :cond_9

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v0

    if-eqz v3, :cond_8

    const/4 v3, 0x0

    move-object v4, v1

    move-object v5, v3

    :goto_2
    if-eqz v4, :cond_8

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v0

    if-eqz v6, :cond_7

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_7

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v0

    if-eqz v9, :cond_5

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_2

    move-object v4, v6

    goto :goto_4

    :cond_2
    if-nez v5, :cond_3

    new-instance v5, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v4, :cond_4

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_4
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_3

    :cond_6
    if-ne v7, v8, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_8
    if-eq v1, v2, :cond_9

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    goto :goto_1

    :cond_9
    :goto_5
    return-void
.end method

.method public final i1(Lg11;Lg91;JLkk0;IZFZ)V
    .locals 18

    if-nez p1, :cond_0

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-wide/from16 v2, p3

    move-object/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    invoke-virtual/range {v0 .. v6}, Lk91;->a1(Lg91;JLkk0;IZ)V

    return-void

    :cond_0
    move/from16 v7, p6

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x1

    const/4 v0, 0x3

    if-ne v7, v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x4

    if-ne v7, v1, :cond_10

    :goto_0
    move-object/from16 v1, p1

    move-object v2, v12

    :goto_1
    if-eqz v1, :cond_10

    instance-of v3, v1, LXp1;

    if-eqz v3, :cond_9

    check-cast v1, LXp1;

    invoke-interface {v1}, LXp1;->O()J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long v3, p3, v3

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    move-object/from16 v5, p0

    iget-object v6, v5, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v8, v6, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    sget v9, LDc2;->b:I

    const-wide/high16 v14, -0x8000000000000000L

    and-long/2addr v14, v1

    const-wide/16 v16, 0x0

    cmp-long v9, v14, v16

    if-eqz v9, :cond_3

    sget-object v14, LbJ0;->a:LbJ0;

    if-ne v8, v14, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {v10, v1, v2}, Ltd1;->c(IJ)I

    move-result v8

    goto :goto_3

    :cond_3
    :goto_2
    invoke-static {v11, v1, v2}, Ltd1;->c(IJ)I

    move-result v8

    :goto_3
    neg-int v8, v8

    int-to-float v8, v8

    cmpl-float v4, v4, v8

    if-ltz v4, :cond_10

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-virtual {v5}, Leo1;->l0()I

    move-result v4

    iget-object v6, v6, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    if-eqz v9, :cond_5

    sget-object v8, LbJ0;->a:LbJ0;

    if-ne v6, v8, :cond_4

    goto :goto_4

    :cond_4
    invoke-static {v11, v1, v2}, Ltd1;->c(IJ)I

    move-result v6

    goto :goto_5

    :cond_5
    :goto_4
    invoke-static {v10, v1, v2}, Ltd1;->c(IJ)I

    move-result v6

    :goto_5
    add-int/2addr v4, v6

    int-to-float v4, v4

    cmpg-float v3, v3, v4

    if-gez v3, :cond_10

    const-wide v3, 0xffffffffL

    and-long v3, p3, v3

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {v13, v1, v2}, Ltd1;->c(IJ)I

    move-result v6

    neg-int v6, v6

    int-to-float v6, v6

    cmpl-float v4, v4, v6

    if-ltz v4, :cond_10

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-virtual {v5}, Leo1;->i0()I

    move-result v4

    invoke-static {v0, v1, v2}, Ltd1;->c(IJ)I

    move-result v0

    add-int/2addr v0, v4

    int-to-float v0, v0

    cmpg-float v0, v3, v0

    if-gez v0, :cond_10

    new-instance v0, Li91;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object v1, v5

    move-wide/from16 v4, p3

    invoke-direct/range {v0 .. v10}, Li91;-><init>(Lk91;Lg11;Lg91;JLkk0;IZFZ)V

    move-object v3, v2

    iget-object v1, v6, Lkk0;->b:Lv31;

    iget-object v2, v6, Lkk0;->a:LE31;

    iget v4, v6, Lkk0;->c:I

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v5

    const/4 v7, 0x0

    if-ne v4, v5, :cond_6

    iget v4, v6, Lkk0;->c:I

    add-int/lit8 v5, v4, 0x1

    iget v9, v2, LE31;->b:I

    invoke-virtual {v6, v5, v9}, Lkk0;->b(II)V

    iget v5, v6, Lkk0;->c:I

    add-int/2addr v5, v13

    iput v5, v6, Lkk0;->c:I

    invoke-virtual {v2, v3}, LE31;->a(Ljava/lang/Object;)V

    invoke-static {v7, v8, v13}, LpY0;->b(FZZ)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lv31;->a(J)V

    invoke-virtual {v0}, Li91;->invoke()Ljava/lang/Object;

    iput v4, v6, Lkk0;->c:I

    return-void

    :cond_6
    invoke-virtual {v6}, Lkk0;->a()J

    move-result-wide v4

    iget v9, v6, Lkk0;->c:I

    invoke-static {v4, v5}, LeM;->W(J)Z

    move-result v10

    if-eqz v10, :cond_8

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v4

    iput v4, v6, Lkk0;->c:I

    add-int/lit8 v5, v4, 0x1

    iget v10, v2, LE31;->b:I

    invoke-virtual {v6, v5, v10}, Lkk0;->b(II)V

    iget v5, v6, Lkk0;->c:I

    add-int/2addr v5, v13

    iput v5, v6, Lkk0;->c:I

    invoke-virtual {v2, v3}, LE31;->a(Ljava/lang/Object;)V

    invoke-static {v7, v8, v13}, LpY0;->b(FZZ)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lv31;->a(J)V

    invoke-virtual {v0}, Li91;->invoke()Ljava/lang/Object;

    iput v4, v6, Lkk0;->c:I

    invoke-virtual {v6}, Lkk0;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, LeM;->K(J)F

    move-result v0

    cmpg-float v0, v0, v7

    if-gez v0, :cond_7

    add-int/lit8 v0, v9, 0x1

    iget v1, v6, Lkk0;->c:I

    add-int/2addr v1, v13

    invoke-virtual {v6, v0, v1}, Lkk0;->b(II)V

    :cond_7
    iput v9, v6, Lkk0;->c:I

    return-void

    :cond_8
    invoke-static {v4, v5}, LeM;->K(J)F

    move-result v4

    cmpl-float v4, v4, v7

    if-lez v4, :cond_12

    iget v4, v6, Lkk0;->c:I

    add-int/lit8 v5, v4, 0x1

    iget v9, v2, LE31;->b:I

    invoke-virtual {v6, v5, v9}, Lkk0;->b(II)V

    iget v5, v6, Lkk0;->c:I

    add-int/2addr v5, v13

    iput v5, v6, Lkk0;->c:I

    invoke-virtual {v2, v3}, LE31;->a(Ljava/lang/Object;)V

    invoke-static {v7, v8, v13}, LpY0;->b(FZZ)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lv31;->a(J)V

    invoke-virtual {v0}, Li91;->invoke()Ljava/lang/Object;

    iput v4, v6, Lkk0;->c:I

    return-void

    :cond_9
    move-object/from16 v3, p1

    move-object/from16 v6, p5

    move/from16 v8, p7

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v4

    const/16 v5, 0x10

    and-int/2addr v4, v5

    if-eqz v4, :cond_f

    instance-of v4, v1, LLQ;

    if-eqz v4, :cond_f

    move-object v4, v1

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    move v7, v11

    :goto_6
    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v5

    if-eqz v9, :cond_d

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v13, :cond_a

    move-object v1, v4

    goto :goto_7

    :cond_a
    if-nez v2, :cond_b

    new-instance v2, LX31;

    new-array v9, v5, [Lg11;

    invoke-direct {v2, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_b
    if-eqz v1, :cond_c

    invoke-virtual {v2, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v12

    :cond_c
    invoke-virtual {v2, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_d
    :goto_7
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_6

    :cond_e
    if-ne v7, v13, :cond_f

    :goto_8
    move/from16 v7, p6

    goto/16 :goto_1

    :cond_f
    invoke-static {v2}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_8

    :cond_10
    move-object/from16 v3, p1

    move-object/from16 v6, p5

    move/from16 v8, p7

    if-eqz p9, :cond_11

    invoke-virtual/range {p0 .. p8}, Lk91;->Y0(Lg11;Lg91;JLkk0;IZF)V

    return-void

    :cond_11
    move-object/from16 v1, p2

    invoke-interface {v1, v3}, Lg91;->a(Lg11;)Z

    move-result v0

    if-eqz v0, :cond_19

    new-instance v0, Lj91;

    move-wide/from16 v4, p3

    move/from16 v7, p6

    move/from16 v9, p8

    move-object v2, v3

    move-object v3, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v9}, Lj91;-><init>(Lk91;Lg11;Lg91;JLkk0;IZF)V

    iget-object v1, v6, Lkk0;->b:Lv31;

    iget-object v3, v6, Lkk0;->a:LE31;

    iget v4, v6, Lkk0;->c:I

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v5

    if-ne v4, v5, :cond_16

    iget v4, v6, Lkk0;->c:I

    add-int/lit8 v5, v4, 0x1

    iget v7, v3, LE31;->b:I

    invoke-virtual {v6, v5, v7}, Lkk0;->b(II)V

    iget v7, v6, Lkk0;->c:I

    add-int/2addr v7, v13

    iput v7, v6, Lkk0;->c:I

    invoke-virtual {v3, v2}, LE31;->a(Ljava/lang/Object;)V

    invoke-static {v9, v8, v11}, LpY0;->b(FZZ)J

    move-result-wide v7

    invoke-virtual {v1, v7, v8}, Lv31;->a(J)V

    invoke-virtual {v0}, Lj91;->invoke()Ljava/lang/Object;

    iput v4, v6, Lkk0;->c:I

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    if-eq v5, v0, :cond_13

    invoke-virtual {v6}, Lkk0;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, LeM;->W(J)Z

    move-result v0

    if-eqz v0, :cond_12

    goto :goto_9

    :cond_12
    return-void

    :cond_13
    :goto_9
    iget v0, v6, Lkk0;->c:I

    add-int/lit8 v2, v0, 0x1

    invoke-virtual {v3, v2}, LE31;->k(I)Ljava/lang/Object;

    if-ltz v2, :cond_15

    iget v3, v1, Lv31;->b:I

    if-ge v2, v3, :cond_15

    iget-object v4, v1, Lv31;->a:[J

    aget-wide v5, v4, v2

    add-int/lit8 v5, v3, -0x1

    if-eq v2, v5, :cond_14

    add-int/2addr v0, v10

    invoke-static {v4, v4, v2, v0, v3}, Lli;->i0([J[JIII)V

    :cond_14
    iget v0, v1, Lv31;->b:I

    add-int/lit8 v0, v0, -0x1

    iput v0, v1, Lv31;->b:I

    return-void

    :cond_15
    const-string v0, "Index must be between 0 and size"

    invoke-static {v0}, LFB1;->G0(Ljava/lang/String;)V

    throw v12

    :cond_16
    invoke-virtual {v6}, Lkk0;->a()J

    move-result-wide v4

    iget v7, v6, Lkk0;->c:I

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v12

    iput v12, v6, Lkk0;->c:I

    add-int/lit8 v14, v12, 0x1

    iget v15, v3, LE31;->b:I

    invoke-virtual {v6, v14, v15}, Lkk0;->b(II)V

    iget v14, v6, Lkk0;->c:I

    add-int/2addr v14, v13

    iput v14, v6, Lkk0;->c:I

    invoke-virtual {v3, v2}, LE31;->a(Ljava/lang/Object;)V

    invoke-static {v9, v8, v11}, LpY0;->b(FZZ)J

    move-result-wide v8

    invoke-virtual {v1, v8, v9}, Lv31;->a(J)V

    invoke-virtual {v0}, Lj91;->invoke()Ljava/lang/Object;

    iput v12, v6, Lkk0;->c:I

    invoke-virtual {v6}, Lkk0;->a()J

    move-result-wide v0

    iget v2, v6, Lkk0;->c:I

    add-int/2addr v2, v13

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v8

    if-ge v2, v8, :cond_18

    invoke-static {v4, v5, v0, v1}, LeM;->q(JJ)I

    move-result v2

    if-lez v2, :cond_18

    add-int/lit8 v2, v7, 0x1

    invoke-static {v0, v1}, LeM;->W(J)Z

    move-result v0

    if-eqz v0, :cond_17

    iget v0, v6, Lkk0;->c:I

    add-int/2addr v0, v10

    goto :goto_a

    :cond_17
    iget v0, v6, Lkk0;->c:I

    add-int/2addr v0, v13

    :goto_a
    invoke-virtual {v6, v2, v0}, Lkk0;->b(II)V

    goto :goto_b

    :cond_18
    iget v0, v6, Lkk0;->c:I

    add-int/2addr v0, v13

    iget v1, v3, LE31;->b:I

    invoke-virtual {v6, v0, v1}, Lkk0;->b(II)V

    :goto_b
    iput v7, v6, Lkk0;->c:I

    return-void

    :cond_19
    move/from16 v9, p8

    move-object v2, v3

    invoke-interface/range {p2 .. p2}, Lg91;->c()I

    move-result v0

    invoke-static {v2, v0}, LsC2;->e(LJQ;I)Lg11;

    move-result-object v1

    const/4 v9, 0x0

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move-wide/from16 v3, p3

    move-object v5, v6

    move v7, v8

    move/from16 v6, p6

    move/from16 v8, p8

    invoke-virtual/range {v0 .. v9}, Lk91;->i1(Lg11;Lg91;JLkk0;IZFZ)V

    return-void
.end method

.method public abstract j1(Ltu;Lri0;)V
.end method

.method public final k()Z
    .locals 1

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    return v0
.end method

.method public final k1(JFLkotlin/jvm/functions/Function1;)V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, p4, v0}, Lk91;->s1(Lkotlin/jvm/functions/Function1;Z)V

    iget-wide v1, p0, Lk91;->z:J

    invoke-static {v1, v2, p1, p2}, Lyx0;->a(JJ)Z

    move-result p4

    iget-object v1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-nez p4, :cond_2

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p4

    const/high16 v2, -0x3f800000    # -4.0f

    check-cast p4, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p4, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->K(F)V

    iput-wide p1, p0, Lk91;->z:J

    iget-object p4, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p4, p4, LyJ0;->p:LmX0;

    invoke-virtual {p4}, LmX0;->w0()V

    iget-object p4, p0, Lk91;->L:LFj1;

    if-eqz p4, :cond_0

    check-cast p4, Lui0;

    invoke-virtual {p4, p1, p2}, Lui0;->d(J)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lk91;->q:Lk91;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lk91;->b1()V

    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->P()V

    invoke-static {p0}, LYT0;->G0(Lk91;)V

    iget-object p1, v1, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p1, :cond_2

    check-cast p1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_2
    iput p3, p0, Lk91;->A:F

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object p1

    if-ne p0, p1, :cond_3

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p1

    invoke-interface {p1}, LJj1;->getRectManager()LkE1;

    move-result-object p1

    invoke-virtual {p1, v1, v0}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    :cond_3
    iget-boolean p1, p0, LYT0;->k:Z

    if-nez p1, :cond_4

    invoke-virtual {p0}, Lk91;->C0()LoX0;

    move-result-object p1

    invoke-virtual {p0, p1}, LYT0;->w0(LoX0;)V

    :cond_4
    return-void
.end method

.method public final l1(LN31;ZZ)V
    .locals 11

    iget-object v0, p0, Lk91;->L:LFj1;

    const-wide v1, 0xffffffffL

    const/16 v3, 0x20

    if-eqz v0, :cond_4

    iget-boolean v4, p0, Lk91;->s:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    if-eqz p3, :cond_0

    invoke-virtual {p0}, Lk91;->T0()J

    move-result-wide p2

    shr-long v6, p2, v3

    long-to-int v4, v6

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v4, v6

    and-long/2addr p2, v1

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    div-float/2addr p2, v6

    neg-float p3, v4

    neg-float v6, p2

    iget-wide v7, p0, Leo1;->c:J

    shr-long v9, v7, v3

    long-to-int v9, v9

    int-to-float v9, v9

    add-float/2addr v9, v4

    and-long/2addr v7, v1

    long-to-int v4, v7

    int-to-float v4, v4

    add-float/2addr v4, p2

    invoke-virtual {p1, p3, v6, v9, v4}, LN31;->a(FFFF)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    iget-wide p2, p0, Leo1;->c:J

    shr-long v6, p2, v3

    long-to-int v4, v6

    int-to-float v4, v4

    and-long/2addr p2, v1

    long-to-int p2, p2

    int-to-float p2, p2

    invoke-virtual {p1, v5, v5, v4, p2}, LN31;->a(FFFF)V

    :cond_1
    :goto_0
    invoke-virtual {p1}, LN31;->b()Z

    move-result p2

    if-eqz p2, :cond_2

    return-void

    :cond_2
    check-cast v0, Lui0;

    invoke-virtual {v0}, Lui0;->b()[F

    move-result-object p2

    iget-boolean p3, v0, Lui0;->s:Z

    if-nez p3, :cond_4

    if-nez p2, :cond_3

    iput v5, p1, LN31;->a:F

    iput v5, p1, LN31;->b:F

    iput v5, p1, LN31;->c:F

    iput v5, p1, LN31;->d:F

    goto :goto_1

    :cond_3
    invoke-static {p2, p1}, LVW0;->c([FLN31;)V

    :cond_4
    :goto_1
    iget-wide p2, p0, Lk91;->z:J

    shr-long v3, p2, v3

    long-to-int v0, v3

    iget v3, p1, LN31;->a:F

    int-to-float v0, v0

    add-float/2addr v3, v0

    iput v3, p1, LN31;->a:F

    iget v3, p1, LN31;->c:F

    add-float/2addr v3, v0

    iput v3, p1, LN31;->c:F

    and-long/2addr p2, v1

    long-to-int p2, p2

    iget p3, p1, LN31;->b:F

    int-to-float p2, p2

    add-float/2addr p3, p2

    iput p3, p1, LN31;->b:F

    iget p3, p1, LN31;->d:F

    add-float/2addr p3, p2

    iput p3, p1, LN31;->d:F

    return-void
.end method

.method public final m(LYI0;[F)V
    .locals 1

    invoke-static {p1}, Lk91;->o1(LYI0;)Lk91;

    move-result-object p1

    invoke-virtual {p1}, Lk91;->d1()V

    invoke-virtual {p0, p1}, Lk91;->Q0(Lk91;)Lk91;

    move-result-object v0

    invoke-static {p2}, LVW0;->d([F)V

    invoke-virtual {p1, v0, p2}, Lk91;->r1(Lk91;[F)V

    invoke-virtual {p0, v0, p2}, Lk91;->q1(Lk91;[F)V

    return-void
.end method

.method public final m1()V
    .locals 2

    iget-object v0, p0, Lk91;->L:LFj1;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lk91;->s1(Lkotlin/jvm/functions/Function1;Z)V

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_0
    return-void
.end method

.method public final n1(LoX0;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lk91;->x:LoX0;

    if-eq v1, v2, :cond_18

    iput-object v1, v0, Lk91;->x:LoX0;

    iget-object v3, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    invoke-interface {v1}, LoX0;->getWidth()I

    move-result v5

    invoke-interface {v2}, LoX0;->getWidth()I

    move-result v6

    if-ne v5, v6, :cond_0

    invoke-interface {v1}, LoX0;->getHeight()I

    move-result v5

    invoke-interface {v2}, LoX0;->getHeight()I

    move-result v2

    if-eq v5, v2, :cond_f

    :cond_0
    invoke-interface {v1}, LoX0;->getWidth()I

    move-result v2

    invoke-interface {v1}, LoX0;->getHeight()I

    move-result v5

    iget-object v6, v0, Lk91;->L:LFj1;

    const-wide v7, 0xffffffffL

    const/16 v9, 0x20

    if-eqz v6, :cond_1

    int-to-long v10, v2

    shl-long/2addr v10, v9

    int-to-long v12, v5

    and-long/2addr v12, v7

    or-long/2addr v10, v12

    check-cast v6, Lui0;

    invoke-virtual {v6, v10, v11}, Lui0;->e(J)V

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v6

    if-eqz v6, :cond_2

    iget-object v6, v0, Lk91;->q:Lk91;

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Lk91;->b1()V

    :cond_2
    :goto_0
    int-to-long v10, v2

    shl-long v9, v10, v9

    int-to-long v5, v5

    and-long/2addr v5, v7

    or-long/2addr v5, v9

    invoke-virtual {v0, v5, v6}, Leo1;->r0(J)V

    iget-object v2, v0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_3

    invoke-virtual {v0, v4}, Lk91;->t1(Z)V

    :cond_3
    const/4 v2, 0x4

    invoke-static {v2}, Lm91;->h(I)Z

    move-result v5

    invoke-virtual {v0}, Lk91;->U0()Lg11;

    move-result-object v6

    if-eqz v5, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v6}, Lg11;->getParent$ui()Lg11;

    move-result-object v6

    if-nez v6, :cond_5

    goto/16 :goto_7

    :cond_5
    :goto_1
    invoke-virtual {v0, v5}, Lk91;->W0(Z)Lg11;

    move-result-object v5

    :goto_2
    if-eqz v5, :cond_e

    invoke-virtual {v5}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v7

    and-int/2addr v7, v2

    if-eqz v7, :cond_e

    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v2

    if-eqz v7, :cond_d

    const/4 v7, 0x0

    move-object v8, v5

    move-object v9, v7

    :goto_3
    if-eqz v8, :cond_d

    instance-of v10, v8, LHW;

    if-eqz v10, :cond_6

    check-cast v8, LHW;

    invoke-interface {v8}, LHW;->onMeasureResultChanged()V

    goto :goto_6

    :cond_6
    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v2

    if-eqz v10, :cond_c

    instance-of v10, v8, LLQ;

    if-eqz v10, :cond_c

    move-object v10, v8

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    move v11, v4

    :goto_4
    const/4 v12, 0x1

    if-eqz v10, :cond_b

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/2addr v13, v2

    if-eqz v13, :cond_a

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v12, :cond_7

    move-object v8, v10

    goto :goto_5

    :cond_7
    if-nez v9, :cond_8

    new-instance v9, LX31;

    const/16 v12, 0x10

    new-array v12, v12, [Lg11;

    invoke-direct {v9, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_8
    if-eqz v8, :cond_9

    invoke-virtual {v9, v8}, LX31;->b(Ljava/lang/Object;)V

    move-object v8, v7

    :cond_9
    invoke-virtual {v9, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_a
    :goto_5
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    goto :goto_4

    :cond_b
    if-ne v11, v12, :cond_c

    goto :goto_3

    :cond_c
    :goto_6
    invoke-static {v9}, LIK1;->M(LX31;)Lg11;

    move-result-object v8

    goto :goto_3

    :cond_d
    if-eq v5, v6, :cond_e

    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    goto :goto_2

    :cond_e
    :goto_7
    iget-object v2, v3, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v2, :cond_f

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_f
    iget-object v2, v0, Lk91;->y:LA31;

    if-eqz v2, :cond_10

    iget v2, v2, LA31;->e:I

    if-eqz v2, :cond_10

    goto :goto_8

    :cond_10
    invoke-interface {v1}, LoX0;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_18

    :goto_8
    iget-object v2, v0, Lk91;->y:LA31;

    invoke-interface {v1}, LoX0;->a()Ljava/util/Map;

    move-result-object v5

    if-nez v2, :cond_11

    goto :goto_b

    :cond_11
    iget v6, v2, LA31;->e:I

    invoke-interface {v5}, Ljava/util/Map;->size()I

    move-result v7

    if-eq v6, v7, :cond_12

    goto :goto_b

    :cond_12
    iget-object v6, v2, LA31;->b:[Ljava/lang/Object;

    iget-object v7, v2, LA31;->c:[I

    iget-object v2, v2, LA31;->a:[J

    array-length v8, v2

    add-int/lit8 v8, v8, -0x2

    if-ltz v8, :cond_18

    move v9, v4

    :goto_9
    aget-wide v10, v2, v9

    not-long v12, v10

    const/4 v14, 0x7

    shl-long/2addr v12, v14

    and-long/2addr v12, v10

    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v12, v14

    cmp-long v12, v12, v14

    if-eqz v12, :cond_17

    sub-int v12, v9, v8

    not-int v12, v12

    ushr-int/lit8 v12, v12, 0x1f

    const/16 v13, 0x8

    rsub-int/lit8 v12, v12, 0x8

    move v14, v4

    :goto_a
    if-ge v14, v12, :cond_16

    const-wide/16 v15, 0xff

    and-long/2addr v15, v10

    const-wide/16 v17, 0x80

    cmp-long v15, v15, v17

    if-gez v15, :cond_15

    shl-int/lit8 v15, v9, 0x3

    add-int/2addr v15, v14

    aget-object v16, v6, v15

    aget v15, v7, v15

    move-object/from16 v4, v16

    check-cast v4, LXk0;

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-nez v4, :cond_13

    goto :goto_b

    :cond_13
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v4, v15, :cond_15

    :goto_b
    iget-object v2, v3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v2, LyJ0;->p:LmX0;

    iget-object v2, v2, LmX0;->w:LvJ0;

    invoke-virtual {v2}, LvJ0;->f()V

    iget-object v2, v0, Lk91;->y:LA31;

    if-nez v2, :cond_14

    sget-object v2, LSc1;->a:LA31;

    new-instance v2, LA31;

    invoke-direct {v2}, LA31;-><init>()V

    iput-object v2, v0, Lk91;->y:LA31;

    :cond_14
    invoke-virtual {v2}, LA31;->a()V

    invoke-interface {v1}, LoX0;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {v2, v3, v4}, LA31;->g(ILjava/lang/Object;)V

    goto :goto_c

    :cond_15
    shr-long/2addr v10, v13

    add-int/lit8 v14, v14, 0x1

    const/4 v4, 0x0

    goto :goto_a

    :cond_16
    if-ne v12, v13, :cond_18

    :cond_17
    if-eq v9, v8, :cond_18

    add-int/lit8 v9, v9, 0x1

    const/4 v4, 0x0

    goto/16 :goto_9

    :cond_18
    return-void
.end method

.method public final o()J
    .locals 2

    iget-wide v0, p0, Leo1;->c:J

    return-wide v0
.end method

.method public final p1()LiE1;
    .locals 7

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v0

    iget-object v1, p0, Lk91;->B:LN31;

    if-nez v1, :cond_1

    new-instance v1, LN31;

    invoke-direct {v1}, LN31;-><init>()V

    iput-object v1, p0, Lk91;->B:LN31;

    :cond_1
    invoke-virtual {p0}, Lk91;->T0()J

    move-result-wide v2

    invoke-virtual {p0, v2, v3}, Lk91;->L0(J)J

    move-result-wide v2

    const/16 v4, 0x20

    shr-long v4, v2, v4

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    neg-float v5, v5

    iput v5, v1, LN31;->a:F

    const-wide v5, 0xffffffffL

    and-long/2addr v2, v5

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    neg-float v3, v3

    iput v3, v1, LN31;->b:F

    invoke-virtual {p0}, Leo1;->l0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    add-float/2addr v4, v3

    iput v4, v1, LN31;->c:F

    invoke-virtual {p0}, Leo1;->i0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float/2addr v2, v3

    iput v2, v1, LN31;->d:F

    move-object v2, p0

    :goto_0
    if-eq v2, v0, :cond_3

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v2, v1, v3, v4}, Lk91;->l1(LN31;ZZ)V

    invoke-virtual {v1}, LN31;->b()Z

    move-result v3

    if-eqz v3, :cond_2

    :goto_1
    sget-object v0, LiE1;->e:LiE1;

    return-object v0

    :cond_2
    iget-object v2, v2, Lk91;->q:Lk91;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    new-instance v0, LiE1;

    iget v2, v1, LN31;->a:F

    iget v3, v1, LN31;->b:F

    iget v4, v1, LN31;->c:F

    iget v1, v1, LN31;->d:F

    invoke-direct {v0, v2, v3, v4, v1}, LiE1;-><init>(FFFF)V

    return-object v0
.end method

.method public final q(J)J
    .locals 3

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-static {p0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v0

    iget-object v1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v1}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    iget-object v1, v1, Landroidx/compose/ui/platform/AndroidComposeView;->c0:[F

    invoke-static {p1, p2, v1}, LVW0;->b(J[F)J

    move-result-wide p1

    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, LYI0;->W(J)J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lsd1;->f(JJ)J

    move-result-wide p1

    invoke-virtual {p0, v0, p1, p2}, Lk91;->A(LYI0;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final q1(Lk91;[F)V
    .locals 5

    invoke-static {p1, p0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lk91;->q:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1, p2}, Lk91;->q1(Lk91;[F)V

    iget-wide v0, p0, Lk91;->z:J

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, Lyx0;->a(JJ)Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Lk91;->O:[F

    invoke-static {p1}, LVW0;->d([F)V

    iget-wide v0, p0, Lk91;->z:J

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    neg-float v2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    int-to-float v0, v0

    neg-float v0, v0

    invoke-static {p1, v2, v0}, LVW0;->f([FFF)V

    invoke-static {p2, p1}, LVW0;->e([F[F)V

    :cond_0
    iget-object p1, p0, Lk91;->L:LFj1;

    if-eqz p1, :cond_1

    check-cast p1, Lui0;

    invoke-virtual {p1}, Lui0;->a()[F

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p2, p1}, LVW0;->e([F[F)V

    :cond_1
    return-void
.end method

.method public final r1(Lk91;[F)V
    .locals 7

    move-object v0, p0

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Lk91;->L:LFj1;

    if-eqz v1, :cond_0

    check-cast v1, Lui0;

    invoke-virtual {v1}, Lui0;->b()[F

    move-result-object v1

    invoke-static {p2, v1}, LVW0;->e([F[F)V

    :cond_0
    iget-wide v1, v0, Lk91;->z:J

    const-wide/16 v3, 0x0

    invoke-static {v1, v2, v3, v4}, Lyx0;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Lk91;->O:[F

    invoke-static {v3}, LVW0;->d([F)V

    const/16 v4, 0x20

    shr-long v4, v1, v4

    long-to-int v4, v4

    int-to-float v4, v4

    const-wide v5, 0xffffffffL

    and-long/2addr v1, v5

    long-to-int v1, v1

    int-to-float v1, v1

    invoke-static {v3, v4, v1}, LVW0;->f([FFF)V

    invoke-static {p2, v3}, LVW0;->e([F[F)V

    :cond_1
    iget-object v0, v0, Lk91;->q:Lk91;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final s1(Lkotlin/jvm/functions/Function1;Z)V
    .locals 12

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-nez p2, :cond_1

    iget-object p2, p0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    if-ne p2, p1, :cond_1

    iget-object p2, p0, Lk91;->u:LcR;

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-static {p2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lk91;->v:LbJ0;

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    if-eq p2, v3, :cond_0

    goto :goto_0

    :cond_0
    move p2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move p2, v1

    :goto_1
    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v3, p0, Lk91;->u:LcR;

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    iput-object v3, p0, Lk91;->v:LbJ0;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v3

    iget-object v9, p0, Lk91;->J:Lh91;

    if-eqz v3, :cond_d

    if-eqz p1, :cond_d

    iput-object p1, p0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    iget-object p1, p0, Lk91;->L:LFj1;

    if-nez p1, :cond_b

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p1

    iget-object p2, p0, Lk91;->I:Lb7;

    if-nez p2, :cond_2

    new-instance p2, Lh91;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, Lh91;-><init>(Lk91;I)V

    new-instance v0, Lb7;

    const/16 v3, 0x9

    invoke-direct {v0, v3, p0, p2}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, Lk91;->I:Lb7;

    move-object v8, v0

    goto :goto_2

    :cond_2
    move-object v8, p2

    :goto_2
    move-object v7, p1

    check-cast v7, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object p1, v7, Landroidx/compose/ui/platform/AndroidComposeView;->w0:LPH1;

    :cond_3
    iget-object p2, p1, LPH1;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/ref/ReferenceQueue;

    iget-object v0, p1, LPH1;->a:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {p2}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {v0, p2}, LX31;->k(Ljava/lang/Object;)Z

    :cond_4
    if-nez p2, :cond_3

    :cond_5
    iget p1, v0, LX31;->c:I

    const/4 p2, 0x0

    if-eqz p1, :cond_6

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, p1}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/ref/Reference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_6
    move-object p1, p2

    :goto_3
    check-cast p1, LFj1;

    if-eqz p1, :cond_a

    move-object v0, p1

    check-cast v0, Lui0;

    iget-object v3, v0, Lui0;->b:Lqi0;

    if-eqz v3, :cond_9

    iget-object v4, v0, Lui0;->a:Lri0;

    iget-boolean v4, v4, Lri0;->s:Z

    if-nez v4, :cond_7

    const-string v4, "layer should have been released before reuse"

    invoke-static {v4}, Lsw0;->a(Ljava/lang/String;)V

    :cond_7
    invoke-interface {v3}, Lqi0;->b()Lri0;

    move-result-object v3

    iput-object v3, v0, Lui0;->a:Lri0;

    const/4 v3, 0x0

    iput-boolean v3, v0, Lui0;->g:Z

    iput-object v8, v0, Lui0;->d:Lkotlin/jvm/functions/Function2;

    iput-object v9, v0, Lui0;->e:Lte0;

    iput-boolean v3, v0, Lui0;->q:Z

    iput-boolean v3, v0, Lui0;->r:Z

    const/4 v4, 0x1

    iput-boolean v4, v0, Lui0;->s:Z

    iget-object v4, v0, Lui0;->h:[F

    invoke-static {v4}, LVW0;->d([F)V

    iget-object v4, v0, Lui0;->i:[F

    if-eqz v4, :cond_8

    invoke-static {v4}, LVW0;->d([F)V

    :cond_8
    sget-wide v4, LGd2;->b:J

    iput-wide v4, v0, Lui0;->o:J

    iput-boolean v3, v0, Lui0;->t:Z

    const v4, 0x7fffffff

    int-to-long v4, v4

    const/16 v6, 0x20

    shl-long v6, v4, v6

    const-wide v10, 0xffffffffL

    and-long/2addr v4, v10

    or-long/2addr v4, v6

    iput-wide v4, v0, Lui0;->f:J

    iput-object p2, v0, Lui0;->p:Lvh1;

    iput v3, v0, Lui0;->n:I

    goto :goto_4

    :cond_9
    const-string p1, "currently reuse is only supported when we manage the layer lifecycle"

    invoke-static {p1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1

    :cond_a
    new-instance v4, Lui0;

    invoke-virtual {v7}, Landroidx/compose/ui/platform/AndroidComposeView;->getGraphicsContext()Lqi0;

    move-result-object p1

    invoke-interface {p1}, Lqi0;->b()Lri0;

    move-result-object v5

    invoke-virtual {v7}, Landroidx/compose/ui/platform/AndroidComposeView;->getGraphicsContext()Lqi0;

    move-result-object v6

    invoke-direct/range {v4 .. v9}, Lui0;-><init>(Lri0;Lqi0;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lte0;)V

    move-object p1, v4

    :goto_4
    iget-wide v3, p0, Leo1;->c:J

    move-object p2, p1

    check-cast p2, Lui0;

    invoke-virtual {p2, v3, v4}, Lui0;->e(J)V

    iget-wide v3, p0, Lk91;->z:J

    invoke-virtual {p2, v3, v4}, Lui0;->d(J)V

    iput-object p1, p0, Lk91;->L:LFj1;

    invoke-virtual {p0, v1}, Lk91;->t1(Z)V

    iput-boolean v1, v2, Landroidx/compose/ui/node/LayoutNode;->K:Z

    invoke-virtual {v9}, Lh91;->invoke()Ljava/lang/Object;

    return-void

    :cond_b
    if-eqz p2, :cond_c

    invoke-virtual {p0, v1}, Lk91;->t1(Z)V

    :cond_c
    return-void

    :cond_d
    const/4 p1, 0x0

    iput-object p1, p0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    iget-object p2, p0, Lk91;->L:LFj1;

    if-eqz p2, :cond_13

    check-cast p2, Lui0;

    iget-object v3, p2, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p2}, Lui0;->b()[F

    move-result-object v4

    invoke-static {v4}, Lje0;->B([F)Z

    move-result v4

    if-nez v4, :cond_e

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->P()V

    :cond_e
    iput-object p1, p2, Lui0;->d:Lkotlin/jvm/functions/Function2;

    iput-object p1, p2, Lui0;->e:Lte0;

    iput-boolean v1, p2, Lui0;->g:Z

    iget-boolean v4, p2, Lui0;->j:Z

    if-eqz v4, :cond_f

    iput-boolean v0, p2, Lui0;->j:Z

    invoke-virtual {v3, p2, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->u(LFj1;Z)V

    :cond_f
    iget-object v4, p2, Lui0;->b:Lqi0;

    if-eqz v4, :cond_12

    iget-object v5, p2, Lui0;->a:Lri0;

    invoke-interface {v4, v5}, Lqi0;->a(Lri0;)V

    iget-object v4, v3, Landroidx/compose/ui/platform/AndroidComposeView;->w0:LPH1;

    :cond_10
    iget-object v5, v4, LPH1;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/ref/ReferenceQueue;

    iget-object v6, v4, LPH1;->a:Ljava/lang/Object;

    check-cast v6, LX31;

    invoke-virtual {v5}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    move-result-object v5

    if-eqz v5, :cond_11

    invoke-virtual {v6, v5}, LX31;->k(Ljava/lang/Object;)Z

    :cond_11
    if-nez v5, :cond_10

    new-instance v5, Ljava/lang/ref/WeakReference;

    iget-object v4, v4, LPH1;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v5, p2, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    invoke-virtual {v6, v5}, LX31;->b(Ljava/lang/Object;)V

    iget-object v3, v3, Landroidx/compose/ui/platform/AndroidComposeView;->D:LE31;

    invoke-virtual {v3, p2}, LE31;->j(Ljava/lang/Object;)Z

    :cond_12
    iput-boolean v1, v2, Landroidx/compose/ui/node/LayoutNode;->K:Z

    invoke-virtual {v9}, Lh91;->invoke()Ljava/lang/Object;

    invoke-virtual {p0}, Lk91;->k()Z

    move-result p2

    if-eqz p2, :cond_13

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p2

    if-eqz p2, :cond_13

    iget-object p2, v2, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p2, :cond_13

    check-cast p2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p2, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_13
    iput-object p1, p0, Lk91;->L:LFj1;

    iput-boolean v0, p0, Lk91;->K:Z

    return-void
.end method

.method public final t()Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v2, 0x40

    invoke-virtual {v1, v2}, LqN;->e(I)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_9

    invoke-virtual {p0}, Lk91;->U0()Lg11;

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    move-object v4, v3

    :goto_0
    if-eqz v1, :cond_8

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/2addr v5, v2

    if-eqz v5, :cond_7

    move-object v5, v1

    move-object v6, v3

    :goto_1
    if-eqz v5, :cond_7

    instance-of v7, v5, LRl1;

    if-eqz v7, :cond_0

    check-cast v5, LRl1;

    iget-object v7, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-interface {v5, v7, v4}, LRl1;->j(LcR;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_4

    :cond_0
    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v2

    if-eqz v7, :cond_6

    instance-of v7, v5, LLQ;

    if-eqz v7, :cond_6

    move-object v7, v5

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_2
    const/4 v9, 0x1

    if-eqz v7, :cond_5

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v2

    if-eqz v10, :cond_4

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v9, :cond_1

    move-object v5, v7

    goto :goto_3

    :cond_1
    if-nez v6, :cond_2

    new-instance v6, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v5, :cond_3

    invoke-virtual {v6, v5}, LX31;->b(Ljava/lang/Object;)V

    move-object v5, v3

    :cond_3
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_2

    :cond_5
    if-ne v8, v9, :cond_6

    goto :goto_1

    :cond_6
    :goto_4
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v5

    goto :goto_1

    :cond_7
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_8
    return-object v4

    :cond_9
    return-object v3
.end method

.method public final t1(Z)V
    .locals 28

    move-object/from16 v0, p0

    iget-object v1, v0, Lk91;->L:LFj1;

    if-eqz v1, :cond_3c

    iget-object v2, v0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_3b

    sget-object v3, Lk91;->M:LBI1;

    invoke-virtual {v3}, LBI1;->a()V

    iget-object v4, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v4, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v5, v3, LBI1;->q:LcR;

    iget-object v5, v4, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    iput-object v5, v3, LBI1;->r:LbJ0;

    iget-wide v5, v0, Leo1;->c:J

    invoke-static {v5, v6}, LH02;->c0(J)J

    move-result-wide v5

    iput-wide v5, v3, LBI1;->p:J

    invoke-static {v4}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v5

    invoke-interface {v5}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v5

    sget-object v6, LqL;->E:LqL;

    new-instance v7, Lf3;

    const/16 v8, 0xc

    invoke-direct {v7, v8, v2, v0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v2, v5, LMj1;->a:LnX1;

    invoke-virtual {v2, v0, v6, v7}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iget-object v2, v0, Lk91;->C:LMI0;

    if-nez v2, :cond_0

    new-instance v2, LMI0;

    invoke-direct {v2}, LMI0;-><init>()V

    iput-object v2, v0, Lk91;->C:LMI0;

    :cond_0
    sget-object v5, Lk91;->N:LMI0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v6, v2, LMI0;->a:F

    iput v6, v5, LMI0;->a:F

    iget v6, v2, LMI0;->b:F

    iput v6, v5, LMI0;->b:F

    iget v6, v2, LMI0;->c:F

    iput v6, v5, LMI0;->c:F

    iget v6, v2, LMI0;->d:F

    iput v6, v5, LMI0;->d:F

    iget v6, v2, LMI0;->e:F

    iput v6, v5, LMI0;->e:F

    iget v6, v2, LMI0;->f:F

    iput v6, v5, LMI0;->f:F

    iget-wide v6, v2, LMI0;->g:J

    iput-wide v6, v5, LMI0;->g:J

    iget v6, v3, LBI1;->b:F

    iput v6, v2, LMI0;->a:F

    iget v7, v3, LBI1;->c:F

    iput v7, v2, LMI0;->b:F

    iget v7, v3, LBI1;->e:F

    iput v7, v2, LMI0;->c:F

    iget v7, v3, LBI1;->i:F

    iput v7, v2, LMI0;->d:F

    iget v7, v3, LBI1;->j:F

    iput v7, v2, LMI0;->e:F

    iget v7, v3, LBI1;->k:F

    iput v7, v2, LMI0;->f:F

    iget-wide v7, v3, LBI1;->l:J

    iput-wide v7, v2, LMI0;->g:J

    check-cast v1, Lui0;

    iget-object v9, v1, Lui0;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget v10, v3, LBI1;->a:I

    iget v11, v1, Lui0;->n:I

    or-int/2addr v10, v11

    iget-object v11, v3, LBI1;->r:LbJ0;

    iput-object v11, v1, Lui0;->l:LbJ0;

    iget-object v11, v3, LBI1;->q:LcR;

    iput-object v11, v1, Lui0;->k:LcR;

    and-int/lit16 v11, v10, 0x1000

    if-eqz v11, :cond_1

    iput-wide v7, v1, Lui0;->o:J

    :cond_1
    and-int/lit8 v7, v10, 0x1

    if-eqz v7, :cond_3

    iget-object v7, v1, Lui0;->a:Lri0;

    iget-object v7, v7, Lri0;->a:Lti0;

    invoke-interface {v7}, Lti0;->y()F

    move-result v8

    cmpg-float v8, v8, v6

    if-nez v8, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v7, v6}, Lti0;->p(F)V

    :cond_3
    :goto_0
    and-int/lit8 v6, v10, 0x2

    if-eqz v6, :cond_5

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v7, v3, LBI1;->c:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->M()F

    move-result v8

    cmpg-float v8, v8, v7

    if-nez v8, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {v6, v7}, Lti0;->D(F)V

    :cond_5
    :goto_1
    and-int/lit8 v6, v10, 0x4

    if-eqz v6, :cond_7

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v7, v3, LBI1;->d:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->a()F

    move-result v8

    cmpg-float v8, v8, v7

    if-nez v8, :cond_6

    goto :goto_2

    :cond_6
    invoke-interface {v6, v7}, Lti0;->F(F)V

    :cond_7
    :goto_2
    and-int/lit8 v6, v10, 0x8

    const/4 v7, 0x0

    if-eqz v6, :cond_9

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->H()F

    move-result v8

    cmpg-float v8, v8, v7

    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    invoke-interface {v6}, Lti0;->I()V

    :cond_9
    :goto_3
    and-int/lit8 v6, v10, 0x10

    if-eqz v6, :cond_b

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v8, v3, LBI1;->e:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->G()F

    move-result v12

    cmpg-float v12, v12, v8

    if-nez v12, :cond_a

    goto :goto_4

    :cond_a
    invoke-interface {v6, v8}, Lti0;->b(F)V

    :cond_b
    :goto_4
    and-int/lit8 v6, v10, 0x20

    const/4 v8, 0x1

    if-eqz v6, :cond_d

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v12, v3, LBI1;->f:F

    iget-object v13, v6, Lri0;->a:Lti0;

    invoke-interface {v13}, Lti0;->L()F

    move-result v14

    cmpg-float v14, v14, v12

    if-nez v14, :cond_c

    goto :goto_5

    :cond_c
    invoke-interface {v13, v12}, Lti0;->z(F)V

    iput-boolean v8, v6, Lri0;->g:Z

    invoke-virtual {v6}, Lri0;->a()V

    :goto_5
    iget v6, v3, LBI1;->f:F

    cmpl-float v6, v6, v7

    if-lez v6, :cond_d

    iget-boolean v6, v1, Lui0;->t:Z

    if-nez v6, :cond_d

    iget-object v6, v1, Lui0;->e:Lte0;

    if-eqz v6, :cond_d

    invoke-interface {v6}, Lte0;->invoke()Ljava/lang/Object;

    :cond_d
    and-int/lit8 v6, v10, 0x40

    if-eqz v6, :cond_e

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-wide v12, v3, LBI1;->g:J

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->k()J

    move-result-wide v14

    invoke-static {v12, v13, v14, v15}, Lzz;->c(JJ)Z

    move-result v14

    if-nez v14, :cond_e

    invoke-interface {v6, v12, v13}, Lti0;->n(J)V

    :cond_e
    and-int/lit16 v6, v10, 0x80

    if-eqz v6, :cond_f

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-wide v12, v3, LBI1;->h:J

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->m()J

    move-result-wide v14

    invoke-static {v12, v13, v14, v15}, Lzz;->c(JJ)Z

    move-result v14

    if-nez v14, :cond_f

    invoke-interface {v6, v12, v13}, Lti0;->t(J)V

    :cond_f
    and-int/lit16 v6, v10, 0x400

    if-eqz v6, :cond_11

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v12, v3, LBI1;->j:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->j()F

    move-result v13

    cmpg-float v13, v13, v12

    if-nez v13, :cond_10

    goto :goto_6

    :cond_10
    invoke-interface {v6, v12}, Lti0;->A(F)V

    :cond_11
    :goto_6
    and-int/lit16 v6, v10, 0x100

    if-eqz v6, :cond_13

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v12, v3, LBI1;->i:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->J()F

    move-result v13

    cmpg-float v13, v13, v12

    if-nez v13, :cond_12

    goto :goto_7

    :cond_12
    invoke-interface {v6, v12}, Lti0;->w(F)V

    :cond_13
    :goto_7
    and-int/lit16 v6, v10, 0x200

    if-eqz v6, :cond_15

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->h()F

    move-result v12

    cmpg-float v12, v12, v7

    if-nez v12, :cond_14

    goto :goto_8

    :cond_14
    invoke-interface {v6}, Lti0;->l()V

    :cond_15
    :goto_8
    and-int/lit16 v6, v10, 0x800

    if-eqz v6, :cond_17

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v12, v3, LBI1;->k:F

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->q()F

    move-result v13

    cmpg-float v13, v13, v12

    if-nez v13, :cond_16

    goto :goto_9

    :cond_16
    invoke-interface {v6, v12}, Lti0;->v(F)V

    :cond_17
    :goto_9
    const-wide v12, 0x7fc000007fc00000L    # 2.247117487993712E307

    const-wide v16, 0xffffffffL

    if-eqz v11, :cond_19

    iget-wide v14, v1, Lui0;->o:J

    const/16 v18, 0x20

    sget-wide v6, LGd2;->b:J

    invoke-static {v14, v15, v6, v7}, LGd2;->a(JJ)Z

    move-result v6

    if-eqz v6, :cond_18

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-wide v14, v6, Lri0;->v:J

    invoke-static {v14, v15, v12, v13}, Lsd1;->b(JJ)Z

    move-result v7

    if-nez v7, :cond_1a

    iput-wide v12, v6, Lri0;->v:J

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6, v12, v13}, Lti0;->E(J)V

    goto :goto_a

    :cond_18
    iget-object v6, v1, Lui0;->a:Lri0;

    iget-wide v14, v1, Lui0;->o:J

    invoke-static {v14, v15}, LGd2;->b(J)F

    move-result v7

    iget-wide v14, v1, Lui0;->f:J

    shr-long v14, v14, v18

    long-to-int v14, v14

    int-to-float v14, v14

    mul-float/2addr v7, v14

    iget-wide v14, v1, Lui0;->o:J

    invoke-static {v14, v15}, LGd2;->c(J)F

    move-result v14

    iget-wide v11, v1, Lui0;->f:J

    and-long v11, v11, v16

    long-to-int v11, v11

    int-to-float v11, v11

    mul-float/2addr v14, v11

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v11, v7

    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v14, v7

    shl-long v11, v11, v18

    and-long v14, v14, v16

    or-long/2addr v11, v14

    iget-wide v14, v6, Lri0;->v:J

    invoke-static {v14, v15, v11, v12}, Lsd1;->b(JJ)Z

    move-result v7

    if-nez v7, :cond_1a

    iput-wide v11, v6, Lri0;->v:J

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6, v11, v12}, Lti0;->E(J)V

    goto :goto_a

    :cond_19
    const/16 v18, 0x20

    :cond_1a
    :goto_a
    and-int/lit16 v6, v10, 0x4000

    if-eqz v6, :cond_1b

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-boolean v7, v3, LBI1;->n:Z

    iget-boolean v11, v6, Lri0;->w:Z

    if-eq v11, v7, :cond_1b

    iput-boolean v7, v6, Lri0;->w:Z

    iput-boolean v8, v6, Lri0;->g:Z

    invoke-virtual {v6}, Lri0;->a()V

    :cond_1b
    const/high16 v6, 0x20000

    and-int/2addr v6, v10

    if-eqz v6, :cond_1c

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-object v6, v6, Lri0;->a:Lti0;

    :cond_1c
    const/high16 v6, 0x40000

    and-int/2addr v6, v10

    const/4 v7, 0x0

    if-eqz v6, :cond_1d

    iget-object v6, v1, Lui0;->a:Lri0;

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->f()LDz;

    move-result-object v11

    invoke-static {v11, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_1d

    invoke-interface {v6}, Lti0;->o()V

    :cond_1d
    const/high16 v6, 0x80000

    and-int/2addr v6, v10

    if-eqz v6, :cond_1f

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v11, v3, LBI1;->s:I

    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->x()I

    move-result v12

    if-ne v12, v11, :cond_1e

    goto :goto_b

    :cond_1e
    invoke-interface {v6, v11}, Lti0;->c(I)V

    :cond_1f
    :goto_b
    const v6, 0x8000

    and-int/2addr v6, v10

    if-eqz v6, :cond_24

    iget-object v6, v1, Lui0;->a:Lri0;

    iget v11, v3, LBI1;->o:I

    if-nez v11, :cond_20

    const/4 v14, 0x0

    goto :goto_c

    :cond_20
    if-ne v11, v8, :cond_21

    move v14, v8

    goto :goto_c

    :cond_21
    const/4 v14, 0x2

    if-ne v11, v14, :cond_23

    :goto_c
    iget-object v6, v6, Lri0;->a:Lti0;

    invoke-interface {v6}, Lti0;->e()I

    move-result v11

    if-ne v11, v14, :cond_22

    goto :goto_d

    :cond_22
    invoke-interface {v6, v14}, Lti0;->K(I)V

    goto :goto_d

    :cond_23
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Not supported composition strategy"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_24
    :goto_d
    and-int/lit16 v6, v10, 0x1f1b

    if-eqz v6, :cond_25

    iput-boolean v8, v1, Lui0;->q:Z

    iput-boolean v8, v1, Lui0;->r:Z

    :cond_25
    iget-object v6, v1, Lui0;->p:Lvh1;

    iget-object v11, v3, LBI1;->t:Lvh1;

    invoke-static {v6, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2c

    iget-object v6, v3, LBI1;->t:Lvh1;

    iput-object v6, v1, Lui0;->p:Lvh1;

    if-nez v6, :cond_26

    move-object/from16 v27, v9

    goto/16 :goto_f

    :cond_26
    iget-object v11, v1, Lui0;->a:Lri0;

    instance-of v14, v6, Lth1;

    if-eqz v14, :cond_27

    move-object v14, v6

    check-cast v14, Lth1;

    iget-object v14, v14, Lth1;->a:LiE1;

    iget v15, v14, LiE1;->a:F

    iget v13, v14, LiE1;->b:F

    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v12

    move-object/from16 v27, v9

    int-to-long v8, v12

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v12

    move-wide/from16 v19, v8

    int-to-long v7, v12

    shl-long v19, v19, v18

    and-long v7, v7, v16

    or-long v22, v19, v7

    iget v7, v14, LiE1;->c:F

    sub-float/2addr v7, v15

    iget v8, v14, LiE1;->d:F

    sub-float/2addr v8, v13

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v12, v7

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v7, v7

    shl-long v12, v12, v18

    and-long v7, v7, v16

    or-long v24, v12, v7

    const/16 v26, 0x0

    move-object/from16 v21, v11

    invoke-virtual/range {v21 .. v26}, Lri0;->f(JJF)V

    goto/16 :goto_e

    :cond_27
    move-object/from16 v27, v9

    move-object v7, v11

    instance-of v8, v6, Lsh1;

    const-wide/16 v12, 0x0

    if-eqz v8, :cond_28

    move-object v8, v6

    check-cast v8, Lsh1;

    iget-object v8, v8, Lsh1;->a:Lkm1;

    const/4 v9, 0x0

    iput-object v9, v7, Lri0;->k:Lvh1;

    const-wide v14, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v14, v7, Lri0;->i:J

    iput-wide v12, v7, Lri0;->h:J

    const/4 v11, 0x0

    iput v11, v7, Lri0;->j:F

    const/4 v9, 0x1

    iput-boolean v9, v7, Lri0;->g:Z

    const/4 v9, 0x0

    iput-boolean v9, v7, Lri0;->n:Z

    iput-object v8, v7, Lri0;->l:Lkm1;

    invoke-virtual {v7}, Lri0;->a()V

    goto :goto_e

    :cond_28
    instance-of v8, v6, Luh1;

    if-eqz v8, :cond_2b

    move-object v8, v6

    check-cast v8, Luh1;

    iget-object v9, v8, Luh1;->b:Lia;

    if-eqz v9, :cond_29

    const/4 v14, 0x0

    iput-object v14, v7, Lri0;->k:Lvh1;

    const-wide v14, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v14, v7, Lri0;->i:J

    iput-wide v12, v7, Lri0;->h:J

    const/4 v11, 0x0

    iput v11, v7, Lri0;->j:F

    const/4 v8, 0x1

    iput-boolean v8, v7, Lri0;->g:Z

    const/4 v8, 0x0

    iput-boolean v8, v7, Lri0;->n:Z

    iput-object v9, v7, Lri0;->l:Lkm1;

    invoke-virtual {v7}, Lri0;->a()V

    goto :goto_e

    :cond_29
    iget-object v8, v8, Luh1;->a:LMJ1;

    iget v9, v8, LMJ1;->a:F

    iget v12, v8, LMJ1;->b:F

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v13, v9

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v11, v9

    shl-long v13, v13, v18

    and-long v11, v11, v16

    or-long v22, v13, v11

    invoke-virtual {v8}, LMJ1;->b()F

    move-result v9

    invoke-virtual {v8}, LMJ1;->a()F

    move-result v11

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v12, v9

    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v14, v9

    shl-long v11, v12, v18

    and-long v13, v14, v16

    or-long v24, v11, v13

    iget-wide v8, v8, LMJ1;->h:J

    shr-long v8, v8, v18

    long-to-int v8, v8

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v26

    move-object/from16 v21, v7

    invoke-virtual/range {v21 .. v26}, Lri0;->f(JJF)V

    :goto_e
    instance-of v6, v6, Lsh1;

    if-eqz v6, :cond_2a

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x21

    if-ge v6, v7, :cond_2a

    iget-object v6, v1, Lui0;->e:Lte0;

    if-eqz v6, :cond_2a

    invoke-interface {v6}, Lte0;->invoke()Ljava/lang/Object;

    :cond_2a
    :goto_f
    const/4 v9, 0x1

    goto :goto_10

    :cond_2b
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_2c
    move-object/from16 v27, v9

    const/4 v9, 0x0

    :goto_10
    iget v6, v3, LBI1;->a:I

    iput v6, v1, Lui0;->n:I

    if-nez v10, :cond_2d

    if-eqz v9, :cond_2f

    :cond_2d
    invoke-virtual/range {v27 .. v27}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-eqz v1, :cond_2e

    move-object/from16 v6, v27

    invoke-interface {v1, v6, v6}, Landroid/view/ViewParent;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    goto :goto_11

    :cond_2e
    move-object/from16 v6, v27

    :goto_11
    iget-boolean v1, v6, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    if-eqz v1, :cond_2f

    const/4 v11, 0x0

    invoke-virtual {v6, v11}, Landroidx/compose/ui/platform/AndroidComposeView;->K(F)V

    :cond_2f
    iget-boolean v1, v0, Lk91;->s:Z

    iget-boolean v6, v3, LBI1;->n:Z

    iput-boolean v6, v0, Lk91;->s:Z

    iget v3, v3, LBI1;->d:F

    iput v3, v0, Lk91;->w:F

    iget v3, v5, LMI0;->a:F

    iget v6, v2, LMI0;->a:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget v3, v5, LMI0;->b:F

    iget v6, v2, LMI0;->b:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget v3, v5, LMI0;->c:F

    iget v6, v2, LMI0;->c:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget v3, v5, LMI0;->d:F

    iget v6, v2, LMI0;->d:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget v3, v5, LMI0;->e:F

    iget v6, v2, LMI0;->e:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget v3, v5, LMI0;->f:F

    iget v6, v2, LMI0;->f:F

    cmpg-float v3, v3, v6

    if-nez v3, :cond_30

    iget-wide v5, v5, LMI0;->g:J

    iget-wide v2, v2, LMI0;->g:J

    invoke-static {v5, v6, v2, v3}, LGd2;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_30

    const/4 v9, 0x1

    goto :goto_12

    :cond_30
    const/4 v9, 0x0

    :goto_12
    if-eqz p1, :cond_32

    if-eqz v9, :cond_31

    iget-boolean v2, v0, Lk91;->s:Z

    if-eq v1, v2, :cond_32

    :cond_31
    iget-object v1, v4, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v1, :cond_32

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1, v4}, Landroidx/compose/ui/platform/AndroidComposeView;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_32
    if-nez v9, :cond_3d

    iget-object v1, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget v2, v1, LyJ0;->l:I

    if-lez v2, :cond_35

    iget-boolean v2, v1, LyJ0;->k:Z

    if-nez v2, :cond_33

    iget-boolean v2, v1, LyJ0;->j:Z

    if-eqz v2, :cond_34

    :cond_33
    const/4 v8, 0x0

    goto :goto_13

    :cond_34
    const/4 v8, 0x0

    goto :goto_14

    :goto_13
    invoke-virtual {v4, v8}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :goto_14
    iget-object v1, v1, LyJ0;->p:LmX0;

    invoke-virtual {v1}, LmX0;->w0()V

    goto :goto_15

    :cond_35
    const/4 v8, 0x0

    :goto_15
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->P()V

    invoke-static {v4}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getRectManager()LkE1;

    move-result-object v2

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v3

    if-ne v0, v3, :cond_36

    invoke-virtual {v2, v4, v8}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    goto :goto_17

    :cond_36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v3

    if-nez v3, :cond_37

    goto :goto_17

    :cond_37
    invoke-static {v4}, LkE1;->f(Landroidx/compose/ui/node/LayoutNode;)J

    move-result-wide v5

    const-wide v9, 0x7fffffff7fffffffL

    invoke-static {v5, v6, v9, v10}, Lyx0;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_39

    iput-wide v5, v4, Landroidx/compose/ui/node/LayoutNode;->f:J

    iput-boolean v8, v4, Landroidx/compose/ui/node/LayoutNode;->g:Z

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v3

    iget-object v5, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    move v9, v8

    :goto_16
    if-ge v9, v3, :cond_38

    aget-object v6, v5, v9

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2, v6, v8}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_16

    :cond_38
    invoke-virtual {v2, v4}, LkE1;->d(Landroidx/compose/ui/node/LayoutNode;)V

    goto :goto_17

    :cond_39
    invoke-virtual {v2, v4}, LkE1;->c(Landroidx/compose/ui/node/LayoutNode;)V

    :goto_17
    iget v2, v4, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v2, :cond_3d

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v2, v1, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v2, v2, LkX0;->e:LbA2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v4, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v3, :cond_3a

    iget-object v2, v2, LbA2;->a:Ljava/lang/Object;

    check-cast v2, LX31;

    invoke-virtual {v2, v4}, LX31;->b(Ljava/lang/Object;)V

    const/4 v8, 0x1

    iput-boolean v8, v4, Landroidx/compose/ui/node/LayoutNode;->P:Z

    :cond_3a
    const/4 v14, 0x0

    invoke-virtual {v1, v14}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_3b
    const-string v1, "updateLayerParameters requires a non-null layerBlock"

    invoke-static {v1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v1

    throw v1

    :cond_3c
    iget-object v1, v0, Lk91;->t:Lkotlin/jvm/functions/Function1;

    if-nez v1, :cond_3e

    :cond_3d
    return-void

    :cond_3e
    const-string v1, "null layer with a non-null layerBlock"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    return-void
.end method

.method public final u1(J)Z
    .locals 25

    move-object/from16 v0, p0

    const-wide v1, 0x7f8000007f800000L    # 1.404448428688076E306

    and-long v3, p1, v1

    xor-long/2addr v1, v3

    const-wide v3, 0x100000001L

    sub-long/2addr v1, v3

    const-wide v3, -0x7fffffff80000000L    # -1.0609978955E-314

    and-long/2addr v1, v3

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_d

    iget-object v1, v0, Lk91;->L:LFj1;

    if-eqz v1, :cond_c

    iget-boolean v4, v0, Lk91;->s:Z

    if-eqz v4, :cond_c

    check-cast v1, Lui0;

    const/16 v4, 0x20

    shr-long v5, p1, v4

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    const-wide v7, 0xffffffffL

    and-long v9, p1, v7

    long-to-int v5, v9

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    iget-object v1, v1, Lui0;->a:Lri0;

    iget-boolean v9, v1, Lri0;->w:Z

    if-eqz v9, :cond_a

    invoke-virtual {v1}, Lri0;->d()Lvh1;

    move-result-object v1

    instance-of v9, v1, Lth1;

    if-eqz v9, :cond_1

    check-cast v1, Lth1;

    iget-object v1, v1, Lth1;->a:LiE1;

    iget v4, v1, LiE1;->a:F

    cmpg-float v4, v4, v6

    if-gtz v4, :cond_0

    iget v4, v1, LiE1;->c:F

    cmpg-float v4, v6, v4

    if-gez v4, :cond_0

    iget v4, v1, LiE1;->b:F

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_0

    iget v1, v1, LiE1;->d:F

    cmpg-float v1, v5, v1

    if-gez v1, :cond_0

    goto/16 :goto_1

    :cond_0
    const/16 v16, 0x0

    const/16 v17, 0x1

    goto/16 :goto_0

    :cond_1
    instance-of v9, v1, Luh1;

    if-eqz v9, :cond_8

    check-cast v1, Luh1;

    iget-object v1, v1, Luh1;->a:LMJ1;

    iget v9, v1, LMJ1;->a:F

    iget-wide v10, v1, LMJ1;->f:J

    iget-wide v12, v1, LMJ1;->h:J

    iget-wide v14, v1, LMJ1;->g:J

    const/16 v16, 0x0

    iget v2, v1, LMJ1;->d:F

    const/16 v17, 0x1

    iget v3, v1, LMJ1;->b:F

    move/from16 v18, v4

    iget v4, v1, LMJ1;->c:F

    move-wide/from16 v19, v7

    iget-wide v7, v1, LMJ1;->e:J

    cmpg-float v21, v6, v9

    if-ltz v21, :cond_7

    cmpl-float v21, v6, v4

    if-gez v21, :cond_7

    cmpg-float v21, v5, v3

    if-ltz v21, :cond_7

    cmpl-float v21, v5, v2

    if-ltz v21, :cond_2

    goto/16 :goto_0

    :cond_2
    move/from16 v21, v2

    move/from16 p1, v3

    shr-long v2, v7, v18

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    move/from16 p2, v2

    move/from16 v22, v3

    shr-long v2, v10, v18

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    add-float v3, v3, v22

    invoke-virtual {v1}, LMJ1;->b()F

    move-result v22

    cmpg-float v3, v3, v22

    if-gtz v3, :cond_6

    move/from16 v22, v2

    shr-long v2, v12, v18

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    move/from16 v23, v2

    move/from16 v24, v3

    shr-long v2, v14, v18

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    add-float v3, v3, v24

    invoke-virtual {v1}, LMJ1;->b()F

    move-result v18

    cmpg-float v3, v3, v18

    if-gtz v3, :cond_6

    and-long v7, v7, v19

    long-to-int v3, v7

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    and-long v12, v12, v19

    long-to-int v8, v12

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    add-float/2addr v12, v7

    invoke-virtual {v1}, LMJ1;->a()F

    move-result v7

    cmpg-float v7, v12, v7

    if-gtz v7, :cond_6

    and-long v10, v10, v19

    long-to-int v7, v10

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    and-long v11, v14, v19

    long-to-int v11, v11

    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    add-float/2addr v12, v10

    invoke-virtual {v1}, LMJ1;->a()F

    move-result v10

    cmpg-float v10, v12, v10

    if-gtz v10, :cond_6

    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    add-float/2addr v10, v9

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    add-float v3, v3, p1

    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    sub-float v12, v4, v12

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    add-float v7, v7, p1

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float/2addr v4, v2

    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float v2, v21, v2

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    sub-float v8, v21, v8

    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v11

    add-float/2addr v11, v9

    cmpg-float v9, v6, v10

    if-gez v9, :cond_3

    cmpg-float v9, v5, v3

    if-gez v9, :cond_3

    move v8, v10

    iget-wide v10, v1, LMJ1;->e:J

    move v9, v3

    move v7, v5

    invoke-static/range {v6 .. v11}, LH02;->E(FFFFJ)Z

    move-result v1

    goto/16 :goto_2

    :cond_3
    move v9, v7

    move v3, v8

    move v7, v5

    cmpg-float v5, v6, v11

    if-gez v5, :cond_4

    cmpl-float v5, v7, v3

    if-lez v5, :cond_4

    move v8, v11

    iget-wide v10, v1, LMJ1;->h:J

    move v9, v3

    invoke-static/range {v6 .. v11}, LH02;->E(FFFFJ)Z

    move-result v1

    goto :goto_2

    :cond_4
    cmpl-float v3, v6, v12

    if-lez v3, :cond_5

    cmpg-float v3, v7, v9

    if-gez v3, :cond_5

    iget-wide v10, v1, LMJ1;->f:J

    move v8, v12

    invoke-static/range {v6 .. v11}, LH02;->E(FFFFJ)Z

    move-result v1

    goto :goto_2

    :cond_5
    cmpl-float v3, v6, v4

    if-lez v3, :cond_b

    cmpl-float v3, v7, v2

    if-lez v3, :cond_b

    iget-wide v10, v1, LMJ1;->g:J

    move v9, v2

    move v8, v4

    invoke-static/range {v6 .. v11}, LH02;->E(FFFFJ)Z

    move-result v1

    goto :goto_2

    :cond_6
    move v7, v5

    invoke-static {}, Lka;->a()Lia;

    move-result-object v2

    invoke-static {v2, v1}, Lkm1;->c(Lkm1;LMJ1;)V

    invoke-static {v2, v6, v7}, LH02;->D(Lkm1;FF)Z

    move-result v1

    goto :goto_2

    :cond_7
    :goto_0
    move/from16 v1, v16

    goto :goto_2

    :cond_8
    move v7, v5

    const/16 v16, 0x0

    const/16 v17, 0x1

    instance-of v2, v1, Lsh1;

    if-eqz v2, :cond_9

    check-cast v1, Lsh1;

    iget-object v1, v1, Lsh1;->a:Lkm1;

    invoke-static {v1, v6, v7}, LH02;->D(Lkm1;FF)Z

    move-result v1

    goto :goto_2

    :cond_9
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_a
    :goto_1
    const/16 v16, 0x0

    const/16 v17, 0x1

    :cond_b
    move/from16 v1, v17

    :goto_2
    if-eqz v1, :cond_e

    goto :goto_3

    :cond_c
    const/16 v17, 0x1

    :goto_3
    return v17

    :cond_d
    const/16 v16, 0x0

    :cond_e
    return v16
.end method

.method public final x(LYI0;J)J
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lk91;->A(LYI0;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final y(J)J
    .locals 1

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/platform/AndroidComposeView;->E(J)J

    move-result-wide p1

    invoke-static {p0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lk91;->A(LYI0;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final y0()LYT0;
    .locals 1

    iget-object v0, p0, Lk91;->p:Lk91;

    return-object v0
.end method

.method public final z0()LYI0;
    .locals 0

    return-object p0
.end method
