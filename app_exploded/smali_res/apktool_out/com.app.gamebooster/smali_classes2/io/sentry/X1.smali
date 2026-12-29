.class public final Lio/sentry/X1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/c2;


# instance fields
.field public final a:Lio/sentry/c2;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-nez v0, :cond_0

    sget-boolean v0, Lio/sentry/util/k;->b:Z

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/q2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/sentry/q2;-><init>(I)V

    iput-object v0, p0, Lio/sentry/X1;->a:Lio/sentry/c2;

    return-void

    :cond_0
    new-instance v0, Lio/sentry/q2;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lio/sentry/q2;-><init>(I)V

    iput-object v0, p0, Lio/sentry/X1;->a:Lio/sentry/c2;

    return-void
.end method


# virtual methods
.method public final now()Lio/sentry/b2;
    .locals 1

    iget-object v0, p0, Lio/sentry/X1;->a:Lio/sentry/c2;

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    return-object v0
.end method
