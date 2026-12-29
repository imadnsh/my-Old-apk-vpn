.class public final LGL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# instance fields
.field public final synthetic i:LBx0;

.field public final synthetic j:LHK0;

.field public final synthetic k:LSG;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:Lkotlin/jvm/functions/Function1;

.field public final synthetic q:LjP1;

.field public final synthetic r:LTK;


# direct methods
.method public constructor <init>(LBx0;LHK0;LSG;Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/functions/Function1;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LGL;->i:LBx0;

    iput-object p2, p0, LGL;->j:LHK0;

    iput-object p3, p0, LGL;->k:LSG;

    iput-object p4, p0, LGL;->l:Ljava/lang/String;

    iput-object p5, p0, LGL;->m:Ljava/lang/String;

    iput p6, p0, LGL;->n:I

    iput p7, p0, LGL;->o:I

    iput-object p8, p0, LGL;->p:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, LGL;->q:LjP1;

    iput-object p10, p0, LGL;->r:LTK;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LrK0;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v4

    move-object/from16 v1, p3

    check-cast v1, LXB;

    move-object/from16 v2, p4

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x30

    const/16 v5, 0x20

    if-nez v3, :cond_1

    move-object v3, v1

    check-cast v3, LfC;

    invoke-virtual {v3, v4}, LfC;->d(I)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    const/16 v3, 0x10

    :goto_0
    or-int/2addr v2, v3

    :cond_1
    and-int/lit16 v3, v2, 0x91

    const/16 v6, 0x90

    if-ne v3, v6, :cond_3

    move-object v3, v1

    check-cast v3, LfC;

    invoke-virtual {v3}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, LfC;->R()V

    goto/16 :goto_4

    :cond_3
    :goto_1
    iget-object v3, v0, LGL;->i:LBx0;

    iget v3, v3, Lzx0;->a:I

    add-int v8, v4, v3

    const/4 v3, 0x7

    invoke-static {v8, v3}, Lft;->a(II)Ljava/lang/String;

    move-result-object v9

    sget v3, LOL;->h:F

    sget v6, LOL;->g:F

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v3, v6}, Landroidx/compose/foundation/layout/b;->i(Lh11;FF)Lh11;

    move-result-object v10

    check-cast v1, LfC;

    iget-object v3, v0, LGL;->j:LHK0;

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v2, v2, 0x70

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-ne v2, v5, :cond_4

    move v2, v12

    goto :goto_2

    :cond_4
    move v2, v11

    :goto_2
    or-int/2addr v2, v3

    iget-object v5, v0, LGL;->k:LSG;

    invoke-virtual {v1, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    iget-object v3, v0, LGL;->l:Ljava/lang/String;

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    iget-object v3, v0, LGL;->m:Ljava/lang/String;

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v13, LWB;->a:LZ81;

    if-nez v2, :cond_5

    if-ne v3, v13, :cond_6

    :cond_5
    new-instance v2, LEL;

    iget-object v3, v0, LGL;->j:LHK0;

    iget-object v6, v0, LGL;->l:Ljava/lang/String;

    iget-object v7, v0, LGL;->m:Ljava/lang/String;

    invoke-direct/range {v2 .. v7}, LEL;-><init>(LHK0;ILSG;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v2

    :cond_6
    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v11, v3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    iget v3, v0, LGL;->n:I

    if-ne v8, v3, :cond_7

    move v3, v12

    goto :goto_3

    :cond_7
    move v3, v11

    :goto_3
    iget v4, v0, LGL;->o:I

    if-ne v8, v4, :cond_8

    move v11, v12

    :cond_8
    iget-object v4, v0, LGL;->p:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v8}, LfC;->d(I)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_9

    if-ne v6, v13, :cond_a

    :cond_9
    new-instance v6, LFL;

    invoke-direct {v6, v4, v8}, LFL;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v1, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    move-object v14, v6

    check-cast v14, Lte0;

    iget-object v4, v0, LGL;->q:LjP1;

    invoke-interface {v4, v8}, LjP1;->isSelectableYear(I)Z

    move-result v15

    const v4, 0x7f13015f

    invoke-static {v1, v4}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v16

    new-instance v4, LNK;

    const/4 v5, 0x2

    invoke-direct {v4, v9, v5}, LNK;-><init>(Ljava/lang/String;I)V

    const v5, 0x34952493

    invoke-static {v5, v4, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v18

    const/high16 v20, 0xc00000

    iget-object v4, v0, LGL;->r:LTK;

    move-object/from16 v19, v1

    move v12, v3

    move-object/from16 v17, v4

    move v13, v11

    move-object v11, v2

    invoke-static/range {v11 .. v20}, LNL;->l(Lh11;ZZLte0;ZLjava/lang/String;LTK;LwB;LXB;I)V

    :goto_4
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
