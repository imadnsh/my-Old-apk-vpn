.class public final LJ72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LJ72;->a:I

    iput-object p1, p0, LJ72;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LJ72;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LJ72;->b:Ljava/lang/Object;

    check-cast v0, LtI0;

    check-cast p1, Ls11;

    const-string v1, "it"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LJ72;->b:Ljava/lang/Object;

    check-cast v0, LHU1;

    check-cast p1, LHg2;

    iget-object v1, p1, LHg2;->a:LEg2;

    iget-object v2, p1, LHg2;->b:LOA0;

    iget-object p1, v2, LOA0;->e:Ljava/util/Set;

    if-eqz p1, :cond_0

    invoke-interface {v1}, LEg2;->a()LEg2;

    move-result-object v3

    invoke-interface {p1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v0, v2}, LHU1;->i(LOA0;)Llk2;

    move-result-object p1

    goto/16 :goto_5

    :cond_0
    invoke-interface {v1}, Lzx;->h()LKU1;

    move-result-object v3

    const-string v4, "getDefaultType(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Ljava/util/LinkedHashSet;

    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {v3, v3, v4, p1}, LUv2;->z(LtI0;LKU1;Ljava/util/LinkedHashSet;Ljava/util/Set;)V

    const/16 v3, 0xa

    invoke-static {v4, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-static {v3}, LgW0;->e0(I)I

    move-result v3

    const/16 v5, 0x10

    if-ge v3, v5, :cond_1

    move v3, v5

    :cond_1
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v10, v3

    check-cast v10, LEg2;

    if-eqz p1, :cond_3

    invoke-interface {p1, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {v10, v2}, LUg2;->k(LEg2;LOA0;)LIg2;

    move-result-object v3

    goto :goto_4

    :cond_3
    :goto_1
    iget-object v3, v2, LOA0;->e:Ljava/util/Set;

    if-eqz v3, :cond_4

    invoke-static {v3, v1}, LlS1;->u0(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v3

    :goto_2
    move-object v5, v3

    goto :goto_3

    :cond_4
    invoke-static {v1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v3

    goto :goto_2

    :goto_3
    const/4 v6, 0x0

    const/16 v7, 0x2f

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v3

    invoke-virtual {v0, v10, v3}, LHU1;->j(LEg2;LOA0;)LtI0;

    move-result-object v3

    invoke-static {v10, v2, v0, v3}, LTh1;->c(LEg2;LOA0;LHU1;LtI0;)LIg2;

    move-result-object v3

    :goto_4
    invoke-interface {v10}, Lzx;->o()Lig2;

    move-result-object v4

    invoke-interface {v8, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    new-instance p1, LJZ1;

    const/4 v3, 0x1

    invoke-direct {p1, v8, v3}, LJZ1;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LQg2;

    invoke-direct {v3, p1}, LQg2;-><init>(LOg2;)V

    invoke-interface {v1}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p1

    const-string v1, "getUpperBounds(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v3, p1, v2}, LHU1;->o(LQg2;Ljava/util/List;LOA0;)LaS1;

    move-result-object p1

    iget-object v1, p1, LaS1;->a:LGV0;

    invoke-virtual {v1}, LGV0;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v0, p1, LaS1;->a:LGV0;

    iget v0, v0, LGV0;->i:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_6

    invoke-static {p1}, Ltz;->i1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    goto :goto_5

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Should only be one computed upper bound if no need to intersect all bounds"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    invoke-virtual {v0, v2}, LHU1;->i(LOA0;)Llk2;

    move-result-object p1

    :goto_5
    return-object p1

    :pswitch_1
    check-cast p1, LVW0;

    iget-object p1, p1, LVW0;->a:[F

    iget-object v0, p0, LJ72;->b:Ljava/lang/Object;

    check-cast v0, LYI0;

    invoke-interface {v0}, LYI0;->k()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-static {v0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v1

    invoke-interface {v1, v0, p1}, LYI0;->m(LYI0;[F)V

    :cond_8
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
