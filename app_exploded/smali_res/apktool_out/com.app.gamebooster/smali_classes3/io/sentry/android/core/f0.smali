.class public final synthetic Lio/sentry/android/core/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/E1;


# instance fields
.field public final synthetic a:Lio/sentry/e3;

.field public final synthetic b:Z

.field public final synthetic c:Lio/sentry/f0;

.field public final synthetic d:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic e:Lio/sentry/U2;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/e3;ZLio/sentry/f0;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/U2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/f0;->a:Lio/sentry/e3;

    iput-boolean p2, p0, Lio/sentry/android/core/f0;->b:Z

    iput-object p3, p0, Lio/sentry/android/core/f0;->c:Lio/sentry/f0;

    iput-object p4, p0, Lio/sentry/android/core/f0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p5, p0, Lio/sentry/android/core/f0;->e:Lio/sentry/U2;

    return-void
.end method


# virtual methods
.method public final b(Lio/sentry/f3;)V
    .locals 3

    if-eqz p1, :cond_2

    iget-object v0, p0, Lio/sentry/android/core/f0;->a:Lio/sentry/e3;

    const/4 v1, 0x0

    iget-boolean v2, p0, Lio/sentry/android/core/f0;->b:Z

    invoke-virtual {p1, v0, v1, v2, v1}, Lio/sentry/f3;->c(Lio/sentry/e3;Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lio/sentry/f3;->g:Lio/sentry/e3;

    sget-object v1, Lio/sentry/e3;->Crashed:Lio/sentry/e3;

    if-ne v0, v1, :cond_0

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-virtual {p1, v0}, Lio/sentry/f3;->b(Ljava/util/Date;)V

    iget-object v0, p0, Lio/sentry/android/core/f0;->c:Lio/sentry/f0;

    invoke-interface {v0}, Lio/sentry/f0;->S()V

    :cond_0
    invoke-virtual {p1}, Lio/sentry/f3;->a()Lio/sentry/f3;

    move-result-object p1

    iget-object v0, p0, Lio/sentry/android/core/f0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_1
    return-void

    :cond_2
    iget-object p1, p0, Lio/sentry/android/core/f0;->e:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "Session is null on updateSession"

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
