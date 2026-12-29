.class public final LhV0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LFh0;
.implements LHW;
.implements LOP1;
.implements Lnd1;


# instance fields
.field public a:LZV;

.field public b:Lt82;

.field public c:Lxo1;

.field public d:Landroid/view/View;

.field public e:LcR;

.field public f:Lwo1;

.field public final g:LOl1;

.field public h:LrR;

.field public i:J

.field public j:LGx0;

.field public k:Ljr;


# direct methods
.method public constructor <init>(LZV;Lt82;Lxo1;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LhV0;->a:LZV;

    iput-object p2, p0, LhV0;->b:Lt82;

    iput-object p3, p0, LhV0;->c:Lxo1;

    sget-object p1, LY81;->g:LY81;

    new-instance p2, LOl1;

    const/4 p3, 0x0

    invoke-direct {p2, p3, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object p2, p0, LhV0;->g:LOl1;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p1, p0, LhV0;->i:J

    return-void
.end method


# virtual methods
.method public final A(Lk91;)V
    .locals 1

    iget-object v0, p0, LhV0;->g:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final E()V
    .locals 2

    new-instance v0, LfV0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LfV0;-><init>(LhV0;I)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    return-void
.end method

.method public final J(LYP1;)V
    .locals 3

    sget-object v0, LiV0;->a:LXP1;

    new-instance v1, LfV0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LfV0;-><init>(LhV0;I)V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void
.end method

.method public final draw(LKE;)V
    .locals 1

    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    iget-object p1, p0, LhV0;->k:Ljr;

    if-eqz p1, :cond_0

    sget-object v0, LTi2;->a:LTi2;

    invoke-interface {p1, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final onAttach()V
    .locals 5

    invoke-virtual {p0}, LhV0;->E()V

    const/4 v0, 0x7

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Luh0;->a(IILcr;)Ljr;

    move-result-object v0

    iput-object v0, p0, LhV0;->k:Ljr;

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    sget-object v1, LVG;->d:LVG;

    new-instance v3, LgV0;

    invoke-direct {v3, p0, v2}, LgV0;-><init>(LhV0;LyF;)V

    const/4 v4, 0x1

    invoke-static {v0, v2, v1, v3, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final onDetach()V
    .locals 1

    iget-object v0, p0, LhV0;->f:Lwo1;

    if-eqz v0, :cond_0

    check-cast v0, Lyo1;

    invoke-virtual {v0}, Lyo1;->b()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LhV0;->f:Lwo1;

    return-void
.end method

.method public final r0()J
    .locals 2

    iget-object v0, p0, LhV0;->h:LrR;

    if-nez v0, :cond_0

    new-instance v0, LfV0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LfV0;-><init>(LhV0;I)V

    invoke-static {v0}, Lje0;->t(Lte0;)LrR;

    move-result-object v0

    iput-object v0, p0, LhV0;->h:LrR;

    :cond_0
    iget-object v0, p0, LhV0;->h:LrR;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    iget-wide v0, v0, Lsd1;->a:J

    return-wide v0

    :cond_1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    return-wide v0
.end method

.method public final s0()V
    .locals 3

    iget-object v0, p0, LhV0;->f:Lwo1;

    if-eqz v0, :cond_0

    check-cast v0, Lyo1;

    invoke-virtual {v0}, Lyo1;->b()V

    :cond_0
    iget-object v0, p0, LhV0;->d:Landroid/view/View;

    if-nez v0, :cond_1

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    :cond_1
    iput-object v0, p0, LhV0;->d:Landroid/view/View;

    iget-object v1, p0, LhV0;->e:LcR;

    if-nez v1, :cond_2

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    :cond_2
    iput-object v1, p0, LhV0;->e:LcR;

    iget-object v2, p0, LhV0;->c:Lxo1;

    invoke-interface {v2, v0, v1}, Lxo1;->a(Landroid/view/View;LcR;)Lwo1;

    move-result-object v0

    iput-object v0, p0, LhV0;->f:Lwo1;

    invoke-virtual {p0}, LhV0;->u0()V

    return-void
.end method

.method public final t0()V
    .locals 8

    iget-object v0, p0, LhV0;->e:LcR;

    if-nez v0, :cond_0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v0, p0, LhV0;->e:LcR;

    :cond_0
    iget-object v1, p0, LhV0;->a:LZV;

    invoke-virtual {v1, v0}, LZV;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsd1;

    iget-wide v0, v0, Lsd1;->a:J

    const-wide v2, 0x7fffffff7fffffffL

    and-long v4, v0, v2

    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v4, v4, v6

    if-eqz v4, :cond_3

    invoke-virtual {p0}, LhV0;->r0()J

    move-result-wide v4

    and-long/2addr v2, v4

    cmp-long v2, v2, v6

    if-eqz v2, :cond_3

    invoke-virtual {p0}, LhV0;->r0()J

    move-result-wide v2

    invoke-static {v2, v3, v0, v1}, Lsd1;->g(JJ)J

    move-result-wide v0

    iput-wide v0, p0, LhV0;->i:J

    iget-object v0, p0, LhV0;->f:Lwo1;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LhV0;->s0()V

    :cond_1
    iget-object v0, p0, LhV0;->f:Lwo1;

    if-eqz v0, :cond_2

    iget-wide v1, p0, LhV0;->i:J

    invoke-interface {v0, v1, v2, v6, v7}, Lwo1;->a(JJ)V

    :cond_2
    invoke-virtual {p0}, LhV0;->u0()V

    return-void

    :cond_3
    iput-wide v6, p0, LhV0;->i:J

    iget-object v0, p0, LhV0;->f:Lwo1;

    if-eqz v0, :cond_4

    check-cast v0, Lyo1;

    invoke-virtual {v0}, Lyo1;->b()V

    :cond_4
    return-void
.end method

.method public final u0()V
    .locals 6

    iget-object v0, p0, LhV0;->f:Lwo1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LhV0;->e:LcR;

    if-nez v1, :cond_1

    :goto_0
    return-void

    :cond_1
    check-cast v0, Lyo1;

    invoke-virtual {v0}, Lyo1;->c()J

    move-result-wide v2

    iget-object v4, p0, LhV0;->j:LGx0;

    if-nez v4, :cond_2

    goto :goto_1

    :cond_2
    iget-wide v4, v4, LGx0;->a:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_3

    :goto_1
    iget-object v2, p0, LhV0;->b:Lt82;

    invoke-virtual {v0}, Lyo1;->c()J

    move-result-wide v3

    invoke-static {v3, v4}, LH02;->c0(J)J

    move-result-wide v3

    invoke-interface {v1, v3, v4}, LcR;->i(J)J

    move-result-wide v3

    new-instance v1, LJV;

    invoke-direct {v1, v3, v4}, LJV;-><init>(J)V

    invoke-virtual {v2, v1}, Lt82;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lyo1;->c()J

    move-result-wide v0

    new-instance v2, LGx0;

    invoke-direct {v2, v0, v1}, LGx0;-><init>(J)V

    iput-object v2, p0, LhV0;->j:LGx0;

    :cond_3
    return-void
.end method
