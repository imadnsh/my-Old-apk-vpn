.class final Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/SectionElement;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/SectionElement;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;->invoke(ILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(ILXB;I)V
    .locals 1

    and-int/lit8 v0, p3, 0xe

    if-nez v0, :cond_1

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->d(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 p3, p3, 0x5b

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    .line 2
    move-object p3, p2

    check-cast p3, LfC;

    invoke-virtual {p3}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p3}, LfC;->R()V

    return-void

    :cond_3
    :goto_1
    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/SectionElement;

    invoke-virtual {p3}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object p3

    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    check-cast p1, Lcom/adapty/ui/internal/ui/element/UIElement;

    const/4 v0, 0x0

    invoke-static {p1, p3, p2, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->render(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method
