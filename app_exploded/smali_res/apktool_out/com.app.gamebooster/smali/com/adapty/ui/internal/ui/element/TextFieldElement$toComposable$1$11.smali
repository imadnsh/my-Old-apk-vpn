.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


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
.field final synthetic $fieldValue$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $phAutoSize:Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

.field final synthetic $phOverflowAtMinState:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $placeholderTextStyle:LF92;

.field final synthetic $resolveTextFn:LIe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIe0;"
        }
    .end annotation
.end field

.field final synthetic $resolvedMaxLines:I

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement;LF92;LIe0;LV31;Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;ILV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement;",
            "LF92;",
            "LIe0;",
            "LV31;",
            "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;",
            "I",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$placeholderTextStyle:LF92;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$resolveTextFn:LIe0;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$phOverflowAtMinState:LV31;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$phAutoSize:Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$resolvedMaxLines:I

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$fieldValue$delegate:LV31;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function2;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->invoke(Lkotlin/jvm/functions/Function2;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "innerTextField"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0xe

    if-nez v2, :cond_1

    move-object/from16 v2, p2

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v3, v2, 0x5b

    const/16 v4, 0x12

    if-ne v3, v4, :cond_3

    .line 2
    move-object/from16 v3, p2

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v3}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    move-object/from16 v14, p2

    check-cast v14, LfC;

    const v3, -0x58fcd033

    invoke-virtual {v14, v3}, LfC;->Z(I)V

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$fieldValue$delegate:LV31;

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$1(LV31;)LB82;

    move-result-object v3

    .line 5
    iget-object v3, v3, LB82;->a:Lwd;

    .line 6
    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_7

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v3

    if-eqz v3, :cond_7

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$placeholderTextStyle:LF92;

    if-eqz v3, :cond_7

    .line 8
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$resolveTextFn:LIe0;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v4

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->this$0:Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;->getPlaceholder$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;->getAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v5

    const/16 v6, 0x40

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v3, v4, v5, v14, v6}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/text/StringWrapper;

    if-eqz v3, :cond_4

    .line 9
    invoke-static {v3}, Lcom/adapty/ui/internal/text/StringWrapperKt;->toPlainString(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    :goto_3
    move-object v5, v3

    goto :goto_4

    :cond_4
    const-string v3, ""

    goto :goto_3

    .line 10
    :goto_4
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_7

    .line 11
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$phOverflowAtMinState:LV31;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/internal/ui/OverflowResult;

    if-eqz v3, :cond_5

    .line 12
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$phAutoSize:Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    if-eqz v4, :cond_5

    .line 13
    iget-object v15, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$placeholderTextStyle:LF92;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;->getMinFontSize-XSAIIZE()J

    move-result-wide v18

    const/16 v28, 0x0

    const v29, 0xfffffd

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    invoke-static/range {v15 .. v29}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v4

    :goto_5
    move-object v7, v4

    goto :goto_6

    .line 14
    :cond_5
    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$placeholderTextStyle:LF92;

    goto :goto_5

    :goto_6
    if-eqz v3, :cond_6

    const/4 v3, 0x0

    :goto_7
    move-object v13, v3

    goto :goto_8

    .line 15
    :cond_6
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$phAutoSize:Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;

    goto :goto_7

    .line 16
    :goto_8
    iget v11, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$11;->$resolvedMaxLines:I

    const v15, 0x40006000

    const/16 v16, 0x1aa

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v12, 0x0

    .line 17
    invoke-static/range {v5 .. v16}, LUv2;->c(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;LXB;II)V

    :cond_7
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v14, v3}, LfC;->p(Z)V

    and-int/lit8 v2, v2, 0xe

    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v14, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
