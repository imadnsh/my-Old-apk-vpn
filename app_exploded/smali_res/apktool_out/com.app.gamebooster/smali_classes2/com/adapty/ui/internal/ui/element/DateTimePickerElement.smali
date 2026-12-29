.class public final Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;,
        Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u00002\u00020\u0001:\u0002-.BG\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J1\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010 \u001a\u0004\u0008!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010#\u001a\u0004\u0008$\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010#\u001a\u0004\u0008&\u0010%R\u001c\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\'\u001a\u0004\u0008(\u0010)R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006/"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;",
        "kind",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "value",
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;",
        "components",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "minDate",
        "maxDate",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "color",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;",
        "getKind$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "getValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;",
        "getComponents$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "getMinDate$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "getMaxDate$adapty_ui_release",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "getColor$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "Components",
        "Kind",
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

.field private final color:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final components:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

.field private final kind:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

.field private final maxDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

.field private final minDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

.field private final value:Lcom/adapty/ui/internal/utils/TwoWayBinding;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1

    const-string v0, "kind"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "components"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->kind:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->components:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->minDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->maxDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->color:Lcom/adapty/ui/internal/utils/VisualValue;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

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

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public final getColor$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->color:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public final getComponents$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->components:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    return-object v0
.end method

.method public final getKind$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->kind:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getMaxDate$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DateTime;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->maxDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

    return-object v0
.end method

.method public final getMinDate$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DateTime;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->minDate:Lcom/adapty/ui/internal/ui/attributes/DateTime;

    return-object v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->value:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0x44dde1ca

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
