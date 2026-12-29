.class public final LZN0;
.super LHN0;
.source "SourceFile"


# instance fields
.field public final b:Z

.field public c:LQ50;

.field public d:LFN0;

.field public final e:Ljava/lang/ref/WeakReference;

.field public f:I

.field public g:Z

.field public h:Z

.field public final i:Ljava/util/ArrayList;

.field public final j:Lg02;


# direct methods
.method public constructor <init>(LXN0;Z)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LxZ1;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LxZ1;-><init>(I)V

    iput-object v0, p0, LHN0;->a:LxZ1;

    iput-boolean p2, p0, LZN0;->b:Z

    new-instance p2, LQ50;

    invoke-direct {p2}, LQ50;-><init>()V

    iput-object p2, p0, LZN0;->c:LQ50;

    sget-object p2, LFN0;->b:LFN0;

    iput-object p2, p0, LZN0;->d:LFN0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LZN0;->i:Ljava/util/ArrayList;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LZN0;->e:Ljava/lang/ref/WeakReference;

    invoke-static {p2}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, LZN0;->j:Lg02;

    return-void
.end method


# virtual methods
.method public final a(LWN0;)V
    .locals 9

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "addObserver"

    invoke-virtual {p0, v0}, LZN0;->d(Ljava/lang/String;)V

    iget-object v0, p0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->a:LFN0;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LFN0;->b:LFN0;

    :goto_0
    new-instance v0, LYN0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v2, LhO0;->a:Ljava/util/HashMap;

    instance-of v2, p1, LPN0;

    instance-of v3, p1, Landroidx/lifecycle/DefaultLifecycleObserver;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v2, :cond_1

    if-eqz v3, :cond_1

    new-instance v2, LTO;

    move-object v3, p1

    check-cast v3, Landroidx/lifecycle/DefaultLifecycleObserver;

    move-object v8, p1

    check-cast v8, LPN0;

    invoke-direct {v2, v3, v8}, LTO;-><init>(Landroidx/lifecycle/DefaultLifecycleObserver;LPN0;)V

    goto :goto_1

    :cond_1
    if-eqz v3, :cond_2

    new-instance v2, LTO;

    move-object v3, p1

    check-cast v3, Landroidx/lifecycle/DefaultLifecycleObserver;

    invoke-direct {v2, v3, v5}, LTO;-><init>(Landroidx/lifecycle/DefaultLifecycleObserver;LPN0;)V

    goto :goto_1

    :cond_2
    if-eqz v2, :cond_3

    move-object v2, p1

    check-cast v2, LPN0;

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, LhO0;->b(Ljava/lang/Class;)I

    move-result v3

    if-ne v3, v4, :cond_6

    sget-object v3, LhO0;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-eq v3, v7, :cond_5

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    new-array v8, v3, [LAf0;

    if-gtz v3, :cond_4

    new-instance v2, LgE1;

    invoke-direct {v2, v8, v4}, LgE1;-><init>(Ljava/lang/Object;I)V

    goto :goto_1

    :cond_4
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Constructor;

    invoke-static {v0, p1}, LhO0;->a(Ljava/lang/reflect/Constructor;LWN0;)V

    throw v5

    :cond_5
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Constructor;

    invoke-static {v0, p1}, LhO0;->a(Ljava/lang/reflect/Constructor;LWN0;)V

    throw v5

    :cond_6
    new-instance v2, LTO;

    invoke-direct {v2, p1}, LTO;-><init>(LWN0;)V

    :goto_1
    iput-object v2, v0, LYN0;->b:LPN0;

    iput-object v1, v0, LYN0;->a:LFN0;

    iget-object v1, p0, LZN0;->c:LQ50;

    invoke-virtual {v1, p1}, LQ50;->a(Ljava/lang/Object;)LcL1;

    move-result-object v2

    if-eqz v2, :cond_7

    iget-object v1, v2, LcL1;->b:Ljava/lang/Object;

    goto :goto_3

    :cond_7
    iget-object v2, v1, LQ50;->e:Ljava/util/HashMap;

    new-instance v3, LcL1;

    invoke-direct {v3, p1, v0}, LcL1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget v8, v1, LfL1;->d:I

    add-int/2addr v8, v7

    iput v8, v1, LfL1;->d:I

    iget-object v8, v1, LfL1;->b:LcL1;

    if-nez v8, :cond_8

    iput-object v3, v1, LfL1;->a:LcL1;

    iput-object v3, v1, LfL1;->b:LcL1;

    goto :goto_2

    :cond_8
    iput-object v3, v8, LcL1;->c:LcL1;

    iput-object v8, v3, LcL1;->d:LcL1;

    iput-object v3, v1, LfL1;->b:LcL1;

    :goto_2
    invoke-virtual {v2, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v5

    :goto_3
    check-cast v1, LYN0;

    if-eqz v1, :cond_9

    goto :goto_4

    :cond_9
    iget-object v1, p0, LZN0;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXN0;

    if-nez v1, :cond_a

    :goto_4
    return-void

    :cond_a
    iget v2, p0, LZN0;->f:I

    if-nez v2, :cond_b

    iget-boolean v2, p0, LZN0;->g:Z

    if-eqz v2, :cond_c

    :cond_b
    move v6, v7

    :cond_c
    invoke-virtual {p0, p1}, LZN0;->c(LWN0;)LFN0;

    move-result-object v2

    iget v3, p0, LZN0;->f:I

    add-int/2addr v3, v7

    iput v3, p0, LZN0;->f:I

    :goto_5
    iget-object v3, v0, LYN0;->a:LFN0;

    invoke-virtual {v3, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-gez v2, :cond_11

    iget-object v2, p0, LZN0;->c:LQ50;

    iget-object v2, v2, LQ50;->e:Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    iget-object v2, v0, LYN0;->a:LFN0;

    iget-object v3, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v2, LEN0;->Companion:LCN0;

    iget-object v8, v0, LYN0;->a:LFN0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "state"

    invoke-static {v8, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eq v2, v7, :cond_f

    if-eq v2, v4, :cond_e

    const/4 v8, 0x3

    if-eq v2, v8, :cond_d

    move-object v2, v5

    goto :goto_6

    :cond_d
    sget-object v2, LEN0;->ON_RESUME:LEN0;

    goto :goto_6

    :cond_e
    sget-object v2, LEN0;->ON_START:LEN0;

    goto :goto_6

    :cond_f
    sget-object v2, LEN0;->ON_CREATE:LEN0;

    :goto_6
    if-eqz v2, :cond_10

    invoke-virtual {v0, v1, v2}, LYN0;->a(LXN0;LEN0;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    sub-int/2addr v2, v7

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    invoke-virtual {p0, p1}, LZN0;->c(LWN0;)LFN0;

    move-result-object v2

    goto :goto_5

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "no event up from "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LYN0;->a:LFN0;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    if-nez v6, :cond_12

    invoke-virtual {p0}, LZN0;->h()V

    :cond_12
    iget p1, p0, LZN0;->f:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, LZN0;->f:I

    return-void
.end method

.method public final b(LWN0;)V
    .locals 1

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "removeObserver"

    invoke-virtual {p0, v0}, LZN0;->d(Ljava/lang/String;)V

    iget-object v0, p0, LZN0;->c:LQ50;

    invoke-virtual {v0, p1}, LQ50;->b(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final c(LWN0;)LFN0;
    .locals 3

    iget-object v0, p0, LZN0;->c:LQ50;

    iget-object v0, v0, LQ50;->e:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LcL1;

    iget-object p1, p1, LcL1;->d:LcL1;

    goto :goto_0

    :cond_0
    move-object p1, v2

    :goto_0
    if-eqz p1, :cond_1

    iget-object p1, p1, LcL1;->b:Ljava/lang/Object;

    check-cast p1, LYN0;

    iget-object p1, p1, LYN0;->a:LFN0;

    goto :goto_1

    :cond_1
    move-object p1, v2

    :goto_1
    iget-object v0, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LFN0;

    :cond_2
    iget-object v0, p0, LZN0;->d:LFN0;

    const-string v1, "state1"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_3

    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-gez v1, :cond_3

    goto :goto_2

    :cond_3
    move-object p1, v0

    :goto_2
    if-eqz v2, :cond_4

    invoke-virtual {v2, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-gez v0, :cond_4

    return-object v2

    :cond_4
    return-object p1
.end method

.method public final d(Ljava/lang/String;)V
    .locals 2

    iget-boolean v0, p0, LZN0;->b:Z

    if-eqz v0, :cond_1

    invoke-static {}, LFh;->e0()LFh;

    move-result-object v0

    iget-object v0, v0, LFh;->p:LTP;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    const-string v0, "Method "

    const-string v1, " must be called on the main thread"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method

.method public final e(LEN0;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handleLifecycleEvent"

    invoke-virtual {p0, v0}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {p1}, LEN0;->a()LFN0;

    move-result-object p1

    invoke-virtual {p0, p1}, LZN0;->f(LFN0;)V

    return-void
.end method

.method public final f(LFN0;)V
    .locals 5

    iget-object v0, p0, LZN0;->d:LFN0;

    if-ne v0, p1, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v0, p0, LZN0;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXN0;

    iget-object v1, p0, LZN0;->d:LFN0;

    const-string v2, "current"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LFN0;->b:LFN0;

    if-ne v1, v2, :cond_2

    sget-object v2, LFN0;->a:LFN0;

    if-eq p1, v2, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "State must be at least \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, LFN0;->c:LFN0;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "\' to be moved to \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' in component "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    :goto_0
    sget-object v2, LFN0;->a:LFN0;

    if-ne v1, v2, :cond_4

    if-ne v1, p1, :cond_3

    goto :goto_1

    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "State is \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\' and cannot be moved to `"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "` in component "

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    :goto_1
    iput-object p1, p0, LZN0;->d:LFN0;

    iget-boolean p1, p0, LZN0;->g:Z

    const/4 v0, 0x1

    if-nez p1, :cond_7

    iget p1, p0, LZN0;->f:I

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    iput-boolean v0, p0, LZN0;->g:Z

    invoke-virtual {p0}, LZN0;->h()V

    const/4 p1, 0x0

    iput-boolean p1, p0, LZN0;->g:Z

    iget-object p1, p0, LZN0;->d:LFN0;

    if-ne p1, v2, :cond_6

    new-instance p1, LQ50;

    invoke-direct {p1}, LQ50;-><init>()V

    iput-object p1, p0, LZN0;->c:LQ50;

    :cond_6
    :goto_2
    return-void

    :cond_7
    :goto_3
    iput-boolean v0, p0, LZN0;->h:Z

    return-void
.end method

.method public final g(LFN0;)V
    .locals 1

    const-string v0, "setCurrentState"

    invoke-virtual {p0, v0}, LZN0;->d(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LZN0;->f(LFN0;)V

    return-void
.end method

.method public final h()V
    .locals 12

    iget-object v0, p0, LZN0;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXN0;

    if-eqz v0, :cond_e

    :cond_0
    iget-object v1, p0, LZN0;->c:LQ50;

    iget v2, v1, LfL1;->d:I

    const/4 v3, 0x0

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v1, LfL1;->a:LcL1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v1, LcL1;->b:Ljava/lang/Object;

    check-cast v1, LYN0;

    iget-object v1, v1, LYN0;->a:LFN0;

    iget-object v2, p0, LZN0;->c:LQ50;

    iget-object v2, v2, LfL1;->b:LcL1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, LcL1;->b:Ljava/lang/Object;

    check-cast v2, LYN0;

    iget-object v2, v2, LYN0;->a:LFN0;

    if-ne v1, v2, :cond_2

    iget-object v1, p0, LZN0;->d:LFN0;

    if-ne v1, v2, :cond_2

    :goto_0
    iput-boolean v3, p0, LZN0;->h:Z

    iget-object v0, p0, LZN0;->j:Lg02;

    iget-object v1, p0, LZN0;->d:LFN0;

    invoke-virtual {v0, v1}, Lg02;->j(Ljava/lang/Object;)V

    return-void

    :cond_2
    iput-boolean v3, p0, LZN0;->h:Z

    iget-object v1, p0, LZN0;->d:LFN0;

    iget-object v2, p0, LZN0;->c:LQ50;

    iget-object v2, v2, LfL1;->a:LcL1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v2, LcL1;->b:Ljava/lang/Object;

    check-cast v2, LYN0;

    iget-object v2, v2, LYN0;->a:LFN0;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x2

    const-string v5, "state"

    const/4 v6, 0x1

    if-gez v1, :cond_8

    iget-object v1, p0, LZN0;->c:LQ50;

    new-instance v7, LbL1;

    iget-object v8, v1, LfL1;->b:LcL1;

    iget-object v9, v1, LfL1;->a:LcL1;

    const/4 v10, 0x1

    invoke-direct {v7, v8, v9, v10}, LbL1;-><init>(LcL1;LcL1;I)V

    iget-object v1, v1, LfL1;->c:Ljava/util/WeakHashMap;

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v7, v8}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {v7}, LbL1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-boolean v1, p0, LZN0;->h:Z

    if-nez v1, :cond_8

    invoke-virtual {v7}, LbL1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LWN0;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYN0;

    :goto_1
    iget-object v9, v1, LYN0;->a:LFN0;

    iget-object v10, p0, LZN0;->d:LFN0;

    invoke-virtual {v9, v10}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v9

    if-lez v9, :cond_3

    iget-boolean v9, p0, LZN0;->h:Z

    if-nez v9, :cond_3

    iget-object v9, p0, LZN0;->c:LQ50;

    iget-object v9, v9, LQ50;->e:Ljava/util/HashMap;

    invoke-virtual {v9, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    sget-object v9, LEN0;->Companion:LCN0;

    iget-object v10, v1, LYN0;->a:LFN0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    if-eq v9, v4, :cond_6

    if-eq v9, v3, :cond_5

    const/4 v10, 0x4

    if-eq v9, v10, :cond_4

    move-object v9, v2

    goto :goto_2

    :cond_4
    sget-object v9, LEN0;->ON_PAUSE:LEN0;

    goto :goto_2

    :cond_5
    sget-object v9, LEN0;->ON_STOP:LEN0;

    goto :goto_2

    :cond_6
    sget-object v9, LEN0;->ON_DESTROY:LEN0;

    :goto_2
    if-eqz v9, :cond_7

    invoke-virtual {v9}, LEN0;->a()LFN0;

    move-result-object v10

    iget-object v11, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1, v0, v9}, LYN0;->a(LXN0;LEN0;)V

    iget-object v9, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v10

    sub-int/2addr v10, v6

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "no event down from "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LYN0;->a:LFN0;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    iget-object v1, p0, LZN0;->c:LQ50;

    iget-object v1, v1, LfL1;->b:LcL1;

    iget-boolean v7, p0, LZN0;->h:Z

    if-nez v7, :cond_0

    if-eqz v1, :cond_0

    iget-object v7, p0, LZN0;->d:LFN0;

    iget-object v1, v1, LcL1;->b:Ljava/lang/Object;

    check-cast v1, LYN0;

    iget-object v1, v1, LYN0;->a:LFN0;

    invoke-virtual {v7, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-lez v1, :cond_0

    iget-object v1, p0, LZN0;->c:LQ50;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LdL1;

    invoke-direct {v7, v1}, LdL1;-><init>(LfL1;)V

    iget-object v1, v1, LfL1;->c:Ljava/util/WeakHashMap;

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v7, v8}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    invoke-virtual {v7}, LdL1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v1, p0, LZN0;->h:Z

    if-nez v1, :cond_0

    invoke-virtual {v7}, LdL1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LWN0;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYN0;

    :goto_3
    iget-object v9, v1, LYN0;->a:LFN0;

    iget-object v10, p0, LZN0;->d:LFN0;

    invoke-virtual {v9, v10}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v9

    if-gez v9, :cond_9

    iget-boolean v9, p0, LZN0;->h:Z

    if-nez v9, :cond_9

    iget-object v9, p0, LZN0;->c:LQ50;

    iget-object v9, v9, LQ50;->e:Ljava/util/HashMap;

    invoke-virtual {v9, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_9

    iget-object v9, v1, LYN0;->a:LFN0;

    iget-object v10, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v9, LEN0;->Companion:LCN0;

    iget-object v10, v1, LYN0;->a:LFN0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    if-eq v9, v6, :cond_c

    if-eq v9, v4, :cond_b

    if-eq v9, v3, :cond_a

    move-object v9, v2

    goto :goto_4

    :cond_a
    sget-object v9, LEN0;->ON_RESUME:LEN0;

    goto :goto_4

    :cond_b
    sget-object v9, LEN0;->ON_START:LEN0;

    goto :goto_4

    :cond_c
    sget-object v9, LEN0;->ON_CREATE:LEN0;

    :goto_4
    if-eqz v9, :cond_d

    invoke-virtual {v1, v0, v9}, LYN0;->a(LXN0;LEN0;)V

    iget-object v9, p0, LZN0;->i:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v10

    sub-int/2addr v10, v6

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_3

    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "no event up from "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LYN0;->a:LFN0;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
