.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$3$1"
    f = "WheelColumn.kt"
    l = {
        0x7e
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V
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
.field final synthetic $centeredIndex$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;

.field final synthetic $safeIndex:I

.field label:I


# direct methods
.method public constructor <init>(LxM0;ILd02;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LxM0;",
            "I",
            "Ld02;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$listState:LxM0;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$safeIndex:I

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$centeredIndex$delegate:Ld02;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$listState:LxM0;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$safeIndex:I

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$centeredIndex$delegate:Ld02;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;-><init>(LxM0;ILd02;LyF;)V

    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->label:I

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

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$listState:LxM0;

    iget-object p1, p1, LxM0;->i:LFP;

    invoke-virtual {p1}, LFP;->a()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$centeredIndex$delegate:Ld02;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->access$WheelColumn_VED5Zb4$lambda$3(Ld02;)I

    move-result p1

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$safeIndex:I

    if-eq p1, v1, :cond_2

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->$listState:LxM0;

    iput v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;->label:I

    invoke-static {p1, v1, p0}, LxM0;->f(LxM0;ILP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
