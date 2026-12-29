.class public final LeS;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LgS;


# direct methods
.method public synthetic constructor <init>(LgS;I)V
    .locals 0

    iput p2, p0, LeS;->a:I

    iput-object p1, p0, LeS;->b:LgS;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LeS;->a:I

    check-cast p1, Lo41;

    packed-switch v0, :pswitch_data_0

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LeS;->b:LgS;

    iget-object v1, v0, LgS;->i:LhS;

    iget-object v1, v1, LhS;->b:LBL0;

    iget-object v0, v0, LgS;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    iget-object p1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->p:Ljava/lang/Object;

    check-cast p1, LX40;

    sget-object v2, LEu1;->q:LtD0;

    invoke-virtual {v2, v0, p1}, LtD0;->b(Ljava/io/ByteArrayInputStream;LX40;)LD1;

    move-result-object p1

    move-object v8, p1

    check-cast v8, LEu1;

    if-nez v8, :cond_1

    :goto_0
    const/4 p1, 0x0

    goto/16 :goto_4

    :cond_1
    iget-object p1, v1, LBL0;->i:Ljava/lang/Object;

    check-cast p1, LVY0;

    iget-object v0, p1, LVY0;->a:LBL0;

    iget-object v1, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    iget-object v2, v0, LBL0;->d:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, LQU1;

    iget-object v2, v8, LEu1;->k:Ljava/util/List;

    const-string v3, "getAnnotationList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRt1;

    iget-object v5, p1, LVY0;->b:LHw0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v4, v1}, LHw0;->f(LRt1;Lq41;)LJd;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LW81;->c:LTd;

    :goto_2
    move-object v5, p1

    goto :goto_3

    :cond_3
    new-instance p1, LWd;

    const/4 v2, 0x0

    invoke-direct {p1, v3, v2}, LWd;-><init>(Ljava/util/List;I)V

    goto :goto_2

    :goto_3
    sget-object p1, LT80;->d:LR80;

    iget v2, v8, LEu1;->d:I

    invoke-virtual {p1, v2}, LR80;->d(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LQu1;

    invoke-static {p1}, Lje0;->v(LQu1;)LJR;

    move-result-object v7

    new-instance v2, LlS;

    iget-object p1, v0, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, LyR0;

    iget-object p1, v0, LBL0;->c:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LlM;

    iget p1, v8, LEu1;->e:I

    invoke-static {v1, p1}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v6

    iget-object p1, v0, LBL0;->b:Ljava/lang/Object;

    move-object v9, p1

    check-cast v9, Lq41;

    iget-object p1, v0, LBL0;->e:Ljava/lang/Object;

    move-object v11, p1

    check-cast v11, LBm2;

    iget-object p1, v0, LBL0;->g:Ljava/lang/Object;

    move-object v12, p1

    check-cast v12, LZR;

    invoke-direct/range {v2 .. v12}, LlS;-><init>(LV02;LlM;LUd;Lo41;LJR;LEu1;Lq41;LQU1;LBm2;LZR;)V

    iget-object p1, v8, LEu1;->f:Ljava/util/List;

    const-string v1, "getTypeParameterList(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2, p1}, LBL0;->b(LBL0;LoM;Ljava/util/List;)LBL0;

    move-result-object p1

    iget-object p1, p1, LBL0;->h:Ljava/lang/Object;

    check-cast p1, Lrg2;

    invoke-virtual {p1}, Lrg2;->b()Ljava/util/List;

    move-result-object v0

    invoke-static {v8, v10}, Lpe0;->b0(LEu1;LQU1;)LCu1;

    move-result-object v1

    const/4 v3, 0x0

    invoke-virtual {p1, v1, v3}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object v1

    invoke-static {v8, v10}, Lpe0;->w(LEu1;LQU1;)LCu1;

    move-result-object v4

    invoke-virtual {p1, v4, v3}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object p1

    invoke-virtual {v2, v0, v1, p1}, LlS;->K0(Ljava/util/List;LKU1;LKU1;)V

    move-object p1, v2

    :goto_4
    return-object p1

    :pswitch_0
    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LeS;->b:LgS;

    iget-object v1, v0, LgS;->b:Ljava/util/LinkedHashMap;

    sget-object v2, Lsu1;->D:LtD0;

    const-string v3, "PARSER"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LgS;->i:LhS;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    if-eqz v1, :cond_4

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance v1, Lm2;

    const/4 v4, 0x1

    invoke-direct {v1, v2, v3, v0, v4}, Lm2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1}, LuQ1;->l0(Lte0;)LpQ1;

    move-result-object v1

    invoke-static {v1}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    goto :goto_5

    :cond_4
    sget-object v1, Ls00;->a:Ls00;

    :goto_5
    move-object v2, v1

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsu1;

    iget-object v4, v0, LhS;->b:LBL0;

    iget-object v4, v4, LBL0;->i:Ljava/lang/Object;

    check-cast v4, LVY0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v5, 0x0

    invoke-virtual {v4, v2, v5}, LVY0;->f(Lsu1;Z)LjS;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_5
    invoke-virtual {v0, p1, v3}, LhS;->k(Lo41;Ljava/util/ArrayList;)V

    invoke-static {v3}, Lbv2;->n(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1

    :pswitch_1
    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LeS;->b:LgS;

    iget-object v1, v0, LgS;->a:Ljava/util/LinkedHashMap;

    sget-object v2, Lku1;->z:LtD0;

    const-string v3, "PARSER"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LgS;->i:LhS;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    if-eqz v1, :cond_6

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance v1, Lm2;

    const/4 v4, 0x1

    invoke-direct {v1, v2, v3, v0, v4}, Lm2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1}, LuQ1;->l0(Lte0;)LpQ1;

    move-result-object v1

    invoke-static {v1}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    goto :goto_7

    :cond_6
    sget-object v1, Ls00;->a:Ls00;

    :goto_7
    move-object v2, v1

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lku1;

    iget-object v4, v0, LhS;->b:LBL0;

    iget-object v4, v4, LBL0;->i:Ljava/lang/Object;

    check-cast v4, LVY0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v2}, LVY0;->e(Lku1;)LkS;

    move-result-object v2

    invoke-virtual {v0, v2}, LhS;->r(LkS;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_9

    :cond_8
    const/4 v2, 0x0

    :goto_9
    if-eqz v2, :cond_7

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_9
    invoke-virtual {v0, p1, v3}, LhS;->j(Lo41;Ljava/util/ArrayList;)V

    invoke-static {v3}, Lbv2;->n(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
