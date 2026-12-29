.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->WheelPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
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
.field final synthetic $day:I

.field final synthetic $hour:I

.field final synthetic $minute:I

.field final synthetic $month:I

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $year:I


# direct methods
.method public constructor <init>(ILkotlin/jvm/functions/Function1;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1;",
            "IIII)V"
        }
    .end annotation

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$day:I

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$year:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$month:I

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$hour:I

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$minute:I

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

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->invoke(I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(I)V
    .locals 5

    add-int/lit8 p1, p1, 0x1

    .line 2
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$day:I

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$year:I

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$month:I

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$hour:I

    iget v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$WheelPicker$1$2$1;->$minute:I

    invoke-static {v1, v2, p1, v3, v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$buildMs(IIIII)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
