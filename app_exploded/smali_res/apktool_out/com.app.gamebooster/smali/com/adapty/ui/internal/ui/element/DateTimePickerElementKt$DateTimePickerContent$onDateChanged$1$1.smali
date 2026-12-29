.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->DateTimePickerContent(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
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

.field final synthetic $element:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;

.field final synthetic $maxMs:Ljava/lang/Long;

.field final synthetic $minMs:Ljava/lang/Long;

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;


# direct methods
.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$minMs:Ljava/lang/Long;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$maxMs:Ljava/lang/Long;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$element:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->invoke(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(J)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$minMs:Ljava/lang/Long;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$maxMs:Ljava/lang/Long;

    invoke-static {p1, p2, v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$clampMs(JLjava/lang/Long;Ljava/lang/Long;)J

    move-result-wide p1

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$element:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v2

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v1, v2, p1, p2}, Lcom/adapty/ui/internal/store/Message$ValueChanged;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
