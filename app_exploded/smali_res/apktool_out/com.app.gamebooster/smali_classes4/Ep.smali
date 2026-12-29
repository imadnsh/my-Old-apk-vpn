.class public final LEp;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LhN0;

.field public b:LhN0;

.field public c:LhN0;

.field public d:LhN0;

.field public e:LhN0;

.field public f:LhN0;

.field public g:LhN0;

.field public h:LhN0;

.field public i:LhN0;

.field public j:LhN0;

.field public k:LhN0;

.field public l:LhN0;

.field public m:LhN0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, LEp;->a:LhN0;

    iput-object v0, p0, LEp;->b:LhN0;

    iput-object v0, p0, LEp;->c:LhN0;

    iput-object v0, p0, LEp;->d:LhN0;

    iput-object v0, p0, LEp;->e:LhN0;

    iput-object v0, p0, LEp;->f:LhN0;

    iput-object v0, p0, LEp;->g:LhN0;

    iput-object v0, p0, LEp;->h:LhN0;

    iput-object v0, p0, LEp;->i:LhN0;

    iput-object v0, p0, LEp;->j:LhN0;

    iput-object v0, p0, LEp;->k:LhN0;

    iput-object v0, p0, LEp;->l:LhN0;

    iput-object v0, p0, LEp;->m:LhN0;

    return-void
.end method

.method public static a(LAG;LAG;LAG;LAG;FF)LXC;
    .locals 14

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    iget v3, p0, LAG;->b:F

    iget v4, v1, LAG;->b:F

    add-float v5, v3, v4

    iget p0, p0, LAG;->a:F

    iget v6, p1, LAG;->a:F

    add-float v7, p0, v6

    iget v0, p1, LAG;->b:F

    iget v8, v2, LAG;->b:F

    add-float v9, v0, v8

    iget v1, v1, LAG;->a:F

    iget v2, v2, LAG;->a:F

    add-float v10, v1, v2

    const/4 v11, 0x0

    cmpl-float v12, v5, v11

    const/high16 v13, 0x3f800000    # 1.0f

    if-lez v12, :cond_0

    div-float v5, p5, v5

    invoke-static {v5, v13}, Ljava/lang/Math;->min(FF)F

    move-result v5

    goto :goto_0

    :cond_0
    move v5, v11

    :goto_0
    cmpl-float v12, v7, v11

    if-lez v12, :cond_1

    div-float v7, p4, v7

    invoke-static {v7, v13}, Ljava/lang/Math;->min(FF)F

    move-result v7

    goto :goto_1

    :cond_1
    move v7, v11

    :goto_1
    cmpl-float v12, v9, v11

    if-lez v12, :cond_2

    div-float v9, p5, v9

    invoke-static {v9, v13}, Ljava/lang/Math;->min(FF)F

    move-result v9

    goto :goto_2

    :cond_2
    move v9, v11

    :goto_2
    cmpl-float v12, v10, v11

    if-lez v12, :cond_3

    div-float v10, p4, v10

    invoke-static {v10, v13}, Ljava/lang/Math;->min(FF)F

    move-result v11

    :cond_3
    new-instance v10, LXC;

    new-instance v12, LAG;

    invoke-static {v7, v5}, Ljava/lang/Math;->min(FF)F

    move-result v13

    mul-float/2addr v13, p0

    invoke-static {v7, v5}, Ljava/lang/Math;->min(FF)F

    move-result p0

    mul-float/2addr p0, v3

    invoke-direct {v12, v13, p0}, LAG;-><init>(FF)V

    new-instance p0, LAG;

    invoke-static {v9, v7}, Ljava/lang/Math;->min(FF)F

    move-result v3

    mul-float/2addr v3, v6

    invoke-static {v9, v7}, Ljava/lang/Math;->min(FF)F

    move-result v6

    mul-float/2addr v6, v0

    invoke-direct {p0, v3, v6}, LAG;-><init>(FF)V

    new-instance v0, LAG;

    invoke-static {v11, v5}, Ljava/lang/Math;->min(FF)F

    move-result v3

    mul-float/2addr v3, v1

    invoke-static {v11, v5}, Ljava/lang/Math;->min(FF)F

    move-result v1

    mul-float/2addr v1, v4

    invoke-direct {v0, v3, v1}, LAG;-><init>(FF)V

    new-instance v1, LAG;

    invoke-static {v11, v9}, Ljava/lang/Math;->min(FF)F

    move-result v3

    mul-float/2addr v3, v2

    invoke-static {v11, v9}, Ljava/lang/Math;->min(FF)F

    move-result v2

    mul-float/2addr v2, v8

    invoke-direct {v1, v3, v2}, LAG;-><init>(FF)V

    invoke-direct {v10, v12, p0, v0, v1}, LXC;-><init>(LAG;LAG;LAG;LAG;)V

    return-object v10
.end method


# virtual methods
.method public final b(LDp;)LhN0;
    .locals 1

    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    iget-object p1, p0, LEp;->j:LhN0;

    return-object p1

    :pswitch_1
    iget-object p1, p0, LEp;->k:LhN0;

    return-object p1

    :pswitch_2
    iget-object p1, p0, LEp;->l:LhN0;

    return-object p1

    :pswitch_3
    iget-object p1, p0, LEp;->m:LhN0;

    return-object p1

    :pswitch_4
    iget-object p1, p0, LEp;->i:LhN0;

    return-object p1

    :pswitch_5
    iget-object p1, p0, LEp;->h:LhN0;

    return-object p1

    :pswitch_6
    iget-object p1, p0, LEp;->g:LhN0;

    return-object p1

    :pswitch_7
    iget-object p1, p0, LEp;->f:LhN0;

    return-object p1

    :pswitch_8
    iget-object p1, p0, LEp;->d:LhN0;

    return-object p1

    :pswitch_9
    iget-object p1, p0, LEp;->e:LhN0;

    return-object p1

    :pswitch_a
    iget-object p1, p0, LEp;->c:LhN0;

    return-object p1

    :pswitch_b
    iget-object p1, p0, LEp;->b:LhN0;

    return-object p1

    :pswitch_c
    iget-object p1, p0, LEp;->a:LhN0;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

.method public final c()Z
    .locals 1

    iget-object v0, p0, LEp;->a:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->b:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->c:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->d:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->e:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->f:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->g:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->h:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->i:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->j:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->k:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->l:LhN0;

    if-nez v0, :cond_1

    iget-object v0, p0, LEp;->m:LhN0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final d(ILandroid/content/Context;FF)LXC;
    .locals 7

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LAG;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, LAG;-><init>(FF)V

    if-eqz p1, :cond_12

    const/4 v1, 0x1

    if-ne p1, v1, :cond_11

    const-string p1, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const/4 v2, 0x0

    invoke-virtual {p2, p1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    invoke-interface {p1, p2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, LEp;->l:LhN0;

    if-nez p1, :cond_0

    iget-object p1, p0, LEp;->g:LhN0;

    if-nez p1, :cond_0

    iget-object p1, p0, LEp;->c:LhN0;

    if-nez p1, :cond_0

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_0
    if-eqz p1, :cond_1

    new-instance p2, LAG;

    invoke-direct {p2, p1, p3, p4}, LAG;-><init>(LhN0;FF)V

    move-object v1, p2

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    iget-object p1, p0, LEp;->j:LhN0;

    if-nez p1, :cond_2

    iget-object p1, p0, LEp;->f:LhN0;

    if-nez p1, :cond_2

    iget-object p1, p0, LEp;->b:LhN0;

    if-nez p1, :cond_2

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_2
    if-eqz p1, :cond_3

    new-instance p2, LAG;

    invoke-direct {p2, p1, p3, p4}, LAG;-><init>(LhN0;FF)V

    move-object v2, p2

    goto :goto_1

    :cond_3
    move-object v2, v0

    :goto_1
    iget-object p1, p0, LEp;->m:LhN0;

    if-nez p1, :cond_4

    iget-object p1, p0, LEp;->i:LhN0;

    if-nez p1, :cond_4

    iget-object p1, p0, LEp;->e:LhN0;

    if-nez p1, :cond_4

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_4
    if-eqz p1, :cond_5

    new-instance p2, LAG;

    invoke-direct {p2, p1, p3, p4}, LAG;-><init>(LhN0;FF)V

    move-object v3, p2

    goto :goto_2

    :cond_5
    move-object v3, v0

    :goto_2
    iget-object p1, p0, LEp;->k:LhN0;

    if-nez p1, :cond_6

    iget-object p1, p0, LEp;->h:LhN0;

    if-nez p1, :cond_6

    iget-object p1, p0, LEp;->d:LhN0;

    if-nez p1, :cond_6

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_6
    if-eqz p1, :cond_7

    new-instance v0, LAG;

    invoke-direct {v0, p1, p3, p4}, LAG;-><init>(LhN0;FF)V

    :cond_7
    move v5, p3

    move v6, p4

    move-object v4, v0

    invoke-static/range {v1 .. v6}, LEp;->a(LAG;LAG;LAG;LAG;FF)LXC;

    move-result-object p1

    return-object p1

    :cond_8
    move v4, p3

    move v5, p4

    iget-object p1, p0, LEp;->l:LhN0;

    if-nez p1, :cond_9

    iget-object p1, p0, LEp;->g:LhN0;

    if-nez p1, :cond_9

    iget-object p1, p0, LEp;->b:LhN0;

    if-nez p1, :cond_9

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_9
    if-eqz p1, :cond_a

    new-instance p2, LAG;

    invoke-direct {p2, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    goto :goto_3

    :cond_a
    move-object p2, v0

    :goto_3
    iget-object p1, p0, LEp;->j:LhN0;

    if-nez p1, :cond_b

    iget-object p1, p0, LEp;->f:LhN0;

    if-nez p1, :cond_b

    iget-object p1, p0, LEp;->c:LhN0;

    if-nez p1, :cond_b

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_b
    if-eqz p1, :cond_c

    new-instance p3, LAG;

    invoke-direct {p3, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    move-object v1, p3

    goto :goto_4

    :cond_c
    move-object v1, v0

    :goto_4
    iget-object p1, p0, LEp;->m:LhN0;

    if-nez p1, :cond_d

    iget-object p1, p0, LEp;->h:LhN0;

    if-nez p1, :cond_d

    iget-object p1, p0, LEp;->d:LhN0;

    if-nez p1, :cond_d

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_d
    if-eqz p1, :cond_e

    new-instance p3, LAG;

    invoke-direct {p3, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    move-object v2, p3

    goto :goto_5

    :cond_e
    move-object v2, v0

    :goto_5
    iget-object p1, p0, LEp;->k:LhN0;

    if-nez p1, :cond_f

    iget-object p1, p0, LEp;->i:LhN0;

    if-nez p1, :cond_f

    iget-object p1, p0, LEp;->e:LhN0;

    if-nez p1, :cond_f

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_f
    if-eqz p1, :cond_10

    new-instance v0, LAG;

    invoke-direct {v0, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    :cond_10
    move-object v3, v0

    move-object v0, p2

    invoke-static/range {v0 .. v5}, LEp;->a(LAG;LAG;LAG;LAG;FF)LXC;

    move-result-object p1

    return-object p1

    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Expected?.resolved layout direction"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    move v4, p3

    move v5, p4

    iget-object p1, p0, LEp;->j:LhN0;

    if-nez p1, :cond_13

    iget-object p1, p0, LEp;->f:LhN0;

    if-nez p1, :cond_13

    iget-object p1, p0, LEp;->b:LhN0;

    if-nez p1, :cond_13

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_13
    if-eqz p1, :cond_14

    new-instance p2, LAG;

    invoke-direct {p2, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    goto :goto_6

    :cond_14
    move-object p2, v0

    :goto_6
    iget-object p1, p0, LEp;->l:LhN0;

    if-nez p1, :cond_15

    iget-object p1, p0, LEp;->g:LhN0;

    if-nez p1, :cond_15

    iget-object p1, p0, LEp;->c:LhN0;

    if-nez p1, :cond_15

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_15
    if-eqz p1, :cond_16

    new-instance p3, LAG;

    invoke-direct {p3, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    move-object v1, p3

    goto :goto_7

    :cond_16
    move-object v1, v0

    :goto_7
    iget-object p1, p0, LEp;->k:LhN0;

    if-nez p1, :cond_17

    iget-object p1, p0, LEp;->h:LhN0;

    if-nez p1, :cond_17

    iget-object p1, p0, LEp;->d:LhN0;

    if-nez p1, :cond_17

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_17
    if-eqz p1, :cond_18

    new-instance p3, LAG;

    invoke-direct {p3, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    move-object v2, p3

    goto :goto_8

    :cond_18
    move-object v2, v0

    :goto_8
    iget-object p1, p0, LEp;->m:LhN0;

    if-nez p1, :cond_19

    iget-object p1, p0, LEp;->i:LhN0;

    if-nez p1, :cond_19

    iget-object p1, p0, LEp;->e:LhN0;

    if-nez p1, :cond_19

    iget-object p1, p0, LEp;->a:LhN0;

    :cond_19
    if-eqz p1, :cond_1a

    new-instance v0, LAG;

    invoke-direct {v0, p1, v4, v5}, LAG;-><init>(LhN0;FF)V

    :cond_1a
    move-object v3, v0

    move-object v0, p2

    invoke-static/range {v0 .. v5}, LEp;->a(LAG;LAG;LAG;LAG;FF)LXC;

    move-result-object p1

    return-object p1
.end method

.method public final e(LDp;LhN0;)V
    .locals 1

    const-string v0, "property"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    iput-object p2, p0, LEp;->j:LhN0;

    return-void

    :pswitch_1
    iput-object p2, p0, LEp;->k:LhN0;

    return-void

    :pswitch_2
    iput-object p2, p0, LEp;->l:LhN0;

    return-void

    :pswitch_3
    iput-object p2, p0, LEp;->m:LhN0;

    return-void

    :pswitch_4
    iput-object p2, p0, LEp;->i:LhN0;

    return-void

    :pswitch_5
    iput-object p2, p0, LEp;->h:LhN0;

    return-void

    :pswitch_6
    iput-object p2, p0, LEp;->g:LhN0;

    return-void

    :pswitch_7
    iput-object p2, p0, LEp;->f:LhN0;

    return-void

    :pswitch_8
    iput-object p2, p0, LEp;->d:LhN0;

    return-void

    :pswitch_9
    iput-object p2, p0, LEp;->e:LhN0;

    return-void

    :pswitch_a
    iput-object p2, p0, LEp;->c:LhN0;

    return-void

    :pswitch_b
    iput-object p2, p0, LEp;->b:LhN0;

    return-void

    :pswitch_c
    iput-object p2, p0, LEp;->a:LhN0;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LEp;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LEp;

    iget-object v1, p0, LEp;->a:LhN0;

    iget-object v3, p1, LEp;->a:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LEp;->b:LhN0;

    iget-object v3, p1, LEp;->b:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LEp;->c:LhN0;

    iget-object v3, p1, LEp;->c:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LEp;->d:LhN0;

    iget-object v3, p1, LEp;->d:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, LEp;->e:LhN0;

    iget-object v3, p1, LEp;->e:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, LEp;->f:LhN0;

    iget-object v3, p1, LEp;->f:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, LEp;->g:LhN0;

    iget-object v3, p1, LEp;->g:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, LEp;->h:LhN0;

    iget-object v3, p1, LEp;->h:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, LEp;->i:LhN0;

    iget-object v3, p1, LEp;->i:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, LEp;->j:LhN0;

    iget-object v3, p1, LEp;->j:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, LEp;->k:LhN0;

    iget-object v3, p1, LEp;->k:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, LEp;->l:LhN0;

    iget-object v3, p1, LEp;->l:LhN0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, LEp;->m:LhN0;

    iget-object p1, p1, LEp;->m:LhN0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_e

    return v2

    :cond_e
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LEp;->a:LhN0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LhN0;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->b:LhN0;

    if-nez v2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->c:LhN0;

    if-nez v2, :cond_2

    move v2, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->d:LhN0;

    if-nez v2, :cond_3

    move v2, v1

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->e:LhN0;

    if-nez v2, :cond_4

    move v2, v1

    goto :goto_4

    :cond_4
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->f:LhN0;

    if-nez v2, :cond_5

    move v2, v1

    goto :goto_5

    :cond_5
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_5
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->g:LhN0;

    if-nez v2, :cond_6

    move v2, v1

    goto :goto_6

    :cond_6
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->h:LhN0;

    if-nez v2, :cond_7

    move v2, v1

    goto :goto_7

    :cond_7
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_7
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->i:LhN0;

    if-nez v2, :cond_8

    move v2, v1

    goto :goto_8

    :cond_8
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_8
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->j:LhN0;

    if-nez v2, :cond_9

    move v2, v1

    goto :goto_9

    :cond_9
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_9
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->k:LhN0;

    if-nez v2, :cond_a

    move v2, v1

    goto :goto_a

    :cond_a
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_a
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->l:LhN0;

    if-nez v2, :cond_b

    move v2, v1

    goto :goto_b

    :cond_b
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v2

    :goto_b
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, LEp;->m:LhN0;

    if-nez v2, :cond_c

    goto :goto_c

    :cond_c
    invoke-virtual {v2}, LhN0;->hashCode()I

    move-result v1

    :goto_c
    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 15

    iget-object v0, p0, LEp;->a:LhN0;

    iget-object v1, p0, LEp;->b:LhN0;

    iget-object v2, p0, LEp;->c:LhN0;

    iget-object v3, p0, LEp;->d:LhN0;

    iget-object v4, p0, LEp;->e:LhN0;

    iget-object v5, p0, LEp;->f:LhN0;

    iget-object v6, p0, LEp;->g:LhN0;

    iget-object v7, p0, LEp;->h:LhN0;

    iget-object v8, p0, LEp;->i:LhN0;

    iget-object v9, p0, LEp;->j:LhN0;

    iget-object v10, p0, LEp;->k:LhN0;

    iget-object v11, p0, LEp;->l:LhN0;

    iget-object v12, p0, LEp;->m:LhN0;

    new-instance v13, Ljava/lang/StringBuilder;

    const-string v14, "BorderRadiusStyle(uniform="

    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", topLeft="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", topRight="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", bottomLeft="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", bottomRight="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", topStart="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", topEnd="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", bottomStart="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", bottomEnd="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", startStart="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", startEnd="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", endStart="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", endEnd="

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
