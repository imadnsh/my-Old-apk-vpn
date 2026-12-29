.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$4"
    f = "TextFieldElement.kt"
    l = {
        0x12f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->invoke(LXB;I)V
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
.field final synthetic $bringIntoViewRequester:Lxq;

.field final synthetic $isFieldFocused$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(LV31;Lxq;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Lxq;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$isFieldFocused$delegate:LV31;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$bringIntoViewRequester:Lxq;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$isFieldFocused$delegate:LV31;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$bringIntoViewRequester:Lxq;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;-><init>(LV31;Lxq;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$isFieldFocused$delegate:LV31;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$17(LV31;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->$bringIntoViewRequester:Lxq;

    :try_start_1
    iput v2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$4;->label:I

    check-cast p1, LAq;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, p0}, LAq;->a(LiE1;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :goto_0
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
