.class public abstract Lio/sentry/android/replay/A;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LXP1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LXP1;

    const-string v1, "SentryPrivacy"

    sget-object v2, Lio/sentry/android/replay/z;->i:Lio/sentry/android/replay/z;

    invoke-direct {v0, v1, v2}, LXP1;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V

    sput-object v0, Lio/sentry/android/replay/A;->a:LXP1;

    return-void
.end method
