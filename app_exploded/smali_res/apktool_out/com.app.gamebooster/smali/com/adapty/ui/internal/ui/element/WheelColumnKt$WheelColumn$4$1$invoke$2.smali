.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1$invoke$2"
    f = "WheelColumn.kt"
    l = {
        0x95,
        0x9a
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->invoke(LYp1;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LhI1;",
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

.field final synthetic $coroutineScope:LSG;

.field final synthetic $labelsLastIndexState:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(LxM0;LSG;Ld02;Ld02;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LxM0;",
            "LSG;",
            "Ld02;",
            "Ld02;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$listState:LxM0;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$coroutineScope:LSG;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$labelsLastIndexState:Ld02;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$centeredIndex$delegate:Ld02;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LhI1;-><init>(ILyF;)V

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$listState:LxM0;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$coroutineScope:LSG;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$labelsLastIndexState:Ld02;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$centeredIndex$delegate:Ld02;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;-><init>(LxM0;LSG;Ld02;Ld02;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->invoke(Lql;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lql;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lql;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->label:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    check-cast v0, LZA0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v7, v0

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    check-cast v1, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lql;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->label:I

    invoke-static {v1, p0, v3}, Lc62;->c(Lql;LhI1;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$listState:LxM0;

    iget-object p1, p1, LxM0;->i:LFP;

    invoke-virtual {p1}, LFP;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$coroutineScope:LSG;

    new-instance v4, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$listState:LxM0;

    invoke-direct {v4, v6, v5}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$stopJob$1;-><init>(LxM0;LyF;)V

    invoke-static {p1, v5, v5, v4, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    goto :goto_1

    :cond_4
    move-object p1, v5

    :goto_1
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->label:I

    sget-object v3, Lc62;->a:LuW;

    sget-object v3, LNp1;->b:LNp1;

    invoke-static {v1, v3, p0}, Lc62;->h(Lql;LNp1;Lkm;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    move-object v7, p1

    move-object p1, v1

    :goto_3
    check-cast p1, LUp1;

    if-eqz p1, :cond_6

    if-eqz v7, :cond_6

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$coroutineScope:LSG;

    new-instance v6, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$labelsLastIndexState:Ld02;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$listState:LxM0;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;->$centeredIndex$delegate:Ld02;

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2$1;-><init>(LZA0;Ld02;LxM0;Ld02;LyF;)V

    invoke-static {p1, v5, v5, v6, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
