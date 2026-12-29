.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LA90;"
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
.field final synthetic $initialHour:I

.field final synthetic $initialMinute:I

.field final synthetic $onChange:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$initialHour:I

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$initialMinute:I

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$onChange:Lkotlin/jvm/functions/Function2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    .line 9
    check-cast p1, Lkotlin/Pair;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->emit(Lkotlin/Pair;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final emit(Lkotlin/Pair;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 2
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    .line 3
    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 4
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    .line 5
    iget v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$initialHour:I

    if-ne p2, v0, :cond_0

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$initialMinute:I

    if-eq p1, v0, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;->$onChange:Lkotlin/jvm/functions/Function2;

    .line 6
    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    new-instance p2, Ljava/lang/Integer;

    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 7
    invoke-interface {v0, v1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
