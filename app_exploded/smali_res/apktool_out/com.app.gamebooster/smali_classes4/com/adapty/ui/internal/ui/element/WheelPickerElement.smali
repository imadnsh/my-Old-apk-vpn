.class public final Lcom/adapty/ui/internal/ui/element/WheelPickerElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001f\u0008\u0007\u0018\u00002\u00020\u0001Bc\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J1\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010 \u001a\u0004\u0008!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010#\u001a\u0004\u0008$\u0010%R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010&\u001a\u0004\u0008\'\u0010(R\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010)\u001a\u0004\u0008*\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010,\u001a\u0004\u0008-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010/\u001a\u0004\u00080\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010/\u001a\u0004\u00082\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u00103\u001a\u0004\u00084\u00105R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u00106\u001a\u0004\u00087\u00108R\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u00109\u001a\u0004\u0008:\u0010;\u00a8\u0006<"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelPickerElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "value",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "dataSource",
        "",
        "itemHeightDp",
        "",
        "visibleItems",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "textAttributes",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "selectedColor",
        "indicatorColor",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "indicatorCornerRadius",
        "Lcom/adapty/ui/internal/text/StringId;",
        "stringId",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;FILcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "getValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "getDataSource$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;",
        "F",
        "getItemHeightDp$adapty_ui_release",
        "()F",
        "I",
        "getVisibleItems$adapty_ui_release",
        "()I",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "getTextAttributes$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "getSelectedColor$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "getIndicatorColor$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "getIndicatorCornerRadius$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "getStringId$adapty_ui_release",
        "()Lcom/adapty/ui/internal/text/StringId;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private final dataSource:Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;

.field private final indicatorColor:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final indicatorCornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

.field private final itemHeightDp:F

.field private final selectedColor:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final stringId:Lcom/adapty/ui/internal/text/StringId;

.field private final textAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field private final value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

.field private final visibleItems:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;FILcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dataSource"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->dataSource:Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->itemHeightDp:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->visibleItems:I

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->textAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->selectedColor:Lcom/adapty/ui/internal/utils/VisualValue;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->indicatorColor:Lcom/adapty/ui/internal/utils/VisualValue;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->indicatorCornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->stringId:Lcom/adapty/ui/internal/text/StringId;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public final getDataSource$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->dataSource:Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;

    return-object v0
.end method

.method public final getIndicatorColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->indicatorColor:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getIndicatorCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->indicatorCornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    return-object v0
.end method

.method public final getItemHeightDp$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->itemHeightDp:F

    return v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getSelectedColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->selectedColor:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getStringId$adapty_ui_release()Lcom/adapty/ui/internal/text/StringId;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->stringId:Lcom/adapty/ui/internal/text/StringId;

    return-object v0
.end method

.method public final getTextAttributes$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->textAttributes:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    return-object v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
.end method

.method public final getVisibleItems$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->visibleItems:I

    return v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelPickerElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, 0xadffd26

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method
