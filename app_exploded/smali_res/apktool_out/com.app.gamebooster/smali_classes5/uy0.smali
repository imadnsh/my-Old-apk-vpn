.class public final Luy0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LrH1;
.implements Lys1;


# instance fields
.field public final a:LsH1;

.field public final b:LIc0;

.field public final c:LsH1;

.field public final d:LrH1;


# direct methods
.method public constructor <init>(LJc0;LIc0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Luy0;->a:LsH1;

    iput-object p2, p0, Luy0;->b:LIc0;

    iput-object p1, p0, Luy0;->c:LsH1;

    iput-object p2, p0, Luy0;->d:LrH1;

    return-void
.end method


# virtual methods
.method public final a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p2, p3}, LsH1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2, p3}, LIc0;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    :cond_1
    return-void
.end method

.method public final b(Lvs1;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, LsH1;->j(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, LIc0;->b(Lvs1;)V

    :cond_1
    return-void
.end method

.method public final c(Lvs1;Ljava/lang/String;Z)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p2, p3}, LsH1;->i(Ljava/lang/String;Ljava/lang/String;Z)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2, p3}, LIc0;->c(Lvs1;Ljava/lang/String;Z)V

    :cond_1
    return-void
.end method

.method public final d(Lvs1;Ljava/lang/Throwable;)V
    .locals 4

    const-string v0, "producerContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->c:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v2, v1, LDm;->a:LIr0;

    iget-object v3, v1, LDm;->b:Ljava/lang/String;

    invoke-virtual {v1}, LDm;->g()Z

    move-result v1

    invoke-interface {v0, v2, v3, p2, v1}, LsH1;->g(LIr0;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    :cond_0
    iget-object v0, p0, Luy0;->d:LrH1;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LrH1;->d(Lvs1;Ljava/lang/Throwable;)V

    :cond_1
    return-void
.end method

.method public final e(Lvs1;)V
    .locals 4

    const-string v0, "producerContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->c:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v2, v1, LDm;->a:LIr0;

    iget-object v3, v1, LDm;->b:Ljava/lang/String;

    invoke-virtual {v1}, LDm;->g()Z

    move-result v1

    invoke-interface {v0, v2, v3, v1}, LsH1;->a(LIr0;Ljava/lang/String;Z)V

    :cond_0
    iget-object v0, p0, Luy0;->d:LrH1;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LrH1;->e(Lvs1;)V

    :cond_1
    return-void
.end method

.method public final f(Lvs1;Ljava/lang/String;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p2}, LsH1;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2}, LIc0;->f(Lvs1;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public final g(LoS1;)V
    .locals 5

    iget-object v0, p0, Luy0;->c:LsH1;

    if-eqz v0, :cond_0

    iget-object v1, p1, LDm;->a:LIr0;

    iget-object v2, p1, LDm;->d:Ljava/lang/Object;

    iget-object v3, p1, LDm;->b:Ljava/lang/String;

    invoke-virtual {p1}, LDm;->g()Z

    move-result v4

    invoke-interface {v0, v1, v2, v3, v4}, LsH1;->f(LIr0;Ljava/lang/Object;Ljava/lang/String;Z)V

    :cond_0
    iget-object v0, p0, Luy0;->d:LrH1;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LrH1;->g(LoS1;)V

    :cond_1
    return-void
.end method

.method public final h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p2, p3, p4}, LsH1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2, p3, p4}, LIc0;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    :cond_1
    return-void
.end method

.method public final i(Lvs1;)V
    .locals 2

    const-string v0, "producerContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->c:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, LsH1;->k(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Luy0;->d:LrH1;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LrH1;->i(Lvs1;)V

    :cond_1
    return-void
.end method

.method public final j(Lvs1;Ljava/lang/String;)Z
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iget-object v1, p0, Luy0;->a:LsH1;

    if-eqz v1, :cond_0

    move-object v2, p1

    check-cast v2, LDm;

    iget-object v2, v2, LDm;->b:Ljava/lang/String;

    invoke-interface {v1, v2}, LsH1;->c(Ljava/lang/String;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v1, p0, Luy0;->b:LIc0;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1, p2}, LIc0;->j(Lvs1;Ljava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :cond_1
    move-object v1, v0

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public final k(Lvs1;Ljava/lang/String;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Luy0;->a:LsH1;

    if-eqz v0, :cond_0

    move-object v1, p1

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p2}, LsH1;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Luy0;->b:LIc0;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2}, LIc0;->k(Lvs1;Ljava/lang/String;)V

    :cond_1
    return-void
.end method
