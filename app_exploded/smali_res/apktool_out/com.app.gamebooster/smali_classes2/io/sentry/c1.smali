.class public final Lio/sentry/c1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/h0;


# static fields
.field public static final b:Lio/sentry/c1;


# instance fields
.field public final a:Lio/sentry/util/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/c1;

    invoke-direct {v0}, Lio/sentry/c1;-><init>()V

    sput-object v0, Lio/sentry/c1;->b:Lio/sentry/c1;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/f;

    new-instance v1, Lio/sentry/B0;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v0, p0, Lio/sentry/c1;->a:Lio/sentry/util/f;

    return-void
.end method


# virtual methods
.method public final A()Lio/sentry/Y;
    .locals 1

    sget-object v0, Lio/sentry/S0;->c:Lio/sentry/S0;

    return-object v0
.end method

.method public final B(Lio/sentry/exception/ExceptionMechanismException;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final C(Lio/sentry/protocol/F;Lio/sentry/n3;Lio/sentry/L;Lio/sentry/x1;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final D(Ljava/lang/String;)Lio/sentry/h0;
    .locals 0

    sget-object p1, Lio/sentry/c1;->b:Lio/sentry/c1;

    return-object p1
.end method

.method public final a(J)V
    .locals 0

    return-void
.end method

.method public final b(Z)V
    .locals 0

    return-void
.end method

.method public final c()Lio/sentry/p0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final clone()Lio/sentry/Z;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/X0;->b:Lio/sentry/X0;

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 2
    sget-object v0, Lio/sentry/X0;->b:Lio/sentry/X0;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final e(Lio/sentry/g;)V
    .locals 0

    return-void
.end method

.method public final f()Lio/sentry/transport/p;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    return-void
.end method

.method public final getScope()Lio/sentry/f0;
    .locals 1

    sget-object v0, Lio/sentry/b1;->b:Lio/sentry/b1;

    return-object v0
.end method

.method public final h(Lio/sentry/g;Lio/sentry/L;)V
    .locals 0

    return-void
.end method

.method public final i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final isEnabled()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j()Lio/sentry/U2;
    .locals 1

    iget-object v0, p0, Lio/sentry/c1;->a:Lio/sentry/util/f;

    invoke-virtual {v0}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/U2;

    return-object v0
.end method

.method public final k(Lio/sentry/u1;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final l()Lio/sentry/r0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final m(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final n()V
    .locals 0

    return-void
.end method

.method public final o(Ljava/lang/Throwable;Lio/sentry/g3;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final p()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final q(Lio/sentry/K1;Lio/sentry/I1;)V
    .locals 0

    return-void
.end method

.method public final r()Lio/sentry/logger/a;
    .locals 1

    sget-object v0, Lio/sentry/logger/e;->a:Lio/sentry/logger/e;

    return-object v0
.end method

.method public final s()V
    .locals 0

    return-void
.end method

.method public final t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final u(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final v(Lio/sentry/h0;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final w(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 0

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object p1
.end method

.method public final x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;
    .locals 0

    sget-object p1, Lio/sentry/l1;->a:Lio/sentry/l1;

    return-object p1
.end method

.method public final y()Lio/sentry/h0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final z()Ljava/lang/Boolean;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
