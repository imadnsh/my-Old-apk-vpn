.class public final LqN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOW;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public final j:Ljava/lang/Object;

.field public k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, LqN;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqN;->b:Ljava/lang/Object;

    .line 2
    new-instance v0, Ld91;

    .line 3
    invoke-direct {v0}, Lg11;-><init>()V

    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1}, Lg11;->setAggregateChildKindSet$ui(I)V

    iput-object v0, p0, LqN;->c:Ljava/lang/Object;

    .line 5
    new-instance v0, LCw0;

    invoke-direct {v0, p1}, LCw0;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object v0, p0, LqN;->d:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, LqN;->e:Ljava/lang/Object;

    .line 7
    iget-object p1, v0, LCw0;->R:Lw52;

    iput-object p1, p0, LqN;->f:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, LqN;->g:Ljava/lang/Object;

    .line 9
    new-instance p1, LX31;

    const/16 v0, 0x10

    new-array v0, v0, [Lh11;

    invoke-direct {p1, v0}, LX31;-><init>([Ljava/lang/Object;)V

    .line 10
    iput-object p1, p0, LqN;->j:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Luc;Lxi2;LEQ1;Lcom/facebook/common/time/RealtimeSinceBootClock;Lmo1;LbH;Lxc;Lxc;LiU;LiU;LiU;LiU;)V
    .locals 0

    const/4 p7, 0x0

    iput p7, p0, LqN;->a:I

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, LqN;->b:Ljava/lang/Object;

    .line 13
    iput-object p2, p0, LqN;->c:Ljava/lang/Object;

    .line 14
    iput-object p3, p0, LqN;->d:Ljava/lang/Object;

    .line 15
    iput-object p4, p0, LqN;->e:Ljava/lang/Object;

    .line 16
    iput-object p5, p0, LqN;->f:Ljava/lang/Object;

    .line 17
    iput-object p6, p0, LqN;->g:Ljava/lang/Object;

    .line 18
    iput-object p9, p0, LqN;->h:Ljava/lang/Object;

    .line 19
    iput-object p11, p0, LqN;->j:Ljava/lang/Object;

    .line 20
    iput-object p10, p0, LqN;->i:Ljava/lang/Object;

    .line 21
    iput-object p12, p0, LqN;->k:Ljava/lang/Object;

    return-void
.end method

.method public static final a(LqN;Lg11;Lk91;)V
    .locals 1

    invoke-virtual {p1}, Lg11;->getParent$ui()Lg11;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_3

    iget-object v0, p0, LqN;->c:Ljava/lang/Object;

    check-cast v0, Ld91;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LqN;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->d:Ljava/lang/Object;

    check-cast p1, LCw0;

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p2, Lk91;->q:Lk91;

    iput-object p2, p0, LqN;->e:Ljava/lang/Object;

    return-void

    :cond_1
    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1, p2}, Lg11;->updateCoordinator$ui(Lk91;)V

    invoke-virtual {p1}, Lg11;->getParent$ui()Lg11;

    move-result-object p1

    goto :goto_0

    :cond_3
    :goto_2
    return-void
.end method

.method public static c(Lf11;Lg11;)Lg11;
    .locals 2

    instance-of v0, p0, Ll11;

    if-eqz v0, :cond_0

    check-cast p0, Ll11;

    invoke-virtual {p0}, Ll11;->create()Lg11;

    move-result-object p0

    invoke-static {p0}, Lm91;->g(Lg11;)I

    move-result v0

    invoke-virtual {p0, v0}, Lg11;->setKindSet$ui(I)V

    goto :goto_0

    :cond_0
    new-instance v0, LLl;

    invoke-direct {v0}, Lg11;-><init>()V

    invoke-static {p0}, Lm91;->e(Lf11;)I

    move-result v1

    invoke-virtual {v0, v1}, Lg11;->setKindSet$ui(I)V

    iput-object p0, v0, LLl;->a:Lf11;

    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    move-object p0, v0

    :goto_0
    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "A ModifierNodeElement cannot return an already attached node from create() "

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lg11;->setInsertedNodeAwaitingAttachForInvalidation$ui(Z)V

    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0, p0}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {p0, v0}, Lg11;->setChild$ui(Lg11;)V

    :cond_2
    invoke-virtual {p1, p0}, Lg11;->setChild$ui(Lg11;)V

    invoke-virtual {p0, p1}, Lg11;->setParent$ui(Lg11;)V

    return-object p0
.end method

.method public static d(Lg11;)Lg11;
    .locals 3

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lm91;->a:LA31;

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "autoInvalidateRemovedNode called on unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    const/4 v0, -0x1

    const/4 v1, 0x2

    invoke-static {p0, v0, v1}, Lm91;->b(Lg11;II)V

    invoke-virtual {p0}, Lg11;->runDetachLifecycle$ui()V

    invoke-virtual {p0}, Lg11;->markAsDetached$ui()V

    :cond_1
    invoke-virtual {p0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    invoke-virtual {p0}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {p0, v2}, Lg11;->setChild$ui(Lg11;)V

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v1, v0}, Lg11;->setChild$ui(Lg11;)V

    invoke-virtual {p0, v2}, Lg11;->setParent$ui(Lg11;)V

    :cond_3
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v1
.end method

.method public static i(Lf11;Lf11;Lg11;)V
    .locals 2

    instance-of p0, p0, Ll11;

    const/4 v0, 0x1

    if-eqz p0, :cond_1

    instance-of p0, p1, Ll11;

    if-eqz p0, :cond_1

    check-cast p1, Ll11;

    const-string p0, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"

    invoke-static {p2, p0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ll11;->update(Lg11;)V

    invoke-virtual {p2}, Lg11;->isAttached()Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-static {p2}, Lm91;->d(Lg11;)V

    return-void

    :cond_0
    invoke-virtual {p2, v0}, Lg11;->setUpdatedNodeAwaitingAttachForInvalidation$ui(Z)V

    return-void

    :cond_1
    instance-of p0, p2, LLl;

    if-eqz p0, :cond_5

    move-object p0, p2

    check-cast p0, LLl;

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0}, LLl;->s0()V

    :cond_2
    iput-object p1, p0, LLl;->a:Lf11;

    invoke-static {p1}, Lm91;->e(Lf11;)I

    move-result p1

    invoke-virtual {p0, p1}, Lg11;->setKindSet$ui(I)V

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LLl;->r0(Z)V

    :cond_3
    invoke-virtual {p2}, Lg11;->isAttached()Z

    move-result p0

    if-eqz p0, :cond_4

    invoke-static {p2}, Lm91;->d(Lg11;)V

    return-void

    :cond_4
    invoke-virtual {p2, v0}, Lg11;->setUpdatedNodeAwaitingAttachForInvalidation$ui(Z)V

    return-void

    :cond_5
    const-string p0, "Unknown Modifier.Node type"

    invoke-static {p0}, Lsw0;->b(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b(LVy;)Landroid/graphics/drawable/Drawable;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, LTy;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    move-object v2, v0

    check-cast v2, LTy;

    monitor-enter v2

    :try_start_0
    iget-object v0, v2, LTy;->d:LCc;

    if-nez v0, :cond_1

    move-object v0, v3

    goto :goto_0

    :cond_1
    iget-object v0, v0, LCc;->a:Lcom/facebook/animated/gif/GifImage;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_0
    monitor-exit v2

    monitor-enter v2

    :try_start_1
    iget-object v4, v2, LTy;->d:LCc;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lcom/facebook/animated/gif/GifImage;->a:Landroid/graphics/Bitmap$Config;

    goto :goto_1

    :cond_2
    move-object v0, v3

    :goto_1
    iget-object v2, v1, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lmo1;

    iget-object v5, v1, LqN;->h:Ljava/lang/Object;

    check-cast v5, LiU;

    iget-object v6, v4, LCc;->a:Lcom/facebook/animated/gif/GifImage;

    new-instance v7, Landroid/graphics/Rect;

    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifImage;->k()I

    move-result v8

    invoke-virtual {v6}, Lcom/facebook/animated/gif/GifImage;->h()I

    move-result v6

    const/4 v9, 0x0

    invoke-direct {v7, v9, v9, v8, v6}, Landroid/graphics/Rect;-><init>(IIII)V

    iget-object v6, v1, LqN;->b:Ljava/lang/Object;

    check-cast v6, Luc;

    invoke-interface {v6, v4, v7}, Luc;->g(LCc;Landroid/graphics/Rect;)Ltc;

    move-result-object v6

    new-instance v12, LxZ1;

    invoke-direct {v12, v6}, LxZ1;-><init>(Ltc;)V

    const/4 v7, 0x2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    const/4 v10, 0x3

    const/4 v11, 0x1

    if-eq v8, v11, :cond_5

    if-eq v8, v7, :cond_4

    if-eq v8, v10, :cond_3

    new-instance v7, LZ81;

    const/16 v8, 0x1d

    invoke-direct {v7, v8}, LZ81;-><init>(I)V

    goto :goto_2

    :cond_3
    new-instance v7, Ldm;

    const/16 v8, 0x8

    const/4 v9, 0x0

    invoke-direct {v7, v8, v9}, Ldm;-><init>(IZ)V

    const/4 v8, -0x1

    iput v8, v7, Ldm;->b:I

    goto :goto_2

    :cond_4
    new-instance v7, Lne0;

    new-instance v8, LTs;

    new-instance v11, LYc;

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v13

    invoke-direct {v11, v13, v9}, LYc;-><init>(IZ)V

    iget-object v13, v1, LqN;->g:Ljava/lang/Object;

    check-cast v13, LbH;

    invoke-direct {v8, v11, v13}, LTs;-><init>(LYc;LbH;)V

    invoke-direct {v7, v8, v9}, Lne0;-><init>(LTs;Z)V

    goto :goto_2

    :cond_5
    new-instance v7, Lne0;

    new-instance v8, LTs;

    new-instance v13, LYc;

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v14

    invoke-direct {v13, v14, v9}, LYc;-><init>(IZ)V

    iget-object v9, v1, LqN;->g:Ljava/lang/Object;

    check-cast v9, LbH;

    invoke-direct {v8, v13, v9}, LTs;-><init>(LYc;LbH;)V

    invoke-direct {v7, v8, v11}, Lne0;-><init>(LTs;Z)V

    :goto_2
    new-instance v14, Lsc;

    iget-object v8, v5, LiU;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v7, v14, Lsc;->b:Ljava/lang/Object;

    iput-object v6, v14, Lsc;->c:Ljava/lang/Object;

    iput-boolean v8, v14, Lsc;->a:Z

    new-instance v9, Lsr2;

    const/4 v11, 0x5

    invoke-direct {v9, v14, v11}, Lsr2;-><init>(Ljava/lang/Object;I)V

    iput-object v9, v14, Lsc;->e:Ljava/lang/Object;

    new-instance v11, Lne0;

    invoke-direct {v11, v6, v8, v9}, Lne0;-><init>(Ltc;ZLsr2;)V

    iput-object v11, v14, Lsc;->d:Ljava/lang/Object;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-lez v6, :cond_7

    new-instance v3, Ly80;

    const/4 v8, 0x0

    invoke-direct {v3, v6, v8}, Ly80;-><init>(II)V

    new-instance v6, LsN;

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :goto_3
    iget-object v8, v1, LqN;->d:Ljava/lang/Object;

    check-cast v8, Ljava/util/concurrent/ExecutorService;

    invoke-direct {v6, v2, v14, v0, v8}, LsN;-><init>(Lmo1;Lsc;Landroid/graphics/Bitmap$Config;Ljava/util/concurrent/ExecutorService;)V

    move-object/from16 v17, v6

    goto :goto_4

    :cond_7
    move-object/from16 v17, v3

    :goto_4
    iget-object v0, v5, LiU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v10, LRd0;

    iget-object v11, v4, LCc;->d:Ljava/lang/String;

    move-object v13, v14

    new-instance v14, LPd0;

    iget-object v0, v1, LqN;->j:Ljava/lang/Object;

    check-cast v0, LiU;

    iget-object v0, v0, LiU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v3, v1, LqN;->k:Ljava/lang/Object;

    check-cast v3, LiU;

    iget-object v3, v3, LiU;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-direct {v14, v2, v0, v3}, LPd0;-><init>(Lmo1;II)V

    iget-object v0, v1, LqN;->i:Ljava/lang/Object;

    check-cast v0, LiU;

    iget-object v0, v0, LiU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    invoke-direct/range {v10 .. v15}, LRd0;-><init>(Ljava/lang/String;LxZ1;Lsc;LPd0;Z)V

    move-object/from16 v16, v10

    goto :goto_5

    :cond_8
    move-object v13, v14

    move-object/from16 v16, v3

    :goto_5
    new-instance v10, Lro;

    iget-object v0, v1, LqN;->f:Ljava/lang/Object;

    move-object v11, v0

    check-cast v11, Lmo1;

    iget-object v0, v5, LiU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    move-object v14, v13

    move-object v13, v12

    move-object v12, v7

    invoke-direct/range {v10 .. v17}, Lro;-><init>(Lmo1;Lyo;LxZ1;Lsc;ZLzo;LsN;)V

    iget-object v0, v1, LqN;->e:Ljava/lang/Object;

    check-cast v0, LM11;

    iget-object v2, v1, LqN;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v3, LTc;

    invoke-direct {v3, v10, v10, v0, v2}, LTc;-><init>(Lro;Lro;LM11;Ljava/util/concurrent/ScheduledExecutorService;)V

    new-instance v0, Lrc;

    invoke-direct {v0, v3}, Lrc;-><init>(LTc;)V

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method public e(I)Z
    .locals 1

    iget-object v0, p0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v0

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public f()V
    .locals 2

    iget-object v0, p0, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lg11;->runAttachLifecycle$ui()V

    invoke-virtual {v0}, Lg11;->getInsertedNodeAwaitingAttachForInvalidation$ui()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Lm91;->a(Lg11;)V

    :cond_0
    invoke-virtual {v0}, Lg11;->getUpdatedNodeAwaitingAttachForInvalidation$ui()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lm91;->d(Lg11;)V

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lg11;->setInsertedNodeAwaitingAttachForInvalidation$ui(Z)V

    invoke-virtual {v0, v1}, Lg11;->setUpdatedNodeAwaitingAttachForInvalidation$ui(Z)V

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_0

    :cond_2
    return-void
.end method

.method public g(ILX31;LX31;Lg11;Z)V
    .locals 31

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p5

    iget-object v6, v0, LqN;->k:Ljava/lang/Object;

    check-cast v6, Lko;

    if-nez v6, :cond_0

    new-instance v6, Lko;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iput-object v0, v6, Lko;->f:Ljava/lang/Object;

    iput-object v4, v6, Lko;->c:Ljava/lang/Object;

    iput v1, v6, Lko;->a:I

    iput-object v2, v6, Lko;->d:Ljava/lang/Object;

    iput-object v3, v6, Lko;->e:Ljava/lang/Object;

    iput-boolean v5, v6, Lko;->b:Z

    iput-object v6, v0, LqN;->k:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iput-object v4, v6, Lko;->c:Ljava/lang/Object;

    iput v1, v6, Lko;->a:I

    iput-object v2, v6, Lko;->d:Ljava/lang/Object;

    iput-object v3, v6, Lko;->e:Ljava/lang/Object;

    iput-boolean v5, v6, Lko;->b:Z

    :goto_0
    iget-object v4, v6, Lko;->f:Ljava/lang/Object;

    check-cast v4, LqN;

    iget v2, v2, LX31;->c:I

    sub-int/2addr v2, v1

    iget v3, v3, LX31;->c:I

    sub-int/2addr v3, v1

    add-int v1, v2, v3

    const/4 v5, 0x1

    add-int/2addr v1, v5

    const/4 v7, 0x2

    div-int/2addr v1, v7

    new-instance v8, LHx0;

    mul-int/lit8 v9, v1, 0x3

    invoke-direct {v8, v9}, LHx0;-><init>(I)V

    new-instance v9, LHx0;

    mul-int/lit8 v10, v1, 0x4

    invoke-direct {v9, v10}, LHx0;-><init>(I)V

    const/4 v10, 0x0

    invoke-virtual {v9, v10, v2, v10, v3}, LHx0;->e(IIII)V

    mul-int/2addr v1, v7

    add-int/2addr v1, v5

    new-array v11, v1, [I

    new-array v12, v1, [I

    const/4 v13, 0x5

    new-array v13, v13, [I

    :goto_1
    iget v14, v9, LHx0;->b:I

    if-eqz v14, :cond_1d

    move/from16 p1, v7

    iget-object v7, v9, LHx0;->a:[I

    move/from16 p2, v10

    add-int/lit8 v10, v14, -0x1

    iput v10, v9, LHx0;->b:I

    aget v10, v7, v10

    const/16 p3, 0x3

    add-int/lit8 v15, v14, -0x2

    iput v15, v9, LHx0;->b:I

    aget v15, v7, v15

    add-int/lit8 v5, v14, -0x3

    iput v5, v9, LHx0;->b:I

    aget v5, v7, v5

    add-int/lit8 v14, v14, -0x4

    iput v14, v9, LHx0;->b:I

    aget v7, v7, v14

    sub-int v14, v5, v7

    move/from16 p5, v1

    sub-int v1, v10, v15

    move-object/from16 v16, v11

    const/4 v11, 0x1

    if-lt v14, v11, :cond_1c

    if-ge v1, v11, :cond_1

    goto/16 :goto_19

    :cond_1
    add-int v17, v14, v1

    add-int/lit8 v17, v17, 0x1

    move/from16 p4, v11

    div-int/lit8 v11, v17, 0x2

    div-int/lit8 v17, p5, 0x2

    add-int/lit8 v18, v17, 0x1

    aput v7, v16, v18

    aput v5, v12, v18

    move/from16 v18, v1

    move/from16 v1, p2

    :goto_2
    if-ge v1, v11, :cond_1c

    sub-int v19, v14, v18

    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->abs(I)I

    move-result v20

    move/from16 v21, v11

    and-int/lit8 v11, v20, 0x1

    move-object/from16 v20, v12

    move/from16 v12, p4

    if-ne v11, v12, :cond_2

    const/4 v11, 0x1

    goto :goto_3

    :cond_2
    move/from16 v11, p2

    :goto_3
    neg-int v12, v1

    move/from16 v22, v11

    move v11, v12

    :goto_4
    const/16 v23, 0x4

    if-gt v11, v1, :cond_b

    if-eq v11, v12, :cond_5

    if-eq v11, v1, :cond_3

    add-int/lit8 v24, v11, 0x1

    add-int v24, v24, v17

    move/from16 v25, v11

    aget v11, v16, v24

    add-int/lit8 v24, v25, -0x1

    add-int v24, v24, v17

    move-object/from16 v26, v13

    aget v13, v16, v24

    if-le v11, v13, :cond_4

    goto :goto_5

    :cond_3
    move/from16 v25, v11

    move-object/from16 v26, v13

    :cond_4
    add-int/lit8 v11, v25, -0x1

    add-int v11, v11, v17

    aget v11, v16, v11

    add-int/lit8 v13, v11, 0x1

    goto :goto_6

    :cond_5
    move/from16 v25, v11

    move-object/from16 v26, v13

    :goto_5
    add-int/lit8 v11, v25, 0x1

    add-int v11, v11, v17

    aget v11, v16, v11

    move v13, v11

    :goto_6
    sub-int v24, v13, v7

    add-int v24, v24, v15

    sub-int v24, v24, v25

    if-eqz v1, :cond_6

    const/16 v27, 0x1

    goto :goto_7

    :cond_6
    move/from16 v27, p2

    :goto_7
    if-ne v13, v11, :cond_7

    const/16 v28, 0x1

    goto :goto_8

    :cond_7
    move/from16 v28, p2

    :goto_8
    and-int v27, v27, v28

    sub-int v27, v24, v27

    move/from16 v30, v24

    move/from16 v24, v11

    move/from16 v11, v30

    :goto_9
    if-ge v13, v5, :cond_8

    if-ge v11, v10, :cond_8

    invoke-virtual {v6, v13, v11}, Lko;->a(II)Z

    move-result v28

    if-eqz v28, :cond_8

    add-int/lit8 v13, v13, 0x1

    add-int/lit8 v11, v11, 0x1

    goto :goto_9

    :cond_8
    add-int v28, v17, v25

    aput v13, v16, v28

    if-eqz v22, :cond_9

    move/from16 v28, v11

    sub-int v11, v19, v25

    move/from16 v29, v14

    add-int/lit8 v14, v12, 0x1

    if-lt v11, v14, :cond_a

    add-int/lit8 v14, v1, -0x1

    if-gt v11, v14, :cond_a

    add-int v11, v17, v11

    aget v11, v20, v11

    if-gt v11, v13, :cond_a

    aput v24, v26, p2

    const/4 v11, 0x1

    aput v27, v26, v11

    aput v13, v26, p1

    aput v28, v26, p3

    aput p2, v26, v23

    const/4 v11, 0x1

    goto/16 :goto_11

    :cond_9
    move/from16 v29, v14

    :cond_a
    add-int/lit8 v11, v25, 0x2

    move-object/from16 v13, v26

    move/from16 v14, v29

    goto/16 :goto_4

    :cond_b
    move-object/from16 v26, v13

    move/from16 v29, v14

    and-int/lit8 v11, v19, 0x1

    if-nez v11, :cond_c

    const/4 v11, 0x1

    goto :goto_a

    :cond_c
    move/from16 v11, p2

    :goto_a
    move v13, v12

    :goto_b
    if-gt v13, v1, :cond_1b

    if-eq v13, v12, :cond_f

    if-eq v13, v1, :cond_d

    add-int/lit8 v14, v13, 0x1

    add-int v14, v14, v17

    aget v14, v20, v14

    add-int/lit8 v22, v13, -0x1

    add-int v22, v22, v17

    move/from16 v24, v11

    aget v11, v20, v22

    if-ge v14, v11, :cond_e

    goto :goto_c

    :cond_d
    move/from16 v24, v11

    :cond_e
    add-int/lit8 v11, v13, -0x1

    add-int v11, v11, v17

    aget v11, v20, v11

    add-int/lit8 v14, v11, -0x1

    goto :goto_d

    :cond_f
    move/from16 v24, v11

    :goto_c
    add-int/lit8 v11, v13, 0x1

    add-int v11, v11, v17

    aget v11, v20, v11

    move v14, v11

    :goto_d
    sub-int v22, v5, v14

    sub-int v22, v22, v13

    sub-int v22, v10, v22

    if-eqz v1, :cond_10

    const/16 v25, 0x1

    goto :goto_e

    :cond_10
    move/from16 v25, p2

    :goto_e
    if-ne v14, v11, :cond_11

    const/16 v27, 0x1

    goto :goto_f

    :cond_11
    move/from16 v27, p2

    :goto_f
    and-int v25, v25, v27

    add-int v25, v22, v25

    move/from16 v30, v22

    move/from16 v22, v11

    move/from16 v11, v30

    :goto_10
    if-le v14, v7, :cond_12

    if-le v11, v15, :cond_12

    move/from16 v27, v11

    add-int/lit8 v11, v14, -0x1

    move/from16 v28, v13

    add-int/lit8 v13, v27, -0x1

    invoke-virtual {v6, v11, v13}, Lko;->a(II)Z

    move-result v11

    if-eqz v11, :cond_13

    add-int/lit8 v14, v14, -0x1

    add-int/lit8 v11, v27, -0x1

    move/from16 v13, v28

    goto :goto_10

    :cond_12
    move/from16 v27, v11

    move/from16 v28, v13

    :cond_13
    add-int v13, v17, v28

    aput v14, v20, v13

    if-eqz v24, :cond_1a

    sub-int v11, v19, v28

    if-lt v11, v12, :cond_1a

    if-gt v11, v1, :cond_1a

    add-int v11, v17, v11

    aget v11, v16, v11

    if-lt v11, v14, :cond_1a

    aput v14, v26, p2

    const/4 v11, 0x1

    aput v27, v26, v11

    aput v22, v26, p1

    aput v25, v26, p3

    aput v11, v26, v23

    :goto_11
    aget v1, v26, p1

    aget v12, v26, p2

    sub-int/2addr v1, v12

    aget v12, v26, p3

    aget v13, v26, v11

    sub-int/2addr v12, v13

    invoke-static {v1, v12}, Ljava/lang/Math;->min(II)I

    move-result v1

    if-lez v1, :cond_19

    aget v1, v26, p2

    aget v12, v26, v11

    aget v11, v26, p3

    sub-int/2addr v11, v12

    aget v13, v26, p1

    sub-int/2addr v13, v1

    if-eq v11, v13, :cond_18

    invoke-static {v13, v11}, Ljava/lang/Math;->min(II)I

    move-result v13

    aget v11, v26, v23

    if-eqz v11, :cond_14

    const/4 v14, 0x1

    goto :goto_12

    :cond_14
    move/from16 v14, p2

    :goto_12
    aget v17, v26, p3

    const/16 v18, 0x1

    aget v19, v26, v18

    move/from16 p4, v1

    sub-int v1, v17, v19

    aget v21, v26, p1

    aget v22, v26, p2

    move/from16 v23, v11

    sub-int v11, v21, v22

    if-le v1, v11, :cond_15

    move/from16 v1, v18

    goto :goto_13

    :cond_15
    move/from16 v1, p2

    :goto_13
    or-int/2addr v1, v14

    xor-int/lit8 v1, v1, 0x1

    add-int v1, p4, v1

    if-eqz v23, :cond_16

    move/from16 v11, v18

    goto :goto_14

    :cond_16
    move/from16 v11, p2

    :goto_14
    sub-int v14, v17, v19

    move/from16 p4, v1

    sub-int v1, v21, v22

    if-le v14, v1, :cond_17

    move/from16 v1, v18

    goto :goto_15

    :cond_17
    move/from16 v1, p2

    :goto_15
    xor-int/lit8 v1, v1, 0x1

    or-int/2addr v1, v11

    xor-int/lit8 v1, v1, 0x1

    add-int/2addr v12, v1

    move/from16 v1, p4

    goto :goto_16

    :cond_18
    move/from16 p4, v1

    const/16 v18, 0x1

    :goto_16
    invoke-virtual {v8, v1, v12, v13}, LHx0;->d(III)V

    goto :goto_17

    :cond_19
    move/from16 v18, v11

    :goto_17
    aget v1, v26, p2

    aget v11, v26, v18

    invoke-virtual {v9, v7, v1, v15, v11}, LHx0;->e(IIII)V

    aget v1, v26, p1

    aget v7, v26, p3

    invoke-virtual {v9, v1, v5, v7, v10}, LHx0;->e(IIII)V

    :goto_18
    move/from16 v7, p1

    move/from16 v10, p2

    move/from16 v1, p5

    move-object/from16 v11, v16

    move-object/from16 v12, v20

    move-object/from16 v13, v26

    const/4 v5, 0x1

    goto/16 :goto_1

    :cond_1a
    add-int/lit8 v13, v28, 0x2

    move/from16 v11, v24

    goto/16 :goto_b

    :cond_1b
    add-int/lit8 v1, v1, 0x1

    move-object/from16 v12, v20

    move/from16 v11, v21

    move-object/from16 v13, v26

    move/from16 v14, v29

    const/16 p4, 0x1

    goto/16 :goto_2

    :cond_1c
    :goto_19
    move-object/from16 v20, v12

    move-object/from16 v26, v13

    goto :goto_18

    :cond_1d
    move/from16 p1, v7

    move/from16 p2, v10

    const/16 p3, 0x3

    iget v1, v8, LHx0;->b:I

    rem-int/lit8 v5, v1, 0x3

    if-nez v5, :cond_1e

    :goto_1a
    move/from16 v5, p3

    goto :goto_1b

    :cond_1e
    const-string v5, "Array size not a multiple of 3"

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    goto :goto_1a

    :goto_1b
    if-le v1, v5, :cond_1f

    sub-int/2addr v1, v5

    move/from16 v5, p2

    invoke-virtual {v8, v5, v1}, LHx0;->f(II)V

    goto :goto_1c

    :cond_1f
    move/from16 v5, p2

    :goto_1c
    invoke-virtual {v8, v2, v3, v5}, LHx0;->d(III)V

    move v1, v5

    move v2, v1

    move v3, v2

    :cond_20
    iget v7, v8, LHx0;->b:I

    if-ge v1, v7, :cond_28

    iget-object v7, v8, LHx0;->a:[I

    aget v9, v7, v1

    add-int/lit8 v10, v1, 0x2

    aget v10, v7, v10

    sub-int/2addr v9, v10

    add-int/lit8 v11, v1, 0x1

    aget v7, v7, v11

    sub-int/2addr v7, v10

    add-int/lit8 v1, v1, 0x3

    :goto_1d
    if-ge v2, v9, :cond_23

    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-virtual {v11}, Lg11;->getChild$ui()Lg11;

    move-result-object v11

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v11}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/lit8 v12, v12, 0x2

    if-eqz v12, :cond_22

    invoke-virtual {v11}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v12

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v13, v12, Lk91;->q:Lk91;

    iget-object v12, v12, Lk91;->p:Lk91;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    if-eqz v13, :cond_21

    iput-object v12, v13, Lk91;->p:Lk91;

    :cond_21
    iput-object v13, v12, Lk91;->q:Lk91;

    iget-object v13, v6, Lko;->c:Ljava/lang/Object;

    check-cast v13, Lg11;

    invoke-static {v4, v13, v12}, LqN;->a(LqN;Lg11;Lk91;)V

    :cond_22
    invoke-static {v11}, LqN;->d(Lg11;)Lg11;

    move-result-object v11

    iput-object v11, v6, Lko;->c:Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_1d

    :cond_23
    :goto_1e
    if-ge v3, v7, :cond_26

    iget v9, v6, Lko;->a:I

    add-int/2addr v9, v3

    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    iget-object v12, v6, Lko;->e:Ljava/lang/Object;

    check-cast v12, LX31;

    iget-object v12, v12, LX31;->a:[Ljava/lang/Object;

    aget-object v9, v12, v9

    check-cast v9, Lf11;

    invoke-static {v9, v11}, LqN;->c(Lf11;Lg11;)Lg11;

    move-result-object v9

    iput-object v9, v6, Lko;->c:Ljava/lang/Object;

    iget-boolean v11, v6, Lko;->b:Z

    if-eqz v11, :cond_25

    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-static {v11}, LIK1;->P(Lg11;)LnJ0;

    move-result-object v11

    if-eqz v11, :cond_24

    new-instance v12, LpJ0;

    iget-object v13, v4, LqN;->b:Ljava/lang/Object;

    check-cast v13, Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v12, v13, v11}, LpJ0;-><init>(Landroidx/compose/ui/node/LayoutNode;LnJ0;)V

    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-virtual {v11, v12}, Lg11;->updateCoordinator$ui(Lk91;)V

    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-static {v4, v11, v12}, LqN;->a(LqN;Lg11;Lk91;)V

    iget-object v11, v9, Lk91;->q:Lk91;

    iput-object v11, v12, Lk91;->q:Lk91;

    iput-object v9, v12, Lk91;->p:Lk91;

    iput-object v12, v9, Lk91;->q:Lk91;

    goto :goto_1f

    :cond_24
    iget-object v11, v6, Lko;->c:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-virtual {v11, v9}, Lg11;->updateCoordinator$ui(Lk91;)V

    :goto_1f
    iget-object v9, v6, Lko;->c:Ljava/lang/Object;

    check-cast v9, Lg11;

    invoke-virtual {v9}, Lg11;->markAsAttached$ui()V

    iget-object v9, v6, Lko;->c:Ljava/lang/Object;

    check-cast v9, Lg11;

    invoke-virtual {v9}, Lg11;->runAttachLifecycle$ui()V

    iget-object v9, v6, Lko;->c:Ljava/lang/Object;

    check-cast v9, Lg11;

    invoke-static {v9}, Lm91;->a(Lg11;)V

    const/4 v11, 0x1

    goto :goto_20

    :cond_25
    const/4 v11, 0x1

    invoke-virtual {v9, v11}, Lg11;->setInsertedNodeAwaitingAttachForInvalidation$ui(Z)V

    :goto_20
    add-int/lit8 v3, v3, 0x1

    goto :goto_1e

    :cond_26
    const/4 v11, 0x1

    :goto_21
    add-int/lit8 v7, v10, -0x1

    if-lez v10, :cond_20

    iget-object v9, v6, Lko;->c:Ljava/lang/Object;

    check-cast v9, Lg11;

    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v9, v6, Lko;->c:Ljava/lang/Object;

    iget-object v9, v6, Lko;->d:Ljava/lang/Object;

    check-cast v9, LX31;

    iget v10, v6, Lko;->a:I

    add-int v12, v10, v2

    iget-object v9, v9, LX31;->a:[Ljava/lang/Object;

    aget-object v9, v9, v12

    check-cast v9, Lf11;

    iget-object v12, v6, Lko;->e:Ljava/lang/Object;

    check-cast v12, LX31;

    add-int/2addr v10, v3

    iget-object v12, v12, LX31;->a:[Ljava/lang/Object;

    aget-object v10, v12, v10

    check-cast v10, Lf11;

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_27

    iget-object v12, v6, Lko;->c:Ljava/lang/Object;

    check-cast v12, Lg11;

    invoke-static {v9, v10, v12}, LqN;->i(Lf11;Lf11;Lg11;)V

    :cond_27
    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v3, v3, 0x1

    move v10, v7

    goto :goto_21

    :cond_28
    iget-object v1, v0, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    move v10, v5

    :goto_22
    if-eqz v1, :cond_29

    iget-object v2, v0, LqN;->c:Ljava/lang/Object;

    check-cast v2, Ld91;

    if-eq v1, v2, :cond_29

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    or-int/2addr v10, v2

    invoke-virtual {v1, v10}, Lg11;->setAggregateChildKindSet$ui(I)V

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_22

    :cond_29
    return-void
.end method

.method public h()V
    .locals 6

    iget-object v0, p0, LqN;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, p0, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    iget-object v2, p0, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_3

    invoke-static {v2}, LIK1;->P(Lg11;)LnJ0;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v2}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, LpJ0;

    iget-object v5, v4, LpJ0;->R:LnJ0;

    invoke-virtual {v4, v3}, LpJ0;->v1(LnJ0;)V

    if-eq v5, v2, :cond_1

    iget-object v3, v4, Lk91;->L:LFj1;

    if-eqz v3, :cond_1

    check-cast v3, Lui0;

    invoke-virtual {v3}, Lui0;->invalidate()V

    goto :goto_1

    :cond_0
    new-instance v4, LpJ0;

    invoke-direct {v4, v0, v3}, LpJ0;-><init>(Landroidx/compose/ui/node/LayoutNode;LnJ0;)V

    invoke-virtual {v2, v4}, Lg11;->updateCoordinator$ui(Lk91;)V

    :cond_1
    :goto_1
    iput-object v4, v1, Lk91;->q:Lk91;

    iput-object v1, v4, Lk91;->p:Lk91;

    move-object v1, v4

    goto :goto_2

    :cond_2
    invoke-virtual {v2, v1}, Lg11;->updateCoordinator$ui(Lk91;)V

    :goto_2
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    goto :goto_0

    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    :goto_3
    iput-object v0, v1, Lk91;->q:Lk91;

    iput-object v1, p0, LqN;->e:Ljava/lang/Object;

    return-void
.end method

.method public j(LVy;)Z
    .locals 0

    instance-of p1, p1, LTy;

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, LqN;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    iget-object v2, p0, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    const-string v3, "]"

    if-ne v1, v2, :cond_0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    :goto_0
    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_2

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    if-ne v4, v2, :cond_1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v4, ","

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
