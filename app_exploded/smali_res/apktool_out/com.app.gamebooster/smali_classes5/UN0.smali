.class public final LUN0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGN0;
.implements LWN0;


# instance fields
.field public final a:Ljava/util/HashSet;

.field public final b:LHN0;


# direct methods
.method public constructor <init>(LHN0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LUN0;->a:Ljava/util/HashSet;

    iput-object p1, p0, LUN0;->b:LHN0;

    invoke-virtual {p1, p0}, LHN0;->a(LWN0;)V

    return-void
.end method


# virtual methods
.method public final i(LVN0;)V
    .locals 2

    iget-object v0, p0, LUN0;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LUN0;->b:LHN0;

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->a:LFN0;

    if-ne v0, v1, :cond_0

    invoke-interface {p1}, LVN0;->onDestroy()V

    return-void

    :cond_0
    sget-object v1, LFN0;->d:LFN0;

    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_1

    invoke-interface {p1}, LVN0;->onStart()V

    return-void

    :cond_1
    invoke-interface {p1}, LVN0;->onStop()V

    return-void
.end method

.method public final n(LVN0;)V
    .locals 1

    iget-object v0, p0, LUN0;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public onDestroy(LXN0;)V
    .locals 2
    .annotation runtime Lee1;
        value = .enum LEN0;->ON_DESTROY:LEN0;
    .end annotation

    iget-object v0, p0, LUN0;->a:Ljava/util/HashSet;

    invoke-static {v0}, Lfl2;->e(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LVN0;

    invoke-interface {v1}, LVN0;->onDestroy()V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    return-void
.end method

.method public onStart(LXN0;)V
    .locals 1
    .annotation runtime Lee1;
        value = .enum LEN0;->ON_START:LEN0;
    .end annotation

    iget-object p1, p0, LUN0;->a:Ljava/util/HashSet;

    invoke-static {p1}, Lfl2;->e(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVN0;

    invoke-interface {v0}, LVN0;->onStart()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public onStop(LXN0;)V
    .locals 1
    .annotation runtime Lee1;
        value = .enum LEN0;->ON_STOP:LEN0;
    .end annotation

    iget-object p1, p0, LUN0;->a:Ljava/util/HashSet;

    invoke-static {p1}, Lfl2;->e(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVN0;

    invoke-interface {v0}, LVN0;->onStop()V

    goto :goto_0

    :cond_0
    return-void
.end method
