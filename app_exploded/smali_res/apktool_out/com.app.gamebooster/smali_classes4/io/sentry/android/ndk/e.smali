.class public abstract Lio/sentry/android/ndk/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v0

    const-string v1, "maven:io.sentry:sentry-android-ndk"

    const-string v2, "8.55.0"

    invoke-virtual {v0, v1, v2}, Lio/sentry/r2;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
