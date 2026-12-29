.class public final synthetic Lf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lf;->a:I

    iput-object p3, p0, Lf;->d:Ljava/lang/Object;

    iput-object p4, p0, Lf;->e:Ljava/lang/Object;

    iput p1, p0, Lf;->b:I

    iput-object p5, p0, Lf;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lf;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lf;->d:Ljava/lang/Object;

    iput p1, p0, Lf;->b:I

    iput-object p2, p0, Lf;->e:Ljava/lang/Object;

    iput-object p4, p0, Lf;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/applovin/impl/sdk/m;Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    .line 3
    const/4 v0, 0x4

    iput v0, p0, Lf;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf;->d:Ljava/lang/Object;

    iput-object p2, p0, Lf;->c:Ljava/lang/Object;

    iput p3, p0, Lf;->b:I

    iput-object p4, p0, Lf;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, Lf;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lf;->d:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/m;

    iget-object v1, p0, Lf;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lf;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget v3, p0, Lf;->b:I

    invoke-static {v0, v1, v3, v2}, Lcom/applovin/impl/sdk/m;->a(Lcom/applovin/impl/sdk/m;Ljava/lang/String;ILjava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lf;->d:Ljava/lang/Object;

    check-cast v0, Lzk2;

    iget-object v1, p0, Lf;->e:Ljava/lang/Object;

    check-cast v1, LXk;

    iget v2, p0, Lf;->b:I

    iget-object v3, p0, Lf;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Runnable;

    iget-object v4, v0, Lzk2;->f:Lu42;

    :try_start_0
    iget-object v5, v0, Lzk2;->c:LH20;

    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, LWX0;

    const/16 v7, 0x1b

    invoke-direct {v6, v5, v7}, LWX0;-><init>(Ljava/lang/Object;I)V

    move-object v5, v4

    check-cast v5, LAK1;

    invoke-virtual {v5, v6}, LAK1;->p(Lt42;)Ljava/lang/Object;

    iget-object v5, v0, Lzk2;->a:Landroid/content/Context;

    const-string v6, "connectivity"

    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/net/ConnectivityManager;

    invoke-virtual {v5}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {v5}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v0, v1, v2}, Lzk2;->a(LXk;I)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    new-instance v5, LCM;

    invoke-direct {v5, v2, v0, v1}, LCM;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast v4, LAK1;

    invoke-virtual {v4, v5}, LAK1;->p(Lt42;)Ljava/lang/Object;
    :try_end_0
    .catch Lcom/google/android/datatransport/runtime/synchronization/SynchronizationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    goto :goto_1

    :catch_0
    :try_start_1
    iget-object v0, v0, Lzk2;->d:LbB0;

    add-int/lit8 v2, v2, 0x1

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v2, v4}, LbB0;->a(LXk;IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    return-void

    :goto_2
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    throw v0

    :pswitch_1
    iget-object v0, p0, Lf;->d:Ljava/lang/Object;

    check-cast v0, Lcom/qmdeve/blurview/base/BaseBlurView;

    iget-object v1, p0, Lf;->e:Ljava/lang/Object;

    check-cast v1, Landroid/view/SurfaceView;

    iget-object v2, p0, Lf;->c:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Bitmap;

    iget v3, p0, Lf;->b:I

    invoke-static {v3, v2, v1, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->b(ILandroid/graphics/Bitmap;Landroid/view/SurfaceView;Lcom/qmdeve/blurview/base/BaseBlurView;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lf;->d:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v1, p0, Lf;->e:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAdFormat;

    iget-object v2, p0, Lf;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget v3, p0, Lf;->b:I

    invoke-static {v3, v1, v0, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->o(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lf;->d:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/A;

    iget-object v1, p0, Lf;->e:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdapterErrorType;

    iget-object v2, p0, Lf;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget v3, p0, Lf;->b:I

    invoke-static {v0, v1, v3, v2}, Lcom/ironsource/A;->h(Lcom/ironsource/A;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdapterErrorType;ILjava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
