.class public final LDh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:LB82;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:LPp2;

.field public final synthetic m:Ls31;

.field public final synthetic n:Z

.field public final synthetic o:Lkotlin/jvm/functions/Function2;

.field public final synthetic p:Lkotlin/jvm/functions/Function2;

.field public final synthetic q:Lkotlin/jvm/functions/Function2;

.field public final synthetic r:LF72;

.field public final synthetic s:LAS1;


# direct methods
.method public constructor <init>(LB82;ZZLPp2;Ls31;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;LAS1;)V
    .locals 0

    iput-object p1, p0, LDh1;->i:LB82;

    iput-boolean p2, p0, LDh1;->j:Z

    iput-boolean p3, p0, LDh1;->k:Z

    iput-object p4, p0, LDh1;->l:LPp2;

    iput-object p5, p0, LDh1;->m:Ls31;

    iput-boolean p6, p0, LDh1;->n:Z

    iput-object p7, p0, LDh1;->o:Lkotlin/jvm/functions/Function2;

    iput-object p8, p0, LDh1;->p:Lkotlin/jvm/functions/Function2;

    iput-object p9, p0, LDh1;->q:Lkotlin/jvm/functions/Function2;

    iput-object p10, p0, LDh1;->r:LF72;

    iput-object p11, p0, LDh1;->s:LAS1;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    check-cast v3, Lkotlin/jvm/functions/Function2;

    move-object/from16 v15, p2

    check-cast v15, LXB;

    move-object/from16 v1, p3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v2, v1, 0x6

    if-nez v2, :cond_1

    move-object v2, v15

    check-cast v2, LfC;

    invoke-virtual {v2, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v1, v2

    :cond_1
    and-int/lit8 v2, v1, 0x13

    const/16 v4, 0x12

    if-ne v2, v4, :cond_2

    move-object v2, v15

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_3

    :cond_2
    move v2, v1

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_2

    :goto_1
    sget-object v1, LBh1;->a:LBh1;

    iget-object v4, v0, LDh1;->i:LB82;

    iget-object v4, v4, LB82;->a:Lwd;

    iget-object v4, v4, Lwd;->b:Ljava/lang/String;

    new-instance v5, LCh1;

    iget-object v10, v0, LDh1;->s:LAS1;

    iget-boolean v6, v0, LDh1;->j:Z

    iget-boolean v7, v0, LDh1;->n:Z

    iget-object v8, v0, LDh1;->m:Ls31;

    iget-object v12, v0, LDh1;->r:LF72;

    move-object v9, v12

    invoke-direct/range {v5 .. v10}, LCh1;-><init>(ZZLs31;LF72;LAS1;)V

    move-object v12, v8

    move v8, v7

    move-object v7, v12

    move-object v12, v9

    const v9, 0xf3bb32d

    invoke-static {v9, v5, v15}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v14

    shl-int/lit8 v2, v2, 0x3

    and-int/lit8 v16, v2, 0x70

    iget-boolean v5, v0, LDh1;->k:Z

    move-object v2, v4

    move v4, v6

    iget-object v6, v0, LDh1;->l:LPp2;

    iget-object v9, v0, LDh1;->o:Lkotlin/jvm/functions/Function2;

    iget-object v10, v0, LDh1;->p:Lkotlin/jvm/functions/Function2;

    iget-object v11, v0, LDh1;->q:Lkotlin/jvm/functions/Function2;

    const/4 v13, 0x0

    invoke-virtual/range {v1 .. v16}, LBh1;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLPp2;LSx0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;Lrk1;LwB;LXB;I)V

    :goto_2
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
