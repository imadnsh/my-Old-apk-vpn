.class public final Lio/sentry/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lio/sentry/r0;

.field public final c:J


# direct methods
.method public constructor <init>(Lio/sentry/t;Lio/sentry/d3;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/s;->a:Ljava/util/ArrayList;

    iput-object p2, p0, Lio/sentry/s;->b:Lio/sentry/r0;

    iget-object p1, p1, Lio/sentry/t;->g:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/b2;->d()J

    move-result-wide p1

    iput-wide p1, p0, Lio/sentry/s;->c:J

    return-void
.end method
