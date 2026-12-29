.class public final Lpg2;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:Lrg2;


# direct methods
.method public synthetic constructor <init>(Lrg2;I)V
    .locals 0

    iput p2, p0, Lpg2;->a:I

    iput-object p1, p0, Lpg2;->b:Lrg2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lpg2;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LCu1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lpg2;->b:Lrg2;

    iget-object v0, v0, Lrg2;->a:LBL0;

    iget-object v0, v0, LBL0;->d:Ljava/lang/Object;

    check-cast v0, LQU1;

    invoke-static {p1, v0}, Lpe0;->J(LCu1;LQU1;)LCu1;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, Lpg2;->b:Lrg2;

    iget-object v0, v0, Lrg2;->a:LBL0;

    iget-object v1, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    invoke-static {v1, p1}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p1

    iget-boolean v1, p1, Lkx;->c:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->b:Ljava/lang/Object;

    check-cast v0, Ls11;

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, Lqh2;->I(Ls11;Lkx;)Lzx;

    move-result-object p1

    instance-of v0, p1, Lag2;

    if-eqz v0, :cond_1

    check-cast p1, Lag2;

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, Lpg2;->b:Lrg2;

    iget-object v0, v0, Lrg2;->a:LBL0;

    iget-object v1, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    invoke-static {v1, p1}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p1

    iget-boolean v1, p1, Lkx;->c:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0, p1}, LMR;->i(Lkx;)Ldx;

    move-result-object p1

    goto :goto_2

    :cond_2
    iget-object v0, v0, LMR;->b:Ljava/lang/Object;

    check-cast v0, Ls11;

    invoke-static {v0, p1}, Lqh2;->I(Ls11;Lkx;)Lzx;

    move-result-object p1

    :goto_2
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
