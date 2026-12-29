.class final Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt;->WheelPickerContent(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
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

.field final synthetic $element:Lcom/adapty/ui/internal/ui/element/WheelPickerElement;

.field final synthetic $items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;


# direct methods
.method public constructor <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/WheelPickerElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$items:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$element:Lcom/adapty/ui/internal/ui/element/WheelPickerElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->invoke(I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(I)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$items:Ljava/util/List;

    invoke-static {v0}, LUv2;->H(Ljava/util/List;)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {p1, v1, v0}, Lfk0;->r(III)I

    move-result p1

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$element:Lcom/adapty/ui/internal/ui/element/WheelPickerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$items:Ljava/util/List;

    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerItem;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/WheelPickerElementKt$WheelPickerContent$2$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v1, v2, p1, v3}, Lcom/adapty/ui/internal/store/Message$ValueChanged;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
