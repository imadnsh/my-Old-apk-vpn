.class public final synthetic LWQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/services/core/di/UnityAdsModule;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/services/core/di/UnityAdsModule;I)V
    .locals 0

    iput p2, p0, LWQ1;->a:I

    iput-object p1, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LWQ1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-static {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->n2(Lcom/unity3d/services/core/di/UnityAdsModule;)Lcom/unity3d/services/core/domain/ISDKDispatchers;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-static {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->k3(Lcom/unity3d/services/core/di/UnityAdsModule;)LKG;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-static {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->K1(Lcom/unity3d/services/core/di/UnityAdsModule;)Lg51;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-static {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->F2(Lcom/unity3d/services/core/di/UnityAdsModule;)LKG;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LWQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    invoke-static {v0}, Lcom/unity3d/services/core/di/ServiceProvider;->V(Lcom/unity3d/services/core/di/UnityAdsModule;)LKG;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
