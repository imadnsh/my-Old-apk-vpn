.class public final Lio/sentry/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/Z;


# instance fields
.field public final a:Lio/sentry/L1;


# direct methods
.method public constructor <init>(Lio/sentry/L1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    return-void
.end method


# virtual methods
.method public final A()Lio/sentry/Y;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    iget-object v0, v0, Lio/sentry/L1;->h:Lio/sentry/I;

    return-object v0
.end method

.method public final B(Lio/sentry/exception/ExceptionMechanismException;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 2

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, p2, v1}, Lio/sentry/L1;->F(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2, p3, p4}, Lio/sentry/L1;->C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final D(Ljava/lang/String;)Lio/sentry/h0;
    .locals 1

    const-string p1, "getCurrentScopes"

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1}, Lio/sentry/L1;->D(Ljava/lang/String;)Lio/sentry/h0;

    move-result-object p1

    return-object p1
.end method

.method public final a(J)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->a(J)V

    return-void
.end method

.method public final b(Z)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1}, Lio/sentry/L1;->b(Z)V

    return-void
.end method

.method public final c()Lio/sentry/p0;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->c()Lio/sentry/p0;

    move-result-object v0

    return-object v0
.end method

.method public final clone()Lio/sentry/Z;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->clone()Lio/sentry/Z;

    move-result-object v0

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->clone()Lio/sentry/Z;

    move-result-object v0

    return-object v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->d()Z

    move-result v0

    return v0
.end method

.method public final e(Lio/sentry/g;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1}, Lio/sentry/L1;->e(Lio/sentry/g;)V

    return-void
.end method

.method public final f()Lio/sentry/transport/p;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->f()Lio/sentry/transport/p;

    move-result-object v0

    return-object v0
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public final getScope()Lio/sentry/f0;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    iget-object v0, v0, Lio/sentry/L1;->a:Lio/sentry/f0;

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->h(Lio/sentry/g;Lio/sentry/L;)V

    return-void
.end method

.method public final i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final isEnabled()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->isEnabled()Z

    move-result v0

    return v0
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    return-object v0
.end method

.method public final k(Lio/sentry/u1;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1}, Lio/sentry/L1;->k(Lio/sentry/u1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->l()Lio/sentry/r0;

    move-result-object v0

    return-object v0
.end method

.method public final m(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/L1;->F(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final n()V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->n()V

    return-void
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2, p3}, Lio/sentry/L1;->o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V

    return-void
.end method

.method public final q(Lio/sentry/K1;Lio/sentry/I1;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public final r()Lio/sentry/logger/a;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    iget-object v0, v0, Lio/sentry/L1;->g:Lio/sentry/I;

    return-object v0
.end method

.method public final s()V
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->s()V

    return-void
.end method

.method public final t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final u(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->u(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final v(Lio/sentry/h0;)Z
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1}, Lio/sentry/L1;->v(Lio/sentry/h0;)Z

    move-result p1

    return p1
.end method

.method public final w(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->w(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/L1;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object p1

    return-object p1
.end method

.method public final y()Lio/sentry/h0;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    iget-object v0, v0, Lio/sentry/L1;->d:Lio/sentry/L1;

    return-object v0
.end method

.method public final z()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lio/sentry/P;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->z()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
