.class public final Lio/sentry/android/core/R0;
.super Lio/sentry/hints/c;
.source "SourceFile"

# interfaces
.implements Lio/sentry/hints/b;
.implements Lio/sentry/hints/g;


# instance fields
.field public final d:J

.field public final e:Z


# direct methods
.method public constructor <init>(JLio/sentry/ILogger;JZ)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lio/sentry/hints/c;-><init>(JLio/sentry/ILogger;)V

    iput-wide p4, p0, Lio/sentry/android/core/R0;->d:J

    iput-boolean p6, p0, Lio/sentry/android/core/R0;->e:Z

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-boolean v0, p0, Lio/sentry/android/core/R0;->e:Z

    return v0
.end method

.method public final f(Lio/sentry/protocol/w;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public final g(Lio/sentry/protocol/w;)V
    .locals 0

    return-void
.end method
