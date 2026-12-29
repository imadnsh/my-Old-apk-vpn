.class public final Lio/sentry/android/core/performance/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Lio/sentry/b2;

.field public c:Lio/sentry/b2;

.field public d:Lio/sentry/p0;

.field public e:Lio/sentry/p0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/performance/b;->b:Lio/sentry/b2;

    iput-object v0, p0, Lio/sentry/android/core/performance/b;->c:Lio/sentry/b2;

    iput-object v0, p0, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    iput-object v0, p0, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    iput-object p1, p0, Lio/sentry/android/core/performance/b;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(Lio/sentry/p0;Ljava/lang/String;Lio/sentry/b2;)Lio/sentry/p0;
    .locals 1

    sget-object v0, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    invoke-interface {p0, p1, p2, v0}, Lio/sentry/p0;->c(Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;)Lio/sentry/p0;

    move-result-object p0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p1

    sget-object p2, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x24

    if-lt p2, v0, :cond_0

    invoke-static {p1}, LJY0;->b(Ljava/lang/Thread;)J

    move-result-wide p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Thread;->getId()J

    move-result-wide p1

    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "thread.id"

    invoke-interface {p0, p1, p2}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "thread.name"

    const-string p2, "main"

    invoke-interface {p0, p2, p1}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string p2, "ui.contributes_to_ttid"

    invoke-interface {p0, p1, p2}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "ui.contributes_to_ttfd"

    invoke-interface {p0, p1, p2}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
