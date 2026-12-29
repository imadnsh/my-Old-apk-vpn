.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1"
    f = "DateTimePickerElement.kt"
    l = {
        0x1c6
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->InlineTimePicker(JLkotlin/jvm/functions/Function2;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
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
.field final synthetic $initialHour:I

.field final synthetic $initialMinute:I

.field final synthetic $onChange:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $state:Lxb2;

.field label:I


# direct methods
.method public constructor <init>(Lxb2;IILkotlin/jvm/functions/Function2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxb2;",
            "II",
            "Lkotlin/jvm/functions/Function2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$state:Lxb2;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialHour:I

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialMinute:I

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$onChange:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$state:Lxb2;

    iget v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialHour:I

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialMinute:I

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$onChange:Lkotlin/jvm/functions/Function2;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;-><init>(Lxb2;IILkotlin/jvm/functions/Function2;LyF;)V

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$state:Lxb2;

    invoke-direct {p1, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$1;-><init>(Lxb2;)V

    invoke-static {p1}, Lje0;->T(Lte0;)LfK;

    move-result-object p1

    invoke-static {p1}, LC90;->u(Ly90;)Ly90;

    move-result-object p1

    new-instance v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialHour:I

    iget v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$initialMinute:I

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->$onChange:Lkotlin/jvm/functions/Function2;

    invoke-direct {v1, v3, v4, v5}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1$2;-><init>(IILkotlin/jvm/functions/Function2;)V

    iput v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$InlineTimePicker$1;->label:I

    invoke-interface {p1, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
