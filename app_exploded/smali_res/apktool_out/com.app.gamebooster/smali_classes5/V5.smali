.class public final synthetic LV5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LV5;->a:I

    iput-object p1, p0, LV5;->b:Ljava/lang/Object;

    iput-object p2, p0, LV5;->e:Ljava/lang/Object;

    iput-object p3, p0, LV5;->c:Ljava/lang/Object;

    iput-object p4, p0, LV5;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/applovin/impl/g1;Ljava/lang/Object;Landroid/app/Activity;Landroid/net/Uri;I)V
    .locals 0

    .line 2
    iput p5, p0, LV5;->a:I

    iput-object p1, p0, LV5;->e:Ljava/lang/Object;

    iput-object p2, p0, LV5;->c:Ljava/lang/Object;

    iput-object p3, p0, LV5;->b:Ljava/lang/Object;

    iput-object p4, p0, LV5;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroid/app/Activity;I)V
    .locals 0

    .line 3
    iput p5, p0, LV5;->a:I

    iput-object p1, p0, LV5;->e:Ljava/lang/Object;

    iput-object p2, p0, LV5;->c:Ljava/lang/Object;

    iput-object p3, p0, LV5;->d:Ljava/lang/Object;

    iput-object p4, p0, LV5;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 4
    iput p5, p0, LV5;->a:I

    iput-object p1, p0, LV5;->e:Ljava/lang/Object;

    iput-object p2, p0, LV5;->b:Ljava/lang/Object;

    iput-object p3, p0, LV5;->c:Ljava/lang/Object;

    iput-object p4, p0, LV5;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget v0, p0, LV5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/i2;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/h2;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/i2;->a(Lcom/applovin/impl/i2;Ljava/lang/String;Lcom/applovin/impl/h2;Lorg/json/JSONObject;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/adapter/parameters/MaxAdapterResponseParameters;

    iget-object v2, p0, LV5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/MaxAdFormat;

    iget-object v3, p0, LV5;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/mediation/h;->g(Lcom/applovin/impl/mediation/h;Lcom/applovin/mediation/adapter/parameters/MaxAdapterResponseParameters;Lcom/applovin/mediation/MaxAdFormat;Landroid/app/Activity;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/adapter/MaxAdapter$OnCompletionListener;

    iget-object v2, p0, LV5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/mediation/adapter/parameters/MaxAdapterInitializationParameters;

    iget-object v3, p0, LV5;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/mediation/h;->o(Lcom/applovin/impl/mediation/h;Lcom/applovin/mediation/adapter/MaxAdapter$OnCompletionListener;Lcom/applovin/mediation/adapter/parameters/MaxAdapterInitializationParameters;Landroid/app/Activity;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/g1;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/adview/a;

    iget-object v2, p0, LV5;->b:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroid/net/Uri;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/g1;->d(Lcom/applovin/impl/g1;Lcom/applovin/impl/adview/a;Landroid/app/Activity;Landroid/net/Uri;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/g1;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;

    iget-object v2, p0, LV5;->b:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroid/net/Uri;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/g1;->c(Lcom/applovin/impl/g1;Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;Landroid/app/Activity;Landroid/net/Uri;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/d;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/io/File;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/d$c;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/impl/sdk/d$a;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/sdk/d;->b(Lcom/applovin/impl/sdk/d;Ljava/io/File;Lcom/applovin/impl/sdk/d$c;Lcom/applovin/impl/sdk/d$a;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/downloader/l;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/load/i;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/vungle/ads/internal/load/c;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/vungle/ads/internal/downloader/c;

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/load/c;->a(Lcom/vungle/ads/internal/downloader/l;Lcom/vungle/ads/internal/load/i;Lcom/vungle/ads/internal/load/c;Lcom/vungle/ads/internal/downloader/c;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/vungle/ads/internal/load/c;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/vungle/ads/internal/downloader/l;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/vungle/ads/internal/load/i;

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/load/c;->a(Ljava/io/File;Lcom/vungle/ads/internal/load/c;Lcom/vungle/ads/internal/downloader/l;Lcom/vungle/ads/internal/load/i;)V

    return-void

    :pswitch_7
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/privacy/cmp/a;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/ump/FormError;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/m0;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/impl/privacy/cmp/a$a;

    invoke-static {v2, v3, v0, v1}, Lcom/applovin/impl/privacy/cmp/a;->f(Lcom/applovin/impl/m0;Lcom/applovin/impl/privacy/cmp/a$a;Lcom/applovin/impl/privacy/cmp/a;Lcom/google/android/ump/FormError;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/Qe;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/We$b;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/We;->d(Lcom/ironsource/We;Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/We$b;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Va;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/c3;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/w3;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/Va;->b(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, LTu2;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, LsD;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroidx/work/impl/WorkDatabase;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LiM1;

    iget-object v6, v1, LTu2;->a:Ljava/lang/String;

    invoke-interface {v5, v6}, LiM1;->b(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-static {v2, v3, v0}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :pswitch_b
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/ViewGroupManager;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroid/view/ViewGroup;

    invoke-static {v0, v1, v2, v3}, Lcom/swmansion/reanimated/layoutReanimation/ReanimatedNativeHierarchyManager;->e(Ljava/util/ArrayList;Landroid/view/View;Lcom/facebook/react/uimanager/ViewGroupManager;Landroid/view/ViewGroup;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LV5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    iget-object v1, p0, LV5;->e:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/store/Effect;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v1, v2, v3}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->a(Landroid/app/Activity;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;)V

    return-void

    :pswitch_d
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/MediationServiceImpl;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/g3;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/mediation/MaxAdListener;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/mediation/MediationServiceImpl;->d(Lcom/applovin/impl/mediation/MediationServiceImpl;Lcom/applovin/impl/g3;Ljava/lang/Long;Lcom/applovin/mediation/MaxAdListener;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, LwY0;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, LrY0;

    iget-object v2, p0, LV5;->d:Ljava/lang/Object;

    check-cast v2, LhY0;

    iget v0, v0, LwY0;->a:I

    iget-object v3, p0, LV5;->b:Ljava/lang/Object;

    invoke-interface {v3, v0, v1, v2}, LxY0;->d(ILrY0;LhY0;)V

    return-void

    :pswitch_f
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;

    iget-object v1, p0, LV5;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV5;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LV5;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;->m(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/impl/i;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;->r(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;Landroid/app/Activity;Landroid/content/Context;Lcom/applovin/impl/i;)V

    return-void

    :pswitch_11
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;->b(Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void

    :pswitch_12
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/L2;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/D;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/ch;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/q2;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/L2$b;->c(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/q2;)V

    return-void

    :pswitch_13
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/L2;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/D;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/ch;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/K2;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/L2$b;->b(Lcom/ironsource/L2;Lcom/ironsource/D;Lcom/ironsource/ch;Lcom/ironsource/K2;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/adapters/ironsource/nativeAd/IronSourceNativeAdAdapter;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lorg/json/JSONObject;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdSmashListener;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/adapters/ironsource/nativeAd/IronSourceNativeAdAdapter;->a(Lcom/ironsource/adapters/ironsource/nativeAd/IronSourceNativeAdAdapter;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdSmashListener;Ljava/lang/String;)V

    return-void

    :pswitch_15
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/l;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Landroid/widget/ImageView;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroid/net/Uri;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/sdk/utils/ImageViewUtils;->c(Ljava/lang/String;Lcom/applovin/impl/sdk/l;Landroid/widget/ImageView;Landroid/net/Uri;)V

    return-void

    :pswitch_16
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/camera/ImageStoreManager;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/bridge/Callback;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/Callback;

    invoke-static {v0, v1, v2, v3}, Lcom/facebook/react/modules/camera/ImageStoreManager;->a(Lcom/facebook/react/modules/camera/ImageStoreManager;Ljava/lang/String;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Callback;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/EventServiceImpl;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/Map;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/Map;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/sdk/EventServiceImpl;->b(Lcom/applovin/impl/sdk/EventServiceImpl;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V

    return-void

    :pswitch_18
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, LJS;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, [LoZ1;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, LU10;

    iput-object v1, v0, LJS;->i:Ljava/lang/String;

    iput-object v2, v0, LJS;->j:[LoZ1;

    iput-object v3, v0, LJS;->k:LU10;

    iget-object v1, v0, LJS;->q:LTs;

    if-nez v1, :cond_1

    new-instance v1, LTs;

    invoke-direct {v1, v0}, LTs;-><init>(LBS;)V

    const-string v2, "RedBox"

    invoke-virtual {v1, v2}, LTs;->p(Ljava/lang/String;)V

    iput-object v1, v0, LJS;->q:LTs;

    :cond_1
    iget-object v1, v0, LJS;->q:LTs;

    if-eqz v1, :cond_2

    iget-object v1, v1, LTs;->d:Ljava/lang/Object;

    check-cast v1, LIR0;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/app/Dialog;->isShowing()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, v0, LJS;->q:LTs;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LTs;->show()V

    :cond_3
    :goto_1
    return-void

    :pswitch_19
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, LHS;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-eqz v0, :cond_4

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-lez v4, :cond_4

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    const/16 v1, 0x64

    int-to-float v1, v1

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v1, " %.1f%%"

    invoke-static {v4, v1, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_4
    const-string v0, ""

    :goto_2
    iget-object v1, v2, LHS;->b:Ljava/lang/Object;

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_6

    if-nez v3, :cond_5

    const-string v3, "Loading"

    :cond_5
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\u2026"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    return-void

    :pswitch_1a
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Landroidx/fragment/app/FragmentActivity;

    invoke-static {v0, v1, v2, v3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->i(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Landroidx/fragment/app/FragmentActivity;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LV5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    iget-object v1, p0, LV5;->e:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, v2, v3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->J(Landroid/app/Activity;Lcom/adapty/internal/crossplatform/MakePurchaseArgs;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    return-void

    :pswitch_1c
    iget-object v0, p0, LV5;->e:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    iget-object v1, p0, LV5;->b:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-object v2, p0, LV5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ResultCallback;

    iget-object v3, p0, LV5;->d:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;

    invoke-static {v0, v1, v2, v3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->j(Lcom/adapty/internal/crossplatform/WebPaywallArgs;Landroid/app/Activity;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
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
