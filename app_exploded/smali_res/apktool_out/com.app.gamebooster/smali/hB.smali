.class public final synthetic LhB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LhB;->a:I

    iput-object p1, p0, LhB;->b:Ljava/lang/Object;

    iput p2, p0, LhB;->c:I

    iput-object p3, p0, LhB;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p4, p0, LhB;->a:I

    iput-object p1, p0, LhB;->b:Ljava/lang/Object;

    iput-object p2, p0, LhB;->d:Ljava/lang/Object;

    iput p3, p0, LhB;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LhB;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinAdRewardListener;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/x2;->M(Lcom/applovin/sdk/AppLovinAdRewardListener;Lcom/applovin/sdk/AppLovinAd;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/sdk/AppLovinPostbackListener;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/x2;->m(Lcom/applovin/sdk/AppLovinPostbackListener;Ljava/lang/String;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/N2;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v2, v1}, Lcom/ironsource/jc$a;->c(Lcom/ironsource/N2;ILjava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/util/j;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/util/i;->a(Lcom/vungle/ads/internal/util/j;Landroid/graphics/Bitmap;I)V

    return-void

    :pswitch_3
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/modules/toast/ToastModule;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v1, v2}, Lcom/facebook/react/modules/toast/ToastModule;->a(Lcom/facebook/react/modules/toast/ToastModule;Ljava/lang/String;I)V

    return-void

    :pswitch_4
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/InitializationListener;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v2, v1}, Lcom/unity3d/services/core/properties/SdkProperties;->d(Lcom/unity3d/ads/InitializationListener;ILjava/lang/String;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, LDM1;

    iget v2, p0, LhB;->c:I

    iput v2, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->m:I

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v0

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v3

    sub-int/2addr v3, v2

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v2

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v4

    invoke-virtual {v1, v0, v3, v2, v4}, Landroid/view/View;->layout(IIII)V

    return-void

    :pswitch_6
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Landroid/util/Pair;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget v3, p0, LhB;->c:I

    invoke-virtual {v0, v2, v1, v3}, LWM;->e(ILrY0;I)V

    return-void

    :pswitch_7
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/Collection;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v2, v1}, Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;->b(Lcom/applovin/mediation/nativeAds/adPlacer/MaxAdPlacer;ILjava/util/Collection;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/ListenerSet$Event;

    iget v2, p0, LhB;->c:I

    invoke-static {v0, v2, v1}, Landroidx/media3/common/util/ListenerSet;->a(Ljava/util/concurrent/CopyOnWriteArraySet;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, Lwz0;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/AssetFileDescriptor;

    iget-object v2, v0, Lwz0;->a:Lut;

    iget-object v0, v0, Lwz0;->b:LTe;

    :try_start_0
    iget v3, v0, LTe;->a:I

    const/4 v4, 0x1

    invoke-static {v1, v3, v4}, LGz0;->W(Landroid/content/res/AssetFileDescriptor;IZ)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroidx/javascriptengine/common/LengthLimitExceededException; {:try_start_0 .. :try_end_0} :catch_2

    iget v3, p0, LhB;->c:I

    invoke-virtual {v0, v2, v3, v1}, LTe;->f(Lut;ILjava/lang/String;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    new-instance v0, Ljava/lang/AssertionError;

    const-string v1, "unreachable"

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :goto_0
    new-instance v1, Landroidx/javascriptengine/JavaScriptException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Retrieving error failed: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Lut;->b(Ljava/lang/Throwable;)V

    :goto_1
    return-void

    :pswitch_a
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, LrX;

    iget v1, v0, LrX;->a:I

    iget-object v0, v0, LrX;->b:LrY0;

    iget-object v2, p0, LhB;->d:Ljava/lang/Object;

    iget v3, p0, LhB;->c:I

    invoke-interface {v2, v1, v0, v3}, LsX;->e(ILrY0;I)V

    return-void

    :pswitch_b
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, LcT;

    iget-object v0, v0, LcT;->c:Ljava/lang/Object;

    check-cast v0, LDs1;

    iget v1, p0, LhB;->c:I

    iget-object v2, p0, LhB;->d:Ljava/lang/Object;

    invoke-interface {v0, v1, v2}, LDs1;->f(ILjava/lang/Object;)V

    return-void

    :pswitch_c
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, LiB;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/IntentSender$SendIntentException;

    const-string v2, "this$0"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "$e"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    const-string v3, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v2

    const-string v3, "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"

    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    move-result-object v1

    iget v2, p0, LhB;->c:I

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v1}, LS4;->a(IILandroid/content/Intent;)Z

    return-void

    :pswitch_d
    iget-object v0, p0, LhB;->b:Ljava/lang/Object;

    check-cast v0, LiB;

    iget-object v1, p0, LhB;->d:Ljava/lang/Object;

    check-cast v1, LF4;

    iget-object v1, v1, LF4;->a:Ljava/lang/Object;

    iget-object v2, v0, LS4;->a:Ljava/util/LinkedHashMap;

    iget v3, p0, LhB;->c:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_0

    goto :goto_3

    :cond_0
    iget-object v3, v0, LS4;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LO4;

    if-eqz v3, :cond_1

    iget-object v4, v3, LO4;->a:LE4;

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    if-nez v4, :cond_2

    iget-object v3, v0, LS4;->g:Landroid/os/Bundle;

    invoke-virtual {v3, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    iget-object v0, v0, LS4;->f:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_2
    iget-object v3, v3, LO4;->a:LE4;

    const-string v4, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LS4;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v3, v1}, LE4;->onActivityResult(Ljava/lang/Object;)V

    :cond_3
    :goto_3
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
