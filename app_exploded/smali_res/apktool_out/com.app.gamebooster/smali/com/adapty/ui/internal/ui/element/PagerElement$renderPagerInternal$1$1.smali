.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1"
    f = "PagerElement.kt"
    l = {
        0x8d
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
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

.field final synthetic $pagerState:LXk1;

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(LXk1;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXk1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$pagerState:LXk1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$pagerState:LXk1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;-><init>(LXk1;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->label:I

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

    new-instance p1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$pagerState:LXk1;

    invoke-direct {p1, v1}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$1;-><init>(LXk1;)V

    invoke-static {p1}, Lje0;->T(Lte0;)LfK;

    move-result-object p1

    new-instance v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1;

    invoke-direct {p1, v1}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1;-><init>(Ly90;)V

    invoke-static {p1}, LC90;->u(Ly90;)Ly90;

    move-result-object p1

    new-instance v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v1, v3, v4, v5}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1$4;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    iput v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;->label:I

    invoke-interface {p1, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
