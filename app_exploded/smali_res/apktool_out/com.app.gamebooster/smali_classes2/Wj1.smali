.class public final LWj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXj1;


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWj1;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(LRc0;)Z
    .locals 2

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWj1;->a:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUj1;

    check-cast v1, LVj1;

    iget-object v1, v1, LVj1;->f:LRc0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final b(LRc0;Ljava/util/ArrayList;)V
    .locals 3

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWj1;->a:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LUj1;

    check-cast v2, LVj1;

    iget-object v2, v2, LVj1;->f:LRc0;

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final j(LRc0;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 2

    const-string p2, "fqName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LWj1;->a:Ljava/util/ArrayList;

    invoke-static {p2}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object p2

    sget-object v0, LC10;->z:LC10;

    invoke-static {p2, v0}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object p2

    new-instance v0, LiC;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LiC;-><init>(LRc0;I)V

    invoke-static {p2, v0}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p1

    invoke-static {p1}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method
