.class public final Lxq1;
.super Lo0;
.source "SourceFile"


# instance fields
.field public a:Lte0;

.field public b:LAq1;

.field public c:Ljava/lang/String;

.field public final d:Landroid/view/View;

.field public final e:Z

.field public final f:LZi1;

.field public final g:Landroid/view/WindowManager;

.field public final h:Landroid/view/WindowManager$LayoutParams;

.field public i:Lzq1;

.field public j:LbJ0;

.field public final k:LOl1;

.field public final l:LOl1;

.field public m:LCx0;

.field public final n:LrR;

.field public final o:Landroid/graphics/Rect;

.field public final p:LnX1;

.field public q:Lxe;

.field public final r:LOl1;

.field public s:Z

.field public final t:[I


# direct methods
.method public constructor <init>(Lte0;LAq1;Ljava/lang/String;Landroid/view/View;LcR;Lzq1;Ljava/util/UUID;Z)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    new-instance v0, Lyq1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZi1;-><init>(I)V

    goto :goto_0

    :cond_0
    new-instance v0, LZi1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZi1;-><init>(I)V

    :goto_0
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {p0, v1}, Lo0;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lxq1;->a:Lte0;

    iput-object p2, p0, Lxq1;->b:LAq1;

    iput-object p3, p0, Lxq1;->c:Ljava/lang/String;

    iput-object p4, p0, Lxq1;->d:Landroid/view/View;

    iput-boolean p8, p0, Lxq1;->e:Z

    iput-object v0, p0, Lxq1;->f:LZi1;

    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, p0, Lxq1;->g:Landroid/view/WindowManager;

    new-instance p1, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {p1}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    const p2, 0x800033

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget-object p2, p0, Lxq1;->b:LAq1;

    invoke-static {p4}, Lya;->b(Landroid/view/View;)Z

    move-result p3

    iget-boolean p8, p2, LAq1;->b:Z

    iget p2, p2, LAq1;->a:I

    if-eqz p8, :cond_1

    if-eqz p3, :cond_1

    or-int/lit16 p2, p2, 0x2000

    goto :goto_1

    :cond_1
    if-eqz p8, :cond_2

    if-nez p3, :cond_2

    and-int/lit16 p2, p2, -0x2001

    :cond_2
    :goto_1
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/16 p2, 0x3ea

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->type:I

    invoke-virtual {p4}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    move-result-object p2

    iput-object p2, p1, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    const/4 p2, -0x2

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->width:I

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 p2, -0x3

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->format:I

    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f1300bb

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    iput-object p1, p0, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    iput-object p6, p0, Lxq1;->i:Lzq1;

    sget-object p1, LbJ0;->a:LbJ0;

    iput-object p1, p0, Lxq1;->j:LbJ0;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, Lxq1;->k:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lxq1;->l:LOl1;

    new-instance p1, Lma;

    const/16 p2, 0x15

    invoke-direct {p1, p0, p2}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, Lxq1;->n:LrR;

    const/16 p1, 0x8

    int-to-float p1, p1

    new-instance p2, Landroid/graphics/Rect;

    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    iput-object p2, p0, Lxq1;->o:Landroid/graphics/Rect;

    new-instance p2, LnX1;

    new-instance p3, Lua;

    const/4 p6, 0x2

    invoke-direct {p3, p0, p6}, Lua;-><init>(Lxq1;I)V

    invoke-direct {p2, p3}, LnX1;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p2, p0, Lxq1;->p:LnX1;

    const p2, 0x1020002

    invoke-virtual {p0, p2}, Landroid/view/View;->setId(I)V

    invoke-static {p4}, LYo2;->b(Landroid/view/View;)LXN0;

    move-result-object p2

    invoke-static {p0, p2}, LYo2;->g(Landroid/view/View;LXN0;)V

    invoke-static {p4}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object p2

    invoke-static {p0, p2}, Lap2;->b(Landroid/view/View;Luo2;)V

    invoke-static {p4}, LZo2;->b(Landroid/view/View;)LHL1;

    move-result-object p2

    invoke-static {p0, p2}, LZo2;->c(Landroid/view/View;LHL1;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Popup:"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const p3, 0x7f0a0120

    invoke-virtual {p0, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 p2, 0x0

    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-interface {p5, p1}, LcR;->f0(F)F

    move-result p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setElevation(F)V

    new-instance p1, LMy;

    const/4 p2, 0x2

    invoke-direct {p1, p2}, LMy;-><init>(I)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    sget-object p1, LyB;->a:LwB;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lxq1;->r:LOl1;

    const/4 p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, Lxq1;->t:[I

    return-void
.end method

.method public static final synthetic d(Lxq1;)LYI0;
    .locals 0

    invoke-direct {p0}, Lxq1;->getParentLayoutCoordinates()LYI0;

    move-result-object p0

    return-object p0
.end method

.method private final getContent()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    iget-object v0, p0, Lxq1;->r:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function2;

    return-object v0
.end method

.method public static synthetic getParams$ui$annotations()V
    .locals 0

    return-void
.end method

.method private final getParentLayoutCoordinates()LYI0;
    .locals 1

    iget-object v0, p0, Lxq1;->l:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    return-object v0
.end method

.method private final getVisibleDisplayBounds()LCx0;
    .locals 5

    iget-object v0, p0, Lxq1;->f:LZi1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lxq1;->d:Landroid/view/View;

    iget-object v1, p0, Lxq1;->o:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    new-instance v0, LCx0;

    iget v2, v1, Landroid/graphics/Rect;->left:I

    iget v3, v1, Landroid/graphics/Rect;->top:I

    iget v4, v1, Landroid/graphics/Rect;->right:I

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v0, v2, v3, v4, v1}, LCx0;-><init>(IIII)V

    return-object v0
.end method

.method private final setContent(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lxq1;->r:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setParentLayoutCoordinates(LYI0;)V
    .locals 1

    iget-object v0, p0, Lxq1;->l:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final Content(LXB;I)V
    .locals 5

    check-cast p1, LfC;

    const v0, -0x331e2520

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p1, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    and-int/lit8 v2, v0, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v2, v1, :cond_1

    move v1, v4

    goto :goto_1

    :cond_1
    move v1, v3

    :goto_1
    and-int/2addr v0, v4

    invoke-virtual {p1, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-direct {p0}, Lxq1;->getContent()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LfC;->R()V

    :goto_2
    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance v0, Ln0;

    const/16 v1, 0x8

    invoke-direct {v0, p0, p2, v1}, Ln0;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_3
    return-void
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3

    iget-object v0, p0, Lxq1;->b:LAq1;

    iget-boolean v0, v0, LAq1;->c:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/16 v1, 0x6f

    if-ne v0, v1, :cond_5

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_3

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v0, p1, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    return v2

    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v1

    if-ne v1, v2, :cond_5

    invoke-virtual {v0, p1}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCanceled()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object p1, p0, Lxq1;->a:Lte0;

    if-eqz p1, :cond_4

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_4
    return v2

    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final e(LFC;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    invoke-virtual {p0, p1}, Lo0;->setParentCompositionContext(LFC;)V

    invoke-direct {p0, p2}, Lxq1;->setContent(Lkotlin/jvm/functions/Function2;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lxq1;->s:Z

    return-void
.end method

.method public final f(Lte0;LAq1;Ljava/lang/String;LbJ0;)V
    .locals 0

    iput-object p1, p0, Lxq1;->a:Lte0;

    iput-object p3, p0, Lxq1;->c:Ljava/lang/String;

    iget-object p1, p0, Lxq1;->b:LAq1;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, Lxq1;->b:LAq1;

    iget-object p1, p0, Lxq1;->d:Landroid/view/View;

    invoke-static {p1}, Lya;->b(Landroid/view/View;)Z

    move-result p1

    iget-boolean p3, p2, LAq1;->b:Z

    iget p2, p2, LAq1;->a:I

    if-eqz p3, :cond_1

    if-eqz p1, :cond_1

    or-int/lit16 p2, p2, 0x2000

    goto :goto_0

    :cond_1
    if-eqz p3, :cond_2

    if-nez p1, :cond_2

    and-int/lit16 p2, p2, -0x2001

    :cond_2
    :goto_0
    iget-object p1, p0, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    iget-object p2, p0, Lxq1;->f:LZi1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p0, Lxq1;->g:Landroid/view/WindowManager;

    invoke-interface {p2, p0, p1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :goto_1
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_4

    const/4 p2, 0x1

    if-ne p1, p2, :cond_3

    goto :goto_2

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    const/4 p2, 0x0

    :goto_2
    invoke-super {p0, p2}, Landroid/view/View;->setLayoutDirection(I)V

    return-void
.end method

.method public final g()V
    .locals 11

    invoke-direct {p0}, Lxq1;->getParentLayoutCoordinates()LYI0;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0}, LYI0;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v0}, LYI0;->o()J

    move-result-wide v1

    iget-boolean v3, p0, Lxq1;->e:Z

    const-wide/16 v4, 0x0

    if-eqz v3, :cond_2

    invoke-interface {v0, v4, v5}, LYI0;->O(J)J

    move-result-wide v3

    goto :goto_1

    :cond_2
    invoke-interface {v0, v4, v5}, LYI0;->F(J)J

    move-result-wide v3

    :goto_1
    const/16 v0, 0x20

    shr-long v5, v3, v0

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    const-wide v6, 0xffffffffL

    and-long/2addr v3, v6

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    int-to-long v4, v5

    shl-long/2addr v4, v0

    int-to-long v8, v3

    and-long/2addr v8, v6

    or-long v3, v4, v8

    new-instance v5, LCx0;

    shr-long v8, v3, v0

    long-to-int v8, v8

    and-long/2addr v3, v6

    long-to-int v3, v3

    shr-long v9, v1, v0

    long-to-int v0, v9

    add-int/2addr v0, v8

    and-long/2addr v1, v6

    long-to-int v1, v1

    add-int/2addr v1, v3

    invoke-direct {v5, v8, v3, v0, v1}, LCx0;-><init>(IIII)V

    iget-object v0, p0, Lxq1;->m:LCx0;

    invoke-virtual {v5, v0}, LCx0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object v5, p0, Lxq1;->m:LCx0;

    invoke-virtual {p0}, Lxq1;->i()V

    :cond_3
    :goto_2
    return-void
.end method

.method public final getCanCalculatePosition()Z
    .locals 1

    iget-object v0, p0, Lxq1;->n:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final getParams$ui()Landroid/view/WindowManager$LayoutParams;
    .locals 1

    iget-object v0, p0, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    return-object v0
.end method

.method public final getParentLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, Lxq1;->j:LbJ0;

    return-object v0
.end method

.method public final getPopupContentSize-bOM6tXw()LGx0;
    .locals 1

    iget-object v0, p0, Lxq1;->k:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGx0;

    return-object v0
.end method

.method public final getPositionProvider()Lzq1;
    .locals 1

    iget-object v0, p0, Lxq1;->i:Lzq1;

    return-object v0
.end method

.method public getShouldCreateCompositionOnAttachedToWindow()Z
    .locals 1

    iget-boolean v0, p0, Lxq1;->s:Z

    return v0
.end method

.method public getSubCompositionView()Lo0;
    .locals 0

    return-object p0
.end method

.method public final getTestTag()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lxq1;->c:Ljava/lang/String;

    return-object v0
.end method

.method public bridge synthetic getViewRoot()Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h(LYI0;)V
    .locals 0

    invoke-direct {p0, p1}, Lxq1;->setParentLayoutCoordinates(LYI0;)V

    invoke-virtual {p0}, Lxq1;->g()V

    return-void
.end method

.method public final i()V
    .locals 13

    iget-object v3, p0, Lxq1;->m:LCx0;

    if-nez v3, :cond_1

    :cond_0
    move-object v2, p0

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lxq1;->getPopupContentSize-bOM6tXw()LGx0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-wide v6, v0, LGx0;->a:J

    invoke-direct {p0}, Lxq1;->getVisibleDisplayBounds()LCx0;

    move-result-object v0

    iget v1, v0, LCx0;->c:I

    iget v2, v0, LCx0;->a:I

    sub-int/2addr v1, v2

    iget v2, v0, LCx0;->d:I

    iget v0, v0, LCx0;->b:I

    sub-int/2addr v2, v0

    int-to-long v0, v1

    const/16 v8, 0x20

    shl-long/2addr v0, v8

    int-to-long v4, v2

    const-wide v9, 0xffffffffL

    and-long/2addr v4, v9

    or-long/2addr v4, v0

    new-instance v1, LXE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-wide/16 v11, 0x0

    iput-wide v11, v1, LXE1;->a:J

    sget-object v11, LLj1;->r:LLj1;

    new-instance v0, Lwq1;

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, Lwq1;-><init>(LXE1;Lxq1;LCx0;JJ)V

    iget-object v3, v2, Lxq1;->p:LnX1;

    invoke-virtual {v3, p0, v11, v0}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iget-wide v0, v1, LXE1;->a:J

    shr-long v6, v0, v8

    long-to-int v3, v6

    iget-object v6, v2, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    iput v3, v6, Landroid/view/WindowManager$LayoutParams;->x:I

    and-long/2addr v0, v9

    long-to-int v0, v0

    iput v0, v6, Landroid/view/WindowManager$LayoutParams;->y:I

    iget-object v0, v2, Lxq1;->b:LAq1;

    iget-boolean v0, v0, LAq1;->e:Z

    iget-object v1, v2, Lxq1;->f:LZi1;

    if-eqz v0, :cond_2

    shr-long v7, v4, v8

    long-to-int v0, v7

    and-long v3, v4, v9

    long-to-int v3, v3

    invoke-virtual {v1, p0, v0, v3}, LZi1;->f(Lxq1;II)V

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v2, Lxq1;->g:Landroid/view/WindowManager;

    invoke-interface {v0, p0, v6}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :goto_0
    return-void
.end method

.method public final internalOnLayout$ui(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Lo0;->internalOnLayout$ui(ZIIII)V

    move-object p1, p0

    iget-object p2, p1, Lxq1;->b:LAq1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result p3

    iget-object p4, p1, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    iput p3, p4, Landroid/view/WindowManager$LayoutParams;->width:I

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    move-result p2

    iput p2, p4, Landroid/view/WindowManager$LayoutParams;->height:I

    iget-object p2, p1, Lxq1;->f:LZi1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p1, Lxq1;->g:Landroid/view/WindowManager;

    invoke-interface {p2, p0, p4}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final internalOnMeasure$ui(II)V
    .locals 2

    iget-object p1, p0, Lxq1;->b:LAq1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, Lxq1;->getVisibleDisplayBounds()LCx0;

    move-result-object p1

    iget p2, p1, LCx0;->c:I

    iget v0, p1, LCx0;->a:I

    sub-int/2addr p2, v0

    const/high16 v0, -0x80000000

    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    iget v1, p1, LCx0;->d:I

    iget p1, p1, LCx0;->b:I

    sub-int/2addr v1, p1

    invoke-static {v1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-super {p0, p2, p1}, Lo0;->internalOnMeasure$ui(II)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, Lo0;->onAttachedToWindow()V

    iget-object v0, p0, Lxq1;->p:LnX1;

    invoke-virtual {v0}, LnX1;->d()V

    iget-object v0, p0, Lxq1;->b:LAq1;

    iget-boolean v0, v0, LAq1;->c:Z

    if-eqz v0, :cond_2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lxq1;->q:Lxe;

    if-nez v0, :cond_1

    iget-object v0, p0, Lxq1;->a:Lte0;

    new-instance v1, Lxe;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lxe;-><init>(Lte0;I)V

    iput-object v1, p0, Lxq1;->q:Lxe;

    :cond_1
    iget-object v0, p0, Lxq1;->q:Lxe;

    invoke-static {p0, v0}, LV2;->e(Lxq1;Lxe;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, Lxq1;->p:LnX1;

    iget-object v1, v0, LnX1;->h:LWX0;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LWX0;->g()V

    :cond_0
    invoke-virtual {v0}, LnX1;->a()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lxq1;->q:Lxe;

    invoke-static {p0, v0}, LV2;->f(Lxq1;Lxe;)V

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Lxq1;->q:Lxe;

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    iget-object v0, p0, Lxq1;->b:LAq1;

    iget-boolean v0, v0, LAq1;->d:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    const/4 v0, 0x1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    cmpl-float v1, v1, v3

    if-gez v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_2

    :cond_1
    iget-object p1, p0, Lxq1;->a:Lte0;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    return v0

    :cond_2
    if-eqz p1, :cond_4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_4

    iget-object p1, p0, Lxq1;->a:Lte0;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_3
    return v0

    :cond_4
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setLayoutDirection(I)V
    .locals 0

    return-void
.end method

.method public final setParentLayoutDirection(LbJ0;)V
    .locals 0

    iput-object p1, p0, Lxq1;->j:LbJ0;

    return-void
.end method

.method public final setPopupContentSize-fhxjrPA(LGx0;)V
    .locals 1

    iget-object v0, p0, Lxq1;->k:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final setPositionProvider(Lzq1;)V
    .locals 0

    iput-object p1, p0, Lxq1;->i:Lzq1;

    return-void
.end method

.method public final setTestTag(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lxq1;->c:Ljava/lang/String;

    return-void
.end method
