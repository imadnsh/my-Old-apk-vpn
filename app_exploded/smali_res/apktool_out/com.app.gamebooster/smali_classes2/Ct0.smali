.class public final LCt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lst0;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Lst0;ILyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lst0;",
            "I",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LCt0;->f:Lst0;

    iput p2, p0, LCt0;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LCt0;

    iget-object v0, p0, LCt0;->f:Lst0;

    iget v1, p0, LCt0;->g:I

    invoke-direct {p1, v0, v1, p2}, LCt0;-><init>(Lst0;ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LCt0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LCt0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LCt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LCt0;->f:Lst0;

    iget-object v0, p1, Lst0;->a:Landroid/webkit/WebView;

    const/4 v1, 0x0

    sget-object v2, LTi2;->a:LTi2;

    if-nez v0, :cond_0

    const-string p1, "WebView height update skipped, new height will be used once it is displayed."

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v2

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_1

    const-string p1, "WebView height update skipped because of null layoutParams, new height will be used once it is displayed."

    invoke-static {p1, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v2

    :cond_1
    iget v1, p0, LCt0;->g:I

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object v3, p1, Lst0;->a:Landroid/webkit/WebView;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v0}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p1, Lst0;->r:LAW;

    if-eqz v0, :cond_2

    iget-object v3, p1, Lst0;->l:LVr2$c;

    iget-boolean v4, p1, Lst0;->c:Z

    invoke-virtual {p1, v1, v3, v4}, Lst0;->c(ILVr2$c;Z)LAW$b;

    move-result-object p1

    invoke-virtual {v0, p1}, LAW;->setParams(LAW$b;)V

    :cond_2
    return-object v2
.end method
