.class public final synthetic LYi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/ads/IUnityAdsInitializationListener;

.field public final synthetic c:Ljava/lang/Throwable;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/IUnityAdsInitializationListener;Ljava/lang/Throwable;I)V
    .locals 0

    iput p3, p0, LYi2;->a:I

    iput-object p1, p0, LYi2;->b:Lcom/unity3d/ads/IUnityAdsInitializationListener;

    iput-object p2, p0, LYi2;->c:Ljava/lang/Throwable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LYi2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LYi2;->b:Lcom/unity3d/ads/IUnityAdsInitializationListener;

    iget-object v1, p0, LYi2;->c:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lcom/unity3d/ads/UnityAds;->d(Lcom/unity3d/ads/IUnityAdsInitializationListener;Ljava/lang/Throwable;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LYi2;->b:Lcom/unity3d/ads/IUnityAdsInitializationListener;

    iget-object v1, p0, LYi2;->c:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lcom/unity3d/ads/UnityAds;->e(Lcom/unity3d/ads/IUnityAdsInitializationListener;Ljava/lang/Throwable;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
