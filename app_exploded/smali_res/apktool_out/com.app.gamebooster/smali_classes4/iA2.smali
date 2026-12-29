.class public final synthetic LiA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LiA2;->a:I

    iput-object p1, p0, LiA2;->b:Ljava/lang/Object;

    iput-object p2, p0, LiA2;->c:Ljava/lang/Object;

    iput-object p3, p0, LiA2;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p3, p0, LiA2;->a:I

    iput-object p1, p0, LiA2;->b:Ljava/lang/Object;

    iput-object p4, p0, LiA2;->d:Ljava/lang/Object;

    iput-object p2, p0, LiA2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/j1;)V
    .locals 1

    .line 3
    const/16 v0, 0x9

    iput v0, p0, LiA2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiA2;->c:Ljava/lang/Object;

    iput-object p2, p0, LiA2;->b:Ljava/lang/Object;

    iput-object p3, p0, LiA2;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LiA2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/yc;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    invoke-static {v0, v1, v2}, Lcom/ironsource/yc;->P(Lcom/ironsource/yc;Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/y2;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/o9;

    invoke-static {v0, v1, v2}, Lcom/ironsource/y2;->b(Lcom/ironsource/y2;Lcom/ironsource/mediationsdk/impressionData/ImpressionDataListener;Lcom/ironsource/o9;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/y1;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/b;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/x4;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/y1;->a(Lcom/applovin/impl/y1;Lcom/applovin/impl/b;Lcom/applovin/impl/x4;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, LYE1;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/x6;

    invoke-static {v0, v1, v2}, Lcom/ironsource/x6;->N(Ljava/lang/Throwable;LYE1;Lcom/ironsource/x6;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/x4;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/Executor;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/x4$b;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/x4;->e(Lcom/applovin/impl/x4;Ljava/util/concurrent/Executor;Lcom/applovin/impl/x4$b;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdReviewListener;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAd;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/x2;->I(Lcom/applovin/mediation/MaxAdReviewListener;Ljava/lang/String;Lcom/applovin/mediation/MaxAd;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/x2;

    iget-object v1, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/x2;->a(Lcom/vungle/ads/internal/x2;Landroid/content/Context;Ljava/lang/String;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/CountDownLatch;

    invoke-static {v0, v1, v2}, Lcom/ironsource/sdk/controller/v;->a(Lcom/ironsource/sdk/controller/v;Landroid/content/Context;Ljava/util/concurrent/CountDownLatch;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/u5;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/i5;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/h5$a;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/u5;->e(Lcom/applovin/impl/u5;Lcom/applovin/impl/i5;Lcom/applovin/impl/h5$a;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/webkit/WebView;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/x4;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/s8;->b(Landroid/webkit/WebView;Ljava/lang/String;Lcom/applovin/impl/x4;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/r3;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/da;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/w8;

    invoke-static {v0, v1, v2}, Lcom/ironsource/r3;->c(Lcom/ironsource/r3;Lcom/ironsource/da;Lcom/ironsource/w8;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/util/u;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/util/r;->a(Ljava/lang/String;Lcom/vungle/ads/internal/util/u;Lkotlin/jvm/functions/Function1;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q8;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/network/e;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/sdk/AppLovinPostbackListener;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/q8;->d(Lcom/applovin/impl/q8;Lcom/applovin/impl/sdk/network/e;Lcom/applovin/sdk/AppLovinPostbackListener;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/l;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/ad/b;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/q7;->b(Lcom/applovin/impl/sdk/l;Ljava/lang/String;Lcom/applovin/impl/sdk/ad/b;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/rewarded/LevelPlayReward;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, LoN0;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ob;->c(Lcom/ironsource/ob;Lcom/unity3d/mediation/rewarded/LevelPlayReward;LoN0;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/pd;

    iget-object v1, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/rewarded/LevelPlayReward;

    iget-object v2, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ob;->m(Lcom/ironsource/pd;Lcom/unity3d/mediation/rewarded/LevelPlayReward;Ljava/lang/String;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, LnN0;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, LoN0;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ob;->k(Lcom/ironsource/ob;LnN0;LoN0;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    iget-object v1, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/ob;

    iget-object v2, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/ironsource/ob;->n(Landroid/app/Activity;Lcom/ironsource/ob;Ljava/lang/String;)V

    return-void

    :pswitch_11
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/o;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/sdk/o;->a(Lcom/applovin/impl/sdk/o;Ljava/lang/Long;Ljava/lang/Object;)V

    return-void

    :pswitch_12
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/n3;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    invoke-static {v0, v1, v2}, Lcom/ironsource/n3$a;->h(Lcom/ironsource/n3;Landroid/view/View;Landroid/view/View;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LiA2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/k9;

    iget-object v1, p0, LiA2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LiA2;->d:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;

    invoke-static {v0, v1, v2}, Lcom/ironsource/k9;->e(Lcom/ironsource/k9;Ljava/lang/String;Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
