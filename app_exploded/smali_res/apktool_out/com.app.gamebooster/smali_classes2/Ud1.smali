.class public final LUd1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Runnable;

.field public final b:LRh;

.field public c:LMd1;

.field public final d:Landroid/window/OnBackInvokedCallback;

.field public e:Landroid/window/OnBackInvokedDispatcher;

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUd1;->a:Ljava/lang/Runnable;

    new-instance p1, LRh;

    invoke-direct {p1}, LRh;-><init>()V

    iput-object p1, p0, LUd1;->b:LRh;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt p1, v0, :cond_1

    const/16 v0, 0x22

    if-lt p1, v0, :cond_0

    new-instance p1, LNd1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LNd1;-><init>(LUd1;I)V

    new-instance v0, LNd1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LNd1;-><init>(LUd1;I)V

    new-instance v1, LOd1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LOd1;-><init>(LUd1;I)V

    new-instance v2, LOd1;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LOd1;-><init>(LUd1;I)V

    sget-object v3, LRd1;->a:LRd1;

    invoke-virtual {v3, p1, v0, v1, v2}, LRd1;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, LOd1;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LOd1;-><init>(LUd1;I)V

    sget-object v0, LPd1;->a:LPd1;

    invoke-virtual {v0, p1}, LPd1;->a(Lte0;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LUd1;->d:Landroid/window/OnBackInvokedCallback;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(LXN0;LMd1;)V
    .locals 9

    const-string v0, "onBackPressedCallback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    move-object v0, p1

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->a:LFN0;

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, LSd1;

    invoke-direct {v0, p0, p1, p2}, LSd1;-><init>(LUd1;LHN0;LMd1;)V

    invoke-virtual {p2, v0}, LMd1;->addCancellable(Lku;)V

    invoke-virtual {p0}, LUd1;->f()V

    new-instance v1, Lp8;

    const/4 v7, 0x0

    const/4 v8, 0x7

    const/4 v2, 0x0

    const-class v4, LUd1;

    const-string v5, "updateEnabledCallbacks"

    const-string v6, "updateEnabledCallbacks()V"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {p2, v1}, LMd1;->setEnabledChangedCallback$activity_release(Lte0;)V

    return-void
.end method

.method public final b(LMd1;)LTd1;
    .locals 9

    const-string v0, "onBackPressedCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUd1;->b:LRh;

    invoke-virtual {v0, p1}, LRh;->addLast(Ljava/lang/Object;)V

    new-instance v0, LTd1;

    invoke-direct {v0, p0, p1}, LTd1;-><init>(LUd1;LMd1;)V

    invoke-virtual {p1, v0}, LMd1;->addCancellable(Lku;)V

    invoke-virtual {p0}, LUd1;->f()V

    new-instance v1, Lp8;

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v2, 0x0

    const-class v4, LUd1;

    const-string v5, "updateEnabledCallbacks"

    const-string v6, "updateEnabledCallbacks()V"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {p1, v1}, LMd1;->setEnabledChangedCallback$activity_release(Lte0;)V

    return-object v0
.end method

.method public final c()V
    .locals 4

    iget-object v0, p0, LUd1;->c:LMd1;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, LUd1;->b:LRh;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {v0, v2}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LMd1;

    invoke-virtual {v3}, LMd1;->isEnabled()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    move-object v0, v2

    check-cast v0, LMd1;

    :cond_2
    iput-object v1, p0, LUd1;->c:LMd1;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LMd1;->handleOnBackCancelled()V

    :cond_3
    return-void
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LUd1;->c:LMd1;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-object v0, p0, LUd1;->b:LRh;

    invoke-virtual {v0}, LRh;->a()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LMd1;

    invoke-virtual {v3}, LMd1;->isEnabled()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    move-object v0, v2

    check-cast v0, LMd1;

    :cond_2
    iput-object v1, p0, LUd1;->c:LMd1;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LMd1;->handleOnBackPressed()V

    return-void

    :cond_3
    iget-object v0, p0, LUd1;->a:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public final e(Z)V
    .locals 5

    iget-object v0, p0, LUd1;->e:Landroid/window/OnBackInvokedDispatcher;

    if-eqz v0, :cond_1

    iget-object v1, p0, LUd1;->d:Landroid/window/OnBackInvokedCallback;

    if-eqz v1, :cond_1

    const/4 v2, 0x0

    sget-object v3, LPd1;->a:LPd1;

    if-eqz p1, :cond_0

    iget-boolean v4, p0, LUd1;->f:Z

    if-nez v4, :cond_0

    invoke-virtual {v3, v0, v2, v1}, LPd1;->b(Ljava/lang/Object;ILjava/lang/Object;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LUd1;->f:Z

    return-void

    :cond_0
    if-nez p1, :cond_1

    iget-boolean p1, p0, LUd1;->f:Z

    if-eqz p1, :cond_1

    invoke-virtual {v3, v0, v1}, LPd1;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-boolean v2, p0, LUd1;->f:Z

    :cond_1
    return-void
.end method

.method public final f()V
    .locals 4

    iget-boolean v0, p0, LUd1;->g:Z

    const/4 v1, 0x0

    iget-object v2, p0, LUd1;->b:LRh;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LMd1;

    invoke-virtual {v3}, LMd1;->isEnabled()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v1, 0x1

    :cond_2
    :goto_0
    iput-boolean v1, p0, LUd1;->g:Z

    if-eq v1, v0, :cond_3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v0, v2, :cond_3

    invoke-virtual {p0, v1}, LUd1;->e(Z)V

    :cond_3
    return-void
.end method
