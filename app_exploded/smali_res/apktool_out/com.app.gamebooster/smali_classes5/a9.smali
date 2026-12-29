.class public final synthetic La9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    iput p3, p0, La9;->a:I

    iput-wide p1, p0, La9;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, La9;->a:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, La9;->b:J

    check-cast p1, Lcom/ironsource/F6;

    invoke-static {v0, v1, p1}, Lcom/ironsource/F6;->d(JLcom/ironsource/F6;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LYP1;

    sget-object v0, LCP1;->c:LXP1;

    new-instance v1, LBP1;

    sget-object v2, Lij0;->a:Lij0;

    sget-object v5, LAP1;->b:LAP1;

    const/4 v6, 0x1

    iget-wide v3, p0, La9;->b:J

    invoke-direct/range {v1 .. v6}, LBP1;-><init>(Lij0;JLAP1;Z)V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-wide v0, p0, La9;->b:J

    check-cast p1, LMq;

    iget-object v2, p1, LMq;->b:Lkotlin/jvm/functions/Function1;

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object p1, p1, LMq;->a:Lnu;

    if-eqz p1, :cond_1

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-virtual {p1, v0}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LJs;

    iget-object v0, p1, LJs;->a:Lrr;

    invoke-interface {v0}, Lrr;->b()J

    move-result-wide v0

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-static {p1, v0}, LCg2;->I(LJs;F)LXq0;

    move-result-object v1

    new-instance v2, LPo;

    iget-wide v3, p0, La9;->b:J

    const/4 v5, 0x5

    invoke-direct {v2, v3, v4, v5}, LPo;-><init>(JI)V

    new-instance v3, LV8;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v1, v2, v4}, LV8;-><init>(FLjava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v3}, LJs;->a(Lkotlin/jvm/functions/Function1;)Lty2;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
