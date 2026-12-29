.class public final Lio/sentry/featureflags/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/featureflags/c;


# static fields
.field public static final a:Lio/sentry/featureflags/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/featureflags/d;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 0

    return-void
.end method

.method public final clone()Lio/sentry/featureflags/c;
    .locals 1

    .line 2
    sget-object v0, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/featureflags/d;->a:Lio/sentry/featureflags/d;

    return-object v0
.end method

.method public final getFeatureFlags()Lio/sentry/protocol/j;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final p(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    return-void
.end method
