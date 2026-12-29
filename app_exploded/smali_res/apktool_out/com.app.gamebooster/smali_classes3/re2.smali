.class public final Lre2;
.super LT31;
.source "SourceFile"


# instance fields
.field public final o:LT31;

.field public final p:Z

.field public final q:Z

.field public r:Lkotlin/jvm/functions/Function1;

.field public s:Lkotlin/jvm/functions/Function1;

.field public final t:J


# direct methods
.method public constructor <init>(LT31;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V
    .locals 7

    sget-object v0, LVW1;->a:LNL1;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LT31;->y()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, LVW1;->j:LJh0;

    iget-object v0, v0, LT31;->e:Lkotlin/jvm/functions/Function1;

    :cond_1
    invoke-static {p2, v0, p4}, LVW1;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;

    move-result-object v5

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LT31;->i()Lkotlin/jvm/functions/Function1;

    move-result-object p2

    if-nez p2, :cond_3

    :cond_2
    sget-object p2, LVW1;->j:LJh0;

    iget-object p2, p2, LT31;->f:Lkotlin/jvm/functions/Function1;

    :cond_3
    invoke-static {p3, p2}, LVW1;->l(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;

    move-result-object v6

    const-wide/16 v2, 0x0

    sget-object v4, LTW1;->e:LTW1;

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, LT31;-><init>(JLTW1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    iput-object p1, v1, Lre2;->o:LT31;

    iput-boolean p4, v1, Lre2;->p:Z

    iput-boolean p5, v1, Lre2;->q:Z

    iget-object p1, v1, LT31;->e:Lkotlin/jvm/functions/Function1;

    iput-object p1, v1, Lre2;->r:Lkotlin/jvm/functions/Function1;

    iget-object p1, v1, LT31;->f:Lkotlin/jvm/functions/Function1;

    iput-object p1, v1, Lre2;->s:Lkotlin/jvm/functions/Function1;

    invoke-static {}, LYI;->g()J

    move-result-wide p1

    iput-wide p1, v1, Lre2;->t:J

    return-void
.end method


# virtual methods
.method public final B(LP31;)V
    .locals 0

    invoke-static {}, Lpe0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;
    .locals 8

    iget-object v0, p0, Lre2;->r:Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LVW1;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;

    move-result-object v4

    iget-object p1, p0, Lre2;->s:Lkotlin/jvm/functions/Function1;

    invoke-static {p2, p1}, LVW1;->l(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;

    move-result-object v5

    iget-boolean p1, p0, Lre2;->p:Z

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2, v5}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v3

    new-instance v2, Lre2;

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-direct/range {v2 .. v7}, Lre2;-><init>(LT31;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V

    return-object v2

    :cond_0
    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object p1

    invoke-virtual {p1, v4, v5}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object p1

    return-object p1
.end method

.method public final D()LT31;
    .locals 1

    iget-object v0, p0, Lre2;->o:LT31;

    if-nez v0, :cond_0

    sget-object v0, LVW1;->j:LJh0;

    :cond_0
    return-object v0
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LOW1;->c:Z

    iget-boolean v0, p0, Lre2;->q:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lre2;->o:LT31;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LT31;->c()V

    :cond_0
    return-void
.end method

.method public final d()LTW1;
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->d()LTW1;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, Lre2;->r:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final f()Z
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LT31;->f()Z

    move-result v0

    return v0
.end method

.method public final g()J
    .locals 2

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v0

    return-wide v0
.end method

.method public final h()I
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LT31;->h()I

    move-result v0

    return v0
.end method

.method public final i()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, Lre2;->s:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final k()V
    .locals 1

    invoke-static {}, Lpe0;->c0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final l()V
    .locals 1

    invoke-static {}, Lpe0;->c0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final m()V
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LT31;->m()V

    return-void
.end method

.method public final n(Lp02;)V
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0, p1}, LT31;->n(Lp02;)V

    return-void
.end method

.method public final r(LTW1;)V
    .locals 0

    invoke-static {}, Lpe0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final s(J)V
    .locals 0

    invoke-static {}, Lpe0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final t(I)V
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0, p1}, LT31;->t(I)V

    return-void
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)LOW1;
    .locals 3

    iget-object v0, p0, Lre2;->r:Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LVW1;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;

    move-result-object p1

    iget-boolean v0, p0, Lre2;->p:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LT31;->u(Lkotlin/jvm/functions/Function1;)LOW1;

    move-result-object v0

    invoke-static {v0, p1, v1}, LVW1;->g(LOW1;Lkotlin/jvm/functions/Function1;Z)LOW1;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0, p1}, LT31;->u(Lkotlin/jvm/functions/Function1;)LOW1;

    move-result-object p1

    return-object p1
.end method

.method public final w()LHP;
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LT31;->w()LHP;

    move-result-object v0

    return-object v0
.end method

.method public final x()LP31;
    .locals 1

    invoke-virtual {p0}, Lre2;->D()LT31;

    move-result-object v0

    invoke-virtual {v0}, LT31;->x()LP31;

    move-result-object v0

    return-object v0
.end method

.method public final y()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, Lre2;->r:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method
