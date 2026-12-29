.class public final synthetic LQ51;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(ILcom/facebook/react/bridge/Promise;)V
    .locals 0

    iput p1, p0, LQ51;->a:I

    iput-object p2, p0, LQ51;->b:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LQ51;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQ51;->b:Lcom/facebook/react/bridge/Promise;

    check-cast p1, LKg;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->c(Lcom/facebook/react/bridge/Promise;LKg;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LQ51;->b:Lcom/facebook/react/bridge/Promise;

    check-cast p1, LLv0;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->c(Lcom/facebook/react/bridge/Promise;LLv0;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LQ51;->b:Lcom/facebook/react/bridge/Promise;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->b(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_2
    iget-object v0, p0, LQ51;->b:Lcom/facebook/react/bridge/Promise;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->a(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;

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
