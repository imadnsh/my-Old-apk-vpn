.class final Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.LinearProgressElement$toComposable$1$1$1"
    f = "LinearProgressElement.kt"
    l = {
        0x73
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->invoke(LXB;I)V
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

.field final synthetic $prevRaw$delegate:Lm31;

.field final synthetic $rawValue:F

.field final synthetic $screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field final synthetic $skipAnimation:Z

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;


# direct methods
.method public constructor <init>(FLcom/adapty/ui/internal/ui/element/LinearProgressElement;ZLkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lm31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lcom/adapty/ui/internal/ui/element/LinearProgressElement;",
            "Z",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "Lm31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$rawValue:F

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$skipAnimation:Z

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$prevRaw$delegate:Lm31;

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$rawValue:F

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$skipAnimation:Z

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$prevRaw$delegate:Lm31;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;-><init>(FLcom/adapty/ui/internal/ui/element/LinearProgressElement;ZLkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lm31;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$rawValue:F

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$prevRaw$delegate:Lm31;

    invoke-static {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$1(Lm31;)F

    move-result v1

    cmpg-float p1, p1, v1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$prevRaw$delegate:Lm31;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$rawValue:F

    invoke-static {p1, v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;->access$invoke$lambda$2(Lm31;F)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_5

    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$skipAnimation:Z

    if-eqz p1, :cond_3

    const-wide/16 v3, 0x0

    goto :goto_0

    :cond_3
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getDurationMillis$adapty_ui_release()I

    move-result p1

    int-to-long v3, p1

    :goto_0
    iput v2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->label:I

    invoke-static {v3, v4, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v0, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->this$0:Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1$1$1;->$screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
