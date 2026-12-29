.class final Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextElement;->toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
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
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "(LXB;I)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextElement;Lh11;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextElement;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->$modifier:Lh11;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 12

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    .line 5
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getAttributes()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v2

    .line 6
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->getTextAlign()Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v3

    .line 7
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/TextElement;->getMaxLines$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v4

    .line 8
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/TextElement;->getOnOverflow$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    move-result-object v5

    .line 9
    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->$modifier:Lh11;

    .line 10
    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    .line 11
    new-instance v8, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextElement;

    invoke-direct {v8, p2}, Lcom/adapty/ui/internal/ui/element/TextElement$toComposable$1$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextElement;)V

    const/16 v10, 0x8

    const/4 v11, 0x0

    move-object v9, p1

    invoke-virtual/range {v1 .. v11}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V

    return-void
.end method
