.class public final LmS;
.super Lg1;
.source "SourceFile"


# instance fields
.field public final l:LBL0;

.field public final m:LHu1;

.field public final n:LNR;


# direct methods
.method public constructor <init>(LBL0;LHu1;I)V
    .locals 10

    iget-object v0, p1, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LyR0;

    iget-object v0, p1, LBL0;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LlM;

    sget-object v4, LW81;->c:LTd;

    iget-object v0, p1, LBL0;->b:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget v1, p2, LHu1;->e:I

    invoke-static {v0, v1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v5

    iget-object v0, p2, LHu1;->g:LGu1;

    const-string v1, "getVariance(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    sget-object v0, LRl2;->c:LRl2;

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    sget-object v0, LRl2;->e:LRl2;

    goto :goto_0

    :cond_2
    sget-object v0, LRl2;->d:LRl2;

    goto :goto_0

    :goto_1
    iget-boolean v7, p2, LHu1;->f:Z

    sget-object v9, LV81;->l:LV81;

    move-object v1, p0

    move v8, p3

    invoke-direct/range {v1 .. v9}, Lg1;-><init>(LV02;LlM;LUd;Lo41;LRl2;ZILV81;)V

    iput-object p1, v1, LmS;->l:LBL0;

    iput-object p2, v1, LmS;->m:LHu1;

    new-instance p1, LNR;

    new-instance p2, Li2;

    const/16 p3, 0xb

    invoke-direct {p2, p0, p3}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, v2, p2}, LNR;-><init>(LV02;Lte0;)V

    iput-object p1, v1, LmS;->n:LNR;

    return-void
.end method


# virtual methods
.method public final I0()Ljava/util/List;
    .locals 4

    iget-object v0, p0, LmS;->l:LBL0;

    iget-object v1, v0, LBL0;->d:Ljava/lang/Object;

    check-cast v1, LQU1;

    iget-object v2, p0, LmS;->m:LHu1;

    invoke-static {v2, v1}, Lpe0;->e0(LHu1;LQU1;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {p0}, LIR;->e(LlM;)LhI0;

    move-result-object v0

    invoke-virtual {v0}, LhI0;->n()LKU1;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    check-cast v1, Ljava/lang/Iterable;

    iget-object v0, v0, LBL0;->h:Ljava/lang/Object;

    check-cast v0, Lrg2;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LCu1;

    invoke-virtual {v0, v3}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v2
.end method

.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LmS;->n:LNR;

    return-object v0
.end method
