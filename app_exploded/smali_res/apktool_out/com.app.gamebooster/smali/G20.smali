.class public final synthetic LG20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/sdk/controller/v$s;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, LG20;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG20;->c:Ljava/lang/Object;

    iput-boolean p2, p0, LG20;->b:Z

    iput-object p3, p0, LG20;->d:Ljava/lang/Object;

    iput-object p4, p0, LG20;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;Ljava/lang/String;Z)V
    .locals 1

    .line 2
    const/4 v0, 0x3

    iput v0, p0, LG20;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG20;->c:Ljava/lang/Object;

    iput-object p2, p0, LG20;->e:Ljava/lang/Object;

    iput-object p3, p0, LG20;->d:Ljava/lang/Object;

    iput-boolean p4, p0, LG20;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 3
    iput p5, p0, LG20;->a:I

    iput-object p1, p0, LG20;->c:Ljava/lang/Object;

    iput-object p2, p0, LG20;->d:Ljava/lang/Object;

    iput-object p3, p0, LG20;->e:Ljava/lang/Object;

    iput-boolean p4, p0, LG20;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 4
    iput p5, p0, LG20;->a:I

    iput-boolean p1, p0, LG20;->b:Z

    iput-object p2, p0, LG20;->c:Ljava/lang/Object;

    iput-object p3, p0, LG20;->d:Ljava/lang/Object;

    iput-object p4, p0, LG20;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LG20;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxError;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->p(ZLcom/applovin/mediation/MaxAdListener;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/nativeAds/MaxNativeAdView;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAd;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->K(ZLcom/applovin/mediation/nativeAds/MaxNativeAdListener;Lcom/applovin/mediation/nativeAds/MaxNativeAdView;Lcom/applovin/mediation/MaxAd;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAd;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxError;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->G(ZLcom/applovin/mediation/MaxAdListener;Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxError;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/MaxNativeAdListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxError;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->J(ZLcom/applovin/mediation/nativeAds/MaxNativeAdListener;Ljava/lang/String;Lcom/applovin/mediation/MaxError;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAd;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxReward;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->d(ZLcom/applovin/mediation/MaxAdListener;Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxReward;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdExpirationListener;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAd;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAd;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v3, v0, v1, v2}, Lcom/applovin/impl/x2;->H(ZLcom/applovin/mediation/MaxAdExpirationListener;Lcom/applovin/mediation/MaxAd;Lcom/applovin/mediation/MaxAd;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v$s;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v0, v3, v1, v2}, Lcom/ironsource/sdk/controller/v$s;->l(Lcom/ironsource/sdk/controller/v$s;ZLjava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/network/r;

    iget-object v1, p0, LG20;->e:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/network/q;

    iget-object v2, p0, LG20;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/network/r;->a(Lcom/vungle/ads/internal/network/r;Lcom/vungle/ads/internal/network/q;Ljava/lang/String;Z)V

    return-void

    :pswitch_7
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/x0;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/V3;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/ob$a;->c(Lcom/ironsource/x0;Ljava/lang/String;Lcom/ironsource/V3;Z)V

    return-void

    :pswitch_8
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/replay/viewhierarchy/g;

    iget-boolean v3, p0, LG20;->b:Z

    xor-int/lit8 v3, v3, 0x1

    :try_start_0
    invoke-virtual {v0, v1, v2, v3}, LMR;->d(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LMR;->j()V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, LMR;->j()V

    throw v1

    :pswitch_9
    iget-object v0, p0, LG20;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/EventServiceImpl;

    iget-object v1, p0, LG20;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LG20;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/Map;

    iget-boolean v3, p0, LG20;->b:Z

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/sdk/EventServiceImpl;->a(Lcom/applovin/impl/sdk/EventServiceImpl;Ljava/lang/String;Ljava/util/Map;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
