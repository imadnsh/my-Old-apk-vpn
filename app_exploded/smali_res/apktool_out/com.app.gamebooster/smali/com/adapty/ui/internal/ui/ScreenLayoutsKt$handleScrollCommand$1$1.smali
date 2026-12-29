.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1"
    f = "ScreenLayouts.kt"
    l = {
        0x1ef,
        0x1f0,
        0x1f2
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt;->handleScrollCommand(LHN1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLXB;II)V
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $kind:Ljava/lang/String;

.field final synthetic $reverseScrolling:Z

.field final synthetic $screenInstance:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

.field final synthetic $scrollState:LHN1;

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/ScrollCommand;Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/lang/String;ZLHN1;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/ScrollCommand;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Ljava/lang/String;",
            "Z",
            "LHN1;",
            "Lkotlin/jvm/functions/Function1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$screenInstance:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$kind:Ljava/lang/String;

    iput-boolean p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$reverseScrolling:Z

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollState:LHN1;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$screenInstance:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$kind:Ljava/lang/String;

    iget-boolean v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$reverseScrolling:Z

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollState:LHN1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;-><init>(Lcom/adapty/ui/internal/store/ScrollCommand;Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/lang/String;ZLHN1;Lkotlin/jvm/functions/Function1;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->label:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    sget-object v5, LTi2;->a:LTi2;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollCommand:Lcom/adapty/ui/internal/store/ScrollCommand;

    if-nez p1, :cond_4

    goto/16 :goto_5

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/ScrollCommand;->getInstanceId()Ljava/lang/String;

    move-result-object v1

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$screenInstance:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_5

    :cond_5
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/ScrollCommand;->getKind()Ljava/lang/String;

    move-result-object v1

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$kind:Ljava/lang/String;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/ScrollCommand;->getValue()Ljava/lang/String;

    move-result-object p1

    const-string v1, "start"

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v6, 0x0

    if-eqz v1, :cond_7

    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$reverseScrolling:Z

    goto :goto_1

    :cond_7
    const-string v1, "end"

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$reverseScrolling:Z

    if-nez p1, :cond_8

    move p1, v4

    goto :goto_1

    :cond_8
    move p1, v6

    :goto_1
    if-eqz p1, :cond_a

    new-instance p1, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollState:LHN1;

    invoke-direct {p1, v1}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$1;-><init>(LHN1;)V

    invoke-static {p1}, Lje0;->T(Lte0;)LfK;

    move-result-object p1

    new-instance v1, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1$2;-><init>(LyF;)V

    iput v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->label:I

    invoke-static {p1, v1, p0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_3

    :cond_9
    :goto_2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollState:LHN1;

    iget-object v1, p1, LHN1;->e:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    iput v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->label:I

    invoke-static {p1, v1, p0}, LHN1;->f(LHN1;ILyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_b

    goto :goto_3

    :cond_a
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$scrollState:LHN1;

    iput v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->label:I

    invoke-static {p1, v6, p0}, LHN1;->f(LHN1;ILyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_b

    :goto_3
    return-object v0

    :cond_b
    :goto_4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$handleScrollCommand$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v0, Lcom/adapty/ui/internal/store/Message$ScrollCommandConsumed;->INSTANCE:Lcom/adapty/ui/internal/store/Message$ScrollCommandConsumed;

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    :goto_5
    return-object v5
.end method
