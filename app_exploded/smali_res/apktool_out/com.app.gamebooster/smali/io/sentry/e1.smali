.class public final Lio/sentry/e1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/i0;


# static fields
.field public static final a:Lio/sentry/e1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/e1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/e1;->a:Lio/sentry/e1;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/h0;)Lio/sentry/m0;
    .locals 0

    sget-object p1, Lio/sentry/d1;->a:Lio/sentry/d1;

    return-object p1
.end method

.method public final close()V
    .locals 0

    return-void
.end method

.method public final get()Lio/sentry/h0;
    .locals 1

    sget-object v0, Lio/sentry/c1;->b:Lio/sentry/c1;

    return-object v0
.end method
