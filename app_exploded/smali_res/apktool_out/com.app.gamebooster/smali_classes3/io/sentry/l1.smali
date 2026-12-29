.class public final Lio/sentry/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/r0;


# static fields
.field public static final a:Lio/sentry/l1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/l1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/l1;->a:Lio/sentry/l1;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/l3;)V
    .locals 0

    return-void
.end method

.method public final b()Lio/sentry/a3;
    .locals 4

    new-instance v0, Lio/sentry/a3;

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    sget-object v2, Lio/sentry/j3;->b:Lio/sentry/j3;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v1, v2, v3}, Lio/sentry/a3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method public final c(Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;)Lio/sentry/p0;
    .locals 0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1
.end method

.method public final d(Lio/sentry/l3;ZLio/sentry/L;)V
    .locals 0

    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final g(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    return-void
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getEventId()Lio/sentry/protocol/w;
    .locals 1

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    return-object v0
.end method

.method public final getStatus()Lio/sentry/l3;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h(Ljava/lang/Exception;)V
    .locals 0

    return-void
.end method

.method public final i(Ljava/lang/String;)Lio/sentry/p0;
    .locals 0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1
.end method

.method public final isFinished()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j()Lio/sentry/n3;
    .locals 11

    new-instance v0, Lio/sentry/n3;

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, ""

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v0 .. v10}, Lio/sentry/n3;-><init>(Lio/sentry/protocol/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/sentry/protocol/w;Ljava/lang/String;)V

    return-object v0
.end method

.method public final k(Ljava/lang/Number;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final l(Lio/sentry/l3;)V
    .locals 0

    return-void
.end method

.method public final m(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final n()Lio/sentry/d;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final o()V
    .locals 0

    return-void
.end method

.method public final p()Lio/sentry/p0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;
    .locals 0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1
.end method

.method public final r()V
    .locals 0

    return-void
.end method

.method public final s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V
    .locals 0

    return-void
.end method

.method public final t()Lio/sentry/h3;
    .locals 5

    new-instance v0, Lio/sentry/h3;

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    sget-object v2, Lio/sentry/j3;->b:Lio/sentry/j3;

    const-string v3, "op"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    return-object v0
.end method

.method public final u()Lio/sentry/b2;
    .locals 1

    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    return-object v0
.end method

.method public final v(Lio/sentry/l3;Lio/sentry/b2;)V
    .locals 0

    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;
    .locals 0

    sget-object p1, Lio/sentry/j1;->a:Lio/sentry/j1;

    return-object p1
.end method

.method public final x()Lio/sentry/b2;
    .locals 1

    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    return-object v0
.end method
