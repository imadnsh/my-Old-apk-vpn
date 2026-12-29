.class public final synthetic LQk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LXk1;


# direct methods
.method public synthetic constructor <init>(LXk1;I)V
    .locals 0

    iput p2, p0, LQk1;->a:I

    iput-object p1, p0, LQk1;->b:LXk1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LQk1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQk1;->b:LXk1;

    check-cast p1, LQL0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    :try_start_0
    iget v0, v0, LXk1;->e:I

    invoke-virtual {p1, v0}, LQL0;->a(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1

    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iget-object v1, p0, LQk1;->b:LXk1;

    invoke-static {v1}, LyB2;->p(LXk1;)J

    move-result-wide v2

    iget v4, v1, LXk1;->i:F

    add-float/2addr v4, v0

    float-to-double v5, v4

    invoke-static {v5, v6}, Lfk0;->m0(D)J

    move-result-wide v5

    long-to-float v7, v5

    sub-float/2addr v4, v7

    iput v4, v1, LXk1;->i:F

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v4

    const v7, 0x38d1b717    # 1.0E-4f

    cmpg-float v4, v4, v7

    if-gez v4, :cond_1

    goto/16 :goto_6

    :cond_1
    add-long v7, v2, v5

    iget-wide v9, v1, LXk1;->h:J

    iget-wide v11, v1, LXk1;->g:J

    invoke-static/range {v7 .. v12}, Lfk0;->s(JJJ)J

    move-result-wide v4

    cmp-long v0, v7, v4

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v0, :cond_2

    move v0, v7

    goto :goto_1

    :cond_2
    move v0, v6

    :goto_1
    sub-long/2addr v4, v2

    long-to-float v2, v4

    iput v2, v1, LXk1;->j:F

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v8

    const-wide/16 v10, 0x0

    cmp-long v3, v8, v10

    const/4 v8, 0x0

    if-eqz v3, :cond_5

    iget-object v3, v1, LXk1;->G:LOl1;

    cmpl-float v9, v2, v8

    if-lez v9, :cond_3

    move v9, v7

    goto :goto_2

    :cond_3
    move v9, v6

    :goto_2
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-virtual {v3, v9}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v3, v1, LXk1;->H:LOl1;

    cmpg-float v2, v2, v8

    if-gez v2, :cond_4

    move v6, v7

    :cond_4
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_5
    iget-object v2, v1, LXk1;->p:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKk1;

    long-to-int v3, v4

    neg-int v6, v3

    invoke-virtual {v2, v6}, LKk1;->d(I)LKk1;

    move-result-object v2

    if-eqz v2, :cond_7

    iget-object v9, v1, LXk1;->b:LKk1;

    if-eqz v9, :cond_7

    invoke-virtual {v9, v6}, LKk1;->d(I)LKk1;

    move-result-object v6

    if-eqz v6, :cond_6

    iput-object v6, v1, LXk1;->b:LKk1;

    goto :goto_3

    :cond_6
    const/4 v2, 0x0

    :cond_7
    :goto_3
    if-eqz v2, :cond_8

    iget-boolean v3, v1, LXk1;->a:Z

    invoke-virtual {v1, v2, v3, v7}, LXk1;->h(LKk1;ZZ)V

    iget-object v1, v1, LXk1;->C:LV31;

    sget-object v2, LTi2;->a:LTi2;

    invoke-interface {v1, v2}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_5

    :cond_8
    iget-object v2, v1, LXk1;->d:LjG0;

    iget-object v6, v2, LjG0;->b:Ljava/lang/Object;

    check-cast v6, LXk1;

    iget-object v2, v2, LjG0;->d:Ljava/lang/Object;

    check-cast v2, LKl1;

    invoke-virtual {v6}, LXk1;->o()I

    move-result v7

    if-nez v7, :cond_9

    goto :goto_4

    :cond_9
    int-to-float v3, v3

    invoke-virtual {v6}, LXk1;->o()I

    move-result v6

    int-to-float v6, v6

    div-float v8, v3, v6

    :goto_4
    invoke-virtual {v2}, LKl1;->h()F

    move-result v3

    add-float/2addr v3, v8

    invoke-virtual {v2, v3}, LKl1;->i(F)V

    iget-object v1, v1, LXk1;->y:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_a
    :goto_5
    if-eqz v0, :cond_b

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    :cond_b
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result v0

    :goto_6
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
