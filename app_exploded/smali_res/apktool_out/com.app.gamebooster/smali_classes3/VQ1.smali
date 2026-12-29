.class public final synthetic LVQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/services/core/di/UnityAdsModule;

.field public final synthetic c:Lcom/unity3d/services/core/di/ServicesRegistry;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;I)V
    .locals 0

    iput p3, p0, LVQ1;->a:I

    iput-object p1, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iput-object p2, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LVQ1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->i(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LZA0;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->o(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->x3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->D0(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->o3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->v2(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_5
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->H3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_6
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->z0(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->A2(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->D1(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_9
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->C3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_a
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->V2(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object v0

    return-object v0

    :pswitch_b
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->W(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object v0

    return-object v0

    :pswitch_c
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->q2(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/services/core/misc/JsonStorage;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->f0(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    :pswitch_e
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->c(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object v0

    return-object v0

    :pswitch_f
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->B0(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    :pswitch_10
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->c1(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object v0

    return-object v0

    :pswitch_11
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->K(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    :pswitch_12
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->U1(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object v0

    return-object v0

    :pswitch_13
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->s(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    :pswitch_14
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->M3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LSG;

    move-result-object v0

    return-object v0

    :pswitch_15
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->b2(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->J(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    :pswitch_17
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->k0(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;

    move-result-object v0

    return-object v0

    :pswitch_18
    iget-object v0, p0, LVQ1;->b:Lcom/unity3d/services/core/di/UnityAdsModule;

    iget-object v1, p0, LVQ1;->c:Lcom/unity3d/services/core/di/ServicesRegistry;

    invoke-static {v0, v1}, Lcom/unity3d/services/core/di/ServiceProvider;->n3(Lcom/unity3d/services/core/di/UnityAdsModule;Lcom/unity3d/services/core/di/ServicesRegistry;)LTJ;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
