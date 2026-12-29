.class public final Lio/sentry/logger/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/logger/a;
.implements Lio/sentry/logger/b;
.implements Lio/sentry/logger/c;


# static fields
.field public static final a:Lio/sentry/logger/e;

.field public static final b:Lio/sentry/logger/e;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/logger/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/logger/e;->a:Lio/sentry/logger/e;

    new-instance v0, Lio/sentry/logger/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/logger/e;->b:Lio/sentry/logger/e;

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

.method public c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/logger/b;
    .locals 1

    new-instance v0, Lio/sentry/logger/d;

    invoke-direct {v0, p1, p2}, Lio/sentry/logger/d;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V

    return-object v0
.end method

.method public d(Lio/sentry/v2;)V
    .locals 0

    return-void
.end method

.method public varargs e(Lio/sentry/x2;Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    return-void
.end method
