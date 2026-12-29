.class public final synthetic Lio/sentry/android/core/internal/util/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/internal/util/p;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/internal/util/m;->a:Lio/sentry/android/core/internal/util/p;

    return-void
.end method


# virtual methods
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, Lio/sentry/android/core/internal/util/m;->a:Lio/sentry/android/core/internal/util/p;

    iget-object p1, p1, Lio/sentry/android/core/internal/util/p;->c:Lio/sentry/ILogger;

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Error during frames measurements."

    invoke-interface {p1, v0, v1, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
