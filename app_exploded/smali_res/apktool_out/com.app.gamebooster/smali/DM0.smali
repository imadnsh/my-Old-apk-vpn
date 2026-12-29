.class public final LDM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaZ0;


# instance fields
.field public final synthetic b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV02;Lte0;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LDM0;->b:I

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, LdS;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, LdS;-><init>(Lte0;I)V

    check-cast p1, LyR0;

    .line 5
    new-instance p2, LvR0;

    .line 6
    invoke-direct {p2, p1, v0}, LuR0;-><init>(LyR0;Lte0;)V

    .line 7
    iput-object p2, p0, LDM0;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LaZ0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LDM0;->b:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LDM0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 1

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0}, LaZ0;->a()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public b(Lo41;LT81;)Ljava/util/Collection;
    .locals 1

    iget v0, p0, LDM0;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0, p1, p2}, LDM0;->k(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LDM0;->k(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    sget-object p2, LOF1;->s:LOF1;

    invoke-static {p1, p2}, LGa2;->f0(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    iget v0, p0, LDM0;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0, p1, p2}, LDM0;->j(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LDM0;->j(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    sget-object p2, LOF1;->r:LOF1;

    invoke-static {p1, p2}, LGa2;->f0(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 3

    iget v0, p0, LDM0;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0, p1, p2}, LDM0;->i(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LDM0;->i(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LlM;

    instance-of v2, v2, Lkt;

    if-eqz v2, :cond_0

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    sget-object p1, LOF1;->t:LOF1;

    invoke-static {p2, p1}, LGa2;->f0(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    invoke-static {v0, p1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object p1

    return-object p1
.end method

.method public final f()Ljava/util/Set;
    .locals 1

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0}, LaZ0;->f()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 1

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0}, LaZ0;->g()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final h()LaZ0;
    .locals 2

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    instance-of v0, v0, LDM0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LDM0;

    invoke-virtual {v0}, LDM0;->h()LaZ0;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    return-object v0
.end method

.method public final i(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 1

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LGH1;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final j(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final k(Lo41;LT81;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM0;->l()LaZ0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final l()LaZ0;
    .locals 1

    iget v0, p0, LDM0;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDM0;->c:Ljava/lang/Object;

    check-cast v0, LaZ0;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LDM0;->c:Ljava/lang/Object;

    check-cast v0, LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaZ0;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
