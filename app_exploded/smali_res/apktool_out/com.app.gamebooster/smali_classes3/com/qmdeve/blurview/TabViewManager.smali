.class public Lcom/qmdeve/blurview/TabViewManager;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;


# direct methods
.method public constructor <init>(Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    return-void
.end method


# virtual methods
.method public drawTabs(Landroid/graphics/Canvas;Ljava/util/List;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Ljava/util/List<",
            "Lcom/qmdeve/blurview/TabView;",
            ">;II)V"
        }
    .end annotation

    move-object/from16 v0, p0

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_2

    :cond_0
    iget-object v1, v0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v2

    div-int v7, v1, v2

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_2

    move-object/from16 v14, p2

    invoke-interface {v14, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/qmdeve/blurview/TabView;

    mul-int v5, v2, v7

    move/from16 v15, p3

    if-ne v2, v15, :cond_1

    const/4 v4, 0x1

    move v9, v4

    goto :goto_1

    :cond_1
    move v9, v1

    :goto_1
    iget-object v4, v0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v4}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->getSelectedColor()I

    move-result v10

    iget-object v4, v0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v4}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->getUnselectedColor()I

    move-result v11

    iget-object v4, v0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v4}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->getTextSize()F

    move-result v12

    iget-object v4, v0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v4}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->isTextBold()Z

    move-result v13

    const/4 v6, 0x0

    move-object/from16 v4, p1

    move/from16 v8, p4

    invoke-virtual/range {v3 .. v13}, Lcom/qmdeve/blurview/TabView;->draw(Landroid/graphics/Canvas;IIIIZIIFZ)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    :goto_2
    return-void
.end method

.method public handleTouchEvent(Landroid/view/MotionEvent;Ljava/util/List;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/MotionEvent;",
            "Ljava/util/List<",
            "Lcom/qmdeve/blurview/TabView;",
            ">;I)Z"
        }
    .end annotation

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    int-to-float p1, p3

    cmpg-float p1, v4, p1

    if-gtz p1, :cond_1

    const/4 p1, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/qmdeve/blurview/TabView;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v5

    iget-object v0, p0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v6

    move v7, p3

    invoke-virtual/range {v2 .. v7}, Lcom/qmdeve/blurview/TabView;->contains(FFIII)Z

    move-result p3

    if-eqz p3, :cond_0

    iget-object p2, p0, Lcom/qmdeve/blurview/TabViewManager;->mNavigationView:Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;

    invoke-virtual {p2, p1}, Lcom/qmdeve/blurview/widget/BlurBottomNavigationView;->setSelectedTab(I)V

    goto :goto_1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    move p3, v7

    goto :goto_0

    :cond_1
    :goto_1
    return v1
.end method
