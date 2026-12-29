.class public final LTw0;
.super Lnt2;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/View;

.field public b:I

.field public c:I

.field public final d:[I


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lnt2;-><init>(I)V

    const/4 v0, 0x2

    new-array v0, v0, [I

    iput-object v0, p0, LTw0;->d:[I

    iput-object p1, p0, LTw0;->a:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final onEnd(Lut2;)V
    .locals 1

    iget-object p1, p0, LTw0;->a:Landroid/view/View;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    return-void
.end method

.method public final onPrepare(Lut2;)V
    .locals 1

    iget-object p1, p0, LTw0;->a:Landroid/view/View;

    iget-object v0, p0, LTw0;->d:[I

    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 p1, 0x1

    aget p1, v0, p1

    iput p1, p0, LTw0;->b:I

    return-void
.end method

.method public final onProgress(LQt2;Ljava/util/List;)LQt2;
    .locals 2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lut2;

    iget-object v1, v0, Lut2;->a:Ltt2;

    invoke-virtual {v1}, Ltt2;->d()I

    move-result v1

    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_0

    iget p2, p0, LTw0;->c:I

    iget-object v0, v0, Lut2;->a:Ltt2;

    invoke-virtual {v0}, Ltt2;->c()F

    move-result v0

    const/4 v1, 0x0

    invoke-static {v0, p2, v1}, Lkd;->c(FII)I

    move-result p2

    int-to-float p2, p2

    iget-object v0, p0, LTw0;->a:Landroid/view/View;

    invoke-virtual {v0, p2}, Landroid/view/View;->setTranslationY(F)V

    :cond_1
    return-object p1
.end method

.method public final onStart(Lut2;Lmt2;)Lmt2;
    .locals 2

    iget-object p1, p0, LTw0;->a:Landroid/view/View;

    iget-object v0, p0, LTw0;->d:[I

    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v1, 0x1

    aget v0, v0, v1

    iget v1, p0, LTw0;->b:I

    sub-int/2addr v1, v0

    iput v1, p0, LTw0;->c:I

    int-to-float v0, v1

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    return-object p2
.end method
