.class public abstract LP8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:LD02;

.field public static final c:LYC;

.field public static final d:LD02;

.field public static final e:LD02;

.field public static final f:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQ4;->k:LQ4;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LP8;->a:LYC;

    sget-object v0, LQ4;->l:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LP8;->b:LD02;

    sget-object v0, Li3;->m:Li3;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LP8;->c:LYC;

    sget-object v0, LQ4;->m:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LP8;->d:LD02;

    sget-object v0, LQ4;->n:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LP8;->e:LD02;

    sget-object v0, LQ4;->o:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LP8;->f:LD02;

    return-void
.end method

.method public static final a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, LfC;

    const v4, -0x1f032317

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    invoke-virtual {v3, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v2

    invoke-virtual {v3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/16 v6, 0x20

    goto :goto_1

    :cond_1
    const/16 v6, 0x10

    :goto_1
    or-int/2addr v4, v6

    and-int/lit8 v6, v4, 0x13

    const/16 v7, 0x12

    const/4 v9, 0x1

    if-eq v6, v7, :cond_2

    move v6, v9

    goto :goto_2

    :cond_2
    const/4 v6, 0x0

    :goto_2
    and-int/2addr v4, v9

    invoke-virtual {v3, v4, v6}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v7, LWB;->a:LZ81;

    if-ne v6, v7, :cond_3

    new-instance v6, Lob;

    invoke-direct {v6, v4}, Lob;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v6, Lob;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v10

    if-eqz v10, :cond_16

    iget-object v11, v10, Lm8;->b:LHL1;

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v7, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v12

    const-string v13, "null cannot be cast to non-null type android.view.View"

    invoke-static {v12, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Landroid/view/View;

    const v13, 0x7f0a0120

    invoke-virtual {v12, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v14, v13, Ljava/lang/String;

    const/4 v15, 0x0

    if-eqz v14, :cond_4

    check-cast v13, Ljava/lang/String;

    goto :goto_3

    :cond_4
    move-object v13, v15

    :goto_3
    if-nez v13, :cond_5

    invoke-virtual {v12}, Landroid/view/View;->getId()I

    move-result v12

    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v13

    :cond_5
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-class v14, LtL1;

    invoke-virtual {v14}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v14, 0x3a

    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v11}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v13

    invoke-virtual {v13, v12}, LEL1;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v14

    if-eqz v14, :cond_6

    new-instance v15, Ljava/util/LinkedHashMap;

    invoke-direct {v15}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v14}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v16

    check-cast v16, Ljava/lang/Iterable;

    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_4
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_6

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v8, v17

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v14, v8}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v5

    const-string v9, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>"

    invoke-static {v5, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v15, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v9, 0x1

    goto :goto_4

    :cond_6
    sget-object v5, LqL;->q:LqL;

    sget-object v8, LvL1;->a:LD02;

    new-instance v8, LuL1;

    invoke-direct {v8, v15, v5}, LuL1;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    :try_start_0
    new-instance v5, LYA;

    const/4 v9, 0x1

    invoke-direct {v5, v8, v9}, LYA;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v13, v12, v5}, LEL1;->c(Ljava/lang/String;LDL1;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v5, 0x1

    goto :goto_5

    :catch_0
    const/4 v5, 0x0

    :goto_5
    new-instance v9, LSU;

    new-instance v14, LTU;

    invoke-direct {v14, v5, v13, v12}, LTU;-><init>(ZLEL1;Ljava/lang/String;)V

    invoke-direct {v9, v8, v14}, LSU;-><init>(LuL1;LTU;)V

    invoke-virtual {v3, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v12, v9

    :cond_7
    check-cast v12, LSU;

    invoke-virtual {v3, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v5, :cond_8

    if-ne v8, v7, :cond_9

    :cond_8
    new-instance v8, Lt7;

    const/4 v5, 0x5

    invoke-direct {v8, v12, v5}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v3, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v8, Lkotlin/jvm/functions/Function1;

    sget-object v5, LTi2;->a:LTi2;

    invoke-static {v5, v8, v3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_b

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1f

    if-lt v5, v8, :cond_a

    const-class v5, Landroid/os/Vibrator;

    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/os/Vibrator;

    const/4 v8, 0x7

    const/4 v9, 0x2

    const/4 v13, 0x1

    filled-new-array {v13, v8, v9}, [I

    move-result-object v8

    invoke-static {v5, v8}, LS2;->v(Landroid/os/Vibrator;[I)Z

    move-result v5

    if-eqz v5, :cond_a

    new-instance v5, LpO;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v8

    const/4 v9, 0x0

    invoke-direct {v5, v8, v9}, LpO;-><init>(Landroid/view/View;I)V

    goto :goto_6

    :cond_a
    new-instance v5, LS81;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    :goto_6
    invoke-virtual {v3, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, Luj0;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v8

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v7, :cond_c

    new-instance v9, LWr0;

    invoke-direct {v9}, LWr0;-><init>()V

    invoke-virtual {v3, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v9, LWr0;

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v7, :cond_e

    new-instance v13, Landroid/content/res/Configuration;

    invoke-direct {v13}, Landroid/content/res/Configuration;-><init>()V

    if-eqz v8, :cond_d

    invoke-virtual {v13, v8}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V

    :cond_d
    invoke-virtual {v3, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    check-cast v13, Landroid/content/res/Configuration;

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v7, :cond_f

    new-instance v8, LN8;

    invoke-direct {v8, v13, v9}, LN8;-><init>(Landroid/content/res/Configuration;LWr0;)V

    invoke-virtual {v3, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v8, LN8;

    invoke-virtual {v3, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v13

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_10

    if-ne v14, v7, :cond_11

    :cond_10
    new-instance v14, Le3;

    const/4 v13, 0x1

    invoke-direct {v14, v13, v4, v8}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v14, Lkotlin/jvm/functions/Function1;

    invoke-static {v9, v14, v3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v7, :cond_12

    new-instance v8, LUH1;

    invoke-direct {v8}, LUH1;-><init>()V

    invoke-virtual {v3, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_12
    check-cast v8, LUH1;

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v7, :cond_13

    new-instance v13, LO8;

    invoke-direct {v13, v8}, LO8;-><init>(LUH1;)V

    invoke-virtual {v3, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    check-cast v13, LO8;

    invoke-virtual {v3, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v14

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v14, :cond_14

    if-ne v15, v7, :cond_15

    :cond_14
    new-instance v15, Le3;

    const/4 v7, 0x2

    invoke-direct {v15, v7, v4, v13}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v15}, LfC;->j0(Ljava/lang/Object;)V

    :cond_15
    check-cast v15, Lkotlin/jvm/functions/Function1;

    invoke-static {v8, v15, v3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    sget-object v7, LTC;->v:LYC;

    invoke-virtual {v3, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getScrollCaptureInProgress$ui()Z

    move-result v14

    or-int/2addr v13, v14

    sget-object v14, LP8;->a:LYC;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v15

    invoke-virtual {v14, v15}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v18

    sget-object v14, LP8;->b:LD02;

    invoke-virtual {v14, v4}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v19

    sget-object v4, LAQ0;->a:Ldv1;

    iget-object v10, v10, Lm8;->a:LXN0;

    invoke-virtual {v4, v10}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v20

    sget-object v4, LDQ0;->a:Ldv1;

    invoke-virtual {v4, v11}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v21

    sget-object v4, LvL1;->a:LD02;

    invoke-virtual {v4, v12}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v22

    sget-object v4, LP8;->f:LD02;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v10

    invoke-virtual {v4, v10}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v23

    sget-object v4, LP8;->d:LD02;

    invoke-virtual {v4, v9}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v24

    sget-object v4, LP8;->e:LD02;

    invoke-virtual {v4, v8}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v25

    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v7, v4}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v26

    sget-object v4, LTC;->l:LD02;

    invoke-virtual {v4, v5}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v27

    filled-new-array/range {v18 .. v27}, [Lfv1;

    move-result-object v4

    new-instance v5, Ld3;

    const/4 v13, 0x1

    invoke-direct {v5, v0, v6, v1, v13}, Ld3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v6, 0x3f2ad1a9

    invoke-static {v6, v5, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const/16 v6, 0x38

    invoke-static {v4, v5, v3, v6}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_7

    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Called when the ViewTreeOwnersAvailability is not yet in Available state"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_17
    invoke-virtual {v3}, LfC;->R()V

    :goto_7
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v3

    if-eqz v3, :cond_18

    new-instance v4, Lb7;

    const/4 v13, 0x1

    invoke-direct {v4, v0, v1, v2, v13}, Lb7;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    iput-object v4, v3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_18
    return-void
.end method

.method public static final b(Ljava/lang/String;)V
    .locals 3

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "CompositionLocal "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " not present"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
