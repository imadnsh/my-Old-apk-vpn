.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$3"
    f = "PagerElement.kt"
    l = {
        0xa1,
        0xa2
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
.field final synthetic $animationsDisabled:Z

.field final synthetic $isDragged:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $pagerState:LXk1;

.field final synthetic $pages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $shouldAnimate:Z

.field final synthetic $wasFinishedForever:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $wasInterrupted:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Ld02;LV31;ZLcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Ljava/util/List;ZLV31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            "LV31;",
            "Z",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "LXk1;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;Z",
            "LV31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$isDragged:Ld02;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasInterrupted:LV31;

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$shouldAnimate:Z

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pagerState:LXk1;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pages:Ljava/util/List;

    iput-boolean p7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$animationsDisabled:Z

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasFinishedForever:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p9}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$isDragged:Ld02;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasInterrupted:LV31;

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$shouldAnimate:Z

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pagerState:LXk1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pages:Ljava/util/List;

    iget-boolean v7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$animationsDisabled:Z

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasFinishedForever:LV31;

    move-object v9, p2

    invoke-direct/range {v0 .. v9}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;-><init>(Ld02;LV31;ZLcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Ljava/util/List;ZLV31;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$isDragged:Ld02;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasInterrupted:LV31;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, v1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_3
    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$shouldAnimate:Z

    if-nez p1, :cond_4

    goto :goto_3

    :cond_4
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasInterrupted:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getAnimation$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;->getAfterInteractionDelayMillis$adapty_ui_release()J

    move-result-wide v5

    const-wide/16 v7, 0x1f4

    cmp-long p1, v5, v7

    if-gez p1, :cond_6

    move-wide v5, v7

    goto :goto_0

    :cond_5
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getAnimation$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;->getStartDelayMillis$adapty_ui_release()J

    move-result-wide v5

    :cond_6
    :goto_0
    iput v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->label:I

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_2

    :cond_7
    :goto_1
    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pagerState:LXk1;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$pages:Ljava/util/List;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getAnimation$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    move-result-object v7

    iget-boolean v8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$animationsDisabled:Z

    new-instance v9, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3$1;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->$wasFinishedForever:LV31;

    invoke-direct {v9, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3$1;-><init>(LV31;)V

    iput v3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;->label:I

    move-object v10, p0

    invoke-static/range {v4 .. v10}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$slideNext(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    :goto_2
    return-object v0

    :cond_8
    :goto_3
    return-object v2
.end method
