.class public final LhL0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LlL0;


# direct methods
.method public synthetic constructor <init>(LlL0;I)V
    .locals 0

    iput p2, p0, LhL0;->a:I

    iput-object p1, p0, LhL0;->b:LlL0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, LhL0;->a:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LyR;->o:LyR;

    const/4 v1, 0x0

    iget-object v2, p0, LhL0;->b:LlL0;

    invoke-virtual {v2, v0, v1}, LlL0;->h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LhL0;->b:LlL0;

    sget-object v1, LyR;->q:LyR;

    invoke-virtual {v0, v1}, LlL0;->o(LyR;)Ljava/util/Set;

    move-result-object v0

    return-object v0

    :pswitch_1
    sget-object v0, LyR;->p:LyR;

    const/4 v1, 0x0

    iget-object v2, p0, LhL0;->b:LlL0;

    invoke-virtual {v2, v0, v1}, LlL0;->i(LyR;LC10;)Ljava/util/Set;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LhL0;->b:LlL0;

    invoke-virtual {v0}, LlL0;->k()LsM;

    move-result-object v0

    return-object v0

    :pswitch_3
    sget-object v0, LyR;->m:LyR;

    sget-object v1, LaZ0;->a:LU81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LC10;->v:LC10;

    const-string v2, "kindFilter"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LyR;->a:Ljava/util/List;

    sget-object v3, LT81;->d:LT81;

    new-instance v4, Ljava/util/LinkedHashSet;

    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    sget v5, LyR;->l:I

    invoke-virtual {v0, v5}, LyR;->a(I)Z

    move-result v5

    iget-object v6, p0, LhL0;->b:LlL0;

    if-eqz v5, :cond_0

    invoke-virtual {v6, v0, v1}, LlL0;->h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo41;

    invoke-virtual {v1, v7}, LC10;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6, v7, v3}, LbZ0;->e(Lo41;LfU0;)Lzx;

    move-result-object v7

    invoke-static {v4, v7}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget v5, LyR;->i:I

    invoke-virtual {v0, v5}, LyR;->a(I)Z

    move-result v5

    if-eqz v5, :cond_1

    sget-object v5, LuR;->a:LuR;

    invoke-interface {v2, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v6, v0, v1}, LlL0;->i(LyR;LC10;)Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo41;

    invoke-virtual {v1, v7}, LC10;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6, v7, v3}, LlL0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    sget v5, LyR;->j:I

    invoke-virtual {v0, v5}, LyR;->a(I)Z

    move-result v5

    if-eqz v5, :cond_2

    sget-object v5, LuR;->a:LuR;

    invoke-interface {v2, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v6, v0}, LlL0;->o(LyR;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo41;

    invoke-virtual {v1, v2}, LC10;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6, v2, v3}, LlL0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    goto :goto_2

    :cond_2
    invoke-static {v4}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
