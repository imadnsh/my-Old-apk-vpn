.class public final Ldc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lde2;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lqc;

.field public final synthetic m:LlX1;

.field public final synthetic n:LwB;


# direct methods
.method public constructor <init>(Lde2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lqc;LlX1;LwB;)V
    .locals 0

    iput-object p1, p0, Ldc;->i:Lde2;

    iput-object p2, p0, Ldc;->j:Ljava/lang/Object;

    iput-object p3, p0, Ldc;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Ldc;->l:Lqc;

    iput-object p5, p0, Ldc;->m:LlX1;

    iput-object p6, p0, Ldc;->n:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    move-object v8, p1

    check-cast v8, LfC;

    invoke-virtual {v8, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_c

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    iget-object p2, p0, Ldc;->k:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Ldc;->l:Lqc;

    sget-object v1, LWB;->a:LZ81;

    if-ne p1, v1, :cond_1

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LfF;

    invoke-virtual {v8, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LfF;

    move-object v2, v1

    iget-object v1, p0, Ldc;->i:Lde2;

    invoke-virtual {v1}, Lde2;->f()LXd2;

    move-result-object v3

    iget-object v4, v1, Lde2;->d:LOl1;

    invoke-interface {v3}, LXd2;->a()Ljava/lang/Object;

    move-result-object v3

    iget-object v5, p0, Ldc;->j:Ljava/lang/Object;

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v3}, LfC;->g(Z)Z

    move-result v3

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_2

    if-ne v6, v2, :cond_4

    :cond_2
    invoke-virtual {v1}, Lde2;->f()LXd2;

    move-result-object v3

    invoke-interface {v3}, LXd2;->a()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    sget-object p2, LP30;->b:LP30;

    :goto_1
    move-object v6, p2

    goto :goto_2

    :cond_3
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LfF;

    iget-object p2, p2, LfF;->b:LP30;

    goto :goto_1

    :goto_2
    invoke-virtual {v8, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, LP30;

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v2, :cond_5

    new-instance p2, Llc;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    invoke-direct {p2, v3}, Llc;-><init>(Z)V

    invoke-virtual {v8, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast p2, Llc;

    move-object v3, v4

    iget-object v4, p1, LfF;->a:Lo10;

    invoke-virtual {v8, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v7, :cond_6

    if-ne v9, v2, :cond_7

    :cond_6
    new-instance v9, Lbc;

    const/4 v7, 0x0

    invoke-direct {v9, p1, v7}, Lbc;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v8, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v9, LHe0;

    sget-object p1, Le11;->a:Le11;

    invoke-static {p1, v9}, LC90;->S(Lh11;LHe0;)Lh11;

    move-result-object p1

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    iget-object v7, p2, Llc;->a:LOl1;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v7, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-interface {p1, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v8, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_8

    if-ne p2, v2, :cond_9

    :cond_8
    new-instance p2, Lt7;

    const/4 p1, 0x7

    invoke-direct {p2, v5, p1}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v8, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast p2, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v8, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez p1, :cond_a

    if-ne v7, v2, :cond_b

    :cond_a
    new-instance v7, Ln0;

    const/4 p1, 0x2

    invoke-direct {v7, v6, p1}, Ln0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v8, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v7, Lkotlin/jvm/functions/Function2;

    new-instance p1, Lcc;

    iget-object v2, p0, Ldc;->m:LlX1;

    iget-object v9, p0, Ldc;->n:LwB;

    invoke-direct {p1, v2, v5, v0, v9}, Lcc;-><init>(LlX1;Ljava/lang/Object;Lqc;LwB;)V

    const v0, -0x88b4ab7

    invoke-static {v0, p1, v8}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p1

    const/high16 v9, 0xc00000

    move-object v2, p2

    move-object v5, v6

    move-object v6, v7

    move-object v7, p1

    invoke-static/range {v1 .. v9}, Lsh0;->a(Lde2;Lkotlin/jvm/functions/Function1;Lh11;Lo10;LP30;Lkotlin/jvm/functions/Function2;LwB;LXB;I)V

    goto :goto_3

    :cond_c
    invoke-virtual {v8}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
