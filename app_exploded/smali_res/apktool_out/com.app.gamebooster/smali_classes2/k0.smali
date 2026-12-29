.class public final synthetic Lk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LfZ;Lgz2;)V
    .locals 0

    .line 1
    const/16 p2, 0x10

    iput p2, p0, Lk0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lk0;->a:I

    iput-object p1, p0, Lk0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 42

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget v2, v1, Lk0;->a:I

    packed-switch v2, :pswitch_data_0

    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/data/model/AdObject;

    check-cast v0, Lcom/unity3d/ads/adplayer/AdPlayer;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/domain/LoadAdViewer;->a(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AdPlayer;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;->a(Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LtL1;

    if-eqz v2, :cond_0

    invoke-interface {v2, v0}, LtL1;->c(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LxM0;

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    neg-float v0, v0

    const/4 v3, 0x0

    cmpg-float v4, v0, v3

    if-gez v4, :cond_1

    invoke-virtual {v2}, LxM0;->d()Z

    move-result v4

    if-eqz v4, :cond_2

    :cond_1
    cmpl-float v4, v0, v3

    if-lez v4, :cond_3

    invoke-virtual {v2}, LxM0;->c()Z

    move-result v4

    if-nez v4, :cond_3

    :cond_2
    move v0, v3

    goto/16 :goto_4

    :cond_3
    iget v4, v2, LxM0;->h:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const/high16 v5, 0x3f000000    # 0.5f

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_4

    goto :goto_1

    :cond_4
    const-string v4, "entered drag with non-zero pending scroll"

    invoke-static {v4}, Lvw0;->c(Ljava/lang/String;)V

    :goto_1
    const/4 v4, 0x1

    iput-boolean v4, v2, LxM0;->d:Z

    iget v6, v2, LxM0;->h:F

    add-float/2addr v6, v0

    iput v6, v2, LxM0;->h:F

    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    move-result v6

    cmpl-float v6, v6, v5

    if-lez v6, :cond_9

    iget v6, v2, LxM0;->h:F

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v7

    iget-object v8, v2, LxM0;->f:LOl1;

    invoke-virtual {v8}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LoM0;

    iget-boolean v9, v2, LxM0;->b:Z

    xor-int/2addr v9, v4

    invoke-virtual {v8, v7, v9}, LoM0;->d(IZ)LoM0;

    move-result-object v8

    if-eqz v8, :cond_6

    iget-object v9, v2, LxM0;->c:LoM0;

    if-eqz v9, :cond_6

    invoke-virtual {v9, v7, v4}, LoM0;->d(IZ)LoM0;

    move-result-object v7

    if-eqz v7, :cond_5

    iput-object v7, v2, LxM0;->c:LoM0;

    goto :goto_2

    :cond_5
    const/4 v8, 0x0

    :cond_6
    :goto_2
    if-eqz v8, :cond_7

    iget-boolean v7, v2, LxM0;->b:Z

    invoke-virtual {v2, v8, v7, v4}, LxM0;->g(LoM0;ZZ)V

    iget-object v4, v2, LxM0;->v:LV31;

    sget-object v7, LTi2;->a:LTi2;

    invoke-interface {v4, v7}, LV31;->setValue(Ljava/lang/Object;)V

    iget v4, v2, LxM0;->h:F

    sub-float/2addr v6, v4

    invoke-virtual {v2, v6, v8}, LxM0;->i(FLoM0;)V

    goto :goto_3

    :cond_7
    iget-object v4, v2, LxM0;->k:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_8
    iget v4, v2, LxM0;->h:F

    sub-float/2addr v6, v4

    invoke-virtual {v2}, LxM0;->h()LoM0;

    move-result-object v4

    invoke-virtual {v2, v6, v4}, LxM0;->i(FLoM0;)V

    :cond_9
    :goto_3
    iget v4, v2, LxM0;->h:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_a

    goto :goto_4

    :cond_a
    iget v4, v2, LxM0;->h:F

    sub-float/2addr v0, v4

    iput v3, v2, LxM0;->h:F

    :goto_4
    neg-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LmM0;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-wide v3, v2, LmM0;->e:J

    invoke-virtual {v2, v0, v3, v4}, LmM0;->F0(IJ)LpM0;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LOL0;

    check-cast v0, LPU;

    new-instance v0, LL8;

    const/16 v3, 0x8

    invoke-direct {v0, v2, v3}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_5
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LCL0;

    check-cast v0, LPU;

    new-instance v0, LL8;

    const/4 v3, 0x6

    invoke-direct {v0, v2, v3}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_6
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LHK0;

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    neg-float v0, v0

    const/4 v3, 0x0

    cmpg-float v4, v0, v3

    if-gez v4, :cond_b

    invoke-virtual {v2}, LHK0;->d()Z

    move-result v4

    if-eqz v4, :cond_c

    :cond_b
    cmpl-float v4, v0, v3

    if-lez v4, :cond_d

    invoke-virtual {v2}, LHK0;->c()Z

    move-result v4

    if-nez v4, :cond_d

    :cond_c
    move v0, v3

    goto/16 :goto_8

    :cond_d
    iget v4, v2, LHK0;->g:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const/high16 v5, 0x3f000000    # 0.5f

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_e

    goto :goto_5

    :cond_e
    const-string v4, "entered drag with non-zero pending scroll"

    invoke-static {v4}, Lvw0;->c(Ljava/lang/String;)V

    :goto_5
    iget v4, v2, LHK0;->g:F

    add-float/2addr v4, v0

    iput v4, v2, LHK0;->g:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v4, v4, v5

    if-lez v4, :cond_13

    iget v4, v2, LHK0;->g:F

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v6

    iget-object v7, v2, LHK0;->e:LOl1;

    invoke-virtual {v7}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LwK0;

    iget-boolean v8, v2, LHK0;->b:Z

    const/4 v9, 0x1

    xor-int/2addr v8, v9

    invoke-virtual {v7, v6, v8}, LwK0;->d(IZ)LwK0;

    move-result-object v7

    if-eqz v7, :cond_10

    iget-object v8, v2, LHK0;->c:LwK0;

    if-eqz v8, :cond_10

    invoke-virtual {v8, v6, v9}, LwK0;->d(IZ)LwK0;

    move-result-object v6

    if-eqz v6, :cond_f

    iput-object v6, v2, LHK0;->c:LwK0;

    goto :goto_6

    :cond_f
    const/4 v7, 0x0

    :cond_10
    :goto_6
    if-eqz v7, :cond_11

    iget-boolean v6, v2, LHK0;->b:Z

    invoke-virtual {v2, v7, v6, v9}, LHK0;->f(LwK0;ZZ)V

    iget-object v6, v2, LHK0;->r:LV31;

    sget-object v8, LTi2;->a:LTi2;

    invoke-interface {v6, v8}, LV31;->setValue(Ljava/lang/Object;)V

    iget v6, v2, LHK0;->g:F

    sub-float/2addr v4, v6

    invoke-virtual {v2, v4, v7}, LHK0;->h(FLwK0;)V

    goto :goto_7

    :cond_11
    iget-object v6, v2, LHK0;->j:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v6, :cond_12

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_12
    iget v6, v2, LHK0;->g:F

    sub-float/2addr v4, v6

    invoke-virtual {v2}, LHK0;->g()LwK0;

    move-result-object v6

    invoke-virtual {v2, v4, v6}, LHK0;->h(FLwK0;)V

    :cond_13
    :goto_7
    iget v4, v2, LHK0;->g:F

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_14

    goto :goto_8

    :cond_14
    iget v4, v2, LHK0;->g:F

    sub-float/2addr v0, v4

    iput v3, v2, LHK0;->g:F

    :goto_8
    neg-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LCK0;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, LCK0;->e(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LjG0;

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-static {v0}, Lfk0;->l0(F)I

    move-result v0

    invoke-virtual {v2, v0}, LjG0;->v(I)I

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LJb0;

    check-cast v0, Ljh2;

    iget-object v5, v0, Ljh2;->b:Loc0;

    iget v6, v0, Ljh2;->c:I

    iget v7, v0, Ljh2;->d:I

    iget-object v8, v0, Ljh2;->e:Ljava/lang/Object;

    new-instance v3, Ljh2;

    const/4 v4, 0x0

    invoke-direct/range {v3 .. v8}, Ljh2;-><init>(LIb0;Loc0;IILjava/lang/Object;)V

    invoke-virtual {v2, v3}, LJb0;->a(Ljh2;)Lmh2;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_a
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lwb0;

    check-cast v0, Ljava/lang/String;

    const-string v3, "text"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lwb0;->c()V

    iget-object v3, v2, Lwb0;->d:Ljava/lang/Object;

    check-cast v3, LS92;

    iget-object v4, v2, Lwb0;->c:Ljava/lang/Object;

    check-cast v4, LcZ;

    invoke-virtual {v4}, Landroid/view/View;->getId()I

    move-result v5

    new-instance v6, Lyb0;

    iget v2, v2, Lwb0;->a:I

    invoke-virtual {v4}, Landroid/view/View;->getId()I

    move-result v4

    const/4 v7, 0x0

    invoke-direct {v6, v2, v4, v0, v7}, Lyb0;-><init>(IILjava/lang/String;I)V

    invoke-static {v3, v5, v6}, LT92;->a(LS92;ILd20;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_b
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LX31;

    check-cast v0, Ldo1;

    iget-object v0, v2, LX31;->a:[Ljava/lang/Object;

    iget v2, v2, LX31;->c:I

    const/4 v3, 0x0

    :goto_9
    if-ge v3, v2, :cond_15

    aget-object v4, v0, v3

    check-cast v4, LoX0;

    invoke-interface {v4}, LoX0;->b()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_15
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_c
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LfZ;

    check-cast v0, LfZ;

    if-ne v2, v0, :cond_16

    const-string v2, " > "

    goto :goto_a

    :cond_16
    const-string v2, "   "

    :goto_a
    invoke-static {v2}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    instance-of v3, v0, LBA;

    const/16 v4, 0x29

    const-string v5, ", newCursorPosition="

    if-eqz v3, :cond_17

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "CommitTextCommand(text.length="

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, LBA;

    iget-object v6, v0, LBA;->a:Lwd;

    iget-object v6, v6, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v0, LBA;->b:I

    :goto_b
    invoke-static {v3, v0, v4}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_c

    :cond_17
    instance-of v3, v0, LcS1;

    if-eqz v3, :cond_18

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v6, "SetComposingTextCommand(text.length="

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, LcS1;

    iget-object v6, v0, LcS1;->a:Lwd;

    iget-object v6, v6, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v0, LcS1;->b:I

    goto :goto_b

    :cond_18
    instance-of v3, v0, LbS1;

    if-eqz v3, :cond_19

    check-cast v0, LbS1;

    invoke-virtual {v0}, LbS1;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_19
    instance-of v3, v0, LUQ;

    if-eqz v3, :cond_1a

    check-cast v0, LUQ;

    invoke-virtual {v0}, LUQ;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_1a
    instance-of v3, v0, LVQ;

    if-eqz v3, :cond_1b

    check-cast v0, LVQ;

    invoke-virtual {v0}, LVQ;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_1b
    instance-of v3, v0, LeS1;

    if-eqz v3, :cond_1c

    check-cast v0, LeS1;

    invoke-virtual {v0}, LeS1;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_1c
    instance-of v3, v0, Le80;

    if-eqz v3, :cond_1d

    check-cast v0, Le80;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "FinishComposingTextCommand()"

    goto :goto_c

    :cond_1d
    instance-of v3, v0, LSQ;

    if-eqz v3, :cond_1e

    check-cast v0, LSQ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "DeleteAllCommand()"

    goto :goto_c

    :cond_1e
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1f

    const-string v0, "{anonymous EditCommand}"

    :cond_1f
    const-string v3, "Unknown EditCommand: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_c
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LtA;

    check-cast v0, Lsd1;

    iget-boolean v0, v2, Lj0;->h:Z

    if-eqz v0, :cond_20

    iget-object v0, v2, Lj0;->i:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_20
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_e
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LTE1;

    check-cast v0, Lze2;

    iget-boolean v3, v2, LTE1;->a:Z

    const/4 v4, 0x1

    if-nez v3, :cond_22

    const-string v3, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LMN1;

    iget-boolean v0, v0, LMN1;->a:Z

    if-eqz v0, :cond_21

    goto :goto_d

    :cond_21
    const/4 v0, 0x0

    goto :goto_e

    :cond_22
    :goto_d
    move v0, v4

    :goto_e
    iput-boolean v0, v2, LTE1;->a:Z

    xor-int/2addr v0, v4

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_f
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LtE0;

    check-cast v0, [Ljava/lang/Object;

    const-string v3, "<destruct>"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    aget-object v3, v0, v3

    const/4 v4, 0x1

    aget-object v0, v0, v4

    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-interface {v2, v3, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_10
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/data/datasource/CachedFIdDataSource;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/data/datasource/CachedFIdDataSource;->a(Lcom/unity3d/ads/core/data/datasource/CachedFIdDataSource;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_11
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LBp;

    check-cast v0, LJs;

    iget v3, v2, LBp;->d:F

    invoke-virtual {v0}, LJs;->getDensity()F

    move-result v4

    mul-float/2addr v4, v3

    const/4 v3, 0x0

    cmpl-float v4, v4, v3

    if-ltz v4, :cond_3c

    iget-object v4, v0, LJs;->a:Lrr;

    invoke-interface {v4}, Lrr;->b()J

    move-result-wide v4

    invoke-static {v4, v5}, LoV1;->c(J)F

    move-result v4

    cmpl-float v4, v4, v3

    if-lez v4, :cond_3c

    iget v4, v2, LBp;->d:F

    invoke-static {v4, v3}, LGV;->b(FF)Z

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    if-eqz v3, :cond_23

    move v3, v4

    goto :goto_f

    :cond_23
    iget v3, v2, LBp;->d:F

    invoke-virtual {v0}, LJs;->getDensity()F

    move-result v5

    mul-float/2addr v5, v3

    float-to-double v5, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v3, v5

    :goto_f
    iget-object v5, v0, LJs;->a:Lrr;

    invoke-interface {v5}, Lrr;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, LoV1;->c(J)F

    move-result v5

    const/4 v6, 0x2

    int-to-float v6, v6

    div-float/2addr v5, v6

    float-to-double v7, v5

    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-float v5, v7

    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    move-result v8

    div-float v3, v8, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v9, v5

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v11, v5

    const/16 v5, 0x20

    shl-long/2addr v9, v5

    const-wide v13, 0xffffffffL

    and-long/2addr v11, v13

    or-long v15, v9, v11

    iget-object v7, v0, LJs;->a:Lrr;

    invoke-interface {v7}, Lrr;->b()J

    move-result-wide v9

    shr-long/2addr v9, v5

    long-to-int v7, v9

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    sub-float/2addr v7, v8

    iget-object v9, v0, LJs;->a:Lrr;

    invoke-interface {v9}, Lrr;->b()J

    move-result-wide v9

    and-long/2addr v9, v13

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    sub-float/2addr v9, v8

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    int-to-long v10, v7

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    move/from16 p1, v5

    move v9, v6

    int-to-long v5, v7

    shl-long v10, v10, p1

    and-long/2addr v5, v13

    or-long/2addr v5, v10

    mul-float v18, v8, v9

    iget-object v7, v0, LJs;->a:Lrr;

    invoke-interface {v7}, Lrr;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, LoV1;->c(J)F

    move-result v7

    cmpl-float v7, v18, v7

    const/4 v10, 0x0

    if-lez v7, :cond_24

    const/16 v17, 0x1

    goto :goto_10

    :cond_24
    move/from16 v17, v10

    :goto_10
    iget-object v7, v2, LBp;->f:LAS1;

    iget-object v11, v0, LJs;->a:Lrr;

    invoke-interface {v11}, Lrr;->b()J

    move-result-wide v11

    move-wide/from16 v23, v13

    iget-object v13, v0, LJs;->a:Lrr;

    invoke-interface {v13}, Lrr;->getLayoutDirection()LbJ0;

    move-result-object v13

    invoke-interface {v7, v11, v12, v13, v0}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v7

    instance-of v11, v7, Lsh1;

    if-eqz v11, :cond_32

    iget-object v3, v2, LBp;->e:LRq;

    check-cast v7, Lsh1;

    if-eqz v17, :cond_25

    new-instance v2, LS;

    const/4 v4, 0x4

    invoke-direct {v2, v4, v7, v3}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    goto/16 :goto_1c

    :cond_25
    instance-of v5, v3, LAX1;

    if-eqz v5, :cond_26

    move-object v5, v3

    check-cast v5, LAX1;

    iget-wide v11, v5, LAX1;->a:J

    invoke-static {v4, v11, v12}, Lzz;->b(FJ)J

    move-result-wide v4

    new-instance v8, LPo;

    const/4 v11, 0x5

    invoke-direct {v8, v4, v5, v11}, LPo;-><init>(JI)V

    const/4 v4, 0x1

    goto :goto_11

    :cond_26
    move v4, v10

    const/4 v8, 0x0

    :goto_11
    iget-object v5, v7, Lsh1;->a:Lkm1;

    check-cast v5, Lia;

    invoke-virtual {v5}, Lia;->d()LiE1;

    move-result-object v13

    iget v5, v13, LiE1;->b:F

    iget v11, v13, LiE1;->a:F

    iget-object v12, v2, LBp;->c:Lvp;

    if-nez v12, :cond_27

    new-instance v12, Lvp;

    invoke-direct {v12}, Lvp;-><init>()V

    iput-object v12, v2, LBp;->c:Lvp;

    :cond_27
    iget-object v12, v2, LBp;->c:Lvp;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v14, v12, Lvp;->d:Lia;

    if-nez v14, :cond_28

    invoke-static {}, Lka;->a()Lia;

    move-result-object v14

    iput-object v14, v12, Lvp;->d:Lia;

    :cond_28
    invoke-virtual {v14}, Lia;->g()V

    invoke-static {v14, v13}, Lkm1;->a(Lkm1;LiE1;)V

    iget-object v12, v7, Lsh1;->a:Lkm1;

    invoke-virtual {v14, v14, v12, v10}, Lia;->f(Lkm1;Lkm1;I)Z

    move-object v12, v14

    new-instance v14, LYE1;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iget v15, v13, LiE1;->c:F

    sub-float/2addr v15, v11

    float-to-double v9, v15

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-float v9, v9

    float-to-int v9, v9

    iget v10, v13, LiE1;->d:F

    sub-float/2addr v10, v5

    move-object v15, v7

    float-to-double v6, v10

    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v6

    double-to-float v6, v6

    float-to-int v6, v6

    int-to-long v9, v9

    shl-long v9, v9, p1

    int-to-long v6, v6

    and-long v6, v6, v23

    or-long/2addr v6, v9

    iget-object v2, v2, LBp;->c:Lvp;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v9, v2, Lvp;->a:LG9;

    iget-object v10, v2, Lvp;->b:Ld8;

    move-object/from16 v27, v3

    if-eqz v9, :cond_29

    invoke-virtual {v9}, LG9;->a()I

    move-result v3

    move-wide/from16 v31, v6

    new-instance v6, LYq0;

    invoke-direct {v6, v3}, LYq0;-><init>(I)V

    goto :goto_12

    :cond_29
    move-wide/from16 v31, v6

    const/4 v6, 0x0

    :goto_12
    if-nez v6, :cond_2a

    goto :goto_13

    :cond_2a
    iget v3, v6, LYq0;->a:I

    if-nez v3, :cond_2b

    goto :goto_16

    :cond_2b
    :goto_13
    if-eqz v9, :cond_2c

    invoke-virtual {v9}, LG9;->a()I

    move-result v3

    new-instance v6, LYq0;

    invoke-direct {v6, v3}, LYq0;-><init>(I)V

    goto :goto_14

    :cond_2c
    const/4 v6, 0x0

    :goto_14
    if-nez v6, :cond_2d

    goto :goto_15

    :cond_2d
    iget v3, v6, LYq0;->a:I

    if-eq v4, v3, :cond_2e

    :goto_15
    const/16 v19, 0x0

    goto :goto_17

    :cond_2e
    :goto_16
    const/16 v19, 0x1

    :goto_17
    if-eqz v9, :cond_2f

    if-eqz v10, :cond_2f

    iget-object v3, v0, LJs;->a:Lrr;

    invoke-interface {v3}, Lrr;->b()J

    move-result-wide v6

    shr-long v6, v6, p1

    long-to-int v3, v6

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    iget-object v6, v9, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    int-to-float v7, v7

    cmpl-float v3, v3, v7

    if-gtz v3, :cond_2f

    iget-object v3, v0, LJs;->a:Lrr;

    invoke-interface {v3}, Lrr;->b()J

    move-result-wide v16

    move-object v3, v6

    and-long v6, v16, v23

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    cmpl-float v3, v6, v3

    if-gtz v3, :cond_2f

    if-nez v19, :cond_30

    :cond_2f
    shr-long v6, v31, p1

    long-to-int v3, v6

    and-long v6, v31, v23

    long-to-int v6, v6

    invoke-static {v3, v6, v4}, LLV1;->g(III)LG9;

    move-result-object v9

    iput-object v9, v2, Lvp;->a:LG9;

    invoke-static {v9}, LLV1;->b(LG9;)Ld8;

    move-result-object v10

    iput-object v10, v2, Lvp;->b:Ld8;

    :cond_30
    iget-object v3, v2, Lvp;->c:Lvu;

    if-nez v3, :cond_31

    new-instance v3, Lvu;

    invoke-direct {v3}, Lvu;-><init>()V

    iput-object v3, v2, Lvp;->c:Lvu;

    :cond_31
    iget-object v2, v3, Lvu;->b:LHS;

    iget-object v4, v3, Lvu;->a:Luu;

    invoke-static/range {v31 .. v32}, LH02;->c0(J)J

    move-result-wide v6

    move-object/from16 v33, v3

    iget-object v3, v0, LJs;->a:Lrr;

    invoke-interface {v3}, Lrr;->getLayoutDirection()LbJ0;

    move-result-object v3

    move-object/from16 v16, v8

    iget-object v8, v4, Luu;->a:LcR;

    move-object/from16 v39, v12

    iget-object v12, v4, Luu;->b:LbJ0;

    move-object/from16 v40, v13

    iget-object v13, v4, Luu;->c:Ltu;

    move-object/from16 v41, v14

    move-object/from16 v17, v15

    iget-wide v14, v4, Luu;->d:J

    iput-object v0, v4, Luu;->a:LcR;

    iput-object v3, v4, Luu;->b:LbJ0;

    iput-object v10, v4, Luu;->c:Ltu;

    iput-wide v6, v4, Luu;->d:J

    invoke-virtual {v10}, Ld8;->n()V

    sget-wide v34, Lzz;->b:J

    const/16 v38, 0x3a

    move-wide/from16 v36, v6

    invoke-static/range {v33 .. v38}, LIW;->l(LIW;JJI)V

    neg-float v3, v11

    neg-float v5, v5

    iget-object v6, v2, LHS;->a:Ljava/lang/Object;

    check-cast v6, LQ71;

    invoke-virtual {v6, v3, v5}, LQ71;->I(FF)V

    move-object/from16 v7, v17

    :try_start_0
    iget-object v6, v7, Lsh1;->a:Lkm1;

    new-instance v17, LF12;

    const/16 v21, 0x0

    const/16 v22, 0x1e

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v17 .. v22}, LF12;-><init>(FFIII)V

    const/16 v30, 0x34

    const/16 v28, 0x0

    move-object/from16 v26, v6

    move-object/from16 v29, v17

    move-object/from16 v25, v33

    invoke-static/range {v25 .. v30}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    invoke-interface/range {v33 .. v33}, LIW;->b()J

    move-result-wide v6

    shr-long v6, v6, p1

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    const/4 v7, 0x1

    int-to-float v7, v7

    add-float/2addr v6, v7

    invoke-interface/range {v33 .. v33}, LIW;->b()J

    move-result-wide v17

    move/from16 v19, v6

    move v11, v7

    shr-long v6, v17, p1

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    div-float v6, v19, v6

    invoke-interface/range {v33 .. v33}, LIW;->b()J

    move-result-wide v17

    move-object v7, v10

    move/from16 p1, v11

    and-long v10, v17, v23

    long-to-int v10, v10

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    add-float v10, v10, p1

    invoke-interface/range {v33 .. v33}, LIW;->b()J

    move-result-wide v17

    move/from16 p1, v10

    and-long v10, v17, v23

    long-to-int v10, v10

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    div-float v10, p1, v10

    move-object/from16 p1, v0

    invoke-interface/range {v33 .. v33}, LIW;->k0()J

    move-result-wide v0

    move-wide/from16 v17, v14

    invoke-virtual {v2}, LHS;->G()J

    move-result-wide v14

    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v11

    invoke-interface {v11}, Ltu;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v11, v2, LHS;->a:Ljava/lang/Object;

    check-cast v11, LQ71;

    invoke-virtual {v11, v6, v10, v0, v1}, LQ71;->y(FFJ)V

    const/16 v29, 0x0

    const/16 v30, 0x1c

    const/16 v28, 0x0

    move-object/from16 v25, v33

    move-object/from16 v26, v39

    invoke-static/range {v25 .. v30}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v2, v14, v15}, LHS;->V(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iget-object v0, v2, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    neg-float v1, v3

    neg-float v2, v5

    invoke-virtual {v0, v1, v2}, LQ71;->I(FF)V

    invoke-virtual {v7}, Ld8;->h()V

    iput-object v8, v4, Luu;->a:LcR;

    iput-object v12, v4, Luu;->b:LbJ0;

    iput-object v13, v4, Luu;->c:Ltu;

    move-wide/from16 v0, v17

    iput-wide v0, v4, Luu;->d:J

    iget-object v0, v9, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    move-object/from16 v14, v41

    iput-object v9, v14, LYE1;->a:Ljava/lang/Object;

    new-instance v12, LAp;

    move-object/from16 v17, v16

    move-wide/from16 v15, v31

    move-object/from16 v13, v40

    invoke-direct/range {v12 .. v17}, LAp;-><init>(LiE1;LYE1;JLPo;)V

    move-object/from16 v0, p1

    invoke-virtual {v0, v12}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    goto/16 :goto_1c

    :catchall_0
    move-exception v0

    goto :goto_18

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-virtual {v2}, LHS;->B()Ltu;

    move-result-object v1

    invoke-interface {v1}, Ltu;->h()V

    invoke-virtual {v2, v14, v15}, LHS;->V(J)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_18
    iget-object v1, v2, LHS;->a:Ljava/lang/Object;

    check-cast v1, LQ71;

    neg-float v2, v3

    neg-float v3, v5

    invoke-virtual {v1, v2, v3}, LQ71;->I(FF)V

    throw v0

    :cond_32
    instance-of v1, v7, Luh1;

    if-eqz v1, :cond_37

    iget-object v1, v2, LBp;->e:LRq;

    check-cast v7, Luh1;

    iget-object v4, v7, Luh1;->a:LMJ1;

    invoke-static {v4}, LU51;->v(LMJ1;)Z

    move-result v7

    if-eqz v7, :cond_33

    iget-wide v13, v4, LMJ1;->e:J

    new-instance v18, LF12;

    const/4 v11, 0x0

    const/16 v12, 0x1e

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v7, v18

    invoke-direct/range {v7 .. v12}, LF12;-><init>(FFIII)V

    new-instance v7, Lzp;

    move-object v9, v1

    move v12, v3

    move-wide v10, v13

    move-wide v14, v15

    move v13, v8

    move/from16 v8, v17

    move-wide/from16 v16, v5

    invoke-direct/range {v7 .. v18}, Lzp;-><init>(ZLRq;JFFJJLF12;)V

    invoke-virtual {v0, v7}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    goto/16 :goto_1c

    :cond_33
    move/from16 v9, v17

    iget-object v3, v2, LBp;->c:Lvp;

    if-nez v3, :cond_34

    new-instance v3, Lvp;

    invoke-direct {v3}, Lvp;-><init>()V

    iput-object v3, v2, LBp;->c:Lvp;

    :cond_34
    iget-object v2, v2, LBp;->c:Lvp;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v2, Lvp;->d:Lia;

    if-nez v3, :cond_35

    invoke-static {}, Lka;->a()Lia;

    move-result-object v3

    iput-object v3, v2, Lvp;->d:Lia;

    :cond_35
    invoke-virtual {v3}, Lia;->g()V

    invoke-static {v3, v4}, Lkm1;->c(Lkm1;LMJ1;)V

    if-nez v9, :cond_36

    invoke-static {}, Lka;->a()Lia;

    move-result-object v2

    invoke-virtual {v4}, LMJ1;->b()F

    move-result v5

    sub-float v10, v5, v8

    invoke-virtual {v4}, LMJ1;->a()F

    move-result v5

    sub-float v11, v5, v8

    iget-wide v5, v4, LMJ1;->e:J

    invoke-static {v8, v5, v6}, LZI;->Q(FJ)J

    move-result-wide v12

    iget-wide v5, v4, LMJ1;->f:J

    invoke-static {v8, v5, v6}, LZI;->Q(FJ)J

    move-result-wide v14

    iget-wide v5, v4, LMJ1;->h:J

    invoke-static {v8, v5, v6}, LZI;->Q(FJ)J

    move-result-wide v5

    move-wide/from16 v16, v5

    iget-wide v4, v4, LMJ1;->g:J

    invoke-static {v8, v4, v5}, LZI;->Q(FJ)J

    move-result-wide v4

    new-instance v7, LMJ1;

    move v9, v8

    move-wide/from16 v18, v16

    move-wide/from16 v16, v4

    const/4 v4, 0x0

    invoke-direct/range {v7 .. v19}, LMJ1;-><init>(FFFFJJJJ)V

    invoke-static {v2, v7}, Lkm1;->c(Lkm1;LMJ1;)V

    invoke-virtual {v3, v3, v2, v4}, Lia;->f(Lkm1;Lkm1;I)Z

    :cond_36
    new-instance v2, LS;

    const/4 v4, 0x3

    invoke-direct {v2, v4, v3, v1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v2}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    goto :goto_1c

    :cond_37
    move-wide v14, v15

    move/from16 v9, v17

    move-wide/from16 v16, v5

    instance-of v1, v7, Lth1;

    if-eqz v1, :cond_3b

    iget-object v1, v2, LBp;->e:LRq;

    if-eqz v9, :cond_38

    const-wide/16 v2, 0x0

    move-wide/from16 v20, v2

    goto :goto_19

    :cond_38
    move-wide/from16 v20, v14

    :goto_19
    if-eqz v9, :cond_39

    iget-object v2, v0, LJs;->a:Lrr;

    invoke-interface {v2}, Lrr;->b()J

    move-result-wide v5

    move-wide/from16 v22, v5

    goto :goto_1a

    :cond_39
    move-wide/from16 v22, v16

    :goto_1a
    if-eqz v9, :cond_3a

    sget-object v2, LG70;->a:LG70;

    move-object/from16 v24, v2

    goto :goto_1b

    :cond_3a
    new-instance v7, LF12;

    const/4 v11, 0x0

    const/16 v12, 0x1e

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v7 .. v12}, LF12;-><init>(FFIII)V

    move-object/from16 v24, v7

    :goto_1b
    new-instance v18, Lyp;

    move-object/from16 v19, v1

    invoke-direct/range {v18 .. v24}, Lyp;-><init>(LRq;JJLJW;)V

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    goto :goto_1c

    :cond_3b
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_3c
    new-instance v1, LEb;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, LEb;-><init>(I)V

    invoke-virtual {v0, v1}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object v0

    :goto_1c
    return-object v0

    :pswitch_12
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lbn;

    check-cast v0, LPU;

    new-instance v0, LL8;

    const/4 v3, 0x4

    invoke-direct {v0, v2, v3}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_13
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v0}, Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;->a(Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_14
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lwd1;

    check-cast v0, LYP1;

    sget-object v3, LCP1;->c:LXP1;

    new-instance v4, LBP1;

    sget-object v5, Lij0;->a:Lij0;

    invoke-interface {v2}, Lwd1;->a()J

    move-result-wide v6

    sget-object v8, LAP1;->b:LAP1;

    const/4 v9, 0x1

    invoke-direct/range {v4 .. v9}, LBP1;-><init>(Lij0;JLAP1;Z)V

    invoke-interface {v0, v3, v4}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_15
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;

    check-cast v0, Lcom/google/android/gms/appset/AppSetIdInfo;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;->b(Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;Lcom/google/android/gms/appset/AppSetIdInfo;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lj6;

    check-cast v0, LZ62;

    iget-object v3, v2, Lj6;->c:Lhq;

    sget-object v4, LP8;->b:LD02;

    invoke-static {v2, v4}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, Lhq;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_17
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;->a(Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_18
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lc5;

    check-cast v0, Lt5;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/domain/AdRefresh;->a(Lc5;Lt5;)Lt5;

    move-result-object v0

    return-object v0

    :pswitch_19
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/core/domain/AdRefresh;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v2, v0}, Lcom/unity3d/ads/core/domain/AdRefresh;->b(Lcom/unity3d/ads/core/domain/AdRefresh;Ljava/lang/Throwable;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_1a
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Ln1;

    check-cast v0, Ljava/util/Map$Entry;

    const-string v3, "it"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "(this Map)"

    if-ne v4, v2, :cond_3d

    move-object v4, v5

    goto :goto_1d

    :cond_3d
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    :goto_1d
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0x3d

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3e

    goto :goto_1e

    :cond_3e
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :goto_1e
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1b
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, LnC0;

    check-cast v0, LOB0;

    const-string v3, "node"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LnC0;->a:Ljava/util/ArrayList;

    invoke-static {v3}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v0, v3}, LnC0;->N(LOB0;Ljava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1c
    iget-object v2, v1, Lk0;->b:Ljava/lang/Object;

    check-cast v2, Ll0;

    if-ne v0, v2, :cond_3f

    const-string v0, "(this Collection)"

    goto :goto_1f

    :cond_3f
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_1f
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
