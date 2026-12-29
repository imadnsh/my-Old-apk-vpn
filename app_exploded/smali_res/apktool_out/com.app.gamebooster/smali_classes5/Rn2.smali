.class public final LRn2;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final k:LMy;


# instance fields
.field public final a:LGW;

.field public final b:Lwu;

.field public final c:Lvu;

.field public d:Z

.field public e:Landroid/graphics/Outline;

.field public f:Z

.field public g:LcR;

.field public h:LbJ0;

.field public i:Lkotlin/jvm/functions/Function1;

.field public j:Lri0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LMy;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LMy;-><init>(I)V

    sput-object v0, LRn2;->k:LMy;

    return-void
.end method

.method public constructor <init>(LGW;Lwu;Lvu;)V
    .locals 1

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LRn2;->a:LGW;

    iput-object p2, p0, LRn2;->b:Lwu;

    iput-object p3, p0, LRn2;->c:Lvu;

    sget-object p1, LRn2;->k:LMy;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LRn2;->f:Z

    sget-object p1, Lth0;->b:LdR;

    iput-object p1, p0, LRn2;->g:LcR;

    sget-object p1, LbJ0;->a:LbJ0;

    iput-object p1, p0, LRn2;->h:LbJ0;

    sget-object p1, Lti0;->a:LeZ;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LqL;->z:LqL;

    iput-object p1, p0, LRn2;->i:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    return-void
.end method


# virtual methods
.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, LRn2;->b:Lwu;

    iget-object v2, v0, Lwu;->a:Ld8;

    iget-object v3, v2, Ld8;->a:Landroid/graphics/Canvas;

    move-object/from16 v4, p1

    iput-object v4, v2, Ld8;->a:Landroid/graphics/Canvas;

    iget-object v4, v1, LRn2;->g:LcR;

    iget-object v5, v1, LRn2;->h:LbJ0;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v7

    int-to-float v7, v7

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v8, v6

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v6, v6

    const/16 v10, 0x20

    shl-long/2addr v8, v10

    const-wide v10, 0xffffffffL

    and-long/2addr v6, v10

    or-long/2addr v6, v8

    iget-object v8, v1, LRn2;->j:Lri0;

    iget-object v9, v1, LRn2;->i:Lkotlin/jvm/functions/Function1;

    iget-object v10, v1, LRn2;->c:Lvu;

    iget-object v11, v10, Lvu;->b:LHS;

    iget-object v12, v11, LHS;->c:Ljava/lang/Object;

    check-cast v12, Lvu;

    iget-object v12, v12, Lvu;->a:Luu;

    iget-object v13, v12, Luu;->a:LcR;

    iget-object v12, v12, Luu;->b:LbJ0;

    invoke-virtual {v11}, LHS;->B()Ltu;

    move-result-object v11

    iget-object v14, v10, Lvu;->b:LHS;

    move-object v15, v11

    move-object/from16 p1, v12

    invoke-virtual {v14}, LHS;->G()J

    move-result-wide v11

    move-object/from16 v16, v15

    iget-object v15, v14, LHS;->b:Ljava/lang/Object;

    check-cast v15, Lri0;

    invoke-virtual {v14, v4}, LHS;->T(LcR;)V

    invoke-virtual {v14, v5}, LHS;->U(LbJ0;)V

    invoke-virtual {v14, v2}, LHS;->S(Ltu;)V

    invoke-virtual {v14, v6, v7}, LHS;->V(J)V

    iput-object v8, v14, LHS;->b:Ljava/lang/Object;

    invoke-virtual {v2}, Ld8;->n()V

    :try_start_0
    invoke-interface {v9, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Ld8;->h()V

    invoke-virtual {v14, v13}, LHS;->T(LcR;)V

    move-object/from16 v4, p1

    invoke-virtual {v14, v4}, LHS;->U(LbJ0;)V

    move-object/from16 v5, v16

    invoke-virtual {v14, v5}, LHS;->S(Ltu;)V

    invoke-virtual {v14, v11, v12}, LHS;->V(J)V

    iput-object v15, v14, LHS;->b:Ljava/lang/Object;

    iget-object v0, v0, Lwu;->a:Ld8;

    iput-object v3, v0, Ld8;->a:Landroid/graphics/Canvas;

    const/4 v0, 0x0

    iput-boolean v0, v1, LRn2;->d:Z

    return-void

    :catchall_0
    move-exception v0

    move-object/from16 v4, p1

    move-object/from16 v5, v16

    invoke-virtual {v2}, Ld8;->h()V

    invoke-virtual {v14, v13}, LHS;->T(LcR;)V

    invoke-virtual {v14, v4}, LHS;->U(LbJ0;)V

    invoke-virtual {v14, v5}, LHS;->S(Ltu;)V

    invoke-virtual {v14, v11, v12}, LHS;->V(J)V

    iput-object v15, v14, LHS;->b:Ljava/lang/Object;

    throw v0
.end method

.method public final forceLayout()V
    .locals 0

    return-void
.end method

.method public final getCanUseCompositingLayer$ui_graphics()Z
    .locals 1

    iget-boolean v0, p0, LRn2;->f:Z

    return v0
.end method

.method public final getCanvasHolder()Lwu;
    .locals 1

    iget-object v0, p0, LRn2;->b:Lwu;

    return-object v0
.end method

.method public final getOwnerView()Landroid/view/View;
    .locals 1

    iget-object v0, p0, LRn2;->a:LGW;

    return-object v0
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    iget-boolean v0, p0, LRn2;->f:Z

    return v0
.end method

.method public final invalidate()V
    .locals 1

    iget-boolean v0, p0, LRn2;->d:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LRn2;->d:Z

    invoke-super {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setCanUseCompositingLayer$ui_graphics(Z)V
    .locals 1

    iget-boolean v0, p0, LRn2;->f:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, LRn2;->f:Z

    invoke-virtual {p0}, LRn2;->invalidate()V

    :cond_0
    return-void
.end method

.method public final setInvalidated(Z)V
    .locals 0

    iput-boolean p1, p0, LRn2;->d:Z

    return-void
.end method
