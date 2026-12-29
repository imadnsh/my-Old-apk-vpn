.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $hadFocus$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $isFieldFocused$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;Lkotlin/jvm/functions/Function1;LV31;LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
            "Lkotlin/jvm/functions/Function1;",
            "LV31;",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$isFieldFocused$delegate:LV31;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$hadFocus$delegate:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ldb0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->invoke(Ldb0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ldb0;)V
    .locals 3

    const-string v0, "focusState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$isFieldFocused$delegate:LV31;

    check-cast p1, Leb0;

    invoke-virtual {p1}, Leb0;->a()Z

    move-result v1

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$18(LV31;Z)V

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getFocusId$adapty_ui_release()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Leb0;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v2, Lcom/adapty/ui/internal/store/Message$FocusChanged;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$FocusChanged;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Leb0;->a()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$hadFocus$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$6(LV31;)Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    .line 7
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v2, Lcom/adapty/ui/internal/store/Message$FocusLost;

    invoke-direct {v2, v0}, Lcom/adapty/ui/internal/store/Message$FocusLost;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$9$1;->$hadFocus$delegate:LV31;

    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    invoke-static {v0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$7(LV31;Z)V

    return-void
.end method
