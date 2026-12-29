.class final Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$1"
    f = "TextFieldElement.kt"
    l = {}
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
.field final synthetic $currentText:Ljava/lang/String;

.field final synthetic $fieldValue$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $pendingTexts:LRh;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRh;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method public constructor <init>(LRh;Ljava/lang/String;LV31;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRh;",
            "Ljava/lang/String;",
            "LV31;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$fieldValue$delegate:LV31;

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

    new-instance p1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$fieldValue$delegate:LV31;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;-><init>(LRh;Ljava/lang/String;LV31;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->label:I

    if-nez v0, :cond_2

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    invoke-virtual {p1, v0}, LRh;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    :goto_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    invoke-virtual {p1}, LRh;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    invoke-virtual {p1}, LRh;->removeFirst()Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$fieldValue$delegate:LV31;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$1(LV31;)LB82;

    move-result-object v0

    iget-object v0, v0, LB82;->a:Lwd;

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$pendingTexts:LRh;

    invoke-virtual {p1}, LRh;->clear()V

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$fieldValue$delegate:LV31;

    new-instance v0, LB82;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1$1;->$currentText:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v2, v2}, Lbv2;->g(II)J

    move-result-wide v2

    const/4 v4, 0x4

    invoke-direct {v0, v1, v2, v3, v4}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$toComposable$1;->access$invoke$lambda$2(LV31;LB82;)V

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
