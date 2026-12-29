.class public final LQK0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LRK0;


# direct methods
.method public synthetic constructor <init>(LRK0;I)V
    .locals 0

    iput p2, p0, LQK0;->a:I

    iput-object p1, p0, LQK0;->b:LRK0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LQK0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQK0;->b:LRK0;

    iget-object v1, v0, LRK0;->b:LdF1;

    invoke-virtual {v1}, LdF1;->b()Ljava/util/ArrayList;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LYz0;

    move-object v4, v3

    check-cast v4, LeF1;

    iget-object v4, v4, LeF1;->a:Lo41;

    if-nez v4, :cond_1

    sget-object v4, LKC0;->b:Lo41;

    :cond_1
    invoke-virtual {v0, v3}, LRK0;->c(LYz0;)LKD;

    move-result-object v3

    if-eqz v3, :cond_2

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_0

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v2}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LQK0;->b:LRK0;

    invoke-virtual {v0}, LRK0;->b()LRc0;

    move-result-object v1

    iget-object v2, v0, LRK0;->b:LdF1;

    iget-object v0, v0, LRK0;->a:LTs;

    if-nez v1, :cond_4

    sget-object v0, LW10;->E:LW10;

    invoke-virtual {v2}, LdF1;->toString()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v0

    goto :goto_3

    :cond_4
    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v3, v0, LsA0;->o:Ls11;

    invoke-interface {v3}, Ls11;->e()LhI0;

    move-result-object v4

    invoke-static {v1, v4}, LU81;->k(LRc0;LhI0;)Ldx;

    move-result-object v4

    if-nez v4, :cond_6

    new-instance v4, LnF1;

    iget-object v2, v2, LdF1;->a:Ljava/lang/annotation/Annotation;

    invoke-static {v2}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v2

    invoke-static {v2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-direct {v4, v2}, LnF1;-><init>(Ljava/lang/Class;)V

    iget-object v2, v0, LsA0;->k:LQU1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LQU1;->a:Ljava/lang/Object;

    check-cast v2, LT41;

    if-eqz v2, :cond_5

    invoke-virtual {v2, v4}, LT41;->A(LnF1;)Ldx;

    move-result-object v4

    if-nez v4, :cond_6

    new-instance v2, Lkx;

    invoke-virtual {v1}, LRc0;->b()LRc0;

    move-result-object v4

    iget-object v1, v1, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    invoke-direct {v2, v4, v1}, Lkx;-><init>(LRc0;Lo41;)V

    iget-object v0, v0, LsA0;->d:LbS;

    invoke-virtual {v0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->l:Ljava/lang/Object;

    check-cast v0, LTs;

    invoke-static {v3, v2, v0}, Lqh2;->K(Ls11;Lkx;LTs;)Ldx;

    move-result-object v4

    goto :goto_2

    :cond_5
    const-string v0, "resolver"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_6
    :goto_2
    invoke-interface {v4}, Ldx;->h()LKU1;

    move-result-object v0

    :goto_3
    return-object v0

    :pswitch_1
    iget-object v0, p0, LQK0;->b:LRK0;

    iget-object v0, v0, LRK0;->b:LdF1;

    iget-object v0, v0, LdF1;->a:Ljava/lang/annotation/Annotation;

    invoke-static {v0}, Ls81;->B(Ljava/lang/annotation/Annotation;)LXD0;

    move-result-object v0

    invoke-static {v0}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v0

    invoke-virtual {v0}, Lkx;->a()LRc0;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
