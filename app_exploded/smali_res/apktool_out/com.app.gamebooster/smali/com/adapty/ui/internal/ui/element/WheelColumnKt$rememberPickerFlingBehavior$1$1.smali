.class public final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->rememberPickerFlingBehavior(LxM0;LXB;I)La90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic $snapFling:La90;


# direct methods
.method public constructor <init>(La90;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;->$snapFling:La90;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public performFling(LFN1;FLyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFN1;",
            "F",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;

    iget v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;

    invoke-direct {v0, p0, p3}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;-><init>(Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const p3, -0x3915a000    # -30000.0f

    const v2, 0x46ea6000    # 30000.0f

    invoke-static {p2, p3, v2}, Lfk0;->q(FFF)F

    move-result p2

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;->$snapFling:La90;

    iput v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1$performFling$1;->label:I

    invoke-interface {p3, p1, p2, v0}, La90;->performFling(LFN1;FLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p1

    new-instance p2, Ljava/lang/Float;

    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    return-object p2
.end method
