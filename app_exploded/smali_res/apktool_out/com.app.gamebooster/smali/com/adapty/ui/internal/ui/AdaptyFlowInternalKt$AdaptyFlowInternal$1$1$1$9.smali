.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1;->invoke(Ljq;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LIe0;"
    }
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
.field final synthetic $derivedAssets:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $derivedProducts:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $derivedTexts:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Ld02;Ld02;Ld02;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Ld02;",
            "Ld02;",
            "Ld02;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedTexts:Ld02;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedProducts:Ld02;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedAssets:Ld02;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;
    .locals 9

    const-string v0, "stringId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v7, p3

    check-cast v7, LfC;

    const p3, -0x3cb08bad

    invoke-virtual {v7, p3}, LfC;->Z(I)V

    .line 2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedTexts:Ld02;

    invoke-interface {p3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p3

    move-object v4, p3

    check-cast v4, Ljava/util/Map;

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedProducts:Ld02;

    invoke-interface {p3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p3

    move-object v5, p3

    check-cast v5, Ljava/util/Map;

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->$derivedAssets:Ld02;

    invoke-interface {p3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p3

    move-object v6, p3

    check-cast v6, Ljava/util/Map;

    and-int/lit8 p3, p4, 0xe

    const p4, 0x49240

    or-int v8, p3, p4

    move-object v2, p1

    move-object v3, p2

    invoke-virtual/range {v1 .. v8}, Lcom/adapty/ui/internal/ui/FlowViewModel;->resolveTextWith$adapty_ui_release(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;

    move-result-object p1

    const/4 p2, 0x0

    .line 3
    invoke-virtual {v7, p2}, LfC;->p(Z)V

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/text/StringId;

    check-cast p2, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    check-cast p3, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9;->invoke(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;

    move-result-object p1

    return-object p1
.end method
