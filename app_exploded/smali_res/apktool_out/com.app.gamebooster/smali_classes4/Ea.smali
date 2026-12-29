.class public final LEa;
.super Landroidx/compose/material/ripple/RippleNode;
.source "SourceFile"

# interfaces
.implements LgJ1;


# instance fields
.field public j:LfJ1;

.field public k:LiJ1;


# virtual methods
.method public final W()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LEa;->k:LiJ1;

    invoke-static {p0}, Laz0;->u(LHW;)V

    return-void
.end method

.method public final onDetach()V
    .locals 5

    iget-object v0, p0, LEa;->j:LfJ1;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LEa;->W()V

    iget-object v1, v0, LfJ1;->d:LhJ1;

    iget-object v2, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiJ1;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LiJ1;->c()V

    iget-object v3, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LiJ1;

    if-eqz v4, :cond_0

    iget-object v1, v1, LhJ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgJ1;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LfJ1;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method
