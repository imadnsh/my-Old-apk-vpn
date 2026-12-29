.class public final Lse2;
.super LOW1;
.source "SourceFile"


# instance fields
.field public final e:LOW1;

.field public final f:Z

.field public final g:Z

.field public h:Lkotlin/jvm/functions/Function1;

.field public final i:J


# direct methods
.method public constructor <init>(LOW1;Lkotlin/jvm/functions/Function1;ZZ)V
    .locals 3

    sget-object v0, LVW1;->a:LNL1;

    const-wide/16 v0, 0x0

    sget-object v2, LTW1;->e:LTW1;

    invoke-direct {p0, v0, v1, v2}, LOW1;-><init>(JLTW1;)V

    iput-object p1, p0, Lse2;->e:LOW1;

    iput-boolean p3, p0, Lse2;->f:Z

    iput-boolean p4, p0, Lse2;->g:Z

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    sget-object p1, LVW1;->j:LJh0;

    iget-object p1, p1, LT31;->e:Lkotlin/jvm/functions/Function1;

    :cond_1
    invoke-static {p2, p1, p3}, LVW1;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;

    move-result-object p1

    iput-object p1, p0, Lse2;->h:Lkotlin/jvm/functions/Function1;

    invoke-static {}, LYI;->g()J

    move-result-wide p1

    iput-wide p1, p0, Lse2;->i:J

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LOW1;->c:Z

    iget-boolean v0, p0, Lse2;->g:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lse2;->e:LOW1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LOW1;->c()V

    :cond_0
    return-void
.end method

.method public final d()LTW1;
    .locals 1

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->d()LTW1;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget-object v0, p0, Lse2;->h:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final f()Z
    .locals 1

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->f()Z

    move-result v0

    return v0
.end method

.method public final g()J
    .locals 2

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v0

    return-wide v0
.end method

.method public final i()Lkotlin/jvm/functions/Function1;
    .locals 1

    const/4 v0, 0x0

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

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->m()V

    return-void
.end method

.method public final n(Lp02;)V
    .locals 1

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0, p1}, LOW1;->n(Lp02;)V

    return-void
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)LOW1;
    .locals 3

    iget-object v0, p0, Lse2;->h:Lkotlin/jvm/functions/Function1;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LVW1;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;

    move-result-object p1

    iget-boolean v0, p0, Lse2;->f:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LOW1;->u(Lkotlin/jvm/functions/Function1;)LOW1;

    move-result-object v0

    invoke-static {v0, p1, v1}, LVW1;->g(LOW1;Lkotlin/jvm/functions/Function1;Z)LOW1;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Lse2;->v()LOW1;

    move-result-object v0

    invoke-virtual {v0, p1}, LOW1;->u(Lkotlin/jvm/functions/Function1;)LOW1;

    move-result-object p1

    return-object p1
.end method

.method public final v()LOW1;
    .locals 1

    iget-object v0, p0, Lse2;->e:LOW1;

    if-nez v0, :cond_0

    sget-object v0, LVW1;->j:LJh0;

    :cond_0
    return-object v0
.end method
