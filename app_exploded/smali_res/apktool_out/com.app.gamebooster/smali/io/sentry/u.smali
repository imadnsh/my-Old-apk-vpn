.class public final Lio/sentry/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/m0;


# instance fields
.field public final a:Lio/sentry/h0;


# direct methods
.method public constructor <init>(Lio/sentry/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/u;->a:Lio/sentry/h0;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    sget-object v0, Lio/sentry/v;->a:Ljava/lang/ThreadLocal;

    iget-object v1, p0, Lio/sentry/u;->a:Lio/sentry/h0;

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-void
.end method
