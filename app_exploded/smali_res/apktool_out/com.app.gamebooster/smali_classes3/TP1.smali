.class public final LTP1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/compose/ui/node/LayoutNode;

.field public final b:Lw00;

.field public final c:Lwx0;

.field public final d:LE31;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;Lw00;Lp31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTP1;->a:Landroidx/compose/ui/node/LayoutNode;

    iput-object p2, p0, LTP1;->b:Lw00;

    iput-object p3, p0, LTP1;->c:Lwx0;

    new-instance p1, LE31;

    const/4 p2, 0x2

    invoke-direct {p1, p2}, LE31;-><init>(I)V

    iput-object p1, p0, LTP1;->d:LE31;

    return-void
.end method


# virtual methods
.method public final a()LQP1;
    .locals 5

    new-instance v0, LKP1;

    invoke-direct {v0}, LKP1;-><init>()V

    new-instance v1, LQP1;

    const/4 v2, 0x0

    iget-object v3, p0, LTP1;->b:Lw00;

    iget-object v4, p0, LTP1;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v1, v3, v2, v4, v0}, LQP1;-><init>(Lg11;ZLandroidx/compose/ui/node/LayoutNode;LKP1;)V

    return-object v1
.end method

.method public final b(Landroidx/compose/ui/node/LayoutNode;LKP1;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    iget-object v2, v0, LTP1;->d:LE31;

    iget-object v3, v2, LE31;->a:[Ljava/lang/Object;

    iget v2, v2, LE31;->b:I

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v2, :cond_1b

    aget-object v6, v3, v5

    check-cast v6, La8;

    iget-object v7, v6, La8;->h:Lq31;

    iget-object v8, v6, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v6, v6, La8;->a:LT41;

    iget-object v9, v6, LT41;->b:Ljava/lang/Object;

    check-cast v9, Landroid/view/autofill/AutofillManager;

    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v10

    move-object/from16 v11, p1

    iget v12, v11, Landroidx/compose/ui/node/LayoutNode;->b:I

    if-eqz v1, :cond_1

    sget-object v14, LUP1;->E:LXP1;

    iget-object v15, v1, LKP1;->a:LO31;

    invoke-virtual {v15, v14}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_0

    const/4 v14, 0x0

    :cond_0
    check-cast v14, Lwd;

    if-eqz v14, :cond_1

    iget-object v14, v14, Lwd;->b:Ljava/lang/String;

    goto :goto_1

    :cond_1
    const/4 v14, 0x0

    :goto_1
    if-eqz v10, :cond_3

    sget-object v15, LUP1;->E:LXP1;

    iget-object v13, v10, LKP1;->a:LO31;

    invoke-virtual {v13, v15}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_2

    const/4 v13, 0x0

    :cond_2
    check-cast v13, Lwd;

    if-eqz v13, :cond_3

    iget-object v13, v13, Lwd;->b:Ljava/lang/String;

    goto :goto_2

    :cond_3
    const/4 v13, 0x0

    :goto_2
    const/4 v15, 0x1

    if-eq v14, v13, :cond_6

    if-nez v14, :cond_4

    invoke-virtual {v6, v8, v12, v15}, LT41;->y(Landroid/view/View;IZ)V

    goto :goto_3

    :cond_4
    if-nez v13, :cond_5

    invoke-virtual {v6, v8, v12, v4}, LT41;->y(Landroid/view/View;IZ)V

    goto :goto_3

    :cond_5
    sget-object v14, LUP1;->r:LXP1;

    invoke-static {v10, v14}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LT8;

    sget-object v4, LyV0;->q:LT8;

    invoke-static {v14, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-static {v13}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    move-result-object v4

    invoke-virtual {v9, v8, v12, v4}, Landroid/view/autofill/AutofillManager;->notifyValueChanged(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    :cond_6
    :goto_3
    if-eqz v1, :cond_8

    sget-object v4, LUP1;->J:LXP1;

    iget-object v13, v1, LKP1;->a:LO31;

    invoke-virtual {v13, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_7

    const/4 v4, 0x0

    :cond_7
    check-cast v4, Lkc2;

    goto :goto_4

    :cond_8
    const/4 v4, 0x0

    :goto_4
    if-eqz v10, :cond_a

    sget-object v13, LUP1;->J:LXP1;

    iget-object v14, v10, LKP1;->a:LO31;

    invoke-virtual {v14, v13}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_9

    const/4 v13, 0x0

    :cond_9
    check-cast v13, Lkc2;

    goto :goto_5

    :cond_a
    const/4 v13, 0x0

    :goto_5
    if-eq v4, v13, :cond_f

    if-nez v4, :cond_b

    invoke-virtual {v6, v8, v12, v15}, LT41;->y(Landroid/view/View;IZ)V

    goto :goto_7

    :cond_b
    if-nez v13, :cond_c

    const/4 v4, 0x0

    invoke-virtual {v6, v8, v12, v4}, LT41;->y(Landroid/view/View;IZ)V

    goto :goto_7

    :cond_c
    sget-object v4, LUP1;->r:LXP1;

    invoke-static {v10, v4}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LT8;

    sget-object v14, LyV0;->r:LT8;

    invoke-static {v4, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_e

    if-eq v4, v15, :cond_d

    const/4 v4, 0x0

    goto :goto_6

    :cond_d
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_6

    :cond_e
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_6
    if-eqz v4, :cond_f

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-static {v4}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    move-result-object v4

    invoke-virtual {v9, v8, v12, v4}, Landroid/view/autofill/AutofillManager;->notifyValueChanged(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    :cond_f
    :goto_7
    if-eqz v1, :cond_11

    sget-object v4, LUP1;->s:LXP1;

    iget-object v13, v1, LKP1;->a:LO31;

    invoke-virtual {v13, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_10

    const/4 v4, 0x0

    :cond_10
    check-cast v4, Ly9;

    goto :goto_8

    :cond_11
    const/4 v4, 0x0

    :goto_8
    if-eqz v10, :cond_13

    sget-object v13, LUP1;->s:LXP1;

    iget-object v14, v10, LKP1;->a:LO31;

    invoke-virtual {v14, v13}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_12

    const/4 v13, 0x0

    :cond_12
    check-cast v13, Ly9;

    goto :goto_9

    :cond_13
    const/4 v13, 0x0

    :goto_9
    invoke-static {v4, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_14

    if-nez v4, :cond_15

    invoke-virtual {v6, v8, v12, v15}, LT41;->y(Landroid/view/View;IZ)V

    :cond_14
    const/4 v4, 0x0

    goto :goto_a

    :cond_15
    if-nez v13, :cond_16

    const/4 v4, 0x0

    invoke-virtual {v6, v8, v12, v4}, LT41;->y(Landroid/view/View;IZ)V

    goto :goto_a

    :cond_16
    const/4 v4, 0x0

    iget-object v6, v13, Ly9;->a:Landroid/view/autofill/AutofillValue;

    invoke-virtual {v9, v8, v12, v6}, Landroid/view/autofill/AutofillManager;->notifyValueChanged(Landroid/view/View;ILandroid/view/autofill/AutofillValue;)V

    :goto_a
    if-eqz v1, :cond_17

    iget-object v6, v1, LKP1;->a:LO31;

    sget-object v8, LUP1;->q:LXP1;

    invoke-virtual {v6, v8}, LO31;->b(Ljava/lang/Object;)Z

    move-result v6

    if-ne v6, v15, :cond_17

    move v6, v15

    goto :goto_b

    :cond_17
    move v6, v4

    :goto_b
    if-eqz v10, :cond_18

    iget-object v8, v10, LKP1;->a:LO31;

    sget-object v9, LUP1;->q:LXP1;

    invoke-virtual {v8, v9}, LO31;->b(Ljava/lang/Object;)Z

    move-result v8

    if-ne v8, v15, :cond_18

    goto :goto_c

    :cond_18
    move v15, v4

    :goto_c
    if-eq v6, v15, :cond_1a

    if-eqz v15, :cond_19

    invoke-virtual {v7, v12}, Lq31;->a(I)Z

    goto :goto_d

    :cond_19
    invoke-virtual {v7, v12}, Lq31;->e(I)Z

    :cond_1a
    :goto_d
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_1b
    return-void
.end method
