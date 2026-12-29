.class public final LvM1;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LvM1;->a:I

    iput-object p1, p0, LvM1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LvM1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LLl2;

    iget-object v0, v0, LLl2;->m:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LHU1;

    sget-object v1, LW10;->y:LW10;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LN22;

    iget-object v1, v0, LN22;->b:LaZ0;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v3}, Lrh0;->x(LGH1;LyR;I)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v0, v1}, LN22;->i(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LQg2;

    invoke-virtual {v0}, LQg2;->f()LOg2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LQg2;

    invoke-direct {v1, v0}, LQg2;-><init>(LOg2;)V

    return-object v1

    :pswitch_3
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LIZ1;

    iget-object v0, v0, LIZ1;->b:Ljava/lang/Object;

    check-cast v0, LEg2;

    invoke-static {v0}, Ls81;->g0(LEg2;)LtI0;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LSO1;

    new-instance v1, LiV1;

    invoke-virtual {v0}, LSO1;->j()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v0}, Ln11;->b()Lhg;

    move-result-object v3

    iget-object v3, v3, Lhg;->a:LE11;

    invoke-direct {v1, v2, v3}, LiV1;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)V

    iput-object v1, v0, LSO1;->f:LiV1;

    new-instance v1, LxZ1;

    invoke-virtual {v0}, LSO1;->j()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    iget-object v3, v0, LSO1;->c:LyV0;

    invoke-direct {v1, v2, v3}, LxZ1;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LyV0;)V

    iput-object v1, v0, LSO1;->e:LxZ1;

    const-string v1, "AndroidKeyStore"

    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    iput-object v1, v0, LSO1;->d:Ljava/security/KeyStore;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LvM1;->b:Ljava/lang/Object;

    check-cast v0, LwM1;

    iget-object v0, v0, LwM1;->b:Lkotlin/jvm/functions/Function1;

    sget-object v1, LzI0;->a:LzI0;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaZ0;

    return-object v0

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
