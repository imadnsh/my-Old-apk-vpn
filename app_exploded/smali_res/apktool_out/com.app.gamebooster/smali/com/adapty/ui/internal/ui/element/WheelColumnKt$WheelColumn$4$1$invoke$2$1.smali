.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2$1"
    f = "WheelColumn.kt"
    l = {
        0x9d,
        0xa0
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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

.field final synthetic $labelsLastIndexState:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;

.field final synthetic $stopJob:LZA0;

.field label:I


# direct methods
.method public constructor <init>(LZA0;Ld02;LxM0;Ld02;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZA0;",
            "Ld02;",
            "LxM0;",
            "Ld02;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$stopJob:LZA0;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$labelsLastIndexState:Ld02;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$listState:LxM0;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$centeredIndex$delegate:Ld02;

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$stopJob:LZA0;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$labelsLastIndexState:Ld02;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$listState:LxM0;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$centeredIndex$delegate:Ld02;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;-><init>(LZA0;Ld02;LxM0;Ld02;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$stopJob:LZA0;

    iput v3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->label:I

    invoke-interface {p1, p0}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$centeredIndex$delegate:Ld02;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->access$WheelColumn_VED5Zb4$lambda$3(Ld02;)I

    move-result p1

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$labelsLastIndexState:Ld02;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const/4 v3, 0x0

    invoke-static {p1, v3, v1}, Lfk0;->r(III)I

    move-result p1

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->$listState:LxM0;

    iput v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;->label:I

    invoke-static {v1, p1, p0}, LxM0;->f(LxM0;ILP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
