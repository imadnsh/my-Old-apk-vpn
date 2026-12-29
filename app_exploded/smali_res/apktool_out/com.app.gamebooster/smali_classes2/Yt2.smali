.class public final synthetic LYt2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LYt2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LYt2;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1}, Lcom/ironsource/t;->c(Lorg/json/JSONObject;)Lcom/ironsource/t$b;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1}, Lcom/ironsource/t;->d(Lorg/json/JSONObject;)Lcom/ironsource/t$b;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseWrapper;

    invoke-static {p1}, Lcom/ironsource/k4;->c(Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseWrapper;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1}, Lcom/ironsource/k3;->b(Lorg/json/JSONObject;)Lcom/ironsource/k3$a;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Lcom/ironsource/bb;

    invoke-static {p1}, Lcom/ironsource/bb;->b(Lcom/ironsource/bb;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, Landroid/content/Context;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/work/WorkManagerFallback;->a(Landroid/content/Context;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_5
    check-cast p1, LXt2;

    iget-object p1, p1, LXt2;->c:LHb;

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
