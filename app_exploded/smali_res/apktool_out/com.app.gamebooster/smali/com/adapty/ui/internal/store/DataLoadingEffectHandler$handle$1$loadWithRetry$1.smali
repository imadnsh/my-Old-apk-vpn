.class final Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1"
    f = "DataLoadingEffectHandler.kt"
    l = {
        0x36,
        0x3c,
        0x3d
    }
    m = "invokeSuspend$loadWithRetry"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->access$invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
