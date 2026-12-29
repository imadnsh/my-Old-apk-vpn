.class public final Lio/sentry/android/core/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/c2;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final now()Lio/sentry/b2;
    .locals 1

    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    return-object v0
.end method
