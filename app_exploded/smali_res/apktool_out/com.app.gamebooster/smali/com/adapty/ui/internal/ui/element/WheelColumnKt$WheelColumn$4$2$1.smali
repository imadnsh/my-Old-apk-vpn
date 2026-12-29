.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->invoke(LqM0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LIe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$dirty1:I

.field final synthetic $backgroundColor:Lzz;

.field final synthetic $fontFamily:LIb0;

.field final synthetic $fontSize:J

.field final synthetic $halfVisible:I

.field final synthetic $itemHeightDp:F

.field final synthetic $itemHeightPx:F

.field final synthetic $labels:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;

.field final synthetic $selectedTextColor:J

.field final synthetic $textColor:J

.field final synthetic $textDecoration:Lv72;


# direct methods
.method public constructor <init>(LxM0;FIFLjava/util/List;Lzz;JJJLIb0;Lv72;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LxM0;",
            "FIF",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lzz;",
            "JJJ",
            "LIb0;",
            "Lv72;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$listState:LxM0;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$itemHeightPx:F

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$halfVisible:I

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$itemHeightDp:F

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$labels:Ljava/util/List;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$backgroundColor:Lzz;

    iput-wide p7, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$selectedTextColor:J

    iput-wide p9, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$textColor:J

    iput-wide p11, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$fontSize:J

    iput-object p13, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$fontFamily:LIb0;

    iput-object p14, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$textDecoration:Lv72;

    iput p15, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$$dirty1:I

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LOK0;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->invoke(LOK0;ILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LOK0;ILXB;I)V
    .locals 36

    move-object/from16 v0, p0

    move/from16 v1, p2

    const-string v2, "$this$items"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p4, 0x70

    if-nez v2, :cond_1

    move-object/from16 v2, p3

    check-cast v2, LfC;

    invoke-virtual {v2, v1}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_0

    const/16 v2, 0x20

    goto :goto_0

    :cond_0
    const/16 v2, 0x10

    :goto_0
    or-int v2, p4, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p4

    :goto_1
    and-int/lit16 v2, v2, 0x2d1

    const/16 v3, 0x90

    if-ne v2, v3, :cond_3

    .line 2
    move-object/from16 v2, p3

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    return-void

    .line 4
    :cond_3
    :goto_2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$listState:LxM0;

    .line 5
    iget-object v2, v2, LxM0;->e:LzK0;

    .line 6
    iget-object v2, v2, LzK0;->b:LLl1;

    .line 7
    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    int-to-float v2, v2

    .line 8
    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$listState:LxM0;

    .line 9
    iget-object v3, v3, LxM0;->e:LzK0;

    .line 10
    iget-object v3, v3, LzK0;->c:LLl1;

    .line 11
    invoke-virtual {v3}, LLl1;->h()I

    move-result v3

    int-to-float v3, v3

    .line 12
    iget v4, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$itemHeightPx:F

    div-float/2addr v3, v4

    add-float/2addr v3, v2

    int-to-float v2, v1

    sub-float/2addr v2, v3

    .line 13
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v3

    .line 14
    iget v4, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$halfVisible:I

    const/4 v5, 0x1

    if-ge v4, v5, :cond_4

    move v4, v5

    :cond_4
    int-to-float v4, v4

    div-float v4, v3, v4

    const/high16 v6, 0x42480000    # 50.0f

    float-to-double v7, v6

    .line 15
    invoke-static {v7, v8}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v7

    double-to-float v7, v7

    neg-float v8, v2

    .line 16
    iget v9, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$halfVisible:I

    if-ge v9, v5, :cond_5

    move v9, v5

    :cond_5
    int-to-float v9, v9

    div-float/2addr v8, v9

    mul-float/2addr v8, v6

    const/high16 v9, -0x3d600000    # -80.0f

    const/high16 v10, 0x42a00000    # 80.0f

    .line 17
    invoke-static {v8, v9, v10}, Lfk0;->q(FFF)F

    move-result v8

    float-to-double v9, v8

    .line 18
    invoke-static {v9, v10}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v9

    .line 19
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    move-result-wide v9

    double-to-float v9, v9

    .line 20
    iget v10, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$halfVisible:I

    if-ge v10, v5, :cond_6

    move v10, v5

    :cond_6
    int-to-float v10, v10

    div-float v10, v2, v10

    mul-float/2addr v10, v6

    const/high16 v6, -0x3d560000    # -85.0f

    const/high16 v11, 0x42aa0000    # 85.0f

    .line 21
    invoke-static {v10, v6, v11}, Lfk0;->q(FFF)F

    move-result v6

    float-to-double v10, v6

    .line 22
    invoke-static {v10, v11}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v10

    .line 23
    iget v6, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$halfVisible:I

    int-to-float v6, v6

    div-float/2addr v6, v7

    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    double-to-float v7, v10

    mul-float/2addr v6, v7

    iget v7, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$itemHeightPx:F

    mul-float/2addr v6, v7

    mul-float/2addr v2, v7

    sub-float/2addr v6, v2

    const v2, 0x3eb33333    # 0.35f

    const/high16 v7, 0x3f800000    # 1.0f

    .line 24
    invoke-static {v7, v2, v4}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->access$lerpFloat(FFF)F

    move-result v2

    const/4 v4, 0x0

    invoke-static {v2, v4, v7}, Lfk0;->q(FFF)F

    move-result v2

    const/high16 v4, 0x3f000000    # 0.5f

    cmpg-float v3, v3, v4

    if-gez v3, :cond_7

    move v3, v5

    goto :goto_3

    :cond_7
    const/4 v3, 0x0

    .line 25
    :goto_3
    iget v10, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$itemHeightDp:F

    sget-object v11, Le11;->a:Le11;

    invoke-static {v11, v10}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v10

    .line 26
    invoke-static {v10, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v7

    .line 27
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    filled-new-array {v10, v12, v13, v14}, [Ljava/lang/Object;

    move-result-object v10

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_4
    const/4 v14, 0x4

    if-ge v12, v14, :cond_8

    .line 28
    aget-object v14, v10, v12

    move-object/from16 v15, p3

    check-cast v15, LfC;

    invoke-virtual {v15, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_4

    .line 29
    :cond_8
    move-object/from16 v10, p3

    check-cast v10, LfC;

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v13, :cond_9

    .line 30
    sget-object v13, LWB;->a:LZ81;

    if-ne v12, v13, :cond_a

    .line 31
    :cond_9
    new-instance v12, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;

    invoke-direct {v12, v8, v6, v9, v2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1$1$1;-><init>(FFFF)V

    .line 32
    invoke-virtual {v10, v12}, LfC;->j0(Ljava/lang/Object;)V

    .line 33
    :cond_a
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 34
    invoke-static {v7, v12}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    .line 35
    sget-object v6, LyV0;->f:LDn;

    .line 36
    iget-object v7, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$labels:Ljava/util/List;

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$backgroundColor:Lzz;

    iget-wide v12, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$selectedTextColor:J

    iget-wide v14, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$textColor:J

    iget-wide v4, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$fontSize:J

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$fontFamily:LIb0;

    move/from16 v16, v3

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$textDecoration:Lv72;

    move-object/from16 v23, v3

    iget v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;->$$dirty1:I

    const/4 v0, 0x0

    .line 37
    invoke-static {v0, v6}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    move-wide/from16 v18, v4

    move v5, v3

    .line 38
    iget-wide v3, v10, LfC;->T:J

    .line 39
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 40
    invoke-virtual {v10}, LfC;->l()Lsn1;

    move-result-object v4

    .line 41
    invoke-static {v10, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    .line 42
    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object v6, LTB;->b:LQC;

    .line 44
    invoke-virtual {v10}, LfC;->c0()V

    move/from16 p3, v5

    .line 45
    iget-boolean v5, v10, LfC;->S:Z

    if-eqz v5, :cond_b

    .line 46
    invoke-virtual {v10, v6}, LfC;->k(Lte0;)V

    goto :goto_5

    .line 47
    :cond_b
    invoke-virtual {v10}, LfC;->m0()V

    .line 48
    :goto_5
    sget-object v5, LTB;->f:LAb;

    .line 49
    invoke-static {v10, v0, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 50
    sget-object v0, LTB;->e:LAb;

    .line 51
    invoke-static {v10, v4, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 52
    sget-object v0, LTB;->g:LAb;

    .line 53
    iget-boolean v4, v10, LfC;->S:Z

    if-nez v4, :cond_c

    .line 54
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    .line 55
    :cond_c
    invoke-static {v3, v10, v3, v0}, LLz;->s(ILfC;ILAb;)V

    .line 56
    :cond_d
    sget-object v0, LTB;->d:LAb;

    .line 57
    invoke-static {v10, v2, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 58
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v8, :cond_e

    .line 59
    iget-wide v1, v8, Lzz;->a:J

    .line 60
    sget-object v3, LeM;->d:Lcl0;

    invoke-static {v11, v1, v2, v3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v11

    :cond_e
    if-eqz v16, :cond_f

    move-wide/from16 v16, v12

    goto :goto_6

    :cond_f
    move-wide/from16 v16, v14

    .line 61
    :goto_6
    new-instance v1, LJ62;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, LJ62;-><init>(I)V

    shr-int/lit8 v2, p3, 0x3

    and-int/lit16 v2, v2, 0x1c00

    shl-int/lit8 v3, p3, 0x9

    const/high16 v4, 0x380000

    and-int/2addr v3, v4

    or-int/2addr v2, v3

    shl-int/lit8 v3, p3, 0x18

    const/high16 v4, 0xe000000

    and-int/2addr v3, v4

    or-int v33, v2, v3

    const/16 v34, 0x0

    const v35, 0x1fcb0

    const-wide/16 v21, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object v14, v0

    move-object/from16 v24, v1

    move-object/from16 v20, v9

    move-object/from16 v32, v10

    move-object v15, v11

    .line 62
    invoke-static/range {v14 .. v35}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v0, v32

    const/4 v1, 0x1

    .line 63
    invoke-virtual {v0, v1}, LfC;->p(Z)V

    return-void
.end method
