.class public final LTK1;
.super LYJ0;
.source "SourceFile"


# instance fields
.field public final A:[F

.field public final B:[F

.field public C:Z

.field public z:LOK1;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, LYJ0;-><init>()V

    sget-object v0, LNo2;->a:[I

    const/16 v0, 0x9

    new-array v1, v0, [F

    iput-object v1, p0, LTK1;->A:[F

    new-array v1, v0, [F

    iput-object v1, p0, LTK1;->B:[F

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v2, p0, LTK1;->A:[F

    const/high16 v3, 0x7fc00000    # Float.NaN

    aput v3, v2, v1

    iget-object v2, p0, LTK1;->B:[F

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static I(LLK1;FF)F
    .locals 1

    sget-object v0, LLK1;->a:LLK1;

    if-ne p0, v0, :cond_0

    return p2

    :cond_0
    sget-object v0, LLK1;->c:LLK1;

    if-ne p0, v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    move-result p0

    return p0

    :cond_1
    add-float/2addr p1, p2

    return p1
.end method


# virtual methods
.method public final J()V
    .locals 15

    iget-object v0, p0, LTK1;->z:LOK1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, v0, LOK1;->b:LSK1;

    sget-object v2, LSK1;->a:LSK1;

    if-ne v1, v2, :cond_1

    iget-object v3, p0, LTK1;->A:[F

    goto :goto_0

    :cond_1
    iget-object v3, p0, LTK1;->B:[F

    :goto_0
    const/16 v4, 0x8

    aget v4, v3, v4

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_2

    :goto_1
    move v5, v4

    move v6, v5

    move v7, v6

    goto :goto_2

    :cond_2
    const/4 v4, 0x0

    goto :goto_1

    :goto_2
    const/4 v8, 0x7

    aget v8, v3, v8

    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_3

    move v4, v8

    move v6, v4

    :cond_3
    const/4 v8, 0x6

    aget v8, v3, v8

    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_4

    move v5, v8

    move v7, v5

    :cond_4
    const/4 v8, 0x1

    aget v9, v3, v8

    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_5

    move v4, v9

    :cond_5
    const/4 v9, 0x2

    aget v10, v3, v9

    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-nez v11, :cond_6

    move v5, v10

    :cond_6
    const/4 v10, 0x3

    aget v11, v3, v10

    invoke-static {v11}, Ljava/lang/Float;->isNaN(F)Z

    move-result v12

    if-nez v12, :cond_7

    move v6, v11

    :cond_7
    const/4 v11, 0x0

    aget v3, v3, v11

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v12

    if-nez v12, :cond_8

    move v7, v3

    :cond_8
    invoke-static {v4}, Lth0;->X(F)F

    move-result v3

    invoke-static {v5}, Lth0;->X(F)F

    move-result v4

    invoke-static {v6}, Lth0;->X(F)F

    move-result v5

    invoke-static {v7}, Lth0;->X(F)F

    move-result v6

    iget-object v7, v0, LOK1;->c:LMK1;

    iget-object v12, v7, LMK1;->d:LLK1;

    iget-object v13, v7, LMK1;->c:LLK1;

    iget-object v14, v7, LMK1;->b:LLK1;

    iget-object v7, v7, LMK1;->a:LLK1;

    iget-object v0, v0, LOK1;->a:LUY;

    if-ne v1, v2, :cond_9

    iget v1, v0, LUY;->a:F

    invoke-static {v7, v1, v3}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v8}, LfC1;->c(FI)V

    iget v1, v0, LUY;->b:F

    invoke-static {v14, v1, v4}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v9}, LfC1;->c(FI)V

    iget v1, v0, LUY;->c:F

    invoke-static {v13, v1, v5}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v10}, LfC1;->c(FI)V

    iget v0, v0, LUY;->d:F

    invoke-static {v12, v0, v6}, LTK1;->I(LLK1;FF)F

    move-result v0

    invoke-virtual {p0, v0, v11}, LfC1;->c(FI)V

    return-void

    :cond_9
    iget v1, v0, LUY;->a:F

    invoke-static {v7, v1, v3}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v8}, LfC1;->C(FI)V

    iget v1, v0, LUY;->b:F

    invoke-static {v14, v1, v4}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v9}, LfC1;->C(FI)V

    iget v1, v0, LUY;->c:F

    invoke-static {v13, v1, v5}, LTK1;->I(LLK1;FF)F

    move-result v1

    invoke-virtual {p0, v1, v10}, LfC1;->C(FI)V

    iget v0, v0, LUY;->d:F

    invoke-static {v12, v0, v6}, LTK1;->I(LLK1;FF)F

    move-result v0

    invoke-virtual {p0, v0, v11}, LfC1;->C(FI)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LOK1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LTK1;->z:LOK1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, LOK1;->b:LSK1;

    move-object v2, p1

    check-cast v2, LOK1;

    iget-object v2, v2, LOK1;->b:LSK1;

    if-eq v0, v2, :cond_2

    sget-object v2, LSK1;->a:LSK1;

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ne v0, v2, :cond_1

    iget-object v0, p0, LTK1;->A:[F

    aget v2, v0, v5

    invoke-virtual {p0, v2, v5}, LfC1;->c(FI)V

    aget v2, v0, v4

    invoke-virtual {p0, v2, v4}, LfC1;->c(FI)V

    aget v2, v0, v3

    invoke-virtual {p0, v2, v3}, LfC1;->c(FI)V

    aget v0, v0, v1

    invoke-virtual {p0, v0, v1}, LfC1;->c(FI)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, LTK1;->B:[F

    aget v2, v0, v5

    invoke-virtual {p0, v2, v5}, LfC1;->C(FI)V

    aget v2, v0, v4

    invoke-virtual {p0, v2, v4}, LfC1;->C(FI)V

    aget v2, v0, v3

    invoke-virtual {p0, v2, v3}, LfC1;->C(FI)V

    aget v0, v0, v1

    invoke-virtual {p0, v0, v1}, LfC1;->C(FI)V

    :goto_0
    invoke-virtual {p0}, LfC1;->t()V

    :cond_2
    check-cast p1, LOK1;

    iput-object p1, p0, LTK1;->z:LOK1;

    iput-boolean v1, p0, LTK1;->C:Z

    invoke-virtual {p0}, LTK1;->J()V

    return-void
.end method

.method public final f(LO61;)V
    .locals 1

    const-string v0, "nativeViewHierarchyOptimizer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p1, p0, LTK1;->C:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, LTK1;->C:Z

    invoke-virtual {p0}, LTK1;->J()V

    :cond_0
    return-void
.end method

.method public setMargins(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 3
    .annotation runtime LxB1;
        names = {
            "margin",
            "marginVertical",
            "marginHorizontal",
            "marginStart",
            "marginEnd",
            "marginTop",
            "marginBottom",
            "marginLeft",
            "marginRight"
        }
    .end annotation

    const-string v0, "margin"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LNo2;->b:[I

    aget v0, v0, p1

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v1, v2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v1

    double-to-float v1, v1

    goto :goto_0

    :cond_0
    const/high16 v1, 0x7fc00000    # Float.NaN

    :goto_0
    iget-object v2, p0, LTK1;->B:[F

    aput v1, v2, v0

    invoke-super {p0, p1, p2}, LYJ0;->setMargins(ILcom/facebook/react/bridge/Dynamic;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LTK1;->C:Z

    return-void
.end method

.method public setPaddings(ILcom/facebook/react/bridge/Dynamic;)V
    .locals 3
    .annotation runtime LxB1;
        names = {
            "padding",
            "paddingVertical",
            "paddingHorizontal",
            "paddingStart",
            "paddingEnd",
            "paddingTop",
            "paddingBottom",
            "paddingLeft",
            "paddingRight"
        }
    .end annotation

    const-string v0, "padding"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LNo2;->b:[I

    aget v0, v0, p1

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v1

    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v1, v2, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v1

    double-to-float v1, v1

    goto :goto_0

    :cond_0
    const/high16 v1, 0x7fc00000    # Float.NaN

    :goto_0
    iget-object v2, p0, LTK1;->A:[F

    aput v1, v2, v0

    invoke-super {p0, p1, p2}, LYJ0;->setPaddings(ILcom/facebook/react/bridge/Dynamic;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LTK1;->C:Z

    return-void
.end method
