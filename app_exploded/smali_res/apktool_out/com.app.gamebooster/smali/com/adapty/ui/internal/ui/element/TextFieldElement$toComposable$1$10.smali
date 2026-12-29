.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;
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

.field final synthetic $fieldValue$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $pendingTexts:LRh;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRh;"
        }
    .end annotation
.end field

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;LRh;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
            "LRh;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$pendingTexts:LRh;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$fieldValue$delegate:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LB82;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->invoke(LB82;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LB82;)V
    .locals 6

    const-string v0, "newValue"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LB82;->a:Lwd;

    .line 2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getInputConstraints$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 3
    iget-object v2, v0, Lwd;->b:Ljava/lang/String;

    .line 4
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->getMaxLength$adapty_ui_release()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 5
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-le v4, v3, :cond_0

    invoke-static {v3, v2}, Lx12;->k1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 6
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_2

    .line 7
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;->getRegex$adapty_ui_release()LcG1;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 8
    invoke-virtual {v1, v2}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    .line 9
    :cond_1
    iget-object v2, v0, Lwd;->b:Ljava/lang/String;

    .line 10
    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$fieldValue$delegate:LV31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$1(LV31;)LB82;

    move-result-object v1

    .line 11
    iget-object v1, v1, LB82;->a:Lwd;

    .line 12
    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    .line 13
    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    .line 14
    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$fieldValue$delegate:LV31;

    .line 15
    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    .line 16
    invoke-static {v2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    .line 17
    :cond_3
    new-instance p1, LB82;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    .line 18
    invoke-static {v0, v0}, Lbv2;->g(II)J

    move-result-wide v4

    const/4 v0, 0x4

    .line 19
    invoke-direct {p1, v2, v4, v5, v0}, LB82;-><init>(Ljava/lang/String;JI)V

    .line 20
    :goto_0
    invoke-static {v3, p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$2(LV31;LB82;)V

    if-nez v1, :cond_5

    .line 21
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$pendingTexts:LRh;

    invoke-virtual {p1, v2}, LRh;->addLast(Ljava/lang/Object;)V

    .line 22
    :goto_1
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$pendingTexts:LRh;

    .line 23
    iget v0, p1, LRh;->c:I

    const/16 v1, 0x20

    if-le v0, v1, :cond_4

    .line 24
    invoke-virtual {p1}, LRh;->removeFirst()Ljava/lang/Object;

    goto :goto_1

    .line 25
    :cond_4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$10;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2, v3}, Lcom/adapty/ui/internal/store/Message$ValueChanged;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    :goto_2
    return-void
.end method
