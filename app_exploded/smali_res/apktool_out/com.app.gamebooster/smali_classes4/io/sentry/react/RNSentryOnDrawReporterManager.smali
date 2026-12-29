.class public Lio/sentry/react/RNSentryOnDrawReporterManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lio/sentry/react/h;",
        ">;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "RNSentryOnDrawReporter"

.field public static final TTFD_PREFIX:Ljava/lang/String; = "ttfd-"

.field public static final TTID_PREFIX:Ljava/lang/String; = "ttid-"


# instance fields
.field private final mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    iput-object p1, p0, Lio/sentry/react/RNSentryOnDrawReporterManager;->mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/react/RNSentryOnDrawReporterManager;->createViewInstance(LS92;)Lio/sentry/react/h;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lio/sentry/react/h;
    .locals 4

    .line 2
    new-instance p1, Lio/sentry/react/h;

    iget-object v0, p0, Lio/sentry/react/RNSentryOnDrawReporterManager;->mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, Lio/sentry/android/core/T;

    new-instance v2, Lio/sentry/android/core/T;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Lio/sentry/android/core/T;-><init>(I)V

    invoke-direct {v1, v2}, Lio/sentry/android/core/T;-><init>(Lio/sentry/ILogger;)V

    invoke-direct {p1, v0, v1}, Lio/sentry/react/h;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lio/sentry/android/core/T;)V

    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSentryOnDrawReporter"

    return-object v0
.end method

.method public setFullDisplay(Lio/sentry/react/h;Z)V
    .locals 0
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "fullDisplay"
    .end annotation

    invoke-virtual {p1, p2}, Lio/sentry/react/h;->setFullDisplay(Z)V

    return-void
.end method

.method public setInitialDisplay(Lio/sentry/react/h;Z)V
    .locals 0
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "initialDisplay"
    .end annotation

    invoke-virtual {p1, p2}, Lio/sentry/react/h;->setInitialDisplay(Z)V

    return-void
.end method

.method public setParentSpanId(Lio/sentry/react/h;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "parentSpanId"
    .end annotation

    invoke-virtual {p1, p2}, Lio/sentry/react/h;->setParentSpanId(Ljava/lang/String;)V

    return-void
.end method
