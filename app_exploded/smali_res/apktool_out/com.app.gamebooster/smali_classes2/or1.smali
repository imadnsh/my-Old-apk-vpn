.class public final synthetic Lor1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LYE1;


# direct methods
.method public synthetic constructor <init>(LYE1;I)V
    .locals 0

    iput p2, p0, Lor1;->a:I

    iput-object p1, p0, Lor1;->b:LYE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lor1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lor1;->b:LYE1;

    check-cast p1, Lcom/ironsource/Je;

    invoke-static {v0, p1}, Lcom/ironsource/We;->j(LYE1;Lcom/ironsource/Je;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lor1;->b:LYE1;

    check-cast p1, Lcom/ironsource/He;

    invoke-static {v0, p1}, Lcom/ironsource/We;->k(LYE1;Lcom/ironsource/He;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, LOB0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lor1;->b:LYE1;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LSM1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lor1;->b:LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    if-eq p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, LSM1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lor1;->b:LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    if-eq p1, v0, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, LbN1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lor1;->b:LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    if-eq p1, v0, :cond_2

    check-cast p1, LaN1;

    invoke-virtual {p1}, LaN1;->a()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    :goto_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_5
    check-cast p1, Lze2;

    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBe2;

    iget-object p1, p1, LBe2;->a:LSL0;

    iget-object v0, p0, Lor1;->b:LYE1;

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_3

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_3
    filled-new-array {p1}, [LSL0;

    move-result-object p1

    invoke-static {p1}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    :goto_3
    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object p1, Lye2;->b:Lye2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
