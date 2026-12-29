.class public final synthetic Lri1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:F

.field public final synthetic f:Ljava/util/ArrayList;

.field public final synthetic g:Ld02;

.field public final synthetic h:Ljj1;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Lte0;

.field public final synthetic l:Lte0;


# direct methods
.method public synthetic constructor <init>(ZIFLjava/lang/String;FLjava/util/ArrayList;LV31;Ljj1;Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lte0;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lri1;->a:Z

    iput p2, p0, Lri1;->b:I

    iput p3, p0, Lri1;->c:F

    iput-object p4, p0, Lri1;->d:Ljava/lang/String;

    iput p5, p0, Lri1;->e:F

    iput-object p6, p0, Lri1;->f:Ljava/util/ArrayList;

    iput-object p7, p0, Lri1;->g:Ld02;

    iput-object p8, p0, Lri1;->h:Ljj1;

    iput-object p9, p0, Lri1;->i:Landroid/content/Context;

    iput-object p10, p0, Lri1;->j:Lkotlin/jvm/functions/Function2;

    iput-object p11, p0, Lri1;->k:Lte0;

    iput-object p12, p0, Lri1;->l:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eq v3, v6, :cond_0

    move v3, v4

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    and-int/2addr v2, v4

    move-object v15, v1

    check-cast v15, LfC;

    invoke-virtual {v15, v2, v3}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_13

    iget-boolean v1, v0, Lri1;->a:Z

    iget v10, v0, Lri1;->b:I

    iget v11, v0, Lri1;->c:F

    iget-object v12, v0, Lri1;->d:Ljava/lang/String;

    iget v13, v0, Lri1;->e:F

    iget-object v2, v0, Lri1;->g:Ld02;

    if-eqz v1, :cond_1

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXh1;

    iget-boolean v3, v3, LXh1;->h:Z

    if-nez v3, :cond_1

    const v3, 0x6fe9fcef

    invoke-virtual {v15, v3}, LfC;->Y(I)V

    new-instance v16, Lvj1;

    const/16 v23, 0x0

    const/16 v24, 0x7f

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-direct/range {v16 .. v24}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    sget-object v9, Lnj1;->i:Lnj1;

    move-object/from16 v8, v16

    const/16 v16, 0x180

    const/16 v17, 0x81

    const/4 v7, 0x0

    const/4 v14, 0x0

    invoke-static/range {v7 .. v17}, LVi1;->a(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZLXB;II)V

    :goto_1
    invoke-virtual {v15, v5}, LfC;->p(Z)V

    goto :goto_2

    :cond_1
    const v3, 0x6f12d5af

    invoke-virtual {v15, v3}, LfC;->Y(I)V

    goto :goto_1

    :goto_2
    iget-object v3, v0, Lri1;->f:Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_14

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lnj1;

    iget-object v7, v0, Lri1;->h:Ljj1;

    iget-object v8, v0, Lri1;->i:Landroid/content/Context;

    invoke-virtual {v7, v9, v8}, Ljj1;->h(Lnj1;Landroid/content/Context;)V

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    invoke-virtual {v15, v7}, LfC;->d(I)Z

    move-result v7

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v14, LWB;->a:LZ81;

    if-nez v7, :cond_2

    if-ne v8, v14, :cond_3

    :cond_2
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v7}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v8

    invoke-virtual {v15, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v8, LV31;

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    if-eqz v7, :cond_4

    if-eq v7, v6, :cond_4

    move v7, v1

    goto :goto_4

    :cond_4
    if-eqz v1, :cond_5

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LXh1;

    iget-boolean v7, v7, LXh1;->h:Z

    if-eqz v7, :cond_5

    move v7, v4

    goto :goto_4

    :cond_5
    move v7, v5

    :goto_4
    if-eqz v7, :cond_12

    const v7, -0x23de91d9

    invoke-virtual {v15, v7}, LfC;->Y(I)V

    iget-object v7, v0, Lri1;->j:Lkotlin/jvm/functions/Function2;

    invoke-virtual {v15, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v16, :cond_6

    if-ne v6, v14, :cond_7

    :cond_6
    new-instance v6, Lti1;

    const/4 v4, 0x1

    invoke-direct {v6, v7, v4}, Lti1;-><init>(Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {v15, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v9, v6}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v4

    invoke-virtual {v15, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    iget-object v7, v0, Lri1;->k:Lte0;

    invoke-virtual {v15, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    iget-object v5, v0, Lri1;->l:Lte0;

    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v6, :cond_8

    if-ne v0, v14, :cond_9

    :cond_8
    new-instance v0, Lui1;

    invoke-direct {v0, v7, v8, v5}, Lui1;-><init>(Lte0;LV31;Lte0;)V

    invoke-virtual {v15, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v0, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    invoke-static {v4, v9, v0}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v0

    sget-object v4, LyV0;->b:LDn;

    const/4 v5, 0x0

    invoke-static {v5, v4}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v4

    iget-wide v5, v15, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v15, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v15}, LfC;->c0()V

    iget-boolean v14, v15, LfC;->S:Z

    if-eqz v14, :cond_a

    invoke-virtual {v15, v7}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_a
    invoke-virtual {v15}, LfC;->m0()V

    :goto_5
    sget-object v7, LTB;->f:LAb;

    invoke-static {v15, v4, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v15, v6, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LTB;->g:LAb;

    invoke-static {v15, v4, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {v15, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v4, LTB;->d:LAb;

    invoke-static {v15, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LXh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_11

    const/4 v5, 0x1

    if-eq v4, v5, :cond_10

    const/4 v5, 0x2

    if-eq v4, v5, :cond_f

    const/4 v6, 0x4

    if-eq v4, v6, :cond_e

    const/4 v6, 0x5

    if-eq v4, v6, :cond_d

    const/4 v6, 0x6

    if-eq v4, v6, :cond_c

    const/16 v6, 0x8

    if-eq v4, v6, :cond_b

    new-instance v19, Lvj1;

    const/16 v26, 0x0

    const/16 v27, 0x7f

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v19 .. v27}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    goto :goto_7

    :cond_b
    iget-object v0, v0, LXh1;->c:Lvj1;

    :goto_6
    move-object/from16 v19, v0

    goto :goto_7

    :cond_c
    iget-object v0, v0, LXh1;->g:Lvj1;

    goto :goto_6

    :cond_d
    iget-object v0, v0, LXh1;->b:Lvj1;

    goto :goto_6

    :cond_e
    iget-object v0, v0, LXh1;->f:Lvj1;

    goto :goto_6

    :cond_f
    iget-object v0, v0, LXh1;->a:Lvj1;

    goto :goto_6

    :cond_10
    const/4 v5, 0x2

    iget-object v0, v0, LXh1;->e:Lvj1;

    goto :goto_6

    :cond_11
    const/4 v5, 0x2

    iget-object v0, v0, LXh1;->d:Lvj1;

    goto :goto_6

    :goto_7
    invoke-interface {v8}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/4 v7, 0x0

    move-object/from16 v8, v19

    invoke-static/range {v7 .. v17}, LVi1;->a(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZLXB;II)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LfC;->p(Z)V

    const/4 v4, 0x0

    :goto_8
    invoke-virtual {v15, v4}, LfC;->p(Z)V

    goto :goto_9

    :cond_12
    move v0, v4

    move v4, v5

    move v5, v6

    const v6, -0x24c16725

    invoke-virtual {v15, v6}, LfC;->Y(I)V

    goto :goto_8

    :goto_9
    move v6, v5

    move v5, v4

    move v4, v0

    move-object/from16 v0, p0

    goto/16 :goto_3

    :cond_13
    invoke-virtual {v15}, LfC;->R()V

    :cond_14
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
