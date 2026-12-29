.class public final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->invoke(LPU;)LOU;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1",
        "LOU;",
        "LTi2;",
        "dispose",
        "()V",
        "runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $context$inlined:Landroid/content/Context;

.field final synthetic $lifecycleOwner$inlined:LXN0;

.field final synthetic $observer$inlined:LPN0;

.field final synthetic $onExit$inlined:Lte0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lte0;LXN0;LPN0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$context$inlined:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$onExit$inlined:Lte0;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$lifecycleOwner$inlined:LXN0;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$observer$inlined:LPN0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$context$inlined:Landroid/content/Context;

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$onExit$inlined:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$lifecycleOwner$inlined:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;->$observer$inlined:LPN0;

    invoke-virtual {v0, v1}, LHN0;->b(LWN0;)V

    return-void
.end method
