.class public final synthetic LV;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    iput p7, p0, LV;->b:I

    move-object p7, p4

    move-object p4, p3

    move p3, p6

    move-object p6, p7

    move-object p7, p5

    move-object p5, p2

    move p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p7}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LV;->b:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    sget-object v8, LTi2;->a:LTi2;

    const-string v9, "p0"

    packed-switch v2, :pswitch_data_0

    check-cast v1, Landroid/content/Context;

    invoke-static {v1}, LUS;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    return-object v1

    :pswitch_0
    check-cast v1, LOF0;

    iget-object v1, v1, LOF0;->a:Landroid/view/KeyEvent;

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LU72;

    iget-object v3, v2, LU72;->f:Lq92;

    iget-boolean v8, v2, LU72;->d:Z

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getAction()I

    move-result v9

    if-nez v9, :cond_4

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Character;->isISOControl(I)Z

    move-result v9

    if-nez v9, :cond_4

    iget-object v9, v2, LU72;->i:LZL;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    move-result v10

    const/high16 v11, -0x80000000

    and-int/2addr v11, v10

    if-eqz v11, :cond_0

    const v11, 0x7fffffff

    and-int/2addr v10, v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    iput-object v10, v9, LZL;->a:Ljava/lang/Integer;

    move-object v9, v7

    goto :goto_0

    :cond_0
    iget-object v11, v9, LZL;->a:Ljava/lang/Integer;

    if-eqz v11, :cond_3

    iput-object v7, v9, LZL;->a:Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static {v9, v10}, Landroid/view/KeyCharacterMap;->getDeadChar(II)I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    if-nez v9, :cond_1

    move-object v11, v7

    :cond_1
    if-eqz v11, :cond_2

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v10

    :cond_2
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_0

    :cond_3
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    :goto_0
    if-eqz v9, :cond_4

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    new-instance v10, LBA;

    invoke-direct {v10, v9, v5}, LBA;-><init>(Ljava/lang/String;I)V

    goto :goto_1

    :cond_4
    move-object v10, v7

    :goto_1
    if-eqz v10, :cond_6

    if-eqz v8, :cond_5

    invoke-static {v10}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v2, v1}, LU72;->a(Ljava/util/List;)V

    iput-object v7, v3, Lq92;->a:Ljava/lang/Float;

    goto/16 :goto_9

    :cond_5
    :goto_2
    move v5, v6

    goto/16 :goto_9

    :cond_6
    invoke-static {v1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result v9

    if-ne v9, v4, :cond_5

    iget-object v4, v2, LU72;->j:LTA1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {v1}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v4

    invoke-static {v4}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_7

    sget-object v4, LNF0;->Q:LNF0;

    goto :goto_3

    :cond_7
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_8

    sget-object v4, LNF0;->R:LNF0;

    goto :goto_3

    :cond_8
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_9

    sget-object v4, LNF0;->I:LNF0;

    goto :goto_3

    :cond_9
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_a

    sget-object v4, LNF0;->J:LNF0;

    goto :goto_3

    :cond_a
    move-object v4, v7

    goto :goto_3

    :cond_b
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v4

    invoke-static {v4}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_c

    sget-object v4, LNF0;->j:LNF0;

    goto :goto_3

    :cond_c
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_d

    sget-object v4, LNF0;->k:LNF0;

    goto :goto_3

    :cond_d
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_e

    sget-object v4, LNF0;->q:LNF0;

    goto :goto_3

    :cond_e
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_a

    sget-object v4, LNF0;->r:LNF0;

    :goto_3
    if-nez v4, :cond_43

    sget-object v4, LWF0;->a:Lty2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v9

    if-eqz v9, :cond_13

    invoke-virtual {v1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v9

    if-eqz v9, :cond_13

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v9

    invoke-static {v9}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_f

    sget-object v9, LNF0;->K:LNF0;

    goto/16 :goto_4

    :cond_f
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_10

    sget-object v9, LNF0;->L:LNF0;

    goto/16 :goto_4

    :cond_10
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_11

    sget-object v9, LNF0;->N:LNF0;

    goto/16 :goto_4

    :cond_11
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_12

    sget-object v9, LNF0;->M:LNF0;

    goto/16 :goto_4

    :cond_12
    move-object v9, v7

    goto/16 :goto_4

    :cond_13
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v9

    if-eqz v9, :cond_1b

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v9

    invoke-static {v9}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_14

    sget-object v9, LNF0;->e:LNF0;

    goto/16 :goto_4

    :cond_14
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_15

    sget-object v9, LNF0;->d:LNF0;

    goto/16 :goto_4

    :cond_15
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_16

    sget-object v9, LNF0;->g:LNF0;

    goto/16 :goto_4

    :cond_16
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_17

    sget-object v9, LNF0;->f:LNF0;

    goto/16 :goto_4

    :cond_17
    sget-wide v11, LLF0;->k:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_18

    sget-object v9, LNF0;->v:LNF0;

    goto/16 :goto_4

    :cond_18
    sget-wide v11, LLF0;->t:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_19

    sget-object v9, LNF0;->y:LNF0;

    goto :goto_4

    :cond_19
    sget-wide v11, LLF0;->s:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_1a

    sget-object v9, LNF0;->x:LNF0;

    goto :goto_4

    :cond_1a
    sget-wide v11, LLF0;->B:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_12

    sget-object v9, LNF0;->S:LNF0;

    goto :goto_4

    :cond_1b
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v9

    if-eqz v9, :cond_1d

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v9

    invoke-static {v9}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->v:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_1c

    sget-object v9, LNF0;->O:LNF0;

    goto :goto_4

    :cond_1c
    sget-wide v11, LLF0;->w:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_12

    sget-object v9, LNF0;->P:LNF0;

    goto :goto_4

    :cond_1d
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result v9

    if-eqz v9, :cond_12

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v9

    invoke-static {v9}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->s:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_1e

    sget-object v9, LNF0;->z:LNF0;

    goto :goto_4

    :cond_1e
    sget-wide v11, LLF0;->t:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_12

    sget-object v9, LNF0;->A:LNF0;

    :goto_4
    if-nez v9, :cond_42

    iget-object v4, v4, Lty2;->a:Ljava/lang/Object;

    check-cast v4, LZ81;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LVF0;->b:LVF0;

    new-instance v9, LOF0;

    invoke-direct {v9, v1}, LOF0;-><init>(Landroid/view/KeyEvent;)V

    invoke-interface {v4, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_1f

    invoke-virtual {v1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v9

    if-eqz v9, :cond_1f

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v1

    invoke-static {v1}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->o:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_41

    sget-object v7, LNF0;->W:LNF0;

    goto/16 :goto_7

    :cond_1f
    new-instance v9, LOF0;

    invoke-direct {v9, v1}, LOF0;-><init>(Landroid/view/KeyEvent;)V

    invoke-interface {v4, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_26

    invoke-static {v1}, LQF0;->D(Landroid/view/KeyEvent;)J

    move-result-wide v9

    sget-wide v11, LLF0;->j:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_25

    sget-wide v11, LLF0;->x:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_20

    goto :goto_5

    :cond_20
    sget-wide v11, LLF0;->l:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_21

    sget-object v7, LNF0;->t:LNF0;

    goto/16 :goto_7

    :cond_21
    sget-wide v11, LLF0;->m:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_22

    sget-object v7, LNF0;->u:LNF0;

    goto/16 :goto_7

    :cond_22
    sget-wide v11, LLF0;->i:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_23

    sget-object v7, LNF0;->B:LNF0;

    goto/16 :goto_7

    :cond_23
    sget-wide v11, LLF0;->n:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_24

    sget-object v7, LNF0;->W:LNF0;

    goto/16 :goto_7

    :cond_24
    sget-wide v11, LLF0;->o:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_41

    sget-object v7, LNF0;->V:LNF0;

    goto/16 :goto_7

    :cond_25
    :goto_5
    sget-object v7, LNF0;->s:LNF0;

    goto/16 :goto_7

    :cond_26
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v4

    if-eqz v4, :cond_27

    goto/16 :goto_7

    :cond_27
    invoke-virtual {v1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v4

    if-eqz v4, :cond_30

    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v1

    invoke-static {v1}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_28

    sget-object v7, LNF0;->C:LNF0;

    goto/16 :goto_7

    :cond_28
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_29

    sget-object v7, LNF0;->D:LNF0;

    goto/16 :goto_7

    :cond_29
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2a

    sget-object v7, LNF0;->E:LNF0;

    goto/16 :goto_7

    :cond_2a
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2b

    sget-object v7, LNF0;->F:LNF0;

    goto/16 :goto_7

    :cond_2b
    sget-wide v11, LLF0;->C:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2c

    sget-object v7, LNF0;->G:LNF0;

    goto/16 :goto_7

    :cond_2c
    sget-wide v11, LLF0;->D:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2d

    sget-object v7, LNF0;->H:LNF0;

    goto/16 :goto_7

    :cond_2d
    sget-wide v11, LLF0;->v:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2e

    sget-object v7, LNF0;->O:LNF0;

    goto/16 :goto_7

    :cond_2e
    sget-wide v11, LLF0;->w:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_2f

    sget-object v7, LNF0;->P:LNF0;

    goto/16 :goto_7

    :cond_2f
    sget-wide v11, LLF0;->x:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_41

    sget-object v7, LNF0;->t:LNF0;

    goto/16 :goto_7

    :cond_30
    invoke-virtual {v1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v1

    invoke-static {v1}, LK8;->i(I)J

    move-result-wide v9

    sget-wide v11, LLF0;->f:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_31

    sget-object v7, LNF0;->b:LNF0;

    goto/16 :goto_7

    :cond_31
    sget-wide v11, LLF0;->g:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_32

    sget-object v7, LNF0;->c:LNF0;

    goto/16 :goto_7

    :cond_32
    sget-wide v11, LLF0;->d:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_33

    sget-object v7, LNF0;->l:LNF0;

    goto/16 :goto_7

    :cond_33
    sget-wide v11, LLF0;->e:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_34

    sget-object v7, LNF0;->m:LNF0;

    goto/16 :goto_7

    :cond_34
    sget-wide v11, LLF0;->h:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_35

    sget-object v7, LNF0;->n:LNF0;

    goto/16 :goto_7

    :cond_35
    sget-wide v11, LLF0;->C:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_36

    sget-object v7, LNF0;->o:LNF0;

    goto/16 :goto_7

    :cond_36
    sget-wide v11, LLF0;->D:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_37

    sget-object v7, LNF0;->p:LNF0;

    goto/16 :goto_7

    :cond_37
    sget-wide v11, LLF0;->v:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_38

    sget-object v7, LNF0;->h:LNF0;

    goto :goto_7

    :cond_38
    sget-wide v11, LLF0;->w:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_39

    sget-object v7, LNF0;->i:LNF0;

    goto :goto_7

    :cond_39
    sget-wide v11, LLF0;->r:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_40

    sget-wide v11, LLF0;->E:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3a

    goto :goto_6

    :cond_3a
    sget-wide v11, LLF0;->s:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3b

    sget-object v7, LNF0;->v:LNF0;

    goto :goto_7

    :cond_3b
    sget-wide v11, LLF0;->t:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3c

    sget-object v7, LNF0;->w:LNF0;

    goto :goto_7

    :cond_3c
    sget-wide v11, LLF0;->A:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3d

    sget-object v7, LNF0;->t:LNF0;

    goto :goto_7

    :cond_3d
    sget-wide v11, LLF0;->y:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3e

    sget-object v7, LNF0;->u:LNF0;

    goto :goto_7

    :cond_3e
    sget-wide v11, LLF0;->z:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_3f

    sget-object v7, LNF0;->s:LNF0;

    goto :goto_7

    :cond_3f
    sget-wide v11, LLF0;->p:J

    invoke-static {v9, v10, v11, v12}, LLF0;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_41

    sget-object v7, LNF0;->U:LNF0;

    goto :goto_7

    :cond_40
    :goto_6
    sget-object v7, LNF0;->T:LNF0;

    :cond_41
    :goto_7
    move-object v4, v7

    goto :goto_8

    :cond_42
    move-object v4, v9

    :cond_43
    :goto_8
    if-eqz v4, :cond_5

    iget-boolean v1, v4, LNF0;->a:Z

    if-eqz v1, :cond_44

    if-nez v8, :cond_44

    goto/16 :goto_2

    :cond_44
    new-instance v1, LTE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-boolean v5, v1, LTE1;->a:Z

    new-instance v6, LIb;

    const/16 v7, 0xd

    invoke-direct {v6, v4, v2, v1, v7}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v4, LW72;

    iget-object v7, v2, LU72;->c:LB82;

    iget-object v8, v2, LU72;->g:Lvd1;

    iget-object v9, v2, LU72;->a:LeN0;

    invoke-virtual {v9}, LeN0;->d()Lf92;

    move-result-object v9

    invoke-direct {v4, v7, v8, v9, v3}, LW72;-><init>(LB82;Lvd1;Lf92;Lq92;)V

    invoke-virtual {v6, v4}, LIb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v8, v4, LW72;->f:J

    iget-wide v10, v7, LB82;->b:J

    invoke-static {v8, v9, v10, v11}, Lv92;->b(JJ)Z

    move-result v3

    iget-object v6, v4, LW72;->g:Lwd;

    if-eqz v3, :cond_45

    iget-object v3, v7, LB82;->a:Lwd;

    invoke-static {v6, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_46

    :cond_45
    iget-object v3, v2, LU72;->k:Lkotlin/jvm/functions/Function1;

    iget-wide v8, v4, LW72;->f:J

    const/4 v4, 0x4

    invoke-static {v7, v6, v8, v9, v4}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v4

    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_46
    iget-object v2, v2, LU72;->h:LNi2;

    if-eqz v2, :cond_47

    iput-boolean v5, v2, LNi2;->e:Z

    :cond_47
    iget-boolean v5, v1, LTE1;->a:Z

    :goto_9
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_1
    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LZ62;

    iget-object v2, v2, LZ62;->b:LE31;

    invoke-virtual {v2, v1}, LE31;->a(Ljava/lang/Object;)V

    return-object v8

    :pswitch_2
    check-cast v1, Lsd1;

    iget-wide v11, v1, Lsd1;->a:J

    iget-object v1, v0, Lot;->receiver:Ljava/lang/Object;

    move-object v10, v1

    check-cast v10, Lh72;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lo72;->a:LYC;

    invoke-static {v10, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, Ln72;

    if-nez v13, :cond_48

    goto :goto_a

    :cond_48
    new-instance v14, Lf72;

    invoke-direct {v14, v10, v11, v12}, Lf72;-><init>(Lh72;J)V

    invoke-virtual {v10}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v9, Lg72;

    const/4 v15, 0x0

    invoke-direct/range {v9 .. v15}, Lg72;-><init>(Lh72;JLn72;Lf72;LyF;)V

    invoke-static {v1, v7, v7, v9, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :goto_a
    return-object v8

    :pswitch_3
    check-cast v1, LX51;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LlQ1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v1, LV51;

    if-eqz v2, :cond_49

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-instance v3, LkQ1;

    invoke-direct {v3, v1, v6}, LkQ1;-><init>(LX51;I)V

    invoke-static {v2, v3}, Lio/sentry/S1;->a(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;

    goto :goto_b

    :cond_49
    instance-of v2, v1, LW51;

    if-eqz v2, :cond_4a

    move-object v2, v1

    check-cast v2, LW51;

    iget-object v2, v2, LW51;->a:Ljava/lang/Throwable;

    new-instance v3, LkQ1;

    invoke-direct {v3, v1, v5}, LkQ1;-><init>(LX51;I)V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lio/sentry/L;

    invoke-direct {v4}, Lio/sentry/L;-><init>()V

    invoke-interface {v1, v2, v4, v3}, Lio/sentry/h0;->m(Ljava/lang/Throwable;Lio/sentry/L;Lio/sentry/I1;)Lio/sentry/protocol/w;

    :goto_b
    return-object v8

    :cond_4a
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :pswitch_4
    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, Lkt1;

    invoke-interface {v2, v1}, Lkt1;->resolve(Ljava/lang/Object;)V

    return-object v8

    :pswitch_5
    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, Lexpo/modules/kotlin/jni/JavaCallback;

    invoke-virtual {v2, v1}, Lexpo/modules/kotlin/jni/JavaCallback;->f(Ljava/lang/Object;)V

    return-object v8

    :pswitch_6
    check-cast v1, Lo41;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LYK0;

    invoke-virtual {v2, v1}, LYK0;->O(Lo41;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_7
    check-cast v1, Lo41;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LYK0;

    invoke-virtual {v2, v1}, LYK0;->N(Lo41;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_8
    check-cast v1, LxI0;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LyI0;

    invoke-virtual {v2, v1}, LyI0;->a(LxI0;)Llk2;

    move-result-object v1

    return-object v1

    :pswitch_9
    check-cast v1, Landroid/content/Context;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LLG0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "RN_KEYCHAIN"

    invoke-static {v1, v2}, LxT1;->a(Landroid/content/Context;Ljava/lang/String;)LuT1;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    return-object v1

    :pswitch_a
    check-cast v1, Ljava/lang/Throwable;

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LdB0;

    invoke-virtual {v2, v1}, LdB0;->j(Ljava/lang/Throwable;)V

    return-object v8

    :pswitch_b
    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LA00;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v2, Ljava/lang/String;

    :try_start_0
    const-string v3, "android.os.SystemProperties"

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const-string v4, "get"

    filled-new-array {v2, v2}, [Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const-string v3, "0"

    filled-new-array {v1, v3}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v2, v7, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v7, v1

    :catch_0
    return-object v7

    :pswitch_c
    check-cast v1, LzI0;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LUR;

    iget-object v3, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v3, LXR;

    invoke-direct {v2, v3, v1}, LUR;-><init>(LXR;LzI0;)V

    return-object v2

    :pswitch_d
    check-cast v1, Lo41;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LXR;

    invoke-virtual {v2, v1}, LXR;->o0(Lo41;)LKU1;

    move-result-object v1

    return-object v1

    :pswitch_e
    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LBr;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LBr;->a(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v1

    return-object v1

    :pswitch_f
    check-cast v1, Lgq2;

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, LQ61;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LQ61;->b(Lgq2;)V

    return-object v8

    :pswitch_10
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, Lot;->receiver:Ljava/lang/Object;

    check-cast v2, Lj0;

    iget-object v5, v2, Lj0;->p:Lw31;

    if-eqz v1, :cond_4b

    invoke-virtual {v2}, Lj0;->B0()V

    goto/16 :goto_f

    :cond_4b
    iget-object v1, v2, Lj0;->c:Ls31;

    if-eqz v1, :cond_50

    iget-object v1, v5, Lw31;->c:[Ljava/lang/Object;

    iget-object v9, v5, Lw31;->a:[J

    array-length v10, v9

    sub-int/2addr v10, v4

    if-ltz v10, :cond_4f

    move v4, v6

    :goto_c
    aget-wide v11, v9, v4

    not-long v13, v11

    const/4 v15, 0x7

    shl-long/2addr v13, v15

    and-long/2addr v13, v11

    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v13, v15

    cmp-long v13, v13, v15

    if-eqz v13, :cond_4e

    sub-int v13, v4, v10

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    const/16 v14, 0x8

    rsub-int/lit8 v13, v13, 0x8

    move v15, v6

    :goto_d
    if-ge v15, v13, :cond_4d

    const-wide/16 v16, 0xff

    and-long v16, v11, v16

    const-wide/16 v18, 0x80

    cmp-long v16, v16, v18

    if-gez v16, :cond_4c

    shl-int/lit8 v16, v4, 0x3

    add-int v16, v16, v15

    aget-object v16, v1, v16

    move-object/from16 v6, v16

    check-cast v6, LFr1;

    move/from16 p1, v14

    invoke-virtual {v2}, Lg11;->getCoroutineScope()LSG;

    move-result-object v14

    new-instance v0, Ld0;

    invoke-direct {v0, v2, v6, v7}, Ld0;-><init>(Lj0;LFr1;LyF;)V

    invoke-static {v14, v7, v7, v0, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_e

    :cond_4c
    move/from16 p1, v14

    :goto_e
    shr-long v11, v11, p1

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p0

    move/from16 v14, p1

    const/4 v6, 0x0

    goto :goto_d

    :cond_4d
    move v0, v14

    if-ne v13, v0, :cond_4f

    :cond_4e
    if-eq v4, v10, :cond_4f

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v0, p0

    const/4 v6, 0x0

    goto :goto_c

    :cond_4f
    iget-object v0, v2, Lj0;->r:LFr1;

    if-eqz v0, :cond_50

    invoke-virtual {v2}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v4, Le0;

    invoke-direct {v4, v2, v0, v7}, Le0;-><init>(Lj0;LFr1;LyF;)V

    invoke-static {v1, v7, v7, v4, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_50
    invoke-virtual {v5}, Lw31;->a()V

    iput-object v7, v2, Lj0;->r:LFr1;

    invoke-virtual {v2}, Lj0;->C0()V

    :goto_f
    return-object v8

    :pswitch_data_0
    .packed-switch 0x0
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
