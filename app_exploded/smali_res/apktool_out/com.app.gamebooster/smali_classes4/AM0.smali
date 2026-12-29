.class public final LAM0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LBM0;


# direct methods
.method public synthetic constructor <init>(LBM0;I)V
    .locals 0

    iput p2, p0, LAM0;->a:I

    iput-object p1, p0, LAM0;->b:LBM0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LAM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LAM0;->b:LBM0;

    iget-object v1, v0, LBM0;->g:LvR0;

    sget-object v2, LBM0;->i:[LqF0;

    const/4 v3, 0x1

    aget-object v3, v2, v3

    invoke-static {v1, v3}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v3, v0, LBM0;->e:LRc0;

    iget-object v4, v0, LBM0;->d:Lt11;

    if-eqz v1, :cond_0

    sget-object v0, LZY0;->b:LZY0;

    goto :goto_1

    :cond_0
    iget-object v0, v0, LBM0;->f:LvR0;

    const/4 v1, 0x0

    aget-object v1, v2, v1

    invoke-static {v0, v1}, LR81;->I(LB91;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUj1;

    invoke-interface {v2}, LUj1;->y()LaZ0;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v0, Lc22;

    invoke-direct {v0, v4, v3}, Lc22;-><init>(Ls11;LRc0;)V

    invoke-static {v1, v0}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "package view scope for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " in "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, LmM;->getName()Lo41;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lsh0;->y(Ljava/lang/Iterable;Ljava/lang/String;)LaZ0;

    move-result-object v0

    :goto_1
    return-object v0

    :pswitch_0
    iget-object v0, p0, LAM0;->b:LBM0;

    iget-object v1, v0, LBM0;->d:Lt11;

    invoke-virtual {v1}, Lt11;->G0()V

    iget-object v1, v1, Lt11;->l:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpC;

    iget-object v0, v0, LBM0;->e:LRc0;

    invoke-static {v1, v0}, LCg2;->Z(LXj1;LRc0;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LAM0;->b:LBM0;

    iget-object v1, v0, LBM0;->d:Lt11;

    invoke-virtual {v1}, Lt11;->G0()V

    iget-object v1, v1, Lt11;->l:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpC;

    iget-object v0, v0, LBM0;->e:LRc0;

    invoke-static {v1, v0}, LCg2;->g0(LXj1;LRc0;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
