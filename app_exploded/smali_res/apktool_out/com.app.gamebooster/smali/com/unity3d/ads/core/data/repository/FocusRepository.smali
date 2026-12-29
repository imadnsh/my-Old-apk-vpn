.class public final Lcom/unity3d/ads/core/data/repository/FocusRepository;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B!\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\nR\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/unity3d/ads/core/data/repository/FocusRepository;",
        "",
        "Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;",
        "getLifecycleFlow",
        "LKG;",
        "defaultDispatcher",
        "Lcom/unity3d/ads/core/log/Logger;",
        "logger",
        "<init>",
        "(Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;LKG;Lcom/unity3d/ads/core/log/Logger;)V",
        "Lcom/unity3d/ads/core/log/Logger;",
        "LmT1;",
        "Lcom/unity3d/ads/core/data/repository/FocusState;",
        "focusState",
        "LmT1;",
        "getFocusState",
        "()LmT1;",
        "unity-ads_defaultRelease"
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
.field private final focusState:LmT1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LmT1;"
        }
    .end annotation
.end field

.field private final logger:Lcom/unity3d/ads/core/log/Logger;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;LKG;Lcom/unity3d/ads/core/log/Logger;)V
    .locals 1

    const-string v0, "getLifecycleFlow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "defaultDispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lcom/unity3d/ads/core/data/repository/FocusRepository;->logger:Lcom/unity3d/ads/core/log/Logger;

    invoke-virtual {p1}, Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;->invoke()Ly90;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance p3, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$filter$1;

    invoke-direct {p3, p1}, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$filter$1;-><init>(Ly90;)V

    new-instance p1, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$map$1;

    invoke-direct {p1, p3}, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$map$1;-><init>(Ly90;)V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p3

    invoke-static {p3, p2}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p2

    new-instance p3, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$CoroutineExceptionHandler$1;

    sget-object v0, LLG;->a:LLG;

    invoke-direct {p3, v0, p0}, Lcom/unity3d/ads/core/data/repository/FocusRepository$focusState$lambda$3$$inlined$CoroutineExceptionHandler$1;-><init>(LLG;Lcom/unity3d/ads/core/data/repository/FocusRepository;)V

    invoke-interface {p2, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object p2

    const/4 p3, 0x1

    invoke-static {p1, p2, p3}, LC90;->b0(Ly90;LSG;I)LsD1;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string p1, "Could not subscribe to lifecycle flow: no Application"

    const/4 p2, 0x2

    const/4 v0, 0x0

    invoke-static {p3, p1, v0, p2, v0}, Lcom/unity3d/ads/core/log/Logger$DefaultImpls;->error$default(Lcom/unity3d/ads/core/log/Logger;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    const/4 p1, 0x7

    const/4 p2, 0x0

    invoke-static {p2, p2, v0, p1}, LU51;->d(IILcr;I)LpT1;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/unity3d/ads/core/data/repository/FocusRepository;->focusState:LmT1;

    return-void
.end method

.method public static final synthetic access$getLogger$p(Lcom/unity3d/ads/core/data/repository/FocusRepository;)Lcom/unity3d/ads/core/log/Logger;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/data/repository/FocusRepository;->logger:Lcom/unity3d/ads/core/log/Logger;

    return-object p0
.end method


# virtual methods
.method public final getFocusState()LmT1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LmT1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/unity3d/ads/core/data/repository/FocusRepository;->focusState:LmT1;

    return-object v0
.end method
