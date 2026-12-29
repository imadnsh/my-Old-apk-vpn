.class public final Lio/sentry/metrics/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/metrics/a;
.implements Lio/sentry/metrics/b;


# static fields
.field public static final a:Lio/sentry/metrics/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/metrics/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/metrics/c;->a:Lio/sentry/metrics/c;

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    return-void
.end method

.method public b(Z)V
    .locals 0

    return-void
.end method

.method public c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/metrics/a;
    .locals 1

    new-instance v0, LXx2;

    invoke-direct {v0, p1, p2}, LXx2;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V

    return-object v0
.end method
