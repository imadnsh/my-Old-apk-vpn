.class public final synthetic LxG1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LxG1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LxG1;->a:I

    const-string v3, "null cannot be cast to non-null type kotlin.Float"

    const/4 v4, 0x3

    const/4 v5, 0x2

    const-string v6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    const-string v7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    const-string v8, "null cannot be cast to non-null type kotlin.Int"

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

    packed-switch v2, :pswitch_data_0

    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LpO0;

    invoke-direct {v2, v1}, LpO0;-><init>(I)V

    return-object v2

    :pswitch_0
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    check-cast v2, LNd;

    goto :goto_0

    :cond_0
    move-object v2, v9

    :goto_0
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    check-cast v3, Ljava/lang/Integer;

    goto :goto_1

    :cond_1
    move-object v3, v9

    :goto_1
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_2

    check-cast v4, Ljava/lang/Integer;

    goto :goto_2

    :cond_2
    move-object v4, v9

    :goto_2
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    const/4 v5, 0x4

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_3

    check-cast v5, Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object v5, v9

    :goto_3
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    packed-switch v2, :pswitch_data_1

    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :pswitch_1
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_4

    move-object v9, v1

    check-cast v9, Ljava/lang/String;

    :cond_4
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    new-instance v2, Lq12;

    invoke-direct {v2, v9}, Lq12;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v5, v3, v4, v2}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_2
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->g:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_4

    :cond_5
    if-eqz v1, :cond_6

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LJO0;

    :cond_6
    :goto_4
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_3
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->f:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    goto :goto_5

    :cond_7
    if-eqz v1, :cond_8

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LKO0;

    :cond_8
    :goto_5
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_4
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->e:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    goto :goto_6

    :cond_9
    if-eqz v1, :cond_a

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LDk2;

    :cond_a
    :goto_6
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_5
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->d:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    goto :goto_7

    :cond_b
    if-eqz v1, :cond_c

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Lzm2;

    :cond_c
    :goto_7
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto :goto_a

    :pswitch_6
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->i:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    goto :goto_8

    :cond_d
    if-eqz v1, :cond_e

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LPX1;

    :cond_e
    :goto_8
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    goto :goto_a

    :pswitch_7
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LPL1;->h:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_f

    goto :goto_9

    :cond_f
    if-eqz v1, :cond_10

    iget-object v2, v2, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Lql1;

    :cond_10
    :goto_9
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lvd;

    invoke-direct {v1, v5, v3, v4, v9}, Lvd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    :goto_a
    return-object v1

    :pswitch_8
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LqO0;

    invoke-direct {v2, v1}, LqO0;-><init>(I)V

    return-object v2

    :pswitch_9
    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    invoke-static {v1}, LoO0;->a(F)V

    new-instance v2, LoO0;

    invoke-direct {v2, v1}, LoO0;-><init>(F)V

    return-object v2

    :pswitch_a
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, LrO0;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    sget v4, LoO0;->b:F

    sget-object v4, LPL1;->D:LOL1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v3, :cond_11

    iget-object v4, v4, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LoO0;

    goto :goto_b

    :cond_11
    move-object v3, v9

    :goto_b
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget v3, v3, LoO0;->a:F

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    sget-object v7, LPL1;->E:LOL1;

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v4, :cond_12

    iget-object v7, v7, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v7, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LqO0;

    goto :goto_c

    :cond_12
    move-object v4, v9

    :goto_c
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget v4, v4, LqO0;->a:I

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v5, LPL1;->F:LOL1;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v1, :cond_13

    iget-object v5, v5, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LpO0;

    :cond_13
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget v1, v9, LpO0;->a:I

    invoke-direct {v2, v3, v4, v1}, LrO0;-><init>(FII)V

    return-object v2

    :pswitch_b
    invoke-static {v1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_14

    check-cast v2, Ljava/lang/String;

    goto :goto_d

    :cond_14
    move-object v2, v9

    :goto_d
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v3, LPL1;->j:LPH1;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_16

    :cond_15
    move-object v1, v9

    goto :goto_e

    :cond_16
    if-eqz v1, :cond_15

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll92;

    :goto_e
    new-instance v3, LJO0;

    invoke-direct {v3, v2, v1, v9}, LJO0;-><init>(Ljava/lang/String;Ll92;LMO0;)V

    return-object v3

    :pswitch_c
    new-instance v2, LIQ0;

    const-string v3, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/String;

    sget-object v3, Luo1;->a:LHS;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v4

    const-string v5, "und"

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_17

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "The language tag "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is not well-formed. Locale is resolved to Undetermined. Note that underscore \'_\' is not a valid subtag delimiter and must be replaced with \'-\'."

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "Locale"

    invoke-static {v4, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_17
    invoke-direct {v2, v3}, LIQ0;-><init>(Ljava/util/Locale;)V

    return-object v2

    :pswitch_d
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    :goto_f
    if-ge v10, v3, :cond_1a

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LPL1;->B:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_19

    :cond_18
    move-object v4, v9

    goto :goto_10

    :cond_19
    if-eqz v4, :cond_18

    iget-object v5, v5, LPH1;->b:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIQ0;

    :goto_10
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_f

    :cond_1a
    new-instance v1, LJQ0;

    invoke-direct {v1, v2}, LJQ0;-><init>(Ljava/util/List;)V

    return-object v1

    :pswitch_e
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1b

    new-instance v1, Lsd1;

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-direct {v1, v2, v3}, Lsd1;-><init>(J)V

    goto :goto_12

    :cond_1b
    invoke-static {v1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_1c

    check-cast v2, Ljava/lang/Float;

    goto :goto_11

    :cond_1c
    move-object v2, v9

    :goto_11
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1d

    move-object v9, v1

    check-cast v9, Ljava/lang/Float;

    :cond_1d
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    const/16 v1, 0x20

    shl-long v1, v2, v1

    const-wide v6, 0xffffffffL

    and-long v3, v4, v6

    or-long/2addr v1, v3

    new-instance v3, Lsd1;

    invoke-direct {v3, v1, v2}, Lsd1;-><init>(J)V

    move-object v1, v3

    :goto_12
    return-object v1

    :pswitch_f
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1e

    new-instance v1, LN92;

    const-wide v2, 0x200000000L

    invoke-direct {v1, v2, v3}, LN92;-><init>(J)V

    goto :goto_13

    :cond_1e
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f

    new-instance v1, LN92;

    const-wide v2, 0x100000000L

    invoke-direct {v1, v2, v3}, LN92;-><init>(J)V

    goto :goto_13

    :cond_1f
    new-instance v1, LN92;

    const-wide/16 v2, 0x0

    invoke-direct {v1, v2, v3}, LN92;-><init>(J)V

    :goto_13
    return-object v1

    :pswitch_10
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_20

    sget-wide v1, LM92;->c:J

    new-instance v3, LM92;

    invoke-direct {v3, v1, v2}, LM92;-><init>(J)V

    goto :goto_15

    :cond_20
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_21

    check-cast v3, Ljava/lang/Float;

    goto :goto_14

    :cond_21
    move-object v3, v9

    :goto_14
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v4, LPL1;->y:LOL1;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v1, :cond_22

    iget-object v2, v4, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LN92;

    :cond_22
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v1, v9, LN92;->a:J

    invoke-static {v3, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v1

    new-instance v3, LM92;

    invoke-direct {v3, v1, v2}, LM92;-><init>(J)V

    :goto_15
    return-object v3

    :pswitch_11
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lic0;

    invoke-direct {v2, v1}, Lic0;-><init>(I)V

    return-object v2

    :pswitch_12
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lhc0;

    invoke-direct {v2, v1}, Lhc0;-><init>(I)V

    return-object v2

    :pswitch_13
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    :goto_16
    if-ge v10, v3, :cond_25

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LPL1;->c:LPH1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_24

    :cond_23
    move-object v4, v9

    goto :goto_17

    :cond_24
    if-eqz v4, :cond_23

    iget-object v5, v5, LPH1;->b:Ljava/lang/Object;

    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    :goto_17
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_16

    :cond_25
    return-object v2

    :pswitch_14
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LIl0;

    invoke-direct {v2, v1}, LIl0;-><init>(I)V

    return-object v2

    :pswitch_15
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, Lz72;

    invoke-direct {v2, v1}, Lz72;-><init>(I)V

    return-object v2

    :pswitch_16
    invoke-static {v1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_26

    check-cast v2, Ljava/lang/String;

    goto :goto_18

    :cond_26
    move-object v2, v9

    :goto_18
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    sget-object v3, LPL1;->j:LPH1;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_27

    goto :goto_19

    :cond_27
    if-eqz v1, :cond_28

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Ll92;

    :cond_28
    :goto_19
    new-instance v1, LKO0;

    invoke-direct {v1, v2, v9}, LKO0;-><init>(Ljava/lang/String;Ll92;)V

    return-object v1

    :pswitch_17
    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    new-instance v2, LJ62;

    invoke-direct {v2, v1}, LJ62;-><init>(I)V

    return-object v2

    :pswitch_18
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v12, LsS1;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget v3, Lzz;->h:I

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_2a

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_29

    sget-wide v6, Lzz;->g:J

    new-instance v2, Lzz;

    invoke-direct {v2, v6, v7}, Lzz;-><init>(J)V

    goto :goto_1a

    :cond_29
    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v2}, LyB2;->e(I)J

    move-result-wide v6

    new-instance v2, Lzz;

    invoke-direct {v2, v6, v7}, Lzz;-><init>(J)V

    goto :goto_1a

    :cond_2a
    move-object v2, v9

    :goto_1a
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v13, v2, Lzz;->a:J

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v4, LPL1;->z:LOL1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v2, :cond_2b

    iget-object v3, v4, LOL1;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsd1;

    goto :goto_1b

    :cond_2b
    move-object v2, v9

    :goto_1b
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v2, v2, Lsd1;->a:J

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2c

    move-object v9, v1

    check-cast v9, Ljava/lang/Float;

    :cond_2c
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v17

    move-wide v15, v2

    invoke-direct/range {v12 .. v17}, LsS1;-><init>(JJF)V

    return-object v12

    :pswitch_19
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2d

    check-cast v2, Ljava/lang/Integer;

    goto :goto_1c

    :cond_2d
    move-object v2, v9

    :goto_1c
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2e

    move-object v9, v1

    check-cast v9, Ljava/lang/Integer;

    :cond_2e
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-static {v2, v1}, Lbv2;->g(II)J

    move-result-wide v1

    new-instance v3, Lv92;

    invoke-direct {v3, v1, v2}, Lv92;-><init>(J)V

    return-object v3

    :pswitch_1a
    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    new-instance v2, LUm;

    invoke-direct {v2, v1}, LUm;-><init>(F)V

    return-object v2

    :pswitch_1b
    new-instance v2, Loc0;

    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {v2, v1}, Loc0;-><init>(I)V

    return-object v2

    :pswitch_1c
    invoke-static {v1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, LF82;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LM92;->b:[LN92;

    sget-object v4, LPL1;->x:LOL1;

    iget-object v4, v4, LOL1;->b:Lkotlin/jvm/functions/Function1;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v3, :cond_2f

    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LM92;

    goto :goto_1d

    :cond_2f
    move-object v3, v9

    :goto_1d
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v6, v3, LM92;->a:J

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-eqz v1, :cond_30

    invoke-interface {v4, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LM92;

    :cond_30
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v3, v9, LM92;->a:J

    invoke-direct {v2, v6, v7, v3, v4}, LF82;-><init>(JJ)V

    return-object v2

    :pswitch_1d
    const-string v2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    new-instance v2, LE82;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-direct {v2, v3, v1}, LE82;-><init>(FF)V

    return-object v2

    :pswitch_1e
    new-instance v2, Lv72;

    invoke-static {v1, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {v2, v1}, Lv72;-><init>(I)V

    return-object v2

    :pswitch_1f
    invoke-static {v1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LPL1;->b:LPH1;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_32

    :cond_31
    move-object v2, v9

    goto :goto_1e

    :cond_32
    if-eqz v2, :cond_31

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    :goto_1e
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_33

    move-object v9, v1

    check-cast v9, Ljava/lang/String;

    :cond_33
    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lwd;

    invoke-direct {v1, v2, v9}, Lwd;-><init>(Ljava/util/List;Ljava/lang/String;)V

    return-object v1

    :pswitch_20
    invoke-static {v1, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LPL1;->i:LPH1;

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_35

    :cond_34
    move-object v2, v9

    goto :goto_1f

    :cond_35
    if-eqz v2, :cond_34

    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPX1;

    :goto_1f
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_37

    :cond_36
    move-object v7, v9

    goto :goto_20

    :cond_37
    if-eqz v7, :cond_36

    invoke-interface {v3, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LPX1;

    :goto_20
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_39

    :cond_38
    move-object v5, v9

    goto :goto_21

    :cond_39
    if-eqz v5, :cond_38

    invoke-interface {v3, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LPX1;

    :goto_21
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3a

    goto :goto_22

    :cond_3a
    if-eqz v1, :cond_3b

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LPX1;

    :cond_3b
    :goto_22
    new-instance v1, Ll92;

    invoke-direct {v1, v2, v7, v5, v9}, Ll92;-><init>(LPX1;LPX1;LPX1;LPX1;)V

    :pswitch_21
    return-object v1

    :pswitch_22
    check-cast v1, Ljava/util/Map;

    new-instance v2, LrL1;

    invoke-direct {v2, v1}, LrL1;-><init>(Ljava/util/Map;)V

    return-object v2

    :pswitch_23
    check-cast v1, LV31;

    instance-of v2, v1, LZW1;

    if-eqz v2, :cond_3d

    check-cast v1, LZW1;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_3c

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v3, LB82;->d:LPH1;

    iget-object v3, v3, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    :cond_3c
    invoke-interface {v1}, LZW1;->c()LbX1;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LOl1;

    invoke-direct {v2, v9, v1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    return-object v2

    :cond_3d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Failed requirement."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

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
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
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
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
