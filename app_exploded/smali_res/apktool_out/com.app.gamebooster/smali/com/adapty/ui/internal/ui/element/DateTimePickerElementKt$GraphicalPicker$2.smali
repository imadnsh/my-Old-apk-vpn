.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic $$changed:I

.field final synthetic $currentMs:J

.field final synthetic $maxMs:Ljava/lang/Long;

.field final synthetic $minMs:Ljava/lang/Long;

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $showDate:Z

.field final synthetic $showTime:Z

.field final synthetic $tint:J


# direct methods
.method public constructor <init>(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZZ",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "J",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$currentMs:J

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$showDate:Z

    iput-boolean p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$showTime:Z

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$minMs:Ljava/lang/Long;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$maxMs:Ljava/lang/Long;

    iput-wide p7, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$tint:J

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iput p10, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$$changed:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

    .line 2
    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$currentMs:J

    iget-boolean v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$showDate:Z

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$showTime:Z

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$minMs:Ljava/lang/Long;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$maxMs:Ljava/lang/Long;

    iget-wide v6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$tint:J

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$GraphicalPicker$2;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v10

    move-object v9, p1

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$GraphicalPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V

    return-void
.end method
