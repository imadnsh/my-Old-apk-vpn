.class public final LT62;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:F

.field public b:Z

.field public c:Z

.field public d:F

.field public e:I

.field public f:Z

.field public g:I

.field public h:F

.field public i:I

.field public j:F

.field public k:F

.field public l:F

.field public m:LJ92;

.field public n:F

.field public o:F

.field public p:F

.field public q:I

.field public r:Z

.field public s:Z

.field public t:Lty1;

.field public u:Luy1;

.field public v:I

.field public w:I

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:F


# direct methods
.method public static a(LCV0;)LT62;
    .locals 10

    new-instance v0, LT62;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/high16 v1, 0x7fc00000    # Float.NaN

    iput v1, v0, LT62;->a:F

    const/4 v2, 0x0

    iput-boolean v2, v0, LT62;->b:Z

    const/4 v3, 0x1

    iput-boolean v3, v0, LT62;->c:Z

    iput v1, v0, LT62;->d:F

    iput-boolean v2, v0, LT62;->f:Z

    iput v1, v0, LT62;->h:F

    const/4 v4, -0x1

    iput v4, v0, LT62;->i:I

    const/high16 v5, -0x40800000    # -1.0f

    iput v5, v0, LT62;->j:F

    iput v5, v0, LT62;->k:F

    iput v1, v0, LT62;->l:F

    sget-object v5, LJ92;->b:LJ92;

    iput-object v5, v0, LT62;->m:LJ92;

    const/4 v5, 0x0

    iput v5, v0, LT62;->n:F

    iput v5, v0, LT62;->o:F

    iput v5, v0, LT62;->p:F

    const/high16 v5, 0x55000000

    iput v5, v0, LT62;->q:I

    iput-boolean v2, v0, LT62;->r:Z

    iput-boolean v2, v0, LT62;->s:Z

    const/4 v5, 0x0

    iput-object v5, v0, LT62;->t:Lty1;

    iput-object v5, v0, LT62;->u:Luy1;

    iput v4, v0, LT62;->v:I

    iput v4, v0, LT62;->w:I

    iput-object v5, v0, LT62;->x:Ljava/lang/String;

    iput-object v5, v0, LT62;->y:Ljava/lang/String;

    iput v1, v0, LT62;->z:F

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_26

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBV0;

    invoke-interface {v1}, LBV0;->getKey()I

    move-result v6

    packed-switch v6, :pswitch_data_0

    :pswitch_0
    goto :goto_0

    :pswitch_1
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    iget v6, v0, LT62;->d:F

    cmpl-float v6, v1, v6

    if-eqz v6, :cond_0

    iput v1, v0, LT62;->d:F

    iget v1, v0, LT62;->j:F

    invoke-virtual {v0, v1}, LT62;->e(F)V

    iget v1, v0, LT62;->k:F

    invoke-virtual {v0, v1}, LT62;->f(F)V

    goto :goto_0

    :pswitch_2
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    const-string v6, "none"

    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    goto :goto_1

    :cond_1
    const-string v6, "uppercase"

    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    sget-object v1, LJ92;->c:LJ92;

    iput-object v1, v0, LT62;->m:LJ92;

    goto :goto_0

    :cond_2
    const-string v6, "lowercase"

    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    sget-object v1, LJ92;->d:LJ92;

    iput-object v1, v0, LT62;->m:LJ92;

    goto :goto_0

    :cond_3
    const-string v6, "capitalize"

    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    sget-object v1, LJ92;->e:LJ92;

    iput-object v1, v0, LT62;->m:LJ92;

    goto :goto_0

    :cond_4
    const-string v6, "Invalid textTransform: "

    invoke-virtual {v6, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v6, "ReactNative"

    invoke-static {v6, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, LJ92;->b:LJ92;

    iput-object v1, v0, LT62;->m:LJ92;

    goto :goto_0

    :cond_5
    :goto_1
    sget-object v1, LJ92;->b:LJ92;

    iput-object v1, v0, LT62;->m:LJ92;

    goto :goto_0

    :pswitch_3
    invoke-static {}, Luy1;->values()[Luy1;

    move-result-object v6

    invoke-interface {v1}, LBV0;->d()I

    move-result v1

    aget-object v1, v6, v1

    iput-object v1, v0, LT62;->u:Luy1;

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_6

    iput-object v5, v0, LT62;->t:Lty1;

    goto/16 :goto_0

    :cond_6
    invoke-static {v1}, Lty1;->a(Ljava/lang/String;)Lty1;

    move-result-object v1

    iput-object v1, v0, LT62;->t:Lty1;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LT62;->c(Ljava/lang/String;)I

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    iput v1, v0, LT62;->o:F

    goto/16 :goto_0

    :pswitch_7
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    invoke-static {v1}, Lth0;->X(F)F

    move-result v1

    iput v1, v0, LT62;->n:F

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {v1}, LBV0;->d()I

    move-result v1

    iget v6, v0, LT62;->q:I

    if-eq v1, v6, :cond_0

    iput v1, v0, LT62;->q:I

    goto/16 :goto_0

    :pswitch_9
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    iget v6, v0, LT62;->p:F

    cmpl-float v6, v1, v6

    if-eqz v6, :cond_0

    iput v1, v0, LT62;->p:F

    goto/16 :goto_0

    :pswitch_a
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    iput-boolean v2, v0, LT62;->r:Z

    iput-boolean v2, v0, LT62;->s:Z

    if-eqz v1, :cond_0

    const-string v6, "-"

    invoke-virtual {v1, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v6, v1

    move v7, v2

    :goto_2
    if-ge v7, v6, :cond_0

    aget-object v8, v1, v7

    const-string v9, "underline"

    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    iput-boolean v3, v0, LT62;->r:Z

    goto :goto_3

    :cond_7
    const-string v9, "strikethrough"

    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    iput-boolean v3, v0, LT62;->s:Z

    :cond_8
    :goto_3
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :pswitch_b
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    invoke-virtual {v0, v1}, LT62;->f(F)V

    goto/16 :goto_0

    :pswitch_c
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    iput v1, v0, LT62;->l:F

    goto/16 :goto_0

    :pswitch_d
    invoke-interface {v1}, LBV0;->f()Z

    move-result v1

    iget-boolean v6, v0, LT62;->c:Z

    if-eq v1, v6, :cond_0

    iput-boolean v1, v0, LT62;->c:Z

    iget v1, v0, LT62;->j:F

    invoke-virtual {v0, v1}, LT62;->e(F)V

    iget v1, v0, LT62;->k:F

    invoke-virtual {v0, v1}, LT62;->f(F)V

    goto/16 :goto_0

    :pswitch_e
    invoke-interface {v1}, LBV0;->e()LCV0;

    move-result-object v1

    if-eqz v1, :cond_25

    invoke-interface {v1}, LCV0;->getCount()I

    move-result v6

    if-nez v6, :cond_9

    goto/16 :goto_7

    :cond_9
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_24

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LBV0;

    invoke-interface {v7}, LBV0;->c()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_a

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_0

    :goto_5
    move v7, v4

    goto/16 :goto_6

    :sswitch_0
    const-string v8, "stylistic-seventeen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_b

    goto :goto_5

    :cond_b
    const/16 v7, 0x18

    goto/16 :goto_6

    :sswitch_1
    const-string v8, "stylistic-fourteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_c

    goto :goto_5

    :cond_c
    const/16 v7, 0x17

    goto/16 :goto_6

    :sswitch_2
    const-string v8, "stylistic-nineteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_d

    goto :goto_5

    :cond_d
    const/16 v7, 0x16

    goto/16 :goto_6

    :sswitch_3
    const-string v8, "small-caps"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_e

    goto :goto_5

    :cond_e
    const/16 v7, 0x15

    goto/16 :goto_6

    :sswitch_4
    const-string v8, "stylistic-twenty"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_f

    goto :goto_5

    :cond_f
    const/16 v7, 0x14

    goto/16 :goto_6

    :sswitch_5
    const-string v8, "stylistic-twelve"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_10

    goto :goto_5

    :cond_10
    const/16 v7, 0x13

    goto/16 :goto_6

    :sswitch_6
    const-string v8, "stylistic-sixteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_11

    goto :goto_5

    :cond_11
    const/16 v7, 0x12

    goto/16 :goto_6

    :sswitch_7
    const-string v8, "stylistic-two"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_12

    goto :goto_5

    :cond_12
    const/16 v7, 0x11

    goto/16 :goto_6

    :sswitch_8
    const-string v8, "stylistic-ten"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_13

    goto :goto_5

    :cond_13
    const/16 v7, 0x10

    goto/16 :goto_6

    :sswitch_9
    const-string v8, "stylistic-six"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_14

    goto/16 :goto_5

    :cond_14
    const/16 v7, 0xf

    goto/16 :goto_6

    :sswitch_a
    const-string v8, "stylistic-one"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    goto/16 :goto_5

    :cond_15
    const/16 v7, 0xe

    goto/16 :goto_6

    :sswitch_b
    const-string v8, "stylistic-nine"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_16

    goto/16 :goto_5

    :cond_16
    const/16 v7, 0xd

    goto/16 :goto_6

    :sswitch_c
    const-string v8, "stylistic-four"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_17

    goto/16 :goto_5

    :cond_17
    const/16 v7, 0xc

    goto/16 :goto_6

    :sswitch_d
    const-string v8, "stylistic-five"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_18

    goto/16 :goto_5

    :cond_18
    const/16 v7, 0xb

    goto/16 :goto_6

    :sswitch_e
    const-string v8, "stylistic-eleven"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_19

    goto/16 :goto_5

    :cond_19
    const/16 v7, 0xa

    goto/16 :goto_6

    :sswitch_f
    const-string v8, "stylistic-three"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1a

    goto/16 :goto_5

    :cond_1a
    const/16 v7, 0x9

    goto/16 :goto_6

    :sswitch_10
    const-string v8, "stylistic-seven"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1b

    goto/16 :goto_5

    :cond_1b
    const/16 v7, 0x8

    goto/16 :goto_6

    :sswitch_11
    const-string v8, "stylistic-eight"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1c

    goto/16 :goto_5

    :cond_1c
    const/4 v7, 0x7

    goto :goto_6

    :sswitch_12
    const-string v8, "oldstyle-nums"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1d

    goto/16 :goto_5

    :cond_1d
    const/4 v7, 0x6

    goto :goto_6

    :sswitch_13
    const-string v8, "tabular-nums"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1e

    goto/16 :goto_5

    :cond_1e
    const/4 v7, 0x5

    goto :goto_6

    :sswitch_14
    const-string v8, "lining-nums"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    goto/16 :goto_5

    :cond_1f
    const/4 v7, 0x4

    goto :goto_6

    :sswitch_15
    const-string v8, "proportional-nums"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_20

    goto/16 :goto_5

    :cond_20
    const/4 v7, 0x3

    goto :goto_6

    :sswitch_16
    const-string v8, "stylistic-eighteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_21

    goto/16 :goto_5

    :cond_21
    const/4 v7, 0x2

    goto :goto_6

    :sswitch_17
    const-string v8, "stylistic-fifteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_22

    goto/16 :goto_5

    :cond_22
    move v7, v3

    goto :goto_6

    :sswitch_18
    const-string v8, "stylistic-thirteen"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_23

    goto/16 :goto_5

    :cond_23
    move v7, v2

    :goto_6
    packed-switch v7, :pswitch_data_1

    goto/16 :goto_4

    :pswitch_f
    const-string v7, "\'ss17\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_10
    const-string v7, "\'ss14\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_11
    const-string v7, "\'ss19\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_12
    const-string v7, "\'smcp\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_13
    const-string v7, "\'ss20\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_14
    const-string v7, "\'ss12\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_15
    const-string v7, "\'ss16\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_16
    const-string v7, "\'ss02\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_17
    const-string v7, "\'ss10\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_18
    const-string v7, "\'ss06\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_19
    const-string v7, "\'ss01\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1a
    const-string v7, "\'ss09\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1b
    const-string v7, "\'ss04\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1c
    const-string v7, "\'ss05\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1d
    const-string v7, "\'ss11\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1e
    const-string v7, "\'ss03\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_1f
    const-string v7, "\'ss07\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_20
    const-string v7, "\'ss08\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_21
    const-string v7, "\'onum\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_22
    const-string v7, "\'tnum\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_23
    const-string v7, "\'lnum\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_24
    const-string v7, "\'pnum\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_25
    const-string v7, "\'ss18\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_26
    const-string v7, "\'ss15\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_27
    const-string v7, "\'ss13\'"

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :cond_24
    const-string v1, ", "

    invoke-static {v1, v6}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LT62;->y:Ljava/lang/String;

    goto/16 :goto_0

    :cond_25
    :goto_7
    iput-object v5, v0, LT62;->y:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_28
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LFB1;->p0(Ljava/lang/String;)I

    move-result v1

    iput v1, v0, LT62;->v:I

    goto/16 :goto_0

    :pswitch_29
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LFB1;->r0(Ljava/lang/String;)I

    move-result v1

    iput v1, v0, LT62;->w:I

    goto/16 :goto_0

    :pswitch_2a
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    invoke-virtual {v0, v1}, LT62;->e(F)V

    goto/16 :goto_0

    :pswitch_2b
    invoke-interface {v1}, LBV0;->c()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LT62;->x:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_2c
    invoke-interface {v1}, LBV0;->b()D

    move-result-wide v6

    double-to-float v1, v6

    iput v1, v0, LT62;->h:F

    goto/16 :goto_0

    :pswitch_2d
    invoke-interface {v1}, LBV0;->d()I

    move-result v1

    iput-boolean v3, v0, LT62;->f:Z

    iput v1, v0, LT62;->g:I

    goto/16 :goto_0

    :pswitch_2e
    invoke-interface {v1}, LBV0;->d()I

    move-result v1

    iput-boolean v3, v0, LT62;->b:Z

    iput v1, v0, LT62;->e:I

    goto/16 :goto_0

    :cond_26
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_0
        :pswitch_29
        :pswitch_28
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x7634064c -> :sswitch_18
        -0x733f3500 -> :sswitch_17
        -0x5b760864 -> :sswitch_16
        -0x473fc7cb -> :sswitch_15
        -0x3f4391b7 -> :sswitch_14
        -0x2e038ca3 -> :sswitch_13
        -0x2751e650 -> :sswitch_12
        0x11ac52f2 -> :sswitch_11
        0x12700270 -> :sswitch_10
        0x127f6801 -> :sswitch_f
        0x24079c3e -> :sswitch_e
        0x3a60dbef -> :sswitch_d
        0x3a60f263 -> :sswitch_c
        0x3a647def -> :sswitch_b
        0x3bb0ad89 -> :sswitch_a
        0x3bb0bc05 -> :sswitch_9
        0x3bb0bf40 -> :sswitch_8
        0x3bb0c16f -> :sswitch_7
        0x3d6f745f -> :sswitch_6
        0x3e3b2c96 -> :sswitch_5
        0x3e3b33ee -> :sswitch_4
        0x468813e7 -> :sswitch_3
        0x573c3149 -> :sswitch_2
        0x62414bbd -> :sswitch_1
        0x7cff8d4a -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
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
    .end packed-switch
.end method

.method public static c(Ljava/lang/String;)I
    .locals 2

    const/4 v0, -0x1

    if-eqz p0, :cond_3

    const-string v1, "undefined"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "rtl"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const-string v1, "ltr"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p0, 0x0

    return p0

    :cond_2
    const-string v1, "Invalid layoutDirection: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "ReactNative"

    invoke-static {v1, p0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_0
    return v0
.end method


# virtual methods
.method public final b()F
    .locals 2

    iget v0, p0, LT62;->z:F

    iget v1, p0, LT62;->a:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v1, p0, LT62;->a:F

    cmpl-float v1, v0, v1

    if-lez v1, :cond_0

    return v0

    :cond_0
    iget v0, p0, LT62;->a:F

    return v0
.end method

.method public final d()F
    .locals 3

    iget-boolean v0, p0, LT62;->c:Z

    if-eqz v0, :cond_0

    iget v0, p0, LT62;->l:F

    const/high16 v1, 0x7fc00000    # Float.NaN

    invoke-static {v0, v1}, Lth0;->Y(FF)F

    move-result v0

    goto :goto_0

    :cond_0
    iget v0, p0, LT62;->l:F

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    :goto_0
    iget v1, p0, LT62;->i:I

    if-lez v1, :cond_1

    int-to-float v1, v1

    div-float/2addr v0, v1

    return v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "FontSize should be a positive value. Current value: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, LT62;->i:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e(F)V
    .locals 2

    iput p1, p0, LT62;->j:F

    const/high16 v0, -0x40800000    # -1.0f

    cmpl-float v0, p1, v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LT62;->c:Z

    if-eqz v0, :cond_0

    iget v0, p0, LT62;->d:F

    invoke-static {p1, v0}, Lth0;->Y(FF)F

    move-result p1

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    :goto_0
    double-to-float p1, v0

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    goto :goto_0

    :cond_1
    :goto_1
    float-to-int p1, p1

    iput p1, p0, LT62;->i:I

    return-void
.end method

.method public final f(F)V
    .locals 2

    iput p1, p0, LT62;->k:F

    const/high16 v0, -0x40800000    # -1.0f

    cmpl-float v0, p1, v0

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-nez v0, :cond_0

    iput v1, p0, LT62;->a:F

    return-void

    :cond_0
    iget-boolean v0, p0, LT62;->c:Z

    if-eqz v0, :cond_1

    invoke-static {p1, v1}, Lth0;->Y(FF)F

    move-result p1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    :goto_0
    iput p1, p0, LT62;->a:F

    return-void
.end method
