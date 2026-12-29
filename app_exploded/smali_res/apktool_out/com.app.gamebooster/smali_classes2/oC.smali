.class public abstract LoC;
.super LAm;
.source "SourceFile"


# instance fields
.field public final h:Ljava/util/HashMap;

.field public i:Landroid/os/Handler;

.field public j:Lud2;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, LAm;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LoC;->h:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public d()V
    .locals 2

    iget-object v0, p0, LoC;->h:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnC;

    iget-object v1, v1, LnC;->a:LtY0;

    invoke-interface {v1}, LtY0;->d()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final l()V
    .locals 3

    iget-object v0, p0, LoC;->h:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnC;

    iget-object v2, v1, LnC;->a:LtY0;

    iget-object v1, v1, LnC;->b:LmC;

    check-cast v2, LAm;

    invoke-virtual {v2, v1}, LAm;->k(LsY0;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final n()V
    .locals 3

    iget-object v0, p0, LoC;->h:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnC;

    iget-object v2, v1, LnC;->a:LtY0;

    iget-object v1, v1, LnC;->b:LmC;

    check-cast v2, LAm;

    invoke-virtual {v2, v1}, LAm;->m(LsY0;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public s()V
    .locals 6

    iget-object v0, p0, LoC;->h:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LnC;

    iget-object v3, v2, LnC;->a:LtY0;

    iget-object v4, v2, LnC;->c:LTs;

    iget-object v2, v2, LnC;->b:LmC;

    move-object v5, v3

    check-cast v5, LAm;

    invoke-virtual {v5, v2}, LAm;->r(LsY0;)V

    check-cast v3, LAm;

    invoke-virtual {v3, v4}, LAm;->u(LxY0;)V

    invoke-virtual {v3, v4}, LAm;->t(LsX;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void
.end method

.method public abstract v(Ljava/lang/Object;LrY0;)LrY0;
.end method

.method public w(JLjava/lang/Object;)J
    .locals 0

    return-wide p1
.end method

.method public x(ILjava/lang/Object;)I
    .locals 0

    return p1
.end method

.method public abstract y(Ljava/lang/Object;LAm;Landroidx/media3/common/Timeline;)V
.end method

.method public final z(Ljava/lang/Object;LtY0;)V
    .locals 4

    iget-object v0, p0, LoC;->h:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    new-instance v1, LmC;

    invoke-direct {v1, p0, p1}, LmC;-><init>(LoC;Ljava/lang/Object;)V

    new-instance v2, LTs;

    invoke-direct {v2, p0, p1}, LTs;-><init>(LoC;Ljava/lang/Object;)V

    new-instance v3, LnC;

    invoke-direct {v3, p2, v1, v2}, LnC;-><init>(LtY0;LmC;LTs;)V

    invoke-virtual {v0, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LoC;->i:Landroid/os/Handler;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Handler;

    check-cast p2, LAm;

    invoke-virtual {p2, p1, v2}, LAm;->j(Landroid/os/Handler;LxY0;)V

    iget-object p1, p0, LoC;->i:Landroid/os/Handler;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Handler;

    invoke-virtual {p2, p1, v2}, LAm;->i(Landroid/os/Handler;LsX;)V

    iget-object p1, p0, LoC;->j:Lud2;

    iget-object v0, p0, LAm;->g:Lup1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lup1;

    invoke-virtual {p2, v1, p1, v0}, LAm;->o(LsY0;Lud2;Lup1;)V

    iget-object p1, p0, LAm;->b:Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p2, v1}, LAm;->k(LsY0;)V

    :cond_0
    return-void
.end method
