.class public final Lio/sentry/android/core/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/o0;
.implements Lio/sentry/android/core/d0;
.implements Lio/sentry/ILogger;
.implements Lio/sentry/logger/c;
.implements Lio/sentry/metrics/b;


# static fields
.field public static final a:Lio/sentry/android/core/x;

.field public static final b:Lio/sentry/android/core/x;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/android/core/x;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/android/core/x;->a:Lio/sentry/android/core/x;

    new-instance v0, Lio/sentry/android/core/x;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/android/core/x;->b:Lio/sentry/android/core/x;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-void
.end method

.method public b()V
    .locals 1

    const v0, 0xf001

    invoke-static {v0}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    return-void
.end method

.method public c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/logger/b;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/android/core/n;

    .line 2
    invoke-direct {v0, p1, p2}, Lio/sentry/logger/d;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V

    .line 3
    sget-object p1, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    .line 4
    invoke-virtual {p1, v0}, Lio/sentry/android/core/I;->c(Lio/sentry/android/core/F;)V

    return-object v0
.end method

.method public c(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)Lio/sentry/metrics/a;
    .locals 1

    .line 5
    new-instance v0, Lio/sentry/android/core/p;

    .line 6
    invoke-direct {v0, p1, p2}, LXx2;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LjG0;)V

    .line 7
    sget-object p1, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    .line 8
    invoke-virtual {p1, v0}, Lio/sentry/android/core/I;->c(Lio/sentry/android/core/F;)V

    return-object v0
.end method

.method public varargs d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    array-length v0, p4

    if-nez v0, :cond_0

    invoke-virtual {p0, p1, p3, p2}, Lio/sentry/android/core/x;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-static {p3, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, p1, p3, p2}, Lio/sentry/android/core/x;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    const-string p1, "Sentry"

    invoke-static {p1, p2, p3}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method public varargs i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2

    array-length p1, p3

    const-string v0, "Sentry"

    const/4 v1, 0x7

    if-nez p1, :cond_0

    invoke-static {v1, v0, p2}, Landroid/util/Log;->println(ILjava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, v0, p1}, Landroid/util/Log;->println(ILjava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public k(Lio/sentry/t2;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method
