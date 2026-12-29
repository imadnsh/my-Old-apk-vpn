.class public final synthetic LML1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LML1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget v1, v0, LML1;->a:I

    const-wide v2, 0xffffffffL

    const/16 v4, 0x20

    const/4 v5, 0x0

    const/4 v6, 0x1

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXD0;

    move-object/from16 v2, p2

    check-cast v2, Ljava/util/List;

    const-string v3, "clazz"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "types"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LpY0;->d:Lyj1;

    invoke-static {v3, v2, v6}, LpY0;->H(Lyj1;Ljava/util/List;Z)Ljava/util/ArrayList;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v4, LoP;

    invoke-direct {v4, v2, v6}, LoP;-><init>(Ljava/util/List;I)V

    invoke-static {v1, v3, v4}, LpY0;->z(LXD0;Ljava/util/ArrayList;Lte0;)LyF0;

    move-result-object v1

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LHN1;

    iget-object v1, v1, LHN1;->a:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lm92;

    iget v1, v1, Lm92;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, Ln92;

    iget v3, v2, Ln92;->a:I

    new-instance v4, Lm92;

    invoke-direct {v4, v3}, Lm92;-><init>(I)V

    sget-object v3, Lth0;->h:LPH1;

    invoke-static {v4, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    iget-boolean v2, v2, Ln92;->b:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LmO0;

    iget v1, v1, LmO0;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lc00;

    iget v1, v1, Lc00;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, LBo1;

    iget-boolean v3, v2, LBo1;->a:Z

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    sget-object v4, LPL1;->a:LPH1;

    iget v2, v2, LBo1;->b:I

    new-instance v4, Lc00;

    invoke-direct {v4, v2}, Lc00;-><init>(I)V

    sget-object v2, Lth0;->e:LPH1;

    invoke-static {v4, v2, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v3, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, Ll92;

    iget-object v3, v2, Ll92;->a:LPX1;

    sget-object v4, LPL1;->i:LPH1;

    invoke-static {v3, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v3

    iget-object v5, v2, Ll92;->b:LPX1;

    invoke-static {v5, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v5

    iget-object v6, v2, Ll92;->c:LPX1;

    invoke-static {v6, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v6

    iget-object v2, v2, Ll92;->d:LPX1;

    invoke-static {v2, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v3, v5, v6, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, LLL1;

    move-object/from16 v2, p2

    check-cast v2, LPX1;

    iget-object v3, v2, LPX1;->a:LD82;

    invoke-interface {v3}, LD82;->b()J

    move-result-wide v3

    new-instance v5, Lzz;

    invoke-direct {v5, v3, v4}, Lzz;-><init>(J)V

    sget-object v3, LPL1;->r:LOL1;

    invoke-static {v5, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v6

    iget-wide v4, v2, LPX1;->b:J

    new-instance v7, LM92;

    invoke-direct {v7, v4, v5}, LM92;-><init>(J)V

    sget-object v4, LPL1;->x:LOL1;

    invoke-static {v7, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v7

    iget-object v5, v2, LPX1;->c:Loc0;

    sget-object v8, Loc0;->b:Loc0;

    sget-object v8, LPL1;->n:LPH1;

    invoke-static {v5, v8, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v8

    iget-object v5, v2, LPX1;->d:Lhc0;

    sget-object v9, LPL1;->v:LPH1;

    invoke-static {v5, v9, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v9

    iget-object v5, v2, LPX1;->e:Lic0;

    sget-object v10, LPL1;->w:LPH1;

    invoke-static {v5, v10, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v10

    const/4 v5, -0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    iget-object v12, v2, LPX1;->g:Ljava/lang/String;

    iget-wide v13, v2, LPX1;->h:J

    new-instance v5, LM92;

    invoke-direct {v5, v13, v14}, LM92;-><init>(J)V

    invoke-static {v5, v4, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v13

    iget-object v4, v2, LPX1;->i:LUm;

    sget-object v5, LPL1;->o:LPH1;

    invoke-static {v4, v5, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v14

    iget-object v4, v2, LPX1;->j:LE82;

    sget-object v5, LPL1;->l:LPH1;

    invoke-static {v4, v5, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v15

    iget-object v4, v2, LPX1;->k:LJQ0;

    sget-object v5, LJQ0;->c:LJQ0;

    sget-object v5, LPL1;->A:LPH1;

    invoke-static {v4, v5, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v16

    iget-wide v4, v2, LPX1;->l:J

    new-instance v0, Lzz;

    invoke-direct {v0, v4, v5}, Lzz;-><init>(J)V

    invoke-static {v0, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v17

    iget-object v0, v2, LPX1;->m:Lv72;

    sget-object v3, LPL1;->k:LPH1;

    invoke-static {v0, v3, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v18

    iget-object v0, v2, LPX1;->n:LsS1;

    sget-object v2, LsS1;->d:LsS1;

    sget-object v2, LPL1;->q:LPH1;

    invoke-static {v0, v2, v1}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v19

    filled-new-array/range {v6 .. v19}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_8
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LDk2;

    iget-object v0, v0, LDk2;->a:Ljava/lang/String;

    return-object v0

    :pswitch_9
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lql1;

    iget v2, v1, Lql1;->a:I

    new-instance v3, LJ62;

    invoke-direct {v3, v2}, LJ62;-><init>(I)V

    sget-object v2, LPL1;->s:LOL1;

    invoke-static {v3, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v4

    iget v2, v1, Lql1;->b:I

    new-instance v3, Lz72;

    invoke-direct {v3, v2}, Lz72;-><init>(I)V

    sget-object v2, LPL1;->t:LOL1;

    invoke-static {v3, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v5

    iget-wide v2, v1, Lql1;->c:J

    new-instance v6, LM92;

    invoke-direct {v6, v2, v3}, LM92;-><init>(J)V

    sget-object v2, LPL1;->x:LOL1;

    invoke-static {v6, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v6

    iget-object v2, v1, Lql1;->d:LF82;

    sget-object v3, LF82;->c:LF82;

    sget-object v3, LPL1;->m:LPH1;

    invoke-static {v2, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v7

    iget-object v2, v1, Lql1;->e:LBo1;

    sget-object v3, Lth0;->d:LPH1;

    invoke-static {v2, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v8

    iget-object v2, v1, Lql1;->f:LrO0;

    sget-object v3, LrO0;->d:LrO0;

    sget-object v3, LPL1;->C:LPH1;

    invoke-static {v2, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v9

    iget v2, v1, Lql1;->g:I

    new-instance v3, LmO0;

    invoke-direct {v3, v2}, LmO0;-><init>(I)V

    sget-object v2, Lth0;->f:LPH1;

    invoke-static {v3, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v10

    iget v2, v1, Lql1;->h:I

    new-instance v3, LIl0;

    invoke-direct {v3, v2}, LIl0;-><init>(I)V

    sget-object v2, LPL1;->u:LOL1;

    invoke-static {v3, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v11

    iget-object v1, v1, Lql1;->i:Ln92;

    sget-object v2, Lth0;->g:LPH1;

    invoke-static {v1, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v12

    filled-new-array/range {v4 .. v12}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_a
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lzm2;

    iget-object v0, v0, Lzm2;->a:Ljava/lang/String;

    return-object v0

    :pswitch_b
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LpO0;

    iget v0, v0, LpO0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_c
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LqO0;

    iget v0, v0, LqO0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_d
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LoO0;

    iget v0, v0, LoO0;->a:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_e
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LrO0;

    iget v2, v1, LrO0;->a:F

    new-instance v3, LoO0;

    invoke-direct {v3, v2}, LoO0;-><init>(F)V

    sget-object v2, LPL1;->D:LOL1;

    invoke-static {v3, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v2

    iget v3, v1, LrO0;->b:I

    new-instance v4, LqO0;

    invoke-direct {v4, v3}, LqO0;-><init>(I)V

    sget-object v3, LPL1;->E:LOL1;

    invoke-static {v4, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v3

    iget v1, v1, LrO0;->c:I

    new-instance v4, LpO0;

    invoke-direct {v4, v1}, LpO0;-><init>(I)V

    sget-object v1, LPL1;->F:LOL1;

    invoke-static {v4, v1, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    filled-new-array {v2, v3, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_f
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LIQ0;

    iget-object v0, v0, LIQ0;->a:Ljava/util/Locale;

    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_10
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LJQ0;

    iget-object v1, v1, LJQ0;->a:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    :goto_0
    if-ge v5, v3, :cond_0

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIQ0;

    sget-object v6, LPL1;->B:LPH1;

    invoke-static {v4, v6, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    return-object v2

    :pswitch_11
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, Lvd;

    iget-object v2, v1, Lvd;->a:Ljava/lang/Object;

    instance-of v3, v2, Lql1;

    if-eqz v3, :cond_1

    sget-object v3, LNd;->a:LNd;

    goto :goto_1

    :cond_1
    instance-of v3, v2, LPX1;

    if-eqz v3, :cond_2

    sget-object v3, LNd;->b:LNd;

    goto :goto_1

    :cond_2
    instance-of v3, v2, Lzm2;

    if-eqz v3, :cond_3

    sget-object v3, LNd;->c:LNd;

    goto :goto_1

    :cond_3
    instance-of v3, v2, LDk2;

    if-eqz v3, :cond_4

    sget-object v3, LNd;->d:LNd;

    goto :goto_1

    :cond_4
    instance-of v3, v2, LKO0;

    if-eqz v3, :cond_5

    sget-object v3, LNd;->e:LNd;

    goto :goto_1

    :cond_5
    instance-of v3, v2, LJO0;

    if-eqz v3, :cond_6

    sget-object v3, LNd;->f:LNd;

    goto :goto_1

    :cond_6
    instance-of v3, v2, Lq12;

    if-eqz v3, :cond_7

    sget-object v3, LNd;->g:LNd;

    :goto_1
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    packed-switch v4, :pswitch_data_1

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_12
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"

    invoke-static {v2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lq12;

    iget-object v0, v2, Lq12;->a:Ljava/lang/String;

    goto :goto_2

    :pswitch_13
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LJO0;

    sget-object v4, LPL1;->g:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2

    :pswitch_14
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LKO0;

    sget-object v4, LPL1;->f:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2

    :pswitch_15
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LDk2;

    sget-object v4, LPL1;->e:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2

    :pswitch_16
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lzm2;

    sget-object v4, LPL1;->d:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2

    :pswitch_17
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LPX1;

    sget-object v4, LPL1;->i:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_2

    :pswitch_18
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lql1;

    sget-object v4, LPL1;->h:LPH1;

    invoke-static {v2, v4, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    :goto_2
    iget v2, v1, Lvd;->b:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v4, v1, Lvd;->c:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v1, v1, Lvd;->d:Ljava/lang/String;

    filled-new-array {v3, v0, v2, v4, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_19
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lsd1;

    if-nez v0, :cond_8

    goto :goto_3

    :cond_8
    iget-wide v5, v0, Lsd1;->a:J

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v5, v6, v7, v8}, Lsd1;->b(JJ)Z

    move-result v5

    :goto_3
    if-eqz v5, :cond_9

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_4

    :cond_9
    iget-wide v5, v0, Lsd1;->a:J

    shr-long v4, v5, v4

    long-to-int v1, v4

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iget-wide v4, v0, Lsd1;->a:J

    and-long/2addr v2, v4

    long-to-int v0, v2

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v1, v0}, [Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    :goto_4
    return-object v0

    :pswitch_1a
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LN92;

    iget-wide v0, v0, LN92;->a:J

    const-wide v2, 0x200000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_5

    :cond_a
    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_5

    :cond_b
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_5
    return-object v0

    :pswitch_1b
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LJO0;

    iget-object v2, v1, LJO0;->a:Ljava/lang/String;

    iget-object v1, v1, LJO0;->b:Ll92;

    sget-object v3, LPL1;->j:LPH1;

    invoke-static {v1, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    filled-new-array {v2, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_1c
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LM92;

    sget-wide v2, LM92;->c:J

    if-nez v1, :cond_c

    goto :goto_6

    :cond_c
    iget-wide v4, v1, LM92;->a:J

    invoke-static {v4, v5, v2, v3}, LM92;->a(JJ)Z

    move-result v5

    :goto_6
    if-eqz v5, :cond_d

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_7

    :cond_d
    iget-wide v2, v1, LM92;->a:J

    invoke-static {v2, v3}, LM92;->c(J)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iget-wide v3, v1, LM92;->a:J

    invoke-static {v3, v4}, LM92;->b(J)J

    move-result-wide v3

    new-instance v1, LN92;

    invoke-direct {v1, v3, v4}, LN92;-><init>(J)V

    sget-object v3, LPL1;->y:LOL1;

    invoke-static {v1, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    filled-new-array {v2, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    :goto_7
    return-object v0

    :pswitch_1d
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lic0;

    iget v0, v0, Lic0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1e
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lhc0;

    iget v0, v0, Lhc0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1f
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LIl0;

    iget v0, v0, LIl0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_20
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lz72;

    iget v0, v0, Lz72;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_21
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, LJ62;

    iget v0, v0, LJ62;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_22
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v1, p2

    check-cast v1, LsS1;

    iget-wide v2, v1, LsS1;->a:J

    new-instance v4, Lzz;

    invoke-direct {v4, v2, v3}, Lzz;-><init>(J)V

    sget-object v2, LPL1;->r:LOL1;

    invoke-static {v4, v2, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v2

    iget-wide v3, v1, LsS1;->b:J

    new-instance v5, Lsd1;

    invoke-direct {v5, v3, v4}, Lsd1;-><init>(J)V

    sget-object v3, LPL1;->z:LOL1;

    invoke-static {v5, v3, v0}, LPL1;->a(Ljava/lang/Object;LKL1;LLL1;)Ljava/lang/Object;

    move-result-object v0

    iget v1, v1, LsS1;->c:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {v2, v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_23
    move-object/from16 v0, p1

    check-cast v0, LLL1;

    move-object/from16 v0, p2

    check-cast v0, Lv92;

    iget-wide v5, v0, Lv92;->a:J

    shr-long v4, v5, v4

    long-to-int v1, v4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-wide v4, v0, Lv92;->a:J

    and-long/2addr v2, v4

    long-to-int v0, v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v1, v0}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method
