.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic $currentMs:J

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;->$currentMs:J

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Long;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1
    iget-wide v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;->$currentMs:J

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long p2, v2, v0

    if-eqz p2, :cond_0

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;->$onChange:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineDatePicker$1$1$2;->emit(Ljava/lang/Long;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
