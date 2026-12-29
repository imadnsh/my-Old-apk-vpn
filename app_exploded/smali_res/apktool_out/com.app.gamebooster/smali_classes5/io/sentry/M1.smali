.class public final Lio/sentry/M1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/h0;


# static fields
.field public static final a:Lio/sentry/M1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/M1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/M1;->a:Lio/sentry/M1;

    return-void
.end method


# virtual methods
.method public final A()Lio/sentry/Y;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->A()Lio/sentry/Y;

    move-result-object v0

    return-object v0
.end method

.method public final B(Lio/sentry/exception/ExceptionMechanismException;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->B(Lio/sentry/exception/ExceptionMechanismException;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3, p4}, Lio/sentry/h0;->C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final D(Ljava/lang/String;)Lio/sentry/h0;
    .locals 1

    const-string p1, "getCurrentScopes"

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/h0;->D(Ljava/lang/String;)Lio/sentry/h0;

    move-result-object p1

    return-object p1
.end method

.method public final a(J)V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->a(J)V

    return-void
.end method

.method public final b(Z)V
    .locals 0

    invoke-static {}, Lio/sentry/S1;->b()V

    return-void
.end method

.method public final c()Lio/sentry/p0;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->c()Lio/sentry/p0;

    move-result-object v0

    return-object v0
.end method

.method public final clone()Lio/sentry/Z;
    .locals 1

    .line 2
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->clone()Lio/sentry/Z;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/M1;->clone()Lio/sentry/Z;

    move-result-object v0

    return-object v0
.end method

.method public final d()Z
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->d()Z

    move-result v0

    return v0
.end method

.method public final e(Lio/sentry/g;)V
    .locals 1

    new-instance v0, Lio/sentry/L;

    invoke-direct {v0}, Lio/sentry/L;-><init>()V

    invoke-virtual {p0, p1, v0}, Lio/sentry/M1;->h(Lio/sentry/g;Lio/sentry/L;)V

    return-void
.end method

.method public final f()Lio/sentry/transport/p;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->f()Lio/sentry/transport/p;

    move-result-object v0

    return-object v0
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->g(Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public final getScope()Lio/sentry/f0;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->getScope()Lio/sentry/f0;

    move-result-object v0

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->h(Lio/sentry/g;Lio/sentry/L;)V

    return-void
.end method

.method public final i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final isEnabled()Z
    .locals 1

    invoke-static {}, Lio/sentry/S1;->i()Z

    move-result v0

    return v0
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    return-object v0
.end method

.method public final k(Lio/sentry/u1;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/h0;->k(Lio/sentry/u1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->l()Lio/sentry/r0;

    move-result-object v0

    return-object v0
.end method

.method public final m(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Lio/sentry/h0;->m(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final n()V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->n()V

    return-void
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Lio/sentry/h0;->o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V

    return-void
.end method

.method public final q(Lio/sentry/K1;Lio/sentry/I1;)V
    .locals 0

    invoke-static {p1, p2}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public final r()Lio/sentry/logger/a;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->r()Lio/sentry/logger/a;

    move-result-object v0

    return-object v0
.end method

.method public final s()V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->s()V

    return-void
.end method

.method public final t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final u(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;
    .locals 0

    invoke-static {p1, p2}, Lio/sentry/S1;->a(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final v(Lio/sentry/h0;)Z
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/sentry/h0;->v(Lio/sentry/h0;)Z

    move-result p1

    return p1
.end method

.method public final w(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->w(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/protocol/w;

    move-result-object p1

    return-object p1
.end method

.method public final x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/sentry/h0;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object p1

    return-object p1
.end method

.method public final y()Lio/sentry/h0;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->y()Lio/sentry/h0;

    move-result-object v0

    return-object v0
.end method

.method public final z()Ljava/lang/Boolean;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->z()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
