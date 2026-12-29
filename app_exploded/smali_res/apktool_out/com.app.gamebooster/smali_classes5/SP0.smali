.class public abstract LSP0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final k:Ljava/lang/Object;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LfL1;

.field public c:I

.field public d:Z

.field public volatile e:Ljava/lang/Object;

.field public volatile f:Ljava/lang/Object;

.field public g:I

.field public h:Z

.field public i:Z

.field public final j:LW3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LSP0;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LSP0;->a:Ljava/lang/Object;

    new-instance v0, LfL1;

    invoke-direct {v0}, LfL1;-><init>()V

    iput-object v0, p0, LSP0;->b:LfL1;

    const/4 v0, 0x0

    iput v0, p0, LSP0;->c:I

    sget-object v0, LSP0;->k:Ljava/lang/Object;

    iput-object v0, p0, LSP0;->f:Ljava/lang/Object;

    new-instance v1, LW3;

    const/16 v2, 0x16

    invoke-direct {v1, p0, v2}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LSP0;->j:LW3;

    iput-object v0, p0, LSP0;->e:Ljava/lang/Object;

    const/4 v0, -0x1

    iput v0, p0, LSP0;->g:I

    return-void
.end method

.method public static a(Ljava/lang/String;)V
    .locals 3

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
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot invoke "

    const-string v2, " on a background thread"

    invoke-static {v1, p0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final b(LRP0;)V
    .locals 2

    iget-boolean v0, p1, LRP0;->b:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LRP0;->d()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LRP0;->a(Z)V

    return-void

    :cond_1
    iget v0, p1, LRP0;->c:I

    iget v1, p0, LSP0;->g:I

    if-lt v0, v1, :cond_2

    :goto_0
    return-void

    :cond_2
    iput v1, p1, LRP0;->c:I

    iget-object p1, p1, LRP0;->a:Lld1;

    iget-object v0, p0, LSP0;->e:Ljava/lang/Object;

    invoke-interface {p1, v0}, Lld1;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public final c(LRP0;)V
    .locals 4

    iget-boolean v0, p0, LSP0;->h:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-boolean v1, p0, LSP0;->i:Z

    return-void

    :cond_0
    iput-boolean v1, p0, LSP0;->h:Z

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LSP0;->i:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0, p1}, LSP0;->b(LRP0;)V

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    iget-object v1, p0, LSP0;->b:LfL1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LdL1;

    invoke-direct {v2, v1}, LdL1;-><init>(LfL1;)V

    iget-object v1, v1, LfL1;->c:Ljava/util/WeakHashMap;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {v2}, LdL1;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v2}, LdL1;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRP0;

    invoke-virtual {p0, v1}, LSP0;->b(LRP0;)V

    iget-boolean v1, p0, LSP0;->i:Z

    if-eqz v1, :cond_3

    :cond_4
    :goto_0
    iget-boolean v1, p0, LSP0;->i:Z

    if-nez v1, :cond_1

    iput-boolean v0, p0, LSP0;->h:Z

    return-void
.end method

.method public final d(LXN0;Lld1;)V
    .locals 3

    const-string v0, "observe"

    invoke-static {v0}, LSP0;->a(Ljava/lang/String;)V

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->a:LFN0;

    if-ne v0, v1, :cond_0

    goto :goto_3

    :cond_0
    new-instance v0, LQP0;

    invoke-direct {v0, p0, p1, p2}, LQP0;-><init>(LSP0;LXN0;Lld1;)V

    iget-object v1, p0, LSP0;->b:LfL1;

    invoke-virtual {v1, p2}, LfL1;->a(Ljava/lang/Object;)LcL1;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object p2, v2, LcL1;->b:Ljava/lang/Object;

    goto :goto_1

    :cond_1
    new-instance v2, LcL1;

    invoke-direct {v2, p2, v0}, LcL1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget p2, v1, LfL1;->d:I

    add-int/lit8 p2, p2, 0x1

    iput p2, v1, LfL1;->d:I

    iget-object p2, v1, LfL1;->b:LcL1;

    if-nez p2, :cond_2

    iput-object v2, v1, LfL1;->a:LcL1;

    iput-object v2, v1, LfL1;->b:LcL1;

    goto :goto_0

    :cond_2
    iput-object v2, p2, LcL1;->c:LcL1;

    iput-object p2, v2, LcL1;->d:LcL1;

    iput-object v2, v1, LfL1;->b:LcL1;

    :goto_0
    const/4 p2, 0x0

    :goto_1
    check-cast p2, LRP0;

    if-eqz p2, :cond_4

    invoke-virtual {p2, p1}, LRP0;->c(LXN0;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot add the same observer with different lifecycles"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_2
    if-eqz p2, :cond_5

    :goto_3
    return-void

    :cond_5
    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, v0}, LHN0;->a(LWN0;)V

    return-void
.end method

.method public final e(Lld1;)V
    .locals 4

    const-string v0, "observeForever"

    invoke-static {v0}, LSP0;->a(Ljava/lang/String;)V

    new-instance v0, LPP0;

    invoke-direct {v0, p0, p1}, LRP0;-><init>(LSP0;Lld1;)V

    iget-object v1, p0, LSP0;->b:LfL1;

    invoke-virtual {v1, p1}, LfL1;->a(Ljava/lang/Object;)LcL1;

    move-result-object v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    iget-object p1, v2, LcL1;->b:Ljava/lang/Object;

    goto :goto_1

    :cond_0
    new-instance v2, LcL1;

    invoke-direct {v2, p1, v0}, LcL1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget p1, v1, LfL1;->d:I

    add-int/2addr p1, v3

    iput p1, v1, LfL1;->d:I

    iget-object p1, v1, LfL1;->b:LcL1;

    if-nez p1, :cond_1

    iput-object v2, v1, LfL1;->a:LcL1;

    iput-object v2, v1, LfL1;->b:LcL1;

    goto :goto_0

    :cond_1
    iput-object v2, p1, LcL1;->c:LcL1;

    iput-object p1, v2, LcL1;->d:LcL1;

    iput-object v2, v1, LfL1;->b:LcL1;

    :goto_0
    const/4 p1, 0x0

    :goto_1
    check-cast p1, LRP0;

    instance-of v1, p1, LQP0;

    if-nez v1, :cond_3

    if-eqz p1, :cond_2

    return-void

    :cond_2
    invoke-virtual {v0, v3}, LRP0;->a(Z)V

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot add the same observer with different lifecycles"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f()V
    .locals 0

    return-void
.end method

.method public g()V
    .locals 0

    return-void
.end method

.method public h(Lld1;)V
    .locals 1

    const-string v0, "removeObserver"

    invoke-static {v0}, LSP0;->a(Ljava/lang/String;)V

    iget-object v0, p0, LSP0;->b:LfL1;

    invoke-virtual {v0, p1}, LfL1;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRP0;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, LRP0;->b()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LRP0;->a(Z)V

    return-void
.end method

.method public abstract i(Ljava/lang/Object;)V
.end method
