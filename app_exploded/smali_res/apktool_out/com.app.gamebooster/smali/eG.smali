.class public final synthetic LeG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LeN0;

.field public final synthetic b:LF92;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Le82;

.field public final synthetic f:LB82;

.field public final synthetic g:LPp2;

.field public final synthetic h:Lh11;

.field public final synthetic i:Lh11;

.field public final synthetic j:Lh11;

.field public final synthetic k:Lh11;

.field public final synthetic l:Lxq;

.field public final synthetic m:Lq82;

.field public final synthetic n:Z

.field public final synthetic o:Lkotlin/jvm/functions/Function1;

.field public final synthetic p:Lvd1;

.field public final synthetic q:LcR;


# direct methods
.method public synthetic constructor <init>(LeN0;LF92;IILe82;LB82;LPp2;Lh11;Lh11;Lh11;Lh11;Lxq;Lq82;ZLkotlin/jvm/functions/Function1;Lvd1;LcR;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LeG;->a:LeN0;

    iput-object p2, p0, LeG;->b:LF92;

    iput p3, p0, LeG;->c:I

    iput p4, p0, LeG;->d:I

    iput-object p5, p0, LeG;->e:Le82;

    iput-object p6, p0, LeG;->f:LB82;

    iput-object p7, p0, LeG;->g:LPp2;

    iput-object p8, p0, LeG;->h:Lh11;

    iput-object p9, p0, LeG;->i:Lh11;

    iput-object p10, p0, LeG;->j:Lh11;

    iput-object p11, p0, LeG;->k:Lh11;

    iput-object p12, p0, LeG;->l:Lxq;

    iput-object p13, p0, LeG;->m:Lq82;

    iput-boolean p14, p0, LeG;->n:Z

    iput-object p15, p0, LeG;->o:Lkotlin/jvm/functions/Function1;

    move-object/from16 p1, p16

    iput-object p1, p0, LeG;->p:Lvd1;

    move-object/from16 p1, p17

    iput-object p1, p0, LeG;->q:LcR;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x2

    if-eq v3, v6, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    and-int/2addr v2, v5

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v9, v0, LeG;->a:LeN0;

    iget-object v2, v9, LeN0;->g:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGV;

    iget v2, v2, LGV;->a:F

    const/4 v3, 0x0

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v2, v3, v6}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v2

    new-instance v3, LTj0;

    iget v6, v0, LeG;->c:I

    iget v15, v0, LeG;->d:I

    iget-object v7, v0, LeG;->b:LF92;

    invoke-direct {v3, v6, v15, v7}, LTj0;-><init>(IILF92;)V

    new-instance v6, LVB;

    invoke-direct {v6, v3}, LVB;-><init>(LHe0;)V

    invoke-interface {v2, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {v1, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_1

    sget-object v3, LWB;->a:LZ81;

    if-ne v6, v3, :cond_2

    :cond_1
    new-instance v6, LfG;

    invoke-direct {v6, v9, v4}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2
    check-cast v6, Lte0;

    iget-object v3, v0, LeG;->e:Le82;

    iget-object v4, v3, Le82;->f:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LFg1;

    iget-object v12, v0, LeG;->f:LB82;

    iget-wide v10, v12, LB82;->b:J

    sget v8, Lv92;->c:I

    const/16 v8, 0x20

    shr-long v13, v10, v8

    long-to-int v13, v13

    move/from16 p1, v8

    move-object v14, v9

    iget-wide v8, v3, Le82;->e:J

    move-object/from16 v16, v6

    shr-long v5, v8, p1

    long-to-int v5, v5

    if-eq v13, v5, :cond_3

    goto :goto_1

    :cond_3
    const-wide v17, 0xffffffffL

    and-long v5, v10, v17

    long-to-int v13, v5

    and-long v5, v8, v17

    long-to-int v5, v5

    if-eq v13, v5, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {v10, v11}, Lv92;->f(J)I

    move-result v13

    :goto_1
    iget-wide v5, v12, LB82;->b:J

    iput-wide v5, v3, Le82;->e:J

    iget-object v5, v12, LB82;->a:Lwd;

    iget-object v6, v0, LeG;->g:LPp2;

    invoke-static {v6, v5}, Lvl2;->a(LPp2;Lwd;)LMd2;

    move-result-object v5

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_6

    const/4 v6, 0x1

    if-ne v4, v6, :cond_5

    new-instance v4, Lbl0;

    move-object/from16 v6, v16

    invoke-direct {v4, v3, v13, v5, v6}, Lbl0;-><init>(Le82;ILMd2;Lte0;)V

    goto :goto_2

    :cond_5
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_6
    move-object/from16 v6, v16

    new-instance v4, LJm2;

    invoke-direct {v4, v3, v13, v5, v6}, LJm2;-><init>(Le82;ILMd2;Lte0;)V

    :goto_2
    invoke-static {v2}, LR81;->t(Lh11;)Lh11;

    move-result-object v2

    invoke-interface {v2, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v3, v0, LeG;->h:Lh11;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v3, v0, LeG;->i:Lh11;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    new-instance v3, LyG;

    const/4 v4, 0x7

    invoke-direct {v3, v7, v4}, LyG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v2, v3}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v2

    iget-object v3, v0, LeG;->j:Lh11;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v3, v0, LeG;->k:Lh11;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v3, v0, LeG;->l:Lxq;

    invoke-static {v2, v3}, LQF0;->p(Lh11;Lxq;)Lh11;

    move-result-object v2

    new-instance v7, LgG;

    iget-object v8, v0, LeG;->m:Lq82;

    iget-boolean v10, v0, LeG;->n:Z

    iget-object v11, v0, LeG;->o:Lkotlin/jvm/functions/Function1;

    iget-object v13, v0, LeG;->p:Lvd1;

    move-object v9, v14

    iget-object v14, v0, LeG;->q:LcR;

    invoke-direct/range {v7 .. v15}, LgG;-><init>(Lq82;LeN0;ZLkotlin/jvm/functions/Function1;LB82;Lvd1;LcR;I)V

    const v3, 0x54340ce8

    invoke-static {v3, v7, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v4, 0x30

    invoke-static {v2, v3, v1, v4}, Lqh2;->e(Lh11;LwB;LXB;I)V

    goto :goto_3

    :cond_7
    invoke-virtual {v1}, LfC;->R()V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
