.class public final Lio/sentry/android/replay/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LOM0;->c:LOM0;

    sget-object v1, Lio/sentry/android/replay/a;->m:Lio/sentry/android/replay/a;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, Lio/sentry/android/replay/B;->a:Ljava/lang/Object;

    sget-object v1, Lio/sentry/android/replay/a;->n:Lio/sentry/android/replay/a;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, Lio/sentry/android/replay/B;->b:Ljava/lang/Object;

    sget-object v1, Lio/sentry/android/replay/a;->l:Lio/sentry/android/replay/a;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lio/sentry/android/replay/B;->c:Ljava/lang/Object;

    return-void
.end method
