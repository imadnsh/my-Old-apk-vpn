.class Lcom/horcrux/svg/RenderableViewManager$TextViewManagerAbstract;
.super Lcom/horcrux/svg/RenderableViewManager$GroupViewManagerAbstract;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/horcrux/svg/RenderableViewManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TextViewManagerAbstract"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Lcom/horcrux/svg/Z;",
        ">",
        "Lcom/horcrux/svg/RenderableViewManager$GroupViewManagerAbstract<",
        "TK;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/horcrux/svg/VirtualViewManager$SVGClass;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/horcrux/svg/RenderableViewManager$GroupViewManagerAbstract;-><init>(Lcom/horcrux/svg/VirtualViewManager$SVGClass;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    invoke-super {p0, p1}, Lqp0;->removeAllViews(Landroid/view/View;)V

    return-void
.end method

.method public setAlignmentBaseline(Lcom/horcrux/svg/Z;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1, p2}, Lcom/horcrux/svg/Z;->s(Ljava/lang/String;)V

    return-void
.end method

.method public setBaselineShift(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "baselineShift"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setDx(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "dx"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->a(Lcom/facebook/react/bridge/Dynamic;)Ljava/util/ArrayList;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->n:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setDy(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "dy"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->a(Lcom/facebook/react/bridge/Dynamic;)Ljava/util/ArrayList;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->o:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setFont(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "font"
    .end annotation

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v1, :cond_0

    .line 4
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/g;->a:Lcom/facebook/react/bridge/ReadableMap;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 5
    iput-object p2, p1, Lcom/horcrux/svg/g;->a:Lcom/facebook/react/bridge/ReadableMap;

    .line 6
    :goto_0
    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public bridge synthetic setFont(Lcom/horcrux/svg/g;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime LwB1;
        name = "font"
    .end annotation

    .line 1
    check-cast p1, Lcom/horcrux/svg/Z;

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/RenderableViewManager$TextViewManagerAbstract;->setFont(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setInlineSize(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "inlineSize"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->b(Lcom/facebook/react/bridge/Dynamic;)LCK1;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->f:LCK1;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setLengthAdjust(Lcom/horcrux/svg/Z;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "lengthAdjust"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_2

    const-string v0, "spacing"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const-string v0, "spacingAndGlyphs"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p2, 0x2

    :goto_0
    iput p2, p1, Lcom/horcrux/svg/Z;->i:I

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "No enum constant com.horcrux.svg.TextProperties.TextLengthAdjust."

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Name is null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setMethod(Lcom/horcrux/svg/Z;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "alignmentBaseline"
    .end annotation

    invoke-virtual {p1, p2}, Lcom/horcrux/svg/Z;->s(Ljava/lang/String;)V

    return-void
.end method

.method public setRotate(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "rotate"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->a(Lcom/facebook/react/bridge/Dynamic;)Ljava/util/ArrayList;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->m:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setTextLength(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "textLength"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->b(Lcom/facebook/react/bridge/Dynamic;)LCK1;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->g:LCK1;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setVerticalAlign(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "verticalAlign"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    const/16 v1, 0x20

    invoke-virtual {p2, v1}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v1

    :try_start_0
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lr92;->a(Ljava/lang/String;)Lr92;

    move-result-object v2

    iput-object v2, p1, Lcom/horcrux/svg/Z;->j:Lr92;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v2, Lr92;->b:Lr92;

    iput-object v2, p1, Lcom/horcrux/svg/Z;->j:Lr92;

    :goto_0
    const/4 v2, 0x0

    :try_start_1
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    iput-object v0, p1, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    goto :goto_1

    :cond_0
    sget-object p2, Lr92;->b:Lr92;

    iput-object p2, p1, Lcom/horcrux/svg/Z;->j:Lr92;

    iput-object v0, p1, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    :goto_1
    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setX(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "x"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->a(Lcom/facebook/react/bridge/Dynamic;)Ljava/util/ArrayList;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->k:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public setY(Lcom/horcrux/svg/Z;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;",
            "Lcom/facebook/react/bridge/Dynamic;",
            ")V"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "y"
    .end annotation

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LCK1;->a(Lcom/facebook/react/bridge/Dynamic;)Ljava/util/ArrayList;

    move-result-object p2

    iput-object p2, p1, Lcom/horcrux/svg/Z;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method
