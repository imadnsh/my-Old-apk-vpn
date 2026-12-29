.class final Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextElement;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;
    .locals 4

    check-cast p1, LfC;

    const p2, 0x1bc7d6cb

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    const/4 p2, 0x0

    .line 2
    invoke-static {p1, p2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getResolveText(LXB;I)LIe0;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextElement;->getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v2

    const/16 v3, 0x40

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v0, v1, v2, p1, v3}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/text/StringWrapper;

    .line 3
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;->invoke(LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;

    move-result-object p1

    return-object p1
.end method
