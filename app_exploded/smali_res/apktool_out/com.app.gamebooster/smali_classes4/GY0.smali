.class public final LGY0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lup1;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ljava/util/IdentityHashMap;

.field public final d:Ljava/util/HashMap;

.field public final e:LFY0;

.field public final f:Ljava/util/HashMap;

.field public final g:Ljava/util/HashSet;

.field public final h:LJ7;

.field public final i:Landroidx/media3/common/util/HandlerWrapper;

.field public j:LWT1;

.field public k:Z

.field public l:Lud2;


# direct methods
.method public constructor <init>(LFY0;LJ7;Landroidx/media3/common/util/HandlerWrapper;Lup1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LGY0;->a:Lup1;

    iput-object p1, p0, LGY0;->e:LFY0;

    new-instance p1, LVT1;

    invoke-direct {p1}, LVT1;-><init>()V

    iput-object p1, p0, LGY0;->j:LWT1;

    new-instance p1, Ljava/util/IdentityHashMap;

    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object p1, p0, LGY0;->c:Ljava/util/IdentityHashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LGY0;->d:Ljava/util/HashMap;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LGY0;->b:Ljava/util/ArrayList;

    iput-object p2, p0, LGY0;->h:LJ7;

    iput-object p3, p0, LGY0;->i:Landroidx/media3/common/util/HandlerWrapper;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LGY0;->f:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LGY0;->g:Ljava/util/HashSet;

    return-void
.end method


# virtual methods
.method public final a(ILjava/util/List;LWT1;)Landroidx/media3/common/Timeline;
    .locals 6

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    iput-object p3, p0, LGY0;->j:LWT1;

    move p3, p1

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/2addr v0, p1

    if-ge p3, v0, :cond_4

    sub-int v0, p3, p1

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEY0;

    const/4 v1, 0x0

    iget-object v2, p0, LGY0;->b:Ljava/util/ArrayList;

    if-lez p3, :cond_0

    add-int/lit8 v3, p3, -0x1

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEY0;

    iget-object v4, v3, LEY0;->a:LnW0;

    iget-object v4, v4, LnW0;->o:LlW0;

    iget v3, v3, LEY0;->d:I

    iget-object v4, v4, LLc0;->a:Landroidx/media3/common/Timeline;

    invoke-virtual {v4}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v4

    add-int/2addr v4, v3

    iput v4, v0, LEY0;->d:I

    iput-boolean v1, v0, LEY0;->e:Z

    iget-object v1, v0, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    goto :goto_1

    :cond_0
    iput v1, v0, LEY0;->d:I

    iput-boolean v1, v0, LEY0;->e:Z

    iget-object v1, v0, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    :goto_1
    iget-object v1, v0, LEY0;->a:LnW0;

    iget-object v1, v1, LnW0;->o:LlW0;

    iget-object v1, v1, LLc0;->a:Landroidx/media3/common/Timeline;

    invoke-virtual {v1}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v1

    move v3, p3

    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LEY0;

    iget v5, v4, LEY0;->d:I

    add-int/2addr v5, v1

    iput v5, v4, LEY0;->d:I

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_1
    invoke-virtual {v2, p3, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iget-object v1, p0, LGY0;->d:Ljava/util/HashMap;

    iget-object v2, v0, LEY0;->b:Ljava/lang/Object;

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v1, p0, LGY0;->k:Z

    if-eqz v1, :cond_3

    invoke-virtual {p0, v0}, LGY0;->e(LEY0;)V

    iget-object v1, p0, LGY0;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {v1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LGY0;->g:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_2
    iget-object v1, p0, LGY0;->f:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDY0;

    if-eqz v0, :cond_3

    iget-object v1, v0, LDY0;->a:LtY0;

    iget-object v0, v0, LDY0;->b:LzY0;

    check-cast v1, LAm;

    invoke-virtual {v1, v0}, LAm;->k(LsY0;)V

    :cond_3
    :goto_3
    add-int/lit8 p3, p3, 0x1

    goto/16 :goto_0

    :cond_4
    invoke-virtual {p0}, LGY0;->b()Landroidx/media3/common/Timeline;

    move-result-object p1

    return-object p1
.end method

.method public final b()Landroidx/media3/common/Timeline;
    .locals 4

    iget-object v0, p0, LGY0;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v0, Landroidx/media3/common/Timeline;->EMPTY:Landroidx/media3/common/Timeline;

    return-object v0

    :cond_0
    const/4 v1, 0x0

    move v2, v1

    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v1, v3, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEY0;

    iput v2, v3, LEY0;->d:I

    iget-object v3, v3, LEY0;->a:LnW0;

    iget-object v3, v3, LnW0;->o:LlW0;

    iget-object v3, v3, LLc0;->a:Landroidx/media3/common/Timeline;

    invoke-virtual {v3}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v3

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    new-instance v1, LEp1;

    iget-object v2, p0, LGY0;->j:LWT1;

    invoke-direct {v1, v0, v2}, LEp1;-><init>(Ljava/util/Collection;LWT1;)V

    return-object v1
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, LGY0;->g:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEY0;

    iget-object v2, v1, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, LGY0;->f:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDY0;

    if-eqz v1, :cond_1

    iget-object v2, v1, LDY0;->a:LtY0;

    iget-object v1, v1, LDY0;->b:LzY0;

    check-cast v2, LAm;

    invoke-virtual {v2, v1}, LAm;->k(LsY0;)V

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final d(LEY0;)V
    .locals 4

    iget-boolean v0, p1, LEY0;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, LEY0;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LGY0;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDY0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDY0;

    iget-object v1, v0, LDY0;->a:LtY0;

    iget-object v2, v0, LDY0;->c:LbA2;

    iget-object v0, v0, LDY0;->b:LzY0;

    move-object v3, v1

    check-cast v3, LAm;

    invoke-virtual {v3, v0}, LAm;->r(LsY0;)V

    check-cast v1, LAm;

    invoke-virtual {v1, v2}, LAm;->u(LxY0;)V

    invoke-virtual {v1, v2}, LAm;->t(LsX;)V

    iget-object v0, p0, LGY0;->g:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final e(LEY0;)V
    .locals 5

    iget-object v0, p1, LEY0;->a:LnW0;

    new-instance v1, LzY0;

    invoke-direct {v1, p0}, LzY0;-><init>(LGY0;)V

    new-instance v2, LbA2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, p0, p1}, LbA2;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, LDY0;

    invoke-direct {v3, v0, v1, v2}, LDY0;-><init>(LtY0;LzY0;LbA2;)V

    iget-object v4, p0, LGY0;->f:Ljava/util/HashMap;

    invoke-virtual {v4, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentOrMainLooper()Landroid/os/Handler;

    move-result-object p1

    invoke-virtual {v0, p1, v2}, LAm;->j(Landroid/os/Handler;LxY0;)V

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentOrMainLooper()Landroid/os/Handler;

    move-result-object p1

    invoke-virtual {v0, p1, v2}, LAm;->i(Landroid/os/Handler;LsX;)V

    iget-object p1, p0, LGY0;->l:Lud2;

    iget-object v2, p0, LGY0;->a:Lup1;

    invoke-virtual {v0, v1, p1, v2}, LAm;->o(LsY0;Lud2;Lup1;)V

    return-void
.end method

.method public final f(LmY0;)V
    .locals 3

    iget-object v0, p0, LGY0;->c:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEY0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEY0;

    iget-object v2, v1, LEY0;->a:LnW0;

    invoke-virtual {v2, p1}, LnW0;->h(LmY0;)V

    iget-object v2, v1, LEY0;->c:Ljava/util/ArrayList;

    check-cast p1, LkW0;

    iget-object p1, p1, LkW0;->a:LrY0;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/IdentityHashMap;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, LGY0;->c()V

    :cond_0
    invoke-virtual {p0, v1}, LGY0;->d(LEY0;)V

    return-void
.end method

.method public final g(II)V
    .locals 7

    const/4 v0, 0x1

    sub-int/2addr p2, v0

    :goto_0
    if-lt p2, p1, :cond_2

    iget-object v1, p0, LGY0;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEY0;

    iget-object v3, p0, LGY0;->d:Ljava/util/HashMap;

    iget-object v4, v2, LEY0;->b:Ljava/lang/Object;

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v2, LEY0;->a:LnW0;

    iget-object v3, v3, LnW0;->o:LlW0;

    iget-object v3, v3, LLc0;->a:Landroidx/media3/common/Timeline;

    invoke-virtual {v3}, Landroidx/media3/common/Timeline;->getWindowCount()I

    move-result v3

    neg-int v3, v3

    move v4, p2

    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v4, v5, :cond_0

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEY0;

    iget v6, v5, LEY0;->d:I

    add-int/2addr v6, v3

    iput v6, v5, LEY0;->d:I

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_0
    iput-boolean v0, v2, LEY0;->e:Z

    iget-boolean v1, p0, LGY0;->k:Z

    if-eqz v1, :cond_1

    invoke-virtual {p0, v2}, LGY0;->d(LEY0;)V

    :cond_1
    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_2
    return-void
.end method
