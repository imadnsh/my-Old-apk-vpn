.class public final Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1;
.super Lr0;
.source "SourceFile"

# interfaces
.implements LMG;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;-><init>(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/FocusRepository;Lcom/unity3d/ads/core/domain/AndroidGetIsAdActivity;LKG;Lcom/unity3d/ads/core/log/Logger;LDb2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "com/unity3d/ads/core/domain/AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1",
        "Lr0;",
        "LMG;",
        "LHG;",
        "context",
        "",
        "exception",
        "LTi2;",
        "handleException",
        "(LHG;Ljava/lang/Throwable;)V",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;


# direct methods
.method public constructor <init>(LLG;Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;)V
    .locals 0

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;

    invoke-direct {p0, p1}, Lr0;-><init>(LGG;)V

    return-void
.end method


# virtual methods
.method public handleException(LHG;Ljava/lang/Throwable;)V
    .locals 1

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters$special$$inlined$CoroutineExceptionHandler$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;->access$getLogger$p(Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;)Lcom/unity3d/ads/core/log/Logger;

    move-result-object p1

    const-string v0, "Unity Ads failed to handle a focus change"

    invoke-interface {p1, v0, p2}, Lcom/unity3d/ads/core/log/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
