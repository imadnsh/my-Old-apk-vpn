.class public Lio/sentry/react/replay/RNSentryReplayMaskManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "SourceFile"

# interfaces
.implements Ldo2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lio/sentry/react/replay/a;",
        ">;",
        "Ldo2;"
    }
.end annotation

.annotation runtime LxA1;
    name = "RNSentryReplayMask"
.end annotation


# instance fields
.field private final delegate:LMx1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMx1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>()V

    new-instance v0, LMx1;

    invoke-direct {v0, p0}, LA;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    iput-object v0, p0, Lio/sentry/react/replay/RNSentryReplayMaskManager;->delegate:LMx1;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/react/replay/RNSentryReplayMaskManager;->createViewInstance(LS92;)Lio/sentry/react/replay/a;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lio/sentry/react/replay/a;
    .locals 1

    .line 2
    new-instance v0, Lio/sentry/react/replay/a;

    .line 3
    invoke-direct {v0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lio/sentry/react/replay/RNSentryReplayMaskManager;->delegate:LMx1;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSentryReplayMask"

    return-object v0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method
