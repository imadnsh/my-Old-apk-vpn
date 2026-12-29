.class public abstract Lio/sentry/android/replay/F;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LOM0;->c:LOM0;

    sget-object v1, Lio/sentry/android/replay/a;->o:Lio/sentry/android/replay/a;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, Lio/sentry/android/replay/F;->a:Ljava/lang/Object;

    sget-object v1, Lio/sentry/android/replay/a;->p:Lio/sentry/android/replay/a;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lio/sentry/android/replay/F;->b:Ljava/lang/Object;

    return-void
.end method
