.class public final Lt8;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lt8;->i:I

    iput p1, p0, Lt8;->j:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget v0, p0, Lt8;->i:I

    sget-object v1, LTi2;->a:LTi2;

    const/16 v2, 0xb

    iget v3, p0, Lt8;->j:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LYP1;

    const/16 v0, 0xc

    int-to-float v0, v0

    int-to-float v3, v3

    add-float/2addr v0, v3

    sget-object v3, LWP1;->a:[LqF0;

    sget-object v3, LUP1;->t:LXP1;

    sget-object v4, LWP1;->a:[LqF0;

    aget-object v2, v4, v2

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v3, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v1

    :pswitch_0
    check-cast p1, LYP1;

    int-to-float v0, v3

    sget-object v3, LWP1;->a:[LqF0;

    sget-object v3, LUP1;->t:LXP1;

    sget-object v4, LWP1;->a:[LqF0;

    aget-object v2, v4, v2

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v3, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v1

    :pswitch_1
    check-cast p1, Ljb0;

    invoke-virtual {p1, v3}, Ljb0;->r0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Ljb0;

    invoke-virtual {p1, v3}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Ljb0;

    invoke-virtual {p1, v3}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, Lkc;

    check-cast p1, Lqc;

    invoke-virtual {p1}, Lqc;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LLU;

    iget p1, p1, LLU;->a:I

    const/4 v0, 0x2

    const/4 v1, 0x6

    const/4 v2, 0x4

    const/4 v4, 0x0

    const/16 v5, 0x64

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-ne p1, v7, :cond_0

    sget-object p1, LqL;->m:LqL;

    sget-object v8, Lj10;->a:Lnf2;

    int-to-long v8, v7

    const/16 v10, 0x20

    shl-long v10, v8, v10

    const-wide v12, 0xffffffffL

    and-long/2addr v8, v12

    or-long/2addr v8, v10

    new-instance v10, Lyx0;

    invoke-direct {v10, v8, v9}, Lyx0;-><init>(J)V

    const/high16 v8, 0x43c80000    # 400.0f

    invoke-static {v8, v7, v10}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v7

    invoke-static {v7, p1}, Lj10;->h(Lf80;Lkotlin/jvm/functions/Function1;)Lo10;

    move-result-object p1

    invoke-static {v5, v5, v6, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v2

    invoke-static {v2, v0}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v2

    invoke-virtual {p1, v2}, Lo10;->a(Lo10;)Lo10;

    move-result-object p1

    invoke-static {v5, v4, v6, v1}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v1, v0}, Lj10;->e(Llf2;I)LP30;

    move-result-object v1

    new-instance v2, Lt8;

    invoke-direct {v2, v3, v0}, Lt8;-><init>(II)V

    invoke-static {v2}, Lj10;->i(Lkotlin/jvm/functions/Function1;)LP30;

    move-result-object v0

    invoke-virtual {v1, v0}, LP30;->a(LP30;)LP30;

    move-result-object v0

    sget v1, Lfc;->b:I

    new-instance v1, LfF;

    invoke-direct {v1, p1, v0}, LfF;-><init>(Lo10;LP30;)V

    goto :goto_0

    :cond_0
    const/16 p1, 0x32

    const/4 v7, 0x5

    invoke-static {v4, p1, v6, v7}, LK8;->A0(IILNY;I)Llf2;

    move-result-object p1

    new-instance v7, Lt8;

    const/4 v8, 0x3

    invoke-direct {v7, v3, v8}, Lt8;-><init>(II)V

    invoke-static {p1, v7}, Lj10;->h(Lf80;Lkotlin/jvm/functions/Function1;)Lo10;

    move-result-object p1

    invoke-static {v5, v5, v6, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v2

    invoke-static {v2, v0}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v2

    invoke-virtual {p1, v2}, Lo10;->a(Lo10;)Lo10;

    move-result-object p1

    sget-object v2, LqL;->n:LqL;

    invoke-static {v2}, Lj10;->i(Lkotlin/jvm/functions/Function1;)LP30;

    move-result-object v2

    invoke-static {v5, v4, v6, v1}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    invoke-static {v1, v0}, Lj10;->e(Llf2;I)LP30;

    move-result-object v0

    invoke-virtual {v2, v0}, LP30;->a(LP30;)LP30;

    move-result-object v0

    sget v1, Lfc;->b:I

    new-instance v1, LfF;

    invoke-direct {v1, p1, v0}, LfF;-><init>(Lo10;LP30;)V

    :goto_0
    sget-object p1, LAb;->L:LAb;

    new-instance v0, LBV1;

    invoke-direct {v0, p1}, LBV1;-><init>(Lkotlin/jvm/functions/Function2;)V

    iput-object v0, v1, LfF;->d:LBV1;

    return-object v1

    :pswitch_5
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_6
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_7
    check-cast p1, Ljb0;

    invoke-virtual {p1, v3}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_8
    check-cast p1, Ljb0;

    invoke-virtual {p1, v3}, Ljb0;->y0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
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
