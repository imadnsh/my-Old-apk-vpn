.class public final Lio/sentry/l;
.super Lio/sentry/protocol/e;
.source "SourceFile"


# instance fields
.field public final c:Lio/sentry/protocol/e;

.field public final d:Lio/sentry/protocol/e;

.field public final e:Lio/sentry/protocol/e;

.field public final f:Lio/sentry/K1;


# direct methods
.method public constructor <init>(Lio/sentry/protocol/e;Lio/sentry/protocol/e;Lio/sentry/protocol/e;Lio/sentry/K1;)V
    .locals 0

    invoke-direct {p0}, Lio/sentry/protocol/e;-><init>()V

    iput-object p1, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    iput-object p2, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    iput-object p3, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    iput-object p4, p0, Lio/sentry/l;->f:Lio/sentry/K1;

    return-void
.end method


# virtual methods
.method public final A()Lio/sentry/protocol/e;
    .locals 2

    new-instance v0, Lio/sentry/protocol/e;

    invoke-direct {v0}, Lio/sentry/protocol/e;-><init>()V

    iget-object v1, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0, v1}, Lio/sentry/protocol/e;->m(Lio/sentry/protocol/e;)V

    iget-object v1, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0, v1}, Lio/sentry/protocol/e;->m(Lio/sentry/protocol/e;)V

    iget-object v1, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0, v1}, Lio/sentry/protocol/e;->m(Lio/sentry/protocol/e;)V

    return-object v0
.end method

.method public final a()V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/protocol/e;->a()V

    return-void
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->A()Lio/sentry/protocol/e;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e()Lio/sentry/protocol/a;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v0

    return-object v0
.end method

.method public final f()Lio/sentry/protocol/h;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->f()Lio/sentry/protocol/h;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->f()Lio/sentry/protocol/h;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->f()Lio/sentry/protocol/h;

    move-result-object v0

    return-object v0
.end method

.method public final g()Lio/sentry/protocol/j;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->g()Lio/sentry/protocol/j;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->g()Lio/sentry/protocol/j;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->g()Lio/sentry/protocol/j;

    move-result-object v0

    return-object v0
.end method

.method public final h()Lio/sentry/protocol/q;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->h()Lio/sentry/protocol/q;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->h()Lio/sentry/protocol/q;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->h()Lio/sentry/protocol/q;

    move-result-object v0

    return-object v0
.end method

.method public final i()Lio/sentry/protocol/y;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->i()Lio/sentry/protocol/y;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->i()Lio/sentry/protocol/y;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->i()Lio/sentry/protocol/y;

    move-result-object v0

    return-object v0
.end method

.method public final j()Lio/sentry/h3;
    .locals 1

    iget-object v0, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->j()Lio/sentry/h3;

    move-result-object v0

    return-object v0
.end method

.method public final k()Ljava/util/Enumeration;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->A()Lio/sentry/protocol/e;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/protocol/e;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keys()Ljava/util/Enumeration;

    move-result-object v0

    return-object v0
.end method

.method public final l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m(Lio/sentry/protocol/e;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final n(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->n(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final o(Lio/sentry/protocol/a;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    return-void
.end method

.method public final p(Lio/sentry/protocol/d;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->p(Lio/sentry/protocol/d;)V

    return-void
.end method

.method public final q(Lio/sentry/protocol/h;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V

    return-void
.end method

.method public final r(Lio/sentry/protocol/j;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final s(Lio/sentry/protocol/m;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->s(Lio/sentry/protocol/m;)V

    return-void
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->A()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/e;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    return-void
.end method

.method public final t(Lio/sentry/protocol/q;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V

    return-void
.end method

.method public final u(Lio/sentry/protocol/s;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->u(Lio/sentry/protocol/s;)V

    return-void
.end method

.method public final v(Lio/sentry/protocol/y;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->v(Lio/sentry/protocol/y;)V

    return-void
.end method

.method public final w(Lio/sentry/protocol/G;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->w(Lio/sentry/protocol/G;)V

    return-void
.end method

.method public final x(Lio/sentry/h3;)V
    .locals 1

    invoke-virtual {p0}, Lio/sentry/l;->z()Lio/sentry/protocol/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    return-void
.end method

.method public final z()Lio/sentry/protocol/e;
    .locals 3

    sget-object v0, Lio/sentry/k;->a:[I

    iget-object v1, p0, Lio/sentry/l;->f:Lio/sentry/K1;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    iget-object v2, p0, Lio/sentry/l;->e:Lio/sentry/protocol/e;

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    return-object v2

    :cond_0
    iget-object v0, p0, Lio/sentry/l;->c:Lio/sentry/protocol/e;

    return-object v0

    :cond_1
    iget-object v0, p0, Lio/sentry/l;->d:Lio/sentry/protocol/e;

    return-object v0

    :cond_2
    return-object v2
.end method
