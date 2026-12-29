.class public final synthetic Lx30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LM30;


# direct methods
.method public synthetic constructor <init>(LM30;I)V
    .locals 0

    iput p2, p0, Lx30;->a:I

    iput-object p1, p0, Lx30;->b:LM30;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lx30;->a:I

    check-cast p1, Lcom/facebook/react/bridge/ReactApplicationContext;

    packed-switch v0, :pswitch_data_0

    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v2, LIU;

    sget-object v3, LIF1;->a:LJF1;

    const/4 v4, 0x0

    invoke-static {v3, v2, v1, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIU;

    invoke-direct {v0, p1, v1}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V

    return-object v0

    :pswitch_0
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v2, LOq2;

    sget-object v3, LIF1;->a:LJF1;

    const/4 v4, 0x0

    invoke-static {v3, v2, v1, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOq2;

    invoke-direct {v0, p1, v1}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LOq2;)V

    return-object v0

    :pswitch_1
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/session/NativeSessionModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v2, Llq2;

    sget-object v3, LIF1;->a:LJF1;

    const/4 v4, 0x0

    invoke-static {v3, v2, v1, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llq2;

    invoke-direct {v0, p1, v1}, Lcom/app/gamebooster/turbomodule/session/NativeSessionModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Llq2;)V

    return-object v0

    :pswitch_2
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v2

    iget-object v2, v2, LjU;->b:Ljava/lang/Object;

    check-cast v2, LTs;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    check-cast v2, LsM1;

    sget-object v3, LIF1;->a:LJF1;

    const-class v4, LX70;

    const/4 v5, 0x0

    invoke-static {v3, v4, v2, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LX70;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v4, LG01;

    invoke-static {v3, v4, v1, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LG01;

    invoke-direct {v0, p1, v2, v1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LX70;LG01;)V

    return-object v0

    :pswitch_3
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v2

    iget-object v2, v2, LjU;->b:Ljava/lang/Object;

    check-cast v2, LTs;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    check-cast v2, LsM1;

    sget-object v3, LIF1;->a:LJF1;

    const-class v4, LQp0;

    const/4 v5, 0x0

    invoke-static {v3, v4, v2, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQp0;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v4, LIU;

    invoke-static {v3, v4, v1, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIU;

    invoke-direct {v0, p1, v2, v1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LQp0;LIU;)V

    return-object v0

    :pswitch_4
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v2, LIU;

    sget-object v3, LIF1;->a:LJF1;

    const/4 v4, 0x0

    invoke-static {v3, v2, v1, v4, v4}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIU;

    invoke-direct {v0, p1, v1}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V

    return-object v0

    :pswitch_5
    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v1, p0, Lx30;->b:LM30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v2

    iget-object v2, v2, LjU;->b:Ljava/lang/Object;

    check-cast v2, LTs;

    iget-object v2, v2, LTs;->e:Ljava/lang/Object;

    check-cast v2, LsM1;

    sget-object v3, LIF1;->a:LJF1;

    const-class v4, Ldk;

    const/4 v5, 0x0

    invoke-static {v3, v4, v2, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldk;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v4

    iget-object v4, v4, LjU;->b:Ljava/lang/Object;

    check-cast v4, LTs;

    iget-object v4, v4, LTs;->e:Ljava/lang/Object;

    check-cast v4, LsM1;

    const-class v6, Lo30;

    invoke-static {v3, v6, v4, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lo30;

    invoke-virtual {v1}, LM30;->a()LjU;

    move-result-object v1

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v1, v1, LTs;->e:Ljava/lang/Object;

    check-cast v1, LsM1;

    const-class v6, LIU;

    invoke-static {v3, v6, v1, v5, v5}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIU;

    invoke-direct {v0, p1, v2, v4, v1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ldk;Lo30;LIU;)V

    return-object v0

    nop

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
