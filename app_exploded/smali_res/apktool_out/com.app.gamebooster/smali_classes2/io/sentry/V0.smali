.class public final Lio/sentry/V0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/V;


# static fields
.field public static final a:Lio/sentry/V0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/V0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/V0;->a:Lio/sentry/V0;

    return-void
.end method


# virtual methods
.method public final b(Z)V
    .locals 0

    return-void
.end method

.method public final c(Lio/sentry/w1;Lio/sentry/o3;)V
    .locals 0

    return-void
.end method

.method public final d()V
    .locals 0

    return-void
.end method

.method public final e(Lio/sentry/protocol/w;Lio/sentry/b2;Lio/sentry/b2;)Lio/sentry/profiling/c;
    .locals 0

    sget-object p1, Lio/sentry/profiling/c;->UNKNOWN:Lio/sentry/profiling/c;

    return-object p1
.end method

.method public final f(Lio/sentry/w1;)V
    .locals 0

    return-void
.end method

.method public final g()Lio/sentry/protocol/w;
    .locals 1

    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    return-object v0
.end method
