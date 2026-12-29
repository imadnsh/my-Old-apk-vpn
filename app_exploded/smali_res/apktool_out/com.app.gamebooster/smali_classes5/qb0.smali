.class public final Lqb0;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LOP1;
.implements LFh0;
.implements LNC;
.implements Lnd1;
.implements Lze2;


# static fields
.field public static final i:LyV0;


# instance fields
.field public c:Ls31;

.field public final d:Lkotlin/jvm/functions/Function1;

.field public e:LMa0;

.field public f:LOL0;

.field public g:Lk91;

.field public final h:Ljb0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LyV0;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    sput-object v0, Lqb0;->i:LyV0;

    return-void
.end method

.method public constructor <init>(Ls31;ILV;)V
    .locals 8

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, Lqb0;->c:Ls31;

    iput-object p3, p0, Lqb0;->d:Lkotlin/jvm/functions/Function1;

    new-instance v0, LGg;

    const/4 v6, 0x0

    const/4 v7, 0x2

    const/4 v1, 0x2

    const-class v3, Lqb0;

    const-string v4, "onFocusStateChange"

    const-string v5, "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LGg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    new-instance p1, Ljb0;

    const/16 p3, 0xa

    invoke-direct {p1, p2, p3, v0}, Ljb0;-><init>(IILkotlin/jvm/functions/Function2;)V

    invoke-virtual {p0, p1}, LLQ;->r0(LJQ;)V

    iput-object p1, v2, Lqb0;->h:Ljb0;

    return-void
.end method


# virtual methods
.method public final A(Lk91;)V
    .locals 1

    iput-object p1, p0, Lqb0;->g:Lk91;

    iget-object v0, p0, Lqb0;->h:Ljb0;

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Leb0;->a()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lk91;->k()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lqb0;->g:Lk91;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lk91;->k()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lqb0;->v0()V

    :cond_1
    :goto_0
    return-void

    :cond_2
    invoke-virtual {p0}, Lqb0;->v0()V

    return-void
.end method

.method public final E()V
    .locals 3

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LV9;

    const/16 v2, 0xc

    invoke-direct {v1, v2, v0, p0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0, v1}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LOL0;

    iget-object v1, p0, Lqb0;->h:Ljb0;

    invoke-virtual {v1}, Ljb0;->w0()Leb0;

    move-result-object v1

    invoke-virtual {v1}, Leb0;->a()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lqb0;->f:LOL0;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOL0;->b()V

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, LOL0;->a()LOL0;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lqb0;->f:LOL0;

    :cond_2
    return-void
.end method

.method public final J(LYP1;)V
    .locals 10

    iget-object v0, p0, Lqb0;->h:Ljb0;

    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v0

    invoke-virtual {v0}, Leb0;->a()Z

    move-result v0

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->k:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/4 v3, 0x4

    aget-object v2, v2, v3

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v2, Lp8;

    const/4 v8, 0x0

    const/4 v9, 0x6

    const/4 v3, 0x0

    const-class v5, Lqb0;

    const-string v6, "requestFocus"

    const-string v7, "requestFocus()Z"

    move-object v4, p0

    invoke-direct/range {v2 .. v9}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    sget-object v0, LJP1;->w:LXP1;

    new-instance v1, Lz2;

    const/4 v3, 0x0

    invoke-direct {v1, v3, v2}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lqb0;->i:LyV0;

    return-object v0
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onReset()V
    .locals 1

    iget-object v0, p0, Lqb0;->f:LOL0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LOL0;->b()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lqb0;->f:LOL0;

    return-void
.end method

.method public final u0(Ls31;LRx0;)V
    .locals 4

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    sget-object v1, LV81;->h:LV81;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LZA0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v2, LS;

    const/16 v3, 0xa

    invoke-direct {v2, v3, p1, p2}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v2}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v2

    new-instance v3, Lob0;

    invoke-direct {v3, p1, p2, v0, v1}, Lob0;-><init>(Ls31;LRx0;LRU;LyF;)V

    const/4 p1, 0x3

    invoke-static {v2, v1, v1, v3, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_1
    check-cast p1, Lt31;

    invoke-virtual {p1, p2}, Lt31;->b(LRx0;)Z

    return-void
.end method

.method public final v0()V
    .locals 10

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitAncestors called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_b

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v2, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    const/high16 v3, 0x40000

    and-int/2addr v2, v3

    const/4 v4, 0x0

    if-eqz v2, :cond_9

    :goto_1
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/2addr v2, v3

    if-eqz v2, :cond_8

    move-object v2, v0

    move-object v5, v4

    :goto_2
    if-eqz v2, :cond_8

    instance-of v6, v2, Lze2;

    if-eqz v6, :cond_1

    check-cast v2, Lze2;

    invoke-interface {v2}, Lze2;->c()Ljava/lang/Object;

    move-result-object v2

    sget-object v6, Lrb0;->a:LU81;

    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_5

    :cond_1
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v3

    if-eqz v6, :cond_7

    instance-of v6, v2, LLQ;

    if-eqz v6, :cond_7

    move-object v6, v2

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v3

    if-eqz v9, :cond_5

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_2

    move-object v2, v6

    goto :goto_4

    :cond_2
    if-nez v5, :cond_3

    new-instance v5, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v2, :cond_4

    invoke-virtual {v5, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v4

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

    move-result-object v2

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_9
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_a

    iget-object v0, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_a

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_a
    move-object v0, v4

    goto/16 :goto_0

    :cond_b
    :goto_5
    return-void
.end method

.method public final w0(Ls31;)V
    .locals 3

    iget-object v0, p0, Lqb0;->c:Ls31;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lqb0;->c:Ls31;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lqb0;->e:LMa0;

    if-eqz v1, :cond_0

    new-instance v2, LNa0;

    invoke-direct {v2, v1}, LNa0;-><init>(LMa0;)V

    check-cast v0, Lt31;

    invoke-virtual {v0, v2}, Lt31;->b(LRx0;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lqb0;->e:LMa0;

    iput-object p1, p0, Lqb0;->c:Ls31;

    :cond_1
    return-void
.end method
