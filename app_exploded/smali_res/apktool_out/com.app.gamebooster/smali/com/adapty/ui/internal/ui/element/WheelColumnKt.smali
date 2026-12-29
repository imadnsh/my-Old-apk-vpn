.class public final Lcom/adapty/ui/internal/ui/element/WheelColumnKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u00bd\u0001\u0010\u001e\u001a\u00020\u00062\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001aH\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\'\u0010\"\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u000c2\u0006\u0010!\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u0017\u0010\'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0003\u00a2\u0006\u0004\u0008\'\u0010(\"\u0014\u0010)\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008)\u0010*\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006+"
    }
    d2 = {
        "",
        "",
        "labels",
        "",
        "selectedIndex",
        "Lkotlin/Function1;",
        "LTi2;",
        "onSelectedIndexChange",
        "Lh11;",
        "modifier",
        "",
        "enabled",
        "",
        "itemHeightDp",
        "visibleItems",
        "Lzz;",
        "textColor",
        "selectedTextColor",
        "backgroundColor",
        "Lv72;",
        "textDecoration",
        "indicatorColor",
        "LAS1;",
        "indicatorShape",
        "LIb0;",
        "fontFamily",
        "LM92;",
        "fontSize",
        "WheelColumn-VED5Zb4",
        "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V",
        "WheelColumn",
        "start",
        "stop",
        "fraction",
        "lerpFloat",
        "(FFF)F",
        "LxM0;",
        "listState",
        "La90;",
        "rememberPickerFlingBehavior",
        "(LxM0;LXB;I)La90;",
        "PickerMaxFlingVelocity",
        "F",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final PickerMaxFlingVelocity:F = 30000.0f


# direct methods
.method public static final WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "ZFIJJ",
            "Lzz;",
            "Lv72;",
            "J",
            "LAS1;",
            "LIb0;",
            "J",
            "LXB;",
            "III)V"
        }
    .end annotation

    move-object/from16 v3, p2

    move/from16 v0, p22

    const-string v1, "labels"

    move-object/from16 v2, p0

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onSelectedIndexChange"

    invoke-static {v3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v1, p19

    check-cast v1, LfC;

    const v4, -0x613b1127

    invoke-virtual {v1, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v0, 0x8

    sget-object v5, Le11;->a:Le11;

    if-eqz v4, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    move-object/from16 v4, p3

    :goto_0
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_1

    const/4 v6, 0x1

    goto :goto_1

    :cond_1
    move/from16 v6, p4

    :goto_1
    and-int/lit8 v8, v0, 0x20

    if-eqz v8, :cond_2

    const/high16 v8, 0x42200000    # 40.0f

    goto :goto_2

    :cond_2
    move/from16 v8, p5

    :goto_2
    and-int/lit8 v9, v0, 0x40

    if-eqz v9, :cond_3

    const/4 v9, 0x5

    goto :goto_3

    :cond_3
    move/from16 v9, p6

    :goto_3
    and-int/lit16 v11, v0, 0x80

    if-eqz v11, :cond_4

    sget-object v11, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getTextColor-0d7_KjU()J

    move-result-wide v11

    goto :goto_4

    :cond_4
    move-wide/from16 v11, p7

    :goto_4
    and-int/lit16 v13, v0, 0x100

    if-eqz v13, :cond_5

    sget-object v13, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getSelectedTextColor-0d7_KjU()J

    move-result-wide v13

    goto :goto_5

    :cond_5
    move-wide/from16 v13, p9

    :goto_5
    and-int/lit16 v15, v0, 0x200

    if-eqz v15, :cond_6

    const/4 v15, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v15, p11

    :goto_6
    and-int/lit16 v10, v0, 0x400

    if-eqz v10, :cond_7

    const/4 v10, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v10, p12

    :goto_7
    and-int/lit16 v7, v0, 0x800

    if-eqz v7, :cond_8

    sget-object v7, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->getIndicatorColor-0d7_KjU()J

    move-result-wide v16

    goto :goto_8

    :cond_8
    move-wide/from16 v16, p13

    :goto_8
    and-int/lit16 v7, v0, 0x1000

    if-eqz v7, :cond_9

    const/high16 v7, 0x41000000    # 8.0f

    invoke-static {v7}, LTJ1;->a(F)LSJ1;

    move-result-object v7

    move/from16 v2, p21

    and-int/lit16 v3, v2, -0x381

    goto :goto_9

    :cond_9
    move/from16 v2, p21

    move-object/from16 v7, p15

    move v3, v2

    :goto_9
    and-int/lit16 v2, v0, 0x2000

    if-eqz v2, :cond_a

    const/4 v2, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v2, p16

    :goto_a
    move-object/from16 p16, v2

    and-int/lit16 v2, v0, 0x4000

    if-eqz v2, :cond_b

    const/high16 v2, 0x41800000    # 16.0f

    move/from16 p5, v3

    move-object/from16 v18, v4

    const-wide v3, 0x100000000L

    invoke-static {v2, v3, v4}, LyB2;->Q(FJ)J

    move-result-wide v2

    goto :goto_b

    :cond_b
    move/from16 p5, v3

    move-object/from16 v18, v4

    move-wide/from16 v2, p17

    :goto_b
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v1

    if-nez v1, :cond_c

    goto/16 :goto_13

    :cond_c
    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;

    move/from16 v20, p20

    move/from16 v21, p21

    move/from16 v22, p22

    move-object/from16 v23, v1

    move v5, v6

    move v6, v8

    move-object/from16 v4, v18

    move-object/from16 v1, p0

    move-wide/from16 v18, v2

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-wide/from16 v30, v16

    move-object/from16 v17, p16

    move-object/from16 v16, v7

    move v7, v9

    move-wide v8, v11

    move-object v12, v15

    move-wide/from16 v32, v13

    move-object v13, v10

    move-wide/from16 v10, v32

    move-wide/from16 v14, v30

    invoke-direct/range {v0 .. v22}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;-><init>(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JIII)V

    move-object v1, v0

    move-object/from16 v0, v23

    iput-object v1, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_d
    move v0, v6

    move v6, v8

    move-object/from16 v4, v18

    move-wide/from16 v18, v2

    move-object v2, v7

    move v7, v9

    move-wide v8, v11

    move-object v12, v15

    move-object/from16 v3, p2

    move-wide/from16 v30, v16

    move-object/from16 v17, p16

    move-wide/from16 v32, v13

    move-object v13, v10

    move-wide/from16 v10, v32

    move-wide/from16 v14, v30

    rem-int/lit8 v16, v7, 0x2

    if-nez v16, :cond_e

    add-int/lit8 v16, v7, 0x1

    move/from16 v20, v16

    move/from16 v16, v0

    move/from16 v0, v20

    move/from16 v20, v7

    :goto_c
    const/4 v7, 0x1

    goto :goto_d

    :cond_e
    move/from16 v16, v0

    move v0, v7

    move/from16 v20, v0

    goto :goto_c

    :goto_d
    if-ge v0, v7, :cond_f

    const/4 v0, 0x1

    :cond_f
    div-int/lit8 v7, v0, 0x2

    move-wide/from16 p12, v8

    invoke-static/range {p0 .. p0}, LUv2;->H(Ljava/util/List;)I

    move-result v8

    const/4 v9, 0x0

    move-wide/from16 p10, v10

    move/from16 v10, p1

    invoke-static {v10, v9, v8}, Lfk0;->r(III)I

    move-result v8

    const/4 v11, 0x2

    invoke-static {v8, v1, v11}, LyM0;->a(ILXB;I)LxM0;

    move-result-object v11

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v10, LWB;->a:LZ81;

    if-ne v9, v10, :cond_10

    invoke-static {v1}, LGz0;->H(LXB;)LSG;

    move-result-object v9

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v9, LSG;

    int-to-float v0, v0

    mul-float/2addr v0, v6

    move-object/from16 p9, v12

    sget-object v12, LTC;->h:LD02;

    invoke-virtual {v1, v12}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LcR;

    invoke-interface {v12, v6}, LcR;->f0(F)F

    move-result v12

    move-object/from16 p17, v13

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    invoke-virtual {v1, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v21

    invoke-virtual {v1, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int v13, v21, v13

    move/from16 p7, v13

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez p7, :cond_11

    if-ne v13, v10, :cond_12

    :cond_11
    new-instance v13, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;

    invoke-direct {v13, v12, v11}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$centeredIndex$2$1;-><init>(FLxM0;)V

    invoke-static {v13}, Lje0;->t(Lte0;)LrR;

    move-result-object v13

    invoke-virtual {v1, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v13, Ld02;

    move/from16 p7, v12

    invoke-static {v3, v1}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v12

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v3, v1}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v3

    invoke-static/range {p0 .. p0}, LUv2;->H(Ljava/util/List;)I

    move-result v21

    move-object/from16 v28, v5

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v1}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v5

    filled-new-array {v13, v11, v5, v3, v12}, [Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v25, v3

    move-object/from16 v24, v5

    const/4 v3, 0x0

    const/16 v22, 0x0

    :goto_e
    const/4 v5, 0x5

    if-ge v3, v5, :cond_13

    aget-object v5, v21, v3

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    or-int v22, v22, v5

    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_13
    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v22, :cond_15

    if-ne v3, v10, :cond_14

    goto :goto_f

    :cond_14
    move-object v5, v11

    move-object/from16 v11, v24

    goto :goto_10

    :cond_15
    :goto_f
    new-instance v21, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$2$1;

    const/16 v27, 0x0

    move-object/from16 v22, v11

    move-object/from16 v26, v12

    move-object/from16 v23, v13

    invoke-direct/range {v21 .. v27}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$2$1;-><init>(LxM0;Ld02;Ld02;Ld02;Ld02;LyF;)V

    move-object/from16 v3, v21

    move-object/from16 v5, v22

    move-object/from16 v11, v24

    invoke-virtual {v1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :goto_10
    check-cast v3, Lkotlin/jvm/functions/Function2;

    invoke-static {v1, v5, v3}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v1, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v21

    invoke-virtual {v1, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v22

    or-int v21, v21, v22

    invoke-virtual {v1, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    or-int v12, v21, v12

    move/from16 p3, v12

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez p3, :cond_16

    if-ne v12, v10, :cond_17

    :cond_16
    new-instance v12, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;

    const/4 v10, 0x0

    invoke-direct {v12, v5, v8, v13, v10}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$3$1;-><init>(LxM0;ILd02;LyF;)V

    invoke-virtual {v1, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v12, Lkotlin/jvm/functions/Function2;

    invoke-static {v1, v3, v12}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0}, LR81;->t(Lh11;)Lh11;

    move-result-object v0

    sget-object v3, LyV0;->b:LDn;

    const/4 v8, 0x0

    invoke-static {v8, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    move-object/from16 p3, v9

    iget-wide v8, v1, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v1, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v10, LUB;->S8:LTB;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v1}, LfC;->c0()V

    iget-boolean v12, v1, LfC;->S:Z

    if-eqz v12, :cond_18

    invoke-virtual {v1, v10}, LfC;->k(Lte0;)V

    goto :goto_11

    :cond_18
    invoke-virtual {v1}, LfC;->m0()V

    :goto_11
    sget-object v10, LTB;->f:LAb;

    invoke-static {v1, v3, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v1, v9, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v9, v1, LfC;->S:Z

    if-nez v9, :cond_19

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1a

    :cond_19
    invoke-static {v8, v1, v8, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_1a
    sget-object v3, LTB;->d:LAb;

    invoke-static {v1, v0, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTA1;->b:LTA1;

    sget-object v3, LyV0;->f:LDn;

    invoke-virtual {v0, v3}, LTA1;->e(Lp7;)Lh11;

    move-result-object v0

    invoke-static {v0, v6}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0, v14, v15, v2}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    const/4 v8, 0x0

    invoke-static {v0, v1, v8}, Lbq;->a(Lh11;LXB;I)V

    invoke-static {v5, v1, v8}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->rememberPickerFlingBehavior(LxM0;LXB;I)La90;

    move-result-object v0

    int-to-float v3, v7

    mul-float v8, v6, v3

    const/4 v3, 0x1

    invoke-static {v8, v3}, LH02;->b(FI)Ltk1;

    move-result-object v8

    sget-object v3, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    if-nez v16, :cond_1b

    move-object/from16 v9, v28

    goto :goto_12

    :cond_1b
    new-instance v9, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;

    move-object/from16 v10, p3

    invoke-direct {v9, v5, v10, v11, v13}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;-><init>(LxM0;LSG;Ld02;Ld02;)V

    move-object/from16 v10, v28

    invoke-static {v10, v5, v9}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v9

    :goto_12
    invoke-interface {v3, v9}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    new-instance v9, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;

    move-object/from16 p4, p0

    move/from16 p18, p5

    move/from16 p6, p7

    move-object/from16 p5, v5

    move/from16 p8, v6

    move/from16 p7, v7

    move-object/from16 p3, v9

    move-object/from16 p16, v17

    move-wide/from16 p14, v18

    invoke-direct/range {p3 .. p18}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;-><init>(Ljava/util/List;LxM0;FIFLzz;JJJLIb0;Lv72;I)V

    move-object/from16 v21, p3

    move-object/from16 v12, p9

    move-wide/from16 v10, p10

    move-object/from16 v13, p17

    move-object v7, v8

    move-wide/from16 v8, p12

    shl-int/lit8 v22, p20, 0x9

    const/high16 v23, 0x1c00000

    and-int v22, v22, v23

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 p8, v0

    move-object/from16 p12, v1

    move-object/from16 p3, v3

    move-object/from16 p4, v5

    move-object/from16 p5, v7

    move/from16 p9, v16

    move-object/from16 p11, v21

    move/from16 p13, v22

    move-object/from16 p6, v23

    move-object/from16 p7, v24

    move-object/from16 p10, v25

    invoke-static/range {p3 .. p13}, LGz0;->k(Lh11;LxM0;Ltk1;LKh;Ll7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V

    move/from16 v5, p9

    move-object/from16 v0, p12

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LfC;->p(Z)V

    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-nez v0, :cond_1c

    :goto_13
    return-void

    :cond_1c
    move-object v1, v0

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$5;

    move-object/from16 v3, p2

    move/from16 v21, p21

    move/from16 v22, p22

    move-object/from16 v29, v1

    move-object/from16 v16, v2

    move/from16 v7, v20

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v20, p20

    invoke-direct/range {v0 .. v22}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$5;-><init>(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JIII)V

    move-object/from16 v1, v29

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private static final WheelColumn_VED5Zb4$lambda$3(Ld02;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")I"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method

.method public static final synthetic access$WheelColumn_VED5Zb4$lambda$3(Ld02;)I
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn_VED5Zb4$lambda$3(Ld02;)I

    move-result p0

    return p0
.end method

.method public static final synthetic access$lerpFloat(FFF)F
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->lerpFloat(FFF)F

    move-result p0

    return p0
.end method

.method private static final lerpFloat(FFF)F
    .locals 0

    invoke-static {p1, p0, p2, p0}, LLz;->c(FFFF)F

    move-result p0

    return p0
.end method

.method private static final rememberPickerFlingBehavior(LxM0;LXB;I)La90;
    .locals 5

    check-cast p1, LfC;

    const v0, 0x47dbe79c

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    sget-object v0, LwN;->l:LwN;

    and-int/lit8 v1, p2, 0xe

    xor-int/lit8 v1, v1, 0x6

    const/4 v2, 0x0

    const/4 v3, 0x4

    if-le v1, v3, :cond_0

    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    and-int/lit8 p2, p2, 0x6

    if-ne p2, v3, :cond_2

    :cond_1
    const/4 p2, 0x1

    goto :goto_0

    :cond_2
    move p2, v2

    :goto_0
    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v3, LWB;->a:LZ81;

    if-nez p2, :cond_3

    if-ne v1, v3, :cond_4

    :cond_3
    new-instance v1, LsM0;

    invoke-direct {v1, p0, v0}, LsM0;-><init>(LxM0;LMW1;)V

    invoke-virtual {p1, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, LLW1;

    sget p0, LKW1;->a:F

    sget-object p0, LTC;->h:LD02;

    invoke-virtual {p1, p0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LcR;

    invoke-static {p1}, LDY1;->a(LXB;)LkM;

    move-result-object p2

    invoke-virtual {p1, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    or-int/2addr p0, v0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p0, :cond_5

    if-ne v0, v3, :cond_6

    :cond_5
    const/high16 p0, 0x43c80000    # 400.0f

    const/4 v0, 0x5

    const/4 v4, 0x0

    invoke-static {p0, v0, v4}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    new-instance v0, LGW1;

    invoke-direct {v0, v1, p2, p0}, LGW1;-><init>(LLW1;LkM;LMY1;)V

    invoke-virtual {p1, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v0, LGW1;

    invoke-virtual {p1, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p0, :cond_7

    if-ne p2, v3, :cond_8

    :cond_7
    new-instance p2, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;

    invoke-direct {p2, v0}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;-><init>(La90;)V

    invoke-virtual {p1, p2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast p2, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$rememberPickerFlingBehavior$1$1;

    invoke-virtual {p1, v2}, LfC;->p(Z)V

    return-object p2
.end method
