.class public abstract LaL;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ltk1;

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0x8

    int-to-float v0, v0

    const/4 v1, 0x6

    int-to-float v1, v1

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v2, v2, v1, v0, v3}, LH02;->d(FFFFI)Ltk1;

    move-result-object v1

    sput-object v1, LaL;->a:Ltk1;

    sput v0, LaL;->b:F

    const/16 v0, 0xc

    int-to-float v0, v0

    sput v0, LaL;->c:F

    return-void
.end method

.method public static final a(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;LAS1;FLTK;LCT;LwB;LXB;I)V
    .locals 16

    move-object/from16 v4, p9

    check-cast v4, LfC;

    const v0, -0x22d35dc

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    move-object/from16 v6, p0

    invoke-virtual {v4, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p10, v0

    const v1, 0xcb2180

    or-int/2addr v0, v1

    const v1, 0x2492493

    and-int/2addr v1, v0

    const v2, 0x2492492

    if-ne v1, v2, :cond_2

    invoke-virtual {v4}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, LfC;->R()V

    move-object/from16 v8, p2

    move-object/from16 v10, p4

    move/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    goto/16 :goto_4

    :cond_2
    :goto_1
    invoke-virtual {v4}, LfC;->T()V

    and-int/lit8 v1, p10, 0x1

    const v2, -0x38e001

    if-eqz v1, :cond_4

    invoke-virtual {v4}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v4}, LfC;->R()V

    and-int/2addr v0, v2

    move-object/from16 v7, p2

    move-object/from16 v9, p4

    move/from16 v11, p5

    move-object/from16 v10, p6

    move-object/from16 v2, p7

    goto :goto_3

    :cond_4
    :goto_2
    sget-object v1, LXK;->a:LXK;

    sget v1, LOL;->i:I

    invoke-static {v4, v1}, LgT1;->a(LXB;I)LAS1;

    move-result-object v1

    sget v3, LXK;->c:F

    sget-object v5, LXK;->a:LXK;

    invoke-static {v4}, LXK;->c(LXB;)LTK;

    move-result-object v5

    and-int/2addr v0, v2

    new-instance v2, LCT;

    const/4 v7, 0x3

    invoke-direct {v2, v7}, LCT;-><init>(I)V

    sget-object v7, Le11;->a:Le11;

    move-object v9, v1

    move v11, v3

    move-object v10, v5

    :goto_3
    invoke-virtual {v4}, LfC;->q()V

    invoke-static {v7}, Landroidx/compose/foundation/layout/b;->s(Lh11;)Lh11;

    move-result-object v1

    new-instance v8, LYK;

    move-object/from16 v14, p1

    move-object/from16 v13, p3

    move-object/from16 v12, p8

    invoke-direct/range {v8 .. v14}, LYK;-><init>(LAS1;LTK;FLwB;Lkotlin/jvm/functions/Function2;LwB;)V

    const v3, -0xa22256

    invoke-static {v3, v8, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v5, v0, 0xd80

    move-object v0, v6

    invoke-static/range {v0 .. v5}, Ld7;->d(Lte0;Lh11;LCT;LwB;LXB;I)V

    move-object v13, v2

    move-object v8, v7

    move-object v12, v10

    move-object v10, v9

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v5, LZK;

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v9, p3

    move-object/from16 v14, p8

    move/from16 v15, p10

    invoke-direct/range {v5 .. v15}, LZK;-><init>(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;LAS1;FLTK;LCT;LwB;I)V

    iput-object v5, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method
