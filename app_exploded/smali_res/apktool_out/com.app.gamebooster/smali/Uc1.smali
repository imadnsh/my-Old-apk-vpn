.class public final LUc1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LUc1;->i:I

    iput-object p1, p0, LUc1;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LUc1;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/util/ArrayList;

    const-string v0, "mViews"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/v;

    iget-object v1, v0, Lio/sentry/android/replay/v;->b:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, v0, Lio/sentry/android/replay/v;->d:Lio/sentry/android/replay/u;

    invoke-virtual {v0, p1}, Lio/sentry/android/replay/u;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x0

    invoke-static {v1, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    return-object v0

    :catchall_0
    move-exception p1

    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v1, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LX32;

    iget-object v1, v0, LX32;->c:Lnu;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Lnu;->j(Ljava/lang/Throwable;)Z

    :cond_0
    const/4 p1, 0x0

    iput-object p1, v0, LX32;->c:Lnu;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Lvi0;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LBU1;

    iget v1, v0, LBU1;->a:F

    check-cast p1, LBI1;

    invoke-virtual {p1, v1}, LBI1;->o(F)V

    iget v1, v0, LBU1;->b:F

    invoke-virtual {p1, v1}, LBI1;->q(F)V

    iget v1, v0, LBU1;->c:F

    invoke-virtual {p1, v1}, LBI1;->c(F)V

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LBI1;->y(F)V

    iget v2, v0, LBU1;->d:F

    invoke-virtual {p1, v2}, LBI1;->t(F)V

    invoke-virtual {p1, v1}, LBI1;->m(F)V

    iget v1, v0, LBU1;->e:F

    iget v2, p1, LBI1;->j:F

    cmpg-float v2, v2, v1

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    iget v2, p1, LBI1;->a:I

    or-int/lit16 v2, v2, 0x400

    iput v2, p1, LBI1;->a:I

    iput v1, p1, LBI1;->j:F

    :goto_0
    iget v1, v0, LBU1;->f:F

    invoke-virtual {p1, v1}, LBI1;->j(F)V

    iget-wide v1, v0, LBU1;->g:J

    invoke-virtual {p1, v1, v2}, LBI1;->x(J)V

    iget-object v1, v0, LBU1;->h:LAS1;

    invoke-virtual {p1, v1}, LBI1;->v(LAS1;)V

    iget-boolean v1, v0, LBU1;->i:Z

    invoke-virtual {p1, v1}, LBI1;->k(Z)V

    iget-wide v1, v0, LBU1;->j:J

    invoke-virtual {p1, v1, v2}, LBI1;->f(J)V

    iget-wide v1, v0, LBU1;->k:J

    invoke-virtual {p1, v1, v2}, LBI1;->w(J)V

    iget v1, p1, LBI1;->o:I

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    iget v1, p1, LBI1;->a:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p1, LBI1;->a:I

    const/4 v1, 0x0

    iput v1, p1, LBI1;->o:I

    :goto_1
    iget v0, v0, LBU1;->l:I

    iget v1, p1, LBI1;->s:I

    if-ne v1, v0, :cond_3

    goto :goto_2

    :cond_3
    iget v1, p1, LBI1;->a:I

    const/high16 v2, 0x80000

    or-int/2addr v1, v2

    iput v1, p1, LBI1;->a:I

    iput v0, p1, LBI1;->s:I

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, Lvi0;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LtS1;

    iget v1, v0, LtS1;->a:F

    check-cast p1, LBI1;

    invoke-virtual {p1}, LBI1;->getDensity()F

    move-result v2

    mul-float/2addr v2, v1

    invoke-virtual {p1, v2}, LBI1;->t(F)V

    iget-object v1, v0, LtS1;->b:LAS1;

    invoke-virtual {p1, v1}, LBI1;->v(LAS1;)V

    iget-boolean v1, v0, LtS1;->c:Z

    invoke-virtual {p1, v1}, LBI1;->k(Z)V

    iget-wide v1, v0, LtS1;->d:J

    invoke-virtual {p1, v1, v2}, LBI1;->f(J)V

    iget-wide v0, v0, LtS1;->e:J

    invoke-virtual {p1, v0, v1}, LBI1;->w(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, LUc1;->j:Ljava/lang/Object;

    check-cast p1, LZA0;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, Ljava/util/List;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LeM0;

    invoke-virtual {v0}, LeM0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_5
    check-cast p1, LYP1;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LqJ1;

    iget v0, v0, LqJ1;->a:I

    invoke-static {p1, v0}, LWP1;->d(LYP1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LP31;

    if-ne p1, v0, :cond_4

    const-string p1, "(this)"

    goto :goto_3

    :cond_4
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_3
    return-object p1

    :pswitch_7
    check-cast p1, LIW;

    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, Lhl1;

    invoke-virtual {v0, p1}, Lhl1;->e(LIW;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_8
    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LF31;

    if-ne p1, v0, :cond_5

    const-string p1, "(this)"

    goto :goto_4

    :cond_5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_4
    return-object p1

    :pswitch_9
    iget-object v0, p0, LUc1;->j:Ljava/lang/Object;

    check-cast v0, LE31;

    if-ne p1, v0, :cond_6

    const-string p1, "(this)"

    goto :goto_5

    :cond_6
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_5
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
