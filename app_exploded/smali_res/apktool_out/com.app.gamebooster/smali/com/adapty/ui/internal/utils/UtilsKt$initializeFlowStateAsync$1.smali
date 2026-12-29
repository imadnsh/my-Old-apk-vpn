.class final Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.utils.UtilsKt$initializeFlowStateAsync$1"
    f = "utils.kt"
    l = {
        0x99
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/utils/UtilsKt;->initializeFlowStateAsync(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "<anonymous>",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $sdkEnvJson:Ljava/lang/String;

.field final synthetic $sdkProductsJson:Ljava/lang/String;

.field final synthetic $this_initializeFlowStateAsync:Lcom/adapty/ui/internal/script/StateHandler;

.field final synthetic $viewConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/StateHandler;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$this_initializeFlowStateAsync:Lcom/adapty/ui/internal/script/StateHandler;

    iput-object p2, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$viewConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p3, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkEnvJson:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkProductsJson:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$this_initializeFlowStateAsync:Lcom/adapty/ui/internal/script/StateHandler;

    iget-object v2, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$viewConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v3, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkEnvJson:Ljava/lang/String;

    iget-object v4, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkProductsJson:Ljava/lang/String;

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;-><init>(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->invoke(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$this_initializeFlowStateAsync:Lcom/adapty/ui/internal/script/StateHandler;

    iget-object v1, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$viewConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v3, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkEnvJson:Ljava/lang/String;

    iget-object v4, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->$sdkProductsJson:Ljava/lang/String;

    iput v2, p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;->label:I

    invoke-static {p1, v1, v3, v4, p0}, Lcom/adapty/ui/internal/utils/UtilsKt;->initializeFlowState(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
