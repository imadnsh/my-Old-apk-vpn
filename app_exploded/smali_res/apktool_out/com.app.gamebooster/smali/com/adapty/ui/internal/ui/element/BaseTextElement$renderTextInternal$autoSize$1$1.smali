.class final Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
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
.field final synthetic $overflowAtMinState:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;->$overflowAtMinState:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/ui/OverflowResult;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;->invoke(Lcom/adapty/ui/internal/ui/OverflowResult;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lcom/adapty/ui/internal/ui/OverflowResult;)V
    .locals 1

    const-string v0, "overflow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$autoSize$1$1;->$overflowAtMinState:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    return-void
.end method
