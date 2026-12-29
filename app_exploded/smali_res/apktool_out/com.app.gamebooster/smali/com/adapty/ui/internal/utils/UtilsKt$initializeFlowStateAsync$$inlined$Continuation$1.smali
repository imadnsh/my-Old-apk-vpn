.class public final Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/utils/UtilsKt;->initializeFlowStateAsync(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LyF;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "com/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1",
        "LyF;",
        "LjI1;",
        "result",
        "LTi2;",
        "resumeWith",
        "(Ljava/lang/Object;)V",
        "LHG;",
        "getContext",
        "()LHG;",
        "context",
        "kotlin-stdlib"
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
.field final synthetic $callback$inlined:Lte0;

.field final synthetic $context:LHG;


# direct methods
.method public constructor <init>(LHG;Lte0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;->$context:LHG;

    iput-object p2, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;->$callback$inlined:Lte0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getContext()LHG;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;->$context:LHG;

    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 0

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;->$callback$inlined:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method
