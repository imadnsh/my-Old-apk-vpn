.class public abstract Lj0;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LXp1;
.implements LTF0;
.implements LOP1;
.implements Lze2;
.implements LNC;
.implements Lnd1;
.implements Lav0;


# static fields
.field public static final x:LU81;


# instance fields
.field public c:Ls31;

.field public d:LNu0;

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:LqJ1;

.field public h:Z

.field public i:Lte0;

.field public final j:Lqb0;

.field public k:LNu0;

.field public l:LZ32;

.field public m:LJQ;

.field public n:LFr1;

.field public o:Lil0;

.field public final p:Lw31;

.field public q:J

.field public r:LFr1;

.field public s:Ls31;

.field public t:Z

.field public u:LHw0;

.field public v:LzZ1;

.field public final w:LU81;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LU81;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, Lj0;->x:LU81;

    return-void
.end method

.method public constructor <init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V
    .locals 8

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, Lj0;->c:Ls31;

    iput-object p2, p0, Lj0;->d:LNu0;

    iput-boolean p3, p0, Lj0;->e:Z

    iput-object p5, p0, Lj0;->f:Ljava/lang/String;

    iput-object p6, p0, Lj0;->g:LqJ1;

    iput-boolean p4, p0, Lj0;->h:Z

    iput-object p7, p0, Lj0;->i:Lte0;

    new-instance p2, Lqb0;

    new-instance v0, LV;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v1, 0x1

    const-class v3, Lj0;

    const-string v4, "onFocusChange"

    const-string v5, "onFocusChange(Z)V"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3, v0}, Lqb0;-><init>(Ls31;ILV;)V

    iput-object p2, v2, Lj0;->j:Lqb0;

    sget p1, LAT0;->a:I

    new-instance p1, Lw31;

    const/4 p2, 0x6

    invoke-direct {p1, p2}, Lw31;-><init>(I)V

    iput-object p1, v2, Lj0;->p:Lw31;

    const-wide/16 p1, 0x0

    iput-wide p1, v2, Lj0;->q:J

    iget-object p1, v2, Lj0;->c:Ls31;

    iput-object p1, v2, Lj0;->s:Ls31;

    if-nez p1, :cond_0

    const/4 p3, 0x1

    :cond_0
    iput-boolean p3, v2, Lj0;->t:Z

    sget-object p1, Lj0;->x:LU81;

    iput-object p1, v2, Lj0;->w:LU81;

    return-void
.end method


# virtual methods
.method public final A0(JZ)V
    .locals 7

    iget-object v1, p0, Lj0;->c:Ls31;

    if-eqz v1, :cond_2

    new-instance v2, LFr1;

    invoke-direct {v2, p1, p2}, LFr1;-><init>(J)V

    invoke-virtual {p0}, Lj0;->w0()Z

    move-result p1

    const/4 p2, 0x3

    const/4 v6, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance v0, Lb0;

    const/4 v5, 0x0

    move-object v4, p0

    move v3, p3

    invoke-direct/range {v0 .. v5}, Lb0;-><init>(Ls31;LFr1;ZLj0;LyF;)V

    invoke-static {p1, v6, v6, v0, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    iput-object p1, v4, Lj0;->v:LzZ1;

    return-void

    :cond_0
    move-object v4, p0

    move v3, p3

    if-eqz v3, :cond_1

    iput-object v2, v4, Lj0;->r:LFr1;

    goto :goto_0

    :cond_1
    iput-object v2, v4, Lj0;->n:LFr1;

    :goto_0
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance p3, Lc0;

    invoke-direct {p3, v6, v1, v2}, Lc0;-><init>(LyF;Ls31;LFr1;)V

    invoke-static {p1, v6, v6, p3, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_2
    move-object v4, p0

    return-void
.end method

.method public final B0()V
    .locals 3

    iget-object v0, p0, Lj0;->m:LJQ;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, Lj0;->e:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lj0;->k:LNu0;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lj0;->d:LNu0;

    :goto_0
    if-eqz v0, :cond_3

    iget-object v1, p0, Lj0;->c:Ls31;

    if-nez v1, :cond_2

    new-instance v1, Lt31;

    invoke-direct {v1}, Lt31;-><init>()V

    iput-object v1, p0, Lj0;->c:Ls31;

    :cond_2
    iget-object v1, p0, Lj0;->j:Lqb0;

    iget-object v2, p0, Lj0;->c:Ls31;

    invoke-virtual {v1, v2}, Lqb0;->w0(Ls31;)V

    iget-object v1, p0, Lj0;->c:Ls31;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, v1}, LNu0;->a(LSx0;)LJQ;

    move-result-object v0

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, p0, Lj0;->m:LJQ;

    :cond_3
    :goto_1
    return-void
.end method

.method public C0()V
    .locals 0

    return-void
.end method

.method public abstract D0(Landroid/view/KeyEvent;)Z
.end method

.method public final E()V
    .locals 2

    iget-boolean v0, p0, Lj0;->e:Z

    if-eqz v0, :cond_0

    new-instance v0, LQ;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LQ;-><init>(Lj0;I)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    :cond_0
    return-void
.end method

.method public abstract E0(Landroid/view/KeyEvent;)V
.end method

.method public final F0(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V
    .locals 3

    iget-object v0, p0, Lj0;->s:Ls31;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lj0;->x0()V

    iput-object p1, p0, Lj0;->s:Ls31;

    iput-object p1, p0, Lj0;->c:Ls31;

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    iget-object v0, p0, Lj0;->d:LNu0;

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p2, p0, Lj0;->d:LNu0;

    move p1, v1

    :cond_1
    iget-boolean p2, p0, Lj0;->e:Z

    if-eq p2, p3, :cond_3

    iput-boolean p3, p0, Lj0;->e:Z

    if-eqz p3, :cond_2

    invoke-virtual {p0}, Lj0;->E()V

    :cond_2
    move p1, v1

    :cond_3
    iget-boolean p2, p0, Lj0;->h:Z

    iget-object p3, p0, Lj0;->j:Lqb0;

    if-eq p2, p4, :cond_5

    if-eqz p4, :cond_4

    invoke-virtual {p0, p3}, LLQ;->r0(LJQ;)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0, p3}, LLQ;->s0(LJQ;)V

    invoke-virtual {p0}, Lj0;->x0()V

    :goto_1
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    iput-boolean p4, p0, Lj0;->h:Z

    :cond_5
    iget-object p2, p0, Lj0;->f:Ljava/lang/String;

    invoke-static {p2, p5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    iput-object p5, p0, Lj0;->f:Ljava/lang/String;

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_6
    iget-object p2, p0, Lj0;->g:LqJ1;

    invoke-static {p2, p6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    iput-object p6, p0, Lj0;->g:LqJ1;

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_7
    iput-object p7, p0, Lj0;->i:Lte0;

    iget-boolean p2, p0, Lj0;->t:Z

    iget-object p4, p0, Lj0;->s:Ls31;

    if-nez p4, :cond_8

    move p5, v1

    goto :goto_2

    :cond_8
    move p5, v2

    :goto_2
    if-eq p2, p5, :cond_a

    if-nez p4, :cond_9

    move v2, v1

    :cond_9
    iput-boolean v2, p0, Lj0;->t:Z

    if-nez v2, :cond_a

    iget-object p2, p0, Lj0;->m:LJQ;

    if-nez p2, :cond_a

    goto :goto_3

    :cond_a
    move v1, p1

    :goto_3
    if-eqz v1, :cond_d

    iget-object p1, p0, Lj0;->m:LJQ;

    if-nez p1, :cond_b

    iget-boolean p2, p0, Lj0;->t:Z

    if-nez p2, :cond_d

    :cond_b
    if-eqz p1, :cond_c

    invoke-virtual {p0, p1}, LLQ;->s0(LJQ;)V

    :cond_c
    const/4 p1, 0x0

    iput-object p1, p0, Lj0;->m:LJQ;

    invoke-virtual {p0}, Lj0;->B0()V

    :cond_d
    iget-object p1, p0, Lj0;->c:Ls31;

    invoke-virtual {p3, p1}, Lqb0;->w0(Ls31;)V

    return-void
.end method

.method public final J(LYP1;)V
    .locals 4

    iget-object v0, p0, Lj0;->g:LqJ1;

    if-eqz v0, :cond_0

    iget v0, v0, LqJ1;->a:I

    invoke-static {p1, v0}, LWP1;->d(LYP1;I)V

    :cond_0
    iget-object v0, p0, Lj0;->f:Ljava/lang/String;

    new-instance v1, LQ;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LQ;-><init>(Lj0;I)V

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LJP1;->b:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v0, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lj0;->h:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lj0;->j:Lqb0;

    invoke-virtual {v0, p1}, Lqb0;->J(LYP1;)V

    goto :goto_0

    :cond_1
    sget-object v0, LUP1;->i:LXP1;

    sget-object v1, LTi2;->a:LTi2;

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {p0, p1}, Lj0;->u0(LYP1;)V

    return-void
.end method

.method public final L(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final T(Landroid/view/KeyEvent;)Z
    .locals 10

    invoke-virtual {p0}, Lj0;->B0()V

    invoke-static {p1}, LQF0;->D(Landroid/view/KeyEvent;)J

    move-result-wide v0

    iget-boolean v2, p0, Lj0;->h:Z

    const/4 v3, 0x3

    const/4 v4, 0x0

    iget-object v5, p0, Lj0;->p:Lw31;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_2

    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result v2

    const/4 v8, 0x2

    if-ne v2, v8, :cond_2

    invoke-static {p1}, Ls81;->T(Landroid/view/KeyEvent;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v5, v0, v1}, Lw31;->b(J)Z

    move-result v2

    if-nez v2, :cond_1

    new-instance v2, LFr1;

    iget-wide v8, p0, Lj0;->q:J

    invoke-direct {v2, v8, v9}, LFr1;-><init>(J)V

    invoke-virtual {v5, v0, v1, v2}, Lw31;->g(JLjava/lang/Object;)V

    iget-object v0, p0, Lj0;->c:Ls31;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, Lf0;

    invoke-direct {v1, p0, v2, v4}, Lf0;-><init>(Lj0;LFr1;LyF;)V

    invoke-static {v0, v4, v4, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    move v0, v6

    goto :goto_0

    :cond_1
    move v0, v7

    :goto_0
    invoke-virtual {p0, p1}, Lj0;->D0(Landroid/view/KeyEvent;)Z

    move-result p1

    if-nez p1, :cond_5

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_2
    iget-boolean v2, p0, Lj0;->h:Z

    if-eqz v2, :cond_6

    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result v2

    if-ne v2, v6, :cond_6

    invoke-static {p1}, Ls81;->T(Landroid/view/KeyEvent;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v5, v0, v1}, Lw31;->f(J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFr1;

    if-eqz v0, :cond_4

    iget-object v1, p0, Lj0;->c:Ls31;

    if-eqz v1, :cond_3

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v2, Lg0;

    invoke-direct {v2, p0, v0, v4}, Lg0;-><init>(Lj0;LFr1;LyF;)V

    invoke-static {v1, v4, v4, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_3
    invoke-virtual {p0, p1}, Lj0;->E0(Landroid/view/KeyEvent;)V

    :cond_4
    if-eqz v0, :cond_6

    :cond_5
    :goto_1
    return v6

    :cond_6
    return v7
.end method

.method public V()V
    .locals 3

    iget-object v0, p0, Lj0;->c:Ls31;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lj0;->o:Lil0;

    if-eqz v1, :cond_0

    new-instance v2, Ljl0;

    invoke-direct {v2, v1}, Ljl0;-><init>(Lil0;)V

    check-cast v0, Lt31;

    invoke-virtual {v0, v2}, Lt31;->b(LRx0;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lj0;->o:Lil0;

    iget-object v0, p0, Lj0;->l:LZ32;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LZ32;->V()V

    :cond_1
    return-void
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lj0;->w:LU81;

    return-object v0
.end method

.method public final g0()V
    .locals 1

    iget-object v0, p0, Lj0;->u:LHw0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LHw0;->M()V

    :cond_0
    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k(LH9;LNp1;)V
    .locals 10

    iget-object p1, p1, LH9;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p0}, Lj0;->B0()V

    iget-boolean v0, p0, Lj0;->h:Z

    if-eqz v0, :cond_a

    iget-object v0, p0, Lj0;->u:LHw0;

    if-nez v0, :cond_0

    new-instance v0, LHw0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LHw0;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lj0;->u:LHw0;

    :cond_0
    iget-object v0, p0, Lj0;->u:LHw0;

    if-eqz v0, :cond_a

    iget-object v1, p0, Lj0;->i:Lte0;

    iget-object v2, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Lj0;

    sget-object v3, LNp1;->b:LNp1;

    const/4 v4, 0x0

    if-ne p2, v3, :cond_8

    iget-object p2, v0, LHw0;->c:Ljava/lang/Object;

    check-cast p2, LRu0;

    const/4 v3, 0x1

    if-nez p2, :cond_2

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    move v1, v4

    :goto_0
    if-ge v1, p2, :cond_a

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRu0;

    iget-boolean v6, v5, LRu0;->h:Z

    if-nez v6, :cond_1

    iget-boolean v5, v5, LRu0;->d:Z

    if-eqz v5, :cond_1

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRu0;

    iput-object p1, v0, LHw0;->c:Ljava/lang/Object;

    iget-wide v0, p1, LRu0;->c:J

    invoke-virtual {v2, v0, v1, v3}, Lj0;->A0(JZ)V

    iput-boolean v3, p1, LRu0;->i:Z

    return-void

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    iget-wide v5, p2, LRu0;->c:J

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    move v7, v4

    :goto_1
    if-ge v7, p2, :cond_4

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LRu0;

    iget-boolean v9, v8, LRu0;->h:Z

    if-eqz v9, :cond_3

    iget-boolean v8, v8, LRu0;->d:Z

    if-eqz v8, :cond_3

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRu0;

    iget-wide p1, p1, LRu0;->c:J

    invoke-static {p1, p2, v5, v6}, Lsd1;->f(JJ)J

    move-result-wide p1

    sget-object v1, LTC;->s:LD02;

    invoke-static {v2, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBn2;

    invoke-interface {v1}, LBn2;->f()F

    move-result v1

    invoke-static {p1, p2}, Lsd1;->c(J)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpl-float p1, p1, v1

    if-lez p1, :cond_a

    invoke-virtual {v0}, LHw0;->M()V

    return-void

    :cond_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_4
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    move v7, v4

    :goto_2
    if-ge v7, p2, :cond_7

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LRu0;

    iget-boolean v9, v8, LRu0;->i:Z

    if-nez v9, :cond_5

    iget-boolean v9, v8, LRu0;->h:Z

    if-eqz v9, :cond_5

    iget-boolean v8, v8, LRu0;->d:Z

    if-nez v8, :cond_5

    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_5
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_3
    if-ge v4, p2, :cond_a

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRu0;

    iget-boolean v1, v1, LRu0;->i:Z

    if-eqz v1, :cond_6

    invoke-virtual {v0}, LHw0;->M()V

    return-void

    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_7
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRu0;

    iput-boolean v3, p1, LRu0;->i:Z

    invoke-virtual {v2, v5, v6, v3}, Lj0;->z0(JZ)V

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, v0, LHw0;->c:Ljava/lang/Object;

    return-void

    :cond_8
    sget-object v1, LNp1;->c:LNp1;

    if-ne p2, v1, :cond_a

    iget-object p2, v0, LHw0;->c:Ljava/lang/Object;

    check-cast p2, LRu0;

    if-eqz p2, :cond_a

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p2

    :goto_4
    if-ge v4, p2, :cond_a

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRu0;

    iget-boolean v2, v1, LRu0;->i:Z

    if-eqz v2, :cond_9

    iget-object v2, v0, LHw0;->c:Ljava/lang/Object;

    check-cast v2, LRu0;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    invoke-virtual {v0}, LHw0;->M()V

    return-void

    :cond_9
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_a
    return-void
.end method

.method public m(LLp1;LNp1;J)V
    .locals 8

    invoke-static {p3, p4}, LH02;->x(J)J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long v3, v0, v2

    long-to-int v3, v3

    int-to-float v3, v3

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    long-to-int v0, v0

    int-to-float v0, v0

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v6, v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    shl-long v2, v6, v2

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    iput-wide v0, p0, Lj0;->q:J

    invoke-virtual {p0}, Lj0;->B0()V

    iget-boolean v0, p0, Lj0;->h:Z

    if-eqz v0, :cond_1

    sget-object v0, LNp1;->b:LNp1;

    if-ne p2, v0, :cond_1

    iget v0, p1, LLp1;->f:I

    const/4 v1, 0x4

    const/4 v2, 0x3

    const/4 v3, 0x0

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, Lh0;

    invoke-direct {v1, p0, v3}, Lh0;-><init>(Lj0;LyF;)V

    invoke-static {v0, v3, v3, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_0

    :cond_0
    const/4 v1, 0x5

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, Li0;

    invoke-direct {v1, p0, v3}, Li0;-><init>(Lj0;LyF;)V

    invoke-static {v0, v3, v3, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    :goto_0
    iget-object v0, p0, Lj0;->l:LZ32;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lj0;->v0()LZ32;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, p0, Lj0;->l:LZ32;

    :cond_2
    iget-object v0, p0, Lj0;->l:LZ32;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1, p2, p3, p4}, LZ32;->m(LLp1;LNp1;J)V

    :cond_3
    return-void
.end method

.method public final onAttach()V
    .locals 1

    invoke-virtual {p0}, Lj0;->E()V

    iget-boolean v0, p0, Lj0;->t:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lj0;->B0()V

    :cond_0
    iget-boolean v0, p0, Lj0;->h:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lj0;->j:Lqb0;

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    :cond_1
    return-void
.end method

.method public final onDetach()V
    .locals 2

    invoke-virtual {p0}, Lj0;->x0()V

    iget-object v0, p0, Lj0;->s:Ls31;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lj0;->c:Ls31;

    :cond_0
    iget-object v0, p0, Lj0;->m:LJQ;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, LLQ;->s0(LJQ;)V

    :cond_1
    iput-object v1, p0, Lj0;->m:LJQ;

    return-void
.end method

.method public final q0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public u0(LYP1;)V
    .locals 0

    return-void
.end method

.method public abstract v0()LZ32;
.end method

.method public final w0()Z
    .locals 3

    new-instance v0, LTE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lk0;

    const/16 v2, 0xe

    invoke-direct {v1, v0, v2}, Lk0;-><init>(Ljava/lang/Object;I)V

    sget-object v2, LMN1;->b:LTh1;

    invoke-static {p0, v2, v1}, LGz0;->b0(LJQ;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    iget-boolean v0, v0, LTE1;->a:Z

    if-nez v0, :cond_2

    sget v0, LNx;->b:I

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->shouldDelayChildPressedState()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    return v0

    :cond_2
    :goto_1
    const/4 v0, 0x1

    return v0
.end method

.method public final x0()V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, Lj0;->c:Ls31;

    iget-object v2, v0, Lj0;->p:Lw31;

    if-eqz v1, :cond_6

    iget-object v3, v0, Lj0;->n:LFr1;

    if-eqz v3, :cond_0

    new-instance v4, LEr1;

    invoke-direct {v4, v3}, LEr1;-><init>(LFr1;)V

    move-object v3, v1

    check-cast v3, Lt31;

    invoke-virtual {v3, v4}, Lt31;->b(LRx0;)Z

    :cond_0
    iget-object v3, v0, Lj0;->r:LFr1;

    if-eqz v3, :cond_1

    new-instance v4, LEr1;

    invoke-direct {v4, v3}, LEr1;-><init>(LFr1;)V

    move-object v3, v1

    check-cast v3, Lt31;

    invoke-virtual {v3, v4}, Lt31;->b(LRx0;)Z

    :cond_1
    iget-object v3, v0, Lj0;->o:Lil0;

    if-eqz v3, :cond_2

    new-instance v4, Ljl0;

    invoke-direct {v4, v3}, Ljl0;-><init>(Lil0;)V

    move-object v3, v1

    check-cast v3, Lt31;

    invoke-virtual {v3, v4}, Lt31;->b(LRx0;)Z

    :cond_2
    iget-object v3, v2, Lw31;->c:[Ljava/lang/Object;

    iget-object v4, v2, Lw31;->a:[J

    array-length v5, v4

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_6

    const/4 v6, 0x0

    move v7, v6

    :goto_0
    aget-wide v8, v4, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_5

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    move v12, v6

    :goto_1
    if-ge v12, v10, :cond_4

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_3

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v13, v3, v13

    check-cast v13, LFr1;

    new-instance v14, LEr1;

    invoke-direct {v14, v13}, LEr1;-><init>(LFr1;)V

    move-object v13, v1

    check-cast v13, Lt31;

    invoke-virtual {v13, v14}, Lt31;->b(LRx0;)Z

    :cond_3
    shr-long/2addr v8, v11

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_4
    if-ne v10, v11, :cond_6

    :cond_5
    if-eq v7, v5, :cond_6

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_6
    const/4 v1, 0x0

    iput-object v1, v0, Lj0;->n:LFr1;

    iput-object v1, v0, Lj0;->r:LFr1;

    iput-object v1, v0, Lj0;->o:Lil0;

    invoke-virtual {v2}, Lw31;->a()V

    return-void
.end method

.method public final y0(Z)V
    .locals 6

    iget-object v0, p0, Lj0;->c:Ls31;

    if-eqz v0, :cond_5

    iget-object v1, p0, Lj0;->v:LzZ1;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LnB0;->isActive()Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Lj0;->v:LzZ1;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v2}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_2

    :cond_0
    if-eqz p1, :cond_1

    iget-object v1, p0, Lj0;->r:LFr1;

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lj0;->n:LFr1;

    :goto_0
    if-eqz v1, :cond_3

    new-instance v3, LEr1;

    invoke-direct {v3, v1}, LEr1;-><init>(LFr1;)V

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    invoke-interface {v1}, LSG;->getCoroutineContext()LHG;

    move-result-object v1

    sget-object v4, LV81;->h:LV81;

    invoke-interface {v1, v4}, LHG;->get(LGG;)LFG;

    move-result-object v1

    check-cast v1, LZA0;

    if-eqz v1, :cond_2

    new-instance v4, LS;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v0, v3}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v4}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    move-result-object v1

    goto :goto_1

    :cond_2
    move-object v1, v2

    :goto_1
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v4

    new-instance v5, LY;

    invoke-direct {v5, v0, v3, v1, v2}, LY;-><init>(Ls31;LEr1;LRU;LyF;)V

    const/4 v0, 0x3

    invoke-static {v4, v2, v2, v5, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    iput-object v2, p0, Lj0;->r:LFr1;

    return-void

    :cond_4
    iput-object v2, p0, Lj0;->n:LFr1;

    :cond_5
    return-void
.end method

.method public final z0(JZ)V
    .locals 9

    iget-object v4, p0, Lj0;->c:Ls31;

    if-eqz v4, :cond_4

    iget-object v1, p0, Lj0;->v:LzZ1;

    const/4 v6, 0x3

    const/4 v7, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LnB0;->isActive()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    invoke-virtual {v1, v7}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v8

    new-instance v0, LZ;

    const/4 v5, 0x0

    move-wide v2, p1

    invoke-direct/range {v0 .. v5}, LZ;-><init>(LZA0;JLs31;LyF;)V

    invoke-static {v8, v7, v7, v0, v6}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_1

    :cond_0
    if-eqz p3, :cond_1

    iget-object p1, p0, Lj0;->r:LFr1;

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lj0;->n:LFr1;

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p2

    new-instance v0, La0;

    invoke-direct {v0, v7, v4, p1}, La0;-><init>(LyF;Ls31;LFr1;)V

    invoke-static {p2, v7, v7, v0, v6}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_2
    :goto_1
    if-eqz p3, :cond_3

    iput-object v7, p0, Lj0;->r:LFr1;

    return-void

    :cond_3
    iput-object v7, p0, Lj0;->n:LFr1;

    :cond_4
    return-void
.end method
