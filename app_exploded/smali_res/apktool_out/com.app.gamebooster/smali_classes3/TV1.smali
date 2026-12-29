.class public final LTV1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LbW1;


# direct methods
.method public synthetic constructor <init>(LbW1;I)V
    .locals 0

    iput p2, p0, LTV1;->i:I

    iput-object p1, p0, LTV1;->j:LbW1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LTV1;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lsd1;

    iget-wide v0, p1, Lsd1;->a:J

    const/4 p1, 0x0

    iget-object v0, p0, LTV1;->j:LbW1;

    invoke-virtual {v0, p1}, LbW1;->a(F)V

    iget-object p1, v0, LbW1;->k:Lma;

    invoke-virtual {p1}, Lma;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object v0, p0, LTV1;->j:LbW1;

    iget-object v1, v0, LbW1;->c:LKl1;

    iget-object v2, v0, LbW1;->b:Lbz;

    iget v3, v2, Lbz;->a:F

    iget v4, v2, Lbz;->b:F

    invoke-static {p1, v3, v4}, Lfk0;->q(FFF)F

    move-result p1

    iget v3, v0, LbW1;->a:I

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-lez v3, :cond_2

    add-int/2addr v3, v6

    if-ltz v3, :cond_2

    move v8, p1

    move v9, v8

    move v7, v5

    :goto_0
    iget v10, v2, Lbz;->a:F

    int-to-float v11, v7

    int-to-float v12, v3

    div-float/2addr v11, v12

    invoke-static {v10, v4, v11}, LeM;->a0(FFF)F

    move-result v10

    sub-float v11, v10, p1

    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v12

    cmpg-float v12, v12, v8

    if-gtz v12, :cond_0

    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v8

    move v9, v10

    :cond_0
    if-eq v7, v3, :cond_1

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    move p1, v9

    :cond_2
    invoke-virtual {v1}, LKl1;->h()F

    move-result v2

    cmpg-float v2, p1, v2

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    cmpg-float v1, p1, v1

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    iget-object v1, v0, LbW1;->d:Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_5

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_5
    invoke-virtual {v0, p1}, LbW1;->b(F)V

    :goto_1
    move v5, v6

    :goto_2
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, LGx0;

    iget-wide v0, p1, LGx0;->a:J

    const/16 p1, 0x20

    shr-long/2addr v0, p1

    long-to-int p1, v0

    int-to-float p1, p1

    iget-object v0, p0, LTV1;->j:LbW1;

    iget-object v0, v0, LbW1;->i:LKl1;

    invoke-virtual {v0, p1}, LKl1;->i(F)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
