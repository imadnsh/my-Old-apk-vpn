.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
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
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMinLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$5$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "UI v4.0.2: TextField: clamping min_rows="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " to max_rows="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
