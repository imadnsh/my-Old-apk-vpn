.class public final LMh1;
.super LYJ0;
.source "SourceFile"


# virtual methods
.method public final bridge synthetic h(LeC1;I)V
    .locals 0

    check-cast p1, LfC1;

    invoke-virtual {p0, p1, p2}, LMh1;->i(LfC1;I)V

    return-void
.end method

.method public final i(LfC1;I)V
    .locals 3

    invoke-super {p0, p1, p2}, LfC1;->i(LfC1;I)V

    iget-object p2, p0, LfC1;->d:LS92;

    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    invoke-static {p2}, LIK1;->d0(Landroid/content/Context;)Landroid/graphics/Point;

    move-result-object p2

    iget v0, p2, Landroid/graphics/Point;->x:I

    int-to-float v0, v0

    iget-object v1, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v1, v1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v1, v2, v0}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetWidthJNI(JF)V

    iget p2, p2, Landroid/graphics/Point;->y:I

    int-to-float p2, p2

    iget-object p1, p1, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v0, p1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v0, v1, p2}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleSetHeightJNI(JF)V

    return-void
.end method
