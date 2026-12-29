.class public final Lio/sentry/g3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/p0;


# instance fields
.field public final a:Lio/sentry/b2;

.field public b:Lio/sentry/b2;

.field public final c:Lio/sentry/h3;

.field public final d:Lio/sentry/d3;

.field public e:Ljava/lang/Exception;

.field public final f:Lio/sentry/h0;

.field public g:Z

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Lio/sentry/k3;

.field public j:Lio/sentry/i3;

.field public final k:Ljava/util/concurrent/ConcurrentHashMap;

.field public final l:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Lio/sentry/d3;Lio/sentry/L1;Lio/sentry/h3;Lio/sentry/k3;Lcl2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lio/sentry/g3;->g:Z

    .line 3
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/g3;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    new-instance v0, Lio/sentry/util/a;

    .line 8
    iput-object p3, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    .line 9
    iget-object v0, p4, Lio/sentry/k3;->d:Ljava/lang/String;

    .line 10
    iput-object v0, p3, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 11
    iput-object p1, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    .line 12
    const-string p1, "Scopes are required"

    invoke-static {p2, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    .line 13
    iput-object p4, p0, Lio/sentry/g3;->i:Lio/sentry/k3;

    .line 14
    iput-object p5, p0, Lio/sentry/g3;->j:Lio/sentry/i3;

    .line 15
    iget-object p1, p4, Lio/sentry/k3;->a:Lio/sentry/b2;

    if-eqz p1, :cond_0

    .line 16
    iput-object p1, p0, Lio/sentry/g3;->a:Lio/sentry/b2;

    return-void

    .line 17
    :cond_0
    invoke-virtual {p2}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/g3;->a:Lio/sentry/b2;

    return-void
.end method

.method public constructor <init>(Lio/sentry/p3;Lio/sentry/d3;Lio/sentry/L1;Lio/sentry/q3;)V
    .locals 2

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lio/sentry/g3;->g:Z

    .line 20
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/g3;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 24
    new-instance v0, Lio/sentry/util/a;

    .line 25
    iput-object p1, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    .line 26
    iget-object v0, p4, Lio/sentry/k3;->d:Ljava/lang/String;

    .line 27
    iput-object v0, p1, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 28
    iput-object p2, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    .line 29
    iput-object p3, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    const/4 p1, 0x0

    .line 30
    iput-object p1, p0, Lio/sentry/g3;->j:Lio/sentry/i3;

    .line 31
    iget-object p1, p4, Lio/sentry/k3;->a:Lio/sentry/b2;

    if-eqz p1, :cond_0

    .line 32
    iput-object p1, p0, Lio/sentry/g3;->a:Lio/sentry/b2;

    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p3}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/g3;->a:Lio/sentry/b2;

    .line 34
    :goto_0
    iput-object p4, p0, Lio/sentry/g3;->i:Lio/sentry/k3;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/l3;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iput-object p1, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    return-void
.end method

.method public final b()Lio/sentry/a3;
    .locals 4

    new-instance v0, Lio/sentry/a3;

    iget-object v1, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v2, v1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    iget-object v3, v1, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v1, v1, Lio/sentry/h3;->d:LO02;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget-object v1, v1, LO02;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    :goto_0
    invoke-direct {v0, v2, v3, v1}, Lio/sentry/a3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method public final c(Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;)Lio/sentry/p0;
    .locals 6

    new-instance v5, Lio/sentry/k3;

    invoke-direct {v5}, Lio/sentry/k3;-><init>()V

    const-string v1, "activity.load"

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-virtual/range {v0 .. v5}, Lio/sentry/g3;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    invoke-virtual {p0, v0}, Lio/sentry/g3;->l(Lio/sentry/l3;)V

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iput-object p1, v0, Lio/sentry/h3;->f:Ljava/lang/String;

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->n:Lio/sentry/internal/debugmeta/c;

    invoke-virtual {v0, p1, p2}, Lio/sentry/internal/debugmeta/c;->p(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final getStatus()Lio/sentry/l3;
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v0, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    return-object v0
.end method

.method public final h(Ljava/lang/Exception;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/g3;->e:Ljava/lang/Exception;

    return-void
.end method

.method public final i(Ljava/lang/String;)Lio/sentry/p0;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/sentry/g3;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final isFinished()Z
    .locals 1

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    return v0
.end method

.method public final k(Ljava/lang/Number;Ljava/lang/String;)V
    .locals 2

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    invoke-interface {p1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "The span is already finished. Measurement %s cannot be set"

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v0, Lio/sentry/protocol/n;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p2, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    iget-object v1, v0, Lio/sentry/d3;->b:Lio/sentry/g3;

    if-eq v1, p0, :cond_1

    iget-object v1, v1, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p2}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0, p1, p2}, Lio/sentry/d3;->k(Ljava/lang/Number;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public final l(Lio/sentry/l3;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lio/sentry/g3;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    return-void
.end method

.method public final m(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    if-nez p1, :cond_0

    invoke-virtual {v0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    invoke-virtual {v0, p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;
    .locals 10

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    if-eqz v0, :cond_0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1

    :cond_0
    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v4, v0, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v0, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    iget-object v1, v0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    move-object v2, v1

    new-instance v1, Lio/sentry/h3;

    move-object v3, v2

    iget-object v2, v3, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    move-object v5, v3

    new-instance v3, Lio/sentry/j3;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v7, v5, Lio/sentry/h3;->d:LO02;

    const/4 v8, 0x0

    const-string v9, "manual"

    const/4 v6, 0x0

    move-object v5, p1

    invoke-direct/range {v1 .. v9}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;LO02;Lio/sentry/l3;Ljava/lang/String;)V

    iput-object p2, v1, Lio/sentry/h3;->f:Ljava/lang/String;

    iput-object p4, v1, Lio/sentry/h3;->l:Lio/sentry/w0;

    iput-object p3, p5, Lio/sentry/k3;->a:Lio/sentry/b2;

    invoke-virtual {v0, v1, p5}, Lio/sentry/d3;->A(Lio/sentry/h3;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V
    .locals 2

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    if-eqz v0, :cond_0

    iget-object p2, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    invoke-interface {p2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p2

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v0, "The span is already finished. Measurement %s cannot be set"

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p2, p3, v0, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance v0, Lio/sentry/protocol/n;

    invoke-interface {p3}, Lio/sentry/Q0;->apiName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p2, v1}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    iget-object v1, v0, Lio/sentry/d3;->b:Lio/sentry/g3;

    if-eq v1, p0, :cond_1

    iget-object v1, v1, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/d3;->s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V

    :cond_1
    return-void
.end method

.method public final t()Lio/sentry/h3;
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    return-object v0
.end method

.method public final u()Lio/sentry/b2;
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->b:Lio/sentry/b2;

    return-object v0
.end method

.method public final v(Lio/sentry/l3;Lio/sentry/b2;)V
    .locals 10

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    if-nez v0, :cond_e

    iget-object v0, p0, Lio/sentry/g3;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iput-object p1, v0, Lio/sentry/h3;->g:Lio/sentry/l3;

    iget-object p1, v0, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v0, p0, Lio/sentry/g3;->f:Lio/sentry/h0;

    if-nez p2, :cond_1

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p2

    invoke-virtual {p2}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p2

    invoke-interface {p2}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p2

    :cond_1
    iput-object p2, p0, Lio/sentry/g3;->b:Lio/sentry/b2;

    iget-object p2, p0, Lio/sentry/g3;->i:Lio/sentry/k3;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v1, p2, Lio/sentry/k3;->c:Z

    iget-object v3, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    if-eqz v1, :cond_b

    iget-object v1, v3, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v4, v3, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v1, v1, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {v1, p1}, Lio/sentry/j3;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/g3;

    iget-object v6, v5, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v6, v6, Lio/sentry/h3;->c:Lio/sentry/j3;

    if-eqz v6, :cond_3

    invoke-virtual {v6, p1}, Lio/sentry/j3;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    move-object v4, v1

    :goto_1
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x0

    move-object v4, v1

    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const-wide/16 v6, 0x0

    if-eqz v5, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/g3;

    if-eqz v1, :cond_6

    iget-object v8, v5, Lio/sentry/g3;->a:Lio/sentry/b2;

    invoke-virtual {v8, v1}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v8

    cmp-long v8, v8, v6

    if-gez v8, :cond_7

    :cond_6
    iget-object v1, v5, Lio/sentry/g3;->a:Lio/sentry/b2;

    :cond_7
    if-eqz v4, :cond_8

    iget-object v8, v5, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-eqz v8, :cond_5

    invoke-virtual {v8, v4}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v8

    cmp-long v6, v8, v6

    if-lez v6, :cond_5

    :cond_8
    iget-object v4, v5, Lio/sentry/g3;->b:Lio/sentry/b2;

    goto :goto_2

    :cond_9
    iget-boolean p1, p2, Lio/sentry/k3;->c:Z

    if-eqz p1, :cond_b

    if-eqz v4, :cond_b

    iget-object p1, p0, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-eqz p1, :cond_a

    invoke-virtual {p1, v4}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide p1

    cmp-long p1, p1, v6

    if-lez p1, :cond_b

    :cond_a
    iget-object p1, p0, Lio/sentry/g3;->b:Lio/sentry/b2;

    if-eqz p1, :cond_b

    iput-object v4, p0, Lio/sentry/g3;->b:Lio/sentry/b2;

    :cond_b
    iget-object p1, p0, Lio/sentry/g3;->e:Ljava/lang/Exception;

    if-eqz p1, :cond_c

    iget-object p2, v3, Lio/sentry/d3;->e:Ljava/lang/String;

    invoke-interface {v0, p1, p0, p2}, Lio/sentry/h0;->o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V

    :cond_c
    iget-object p1, p0, Lio/sentry/g3;->j:Lio/sentry/i3;

    if-eqz p1, :cond_d

    invoke-interface {p1, p0}, Lio/sentry/i3;->c(Lio/sentry/g3;)V

    :cond_d
    iput-boolean v2, p0, Lio/sentry/g3;->g:Z

    :cond_e
    :goto_3
    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;
    .locals 11

    iget-boolean v0, p0, Lio/sentry/g3;->g:Z

    if-eqz v0, :cond_0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1

    :cond_0
    iget-object v0, p0, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object v4, v0, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v0, p0, Lio/sentry/g3;->d:Lio/sentry/d3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v10, Lio/sentry/k3;

    invoke-direct {v10}, Lio/sentry/k3;-><init>()V

    iget-object v1, v0, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object v1, v1, Lio/sentry/g3;->c:Lio/sentry/h3;

    move-object v2, v1

    new-instance v1, Lio/sentry/h3;

    move-object v3, v2

    iget-object v2, v3, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    move-object v5, v3

    new-instance v3, Lio/sentry/j3;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v7, v5, Lio/sentry/h3;->d:LO02;

    const/4 v8, 0x0

    const-string v9, "manual"

    const/4 v6, 0x0

    move-object v5, p1

    invoke-direct/range {v1 .. v9}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;LO02;Lio/sentry/l3;Ljava/lang/String;)V

    iput-object p2, v1, Lio/sentry/h3;->f:Ljava/lang/String;

    sget-object p1, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    iput-object p1, v1, Lio/sentry/h3;->l:Lio/sentry/w0;

    invoke-virtual {v0, v1, v10}, Lio/sentry/d3;->A(Lio/sentry/h3;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object p1

    return-object p1
.end method

.method public final x()Lio/sentry/b2;
    .locals 1

    iget-object v0, p0, Lio/sentry/g3;->a:Lio/sentry/b2;

    return-object v0
.end method
