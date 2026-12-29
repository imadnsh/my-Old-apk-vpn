.class public final LQE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LSE0;


# direct methods
.method public synthetic constructor <init>(LSE0;I)V
    .locals 0

    iput p2, p0, LQE0;->a:I

    iput-object p1, p0, LQE0;->b:LSE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    iget v0, p0, LQE0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQE0;->b:LSE0;

    iget-object v0, v0, LSE0;->c:LHF1;

    sget-object v1, LSE0;->g:[LqF0;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEF1;

    if-eqz v0, :cond_0

    iget-object v0, v0, LEF1;->b:LjI0;

    iget-object v1, v0, LjI0;->c:[Ljava/lang/String;

    iget-object v2, v0, LjI0;->e:[Ljava/lang/String;

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    invoke-static {v1, v2}, LFD0;->h([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;

    move-result-object v1

    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, LkD0;

    iget-object v1, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, Lou1;

    new-instance v3, LUe2;

    iget-object v0, v0, LjI0;->b:Lo01;

    invoke-direct {v3, v2, v1, v0}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    return-object v3

    :pswitch_0
    iget-object v0, p0, LQE0;->b:LSE0;

    iget-object v1, v0, LSE0;->c:LHF1;

    sget-object v2, LSE0;->g:[LqF0;

    const/4 v3, 0x0

    aget-object v2, v2, v3

    invoke-virtual {v1}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEF1;

    if-eqz v1, :cond_b

    iget-object v0, v0, LoE0;->a:LHF1;

    sget-object v2, LoE0;->b:[LqF0;

    aget-object v2, v2, v3

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v2, "getValue(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LrK1;

    iget-object v0, v0, LrK1;->b:LjU;

    iget-object v2, v0, LjU;->b:Ljava/lang/Object;

    check-cast v2, LbS;

    iget-object v3, v0, LjU;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v4, v1, LEF1;->a:Ljava/lang/Class;

    invoke-static {v4}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_a

    invoke-static {v4}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object v4

    iget-object v4, v4, Lkx;->a:LRc0;

    iget-object v6, v1, LEF1;->b:LjI0;

    iget-object v7, v6, LjI0;->a:LiI0;

    sget-object v8, LiI0;->h:LiI0;

    if-ne v7, v8, :cond_5

    iget-object v6, v6, LjI0;->c:[Ljava/lang/String;

    const/4 v9, 0x0

    if-ne v7, v8, :cond_1

    goto :goto_1

    :cond_1
    move-object v6, v9

    :goto_1
    if-eqz v6, :cond_2

    invoke-static {v6}, Lli;->a0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    :cond_2
    if-nez v9, :cond_3

    sget-object v9, Ls00;->a:Ls00;

    :cond_3
    check-cast v9, Ljava/lang/Iterable;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_4
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v8}, LYC0;->c(Ljava/lang/String;)LYC0;

    move-result-object v8

    new-instance v9, LRc0;

    iget-object v8, v8, LYC0;->a:Ljava/lang/String;

    const/16 v10, 0x2f

    const/16 v11, 0x2e

    invoke-virtual {v8, v10, v11}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v9, v8}, LRc0;-><init>(Ljava/lang/String;)V

    new-instance v8, Lkx;

    invoke-virtual {v9}, LRc0;->b()LRc0;

    move-result-object v10

    iget-object v9, v9, LRc0;->a:LSc0;

    invoke-virtual {v9}, LSc0;->f()Lo41;

    move-result-object v9

    invoke-direct {v8, v10, v9}, Lkx;-><init>(LRc0;Lo41;)V

    iget-object v9, v0, LjU;->c:Ljava/lang/Object;

    check-cast v9, Lty2;

    invoke-virtual {v2}, LbS;->c()LMR;

    move-result-object v10

    iget-object v10, v10, LMR;->c:Ljava/lang/Object;

    check-cast v10, LTA1;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lo01;->g:Lo01;

    invoke-static {v9, v8, v10}, LC90;->B(Lty2;Lkx;Lo01;)LEF1;

    move-result-object v8

    if-eqz v8, :cond_4

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    :cond_6
    new-instance v0, Lu00;

    invoke-virtual {v2}, LbS;->c()LMR;

    move-result-object v7

    iget-object v7, v7, LMR;->b:Ljava/lang/Object;

    check-cast v7, Ls11;

    const/4 v8, 0x0

    invoke-direct {v0, v7, v4, v8}, Lu00;-><init>(Ls11;LRc0;I)V

    check-cast v6, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_7
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_8

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LEF1;

    invoke-virtual {v2, v0, v8}, LbS;->a(LUj1;LEF1;)LiS;

    move-result-object v8

    if-eqz v8, :cond_7

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    invoke-static {v7}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "package "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " ("

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v1}, Lsh0;->y(Ljava/lang/Iterable;Ljava/lang/String;)LaZ0;

    move-result-object v0

    invoke-virtual {v3, v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_9

    move-object v6, v0

    goto :goto_4

    :cond_9
    move-object v6, v1

    :cond_a
    :goto_4
    const-string v0, "getOrPut(...)"

    invoke-static {v6, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, LaZ0;

    goto :goto_5

    :cond_b
    sget-object v6, LZY0;->b:LZY0;

    :goto_5
    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
