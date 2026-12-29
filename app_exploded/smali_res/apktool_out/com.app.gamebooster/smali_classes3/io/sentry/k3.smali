.class public Lio/sentry/k3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lio/sentry/b2;

.field public b:Lio/sentry/H1;

.field public c:Z

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/k3;->a:Lio/sentry/b2;

    sget-object v0, Lio/sentry/H1;->AUTO:Lio/sentry/H1;

    iput-object v0, p0, Lio/sentry/k3;->b:Lio/sentry/H1;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/k3;->c:Z

    const-string v0, "manual"

    iput-object v0, p0, Lio/sentry/k3;->d:Ljava/lang/String;

    return-void
.end method
