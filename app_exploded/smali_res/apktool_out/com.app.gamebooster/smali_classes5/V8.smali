.class public final synthetic LV8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(FLjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LV8;->a:I

    iput p1, p0, LV8;->b:F

    iput-object p2, p0, LV8;->c:Ljava/lang/Object;

    iput-object p3, p0, LV8;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lnk2;FLkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LV8;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV8;->c:Ljava/lang/Object;

    iput p2, p0, LV8;->b:F

    iput-object p3, p0, LV8;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LV8;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV8;->c:Ljava/lang/Object;

    check-cast v0, Lnk2;

    iget-object v1, p0, LV8;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    iget-wide v4, v0, Lnk2;->b:J

    const-wide/high16 v6, -0x8000000000000000L

    cmp-long p1, v4, v6

    if-nez p1, :cond_0

    iput-wide v2, v0, Lnk2;->b:J

    :cond_0
    new-instance v7, Lld;

    iget p1, v0, Lnk2;->e:F

    invoke-direct {v7, p1}, Lld;-><init>(F)V

    const/4 v4, 0x0

    iget v5, p0, LV8;->b:F

    cmpg-float v4, v5, v4

    sget-object v8, Lnk2;->f:Lld;

    if-nez v4, :cond_1

    iget-object v4, v0, Lnk2;->a:Lmm2;

    new-instance v5, Lld;

    invoke-direct {v5, p1}, Lld;-><init>(F)V

    iget-object p1, v0, Lnk2;->c:Lld;

    invoke-interface {v4, v5, v8, p1}, Lmm2;->b(Lpd;Lpd;Lpd;)J

    move-result-wide v4

    :goto_0
    move-wide v5, v4

    goto :goto_1

    :cond_1
    iget-wide v9, v0, Lnk2;->b:J

    sub-long v9, v2, v9

    long-to-float p1, v9

    div-float/2addr p1, v5

    float-to-double v4, p1

    invoke-static {v4, v5}, Lfk0;->m0(D)J

    move-result-wide v4

    goto :goto_0

    :goto_1
    iget-object v4, v0, Lnk2;->a:Lmm2;

    iget-object v9, v0, Lnk2;->c:Lld;

    invoke-interface/range {v4 .. v9}, Lmm2;->t(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    check-cast p1, Lld;

    iget p1, p1, Lld;->a:F

    iget-object v4, v0, Lnk2;->a:Lmm2;

    iget-object v9, v0, Lnk2;->c:Lld;

    invoke-interface/range {v4 .. v9}, Lmm2;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object v4

    check-cast v4, Lld;

    iput-object v4, v0, Lnk2;->c:Lld;

    iput-wide v2, v0, Lnk2;->b:J

    iget v2, v0, Lnk2;->e:F

    sub-float/2addr v2, p1

    iput p1, v0, Lnk2;->e:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LV8;->c:Ljava/lang/Object;

    check-cast v0, LVE1;

    iget-object v1, p0, LV8;->d:Ljava/lang/Object;

    check-cast v1, LrM0;

    check-cast p1, Lhd;

    iget v2, p0, LV8;->b:F

    const/4 v3, 0x0

    cmpl-float v4, v2, v3

    if-lez v4, :cond_3

    iget-object v3, p1, Lhd;->e:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    cmpl-float v4, v3, v2

    if-lez v4, :cond_2

    goto :goto_3

    :cond_2
    move v2, v3

    :goto_3
    move v3, v2

    goto :goto_4

    :cond_3
    cmpg-float v4, v2, v3

    if-gez v4, :cond_4

    iget-object v3, p1, Lhd;->e:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    cmpg-float v4, v3, v2

    if-gez v4, :cond_2

    goto :goto_3

    :cond_4
    :goto_4
    iget v2, v0, LVE1;->a:F

    sub-float v2, v3, v2

    invoke-interface {v1, v2}, LFN1;->a(F)F

    move-result v1

    cmpg-float v1, v2, v1

    if-nez v1, :cond_5

    iget-object v1, p1, Lhd;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    cmpg-float v1, v3, v1

    if-nez v1, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {p1}, Lhd;->a()V

    :goto_5
    iget p1, v0, LVE1;->a:F

    add-float/2addr p1, v2

    iput p1, v0, LVE1;->a:F

    goto :goto_2

    :pswitch_1
    iget v0, p0, LV8;->b:F

    iget-object v1, p0, LV8;->c:Ljava/lang/Object;

    check-cast v1, LXq0;

    iget-object v2, p0, LV8;->d:Ljava/lang/Object;

    check-cast v2, LPo;

    check-cast p1, LKE;

    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    iget-object p1, p1, LwJ0;->a:Lvu;

    iget-object v3, p1, Lvu;->b:LHS;

    invoke-virtual {v3}, LHS;->G()J

    move-result-wide v4

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v6

    invoke-interface {v6}, Ltu;->n()V

    :try_start_0
    iget-object v6, v3, LHS;->a:Ljava/lang/Object;

    check-cast v6, LQ71;

    const/4 v7, 0x0

    invoke-virtual {v6, v0, v7}, LQ71;->I(FF)V

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, LHS;

    invoke-virtual {v0}, LHS;->B()Ltu;

    move-result-object v0

    const-wide/16 v6, 0x0

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    invoke-interface {v0, v7, v8}, Ltu;->f(FF)V

    invoke-interface {v0}, Ltu;->r()V

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    neg-float v7, v7

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    neg-float v6, v6

    invoke-interface {v0, v7, v6}, Ltu;->f(FF)V

    invoke-virtual {p1, v1, v2}, Lvu;->f(LXq0;LPo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object p1

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v3, v4, v5}, LHS;->V(J)V

    goto/16 :goto_2

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v0

    invoke-interface {v0}, Ltu;->h()V

    invoke-virtual {v3, v4, v5}, LHS;->V(J)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
