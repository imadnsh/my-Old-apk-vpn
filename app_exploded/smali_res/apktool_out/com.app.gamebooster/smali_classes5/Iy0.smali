.class public final synthetic LIy0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/ads/LoadListener;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/LoadListener;I)V
    .locals 0

    iput p2, p0, LIy0;->a:I

    iput-object p1, p0, LIy0;->b:Lcom/unity3d/ads/LoadListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LIy0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LIy0;->b:Lcom/unity3d/ads/LoadListener;

    invoke-static {v0}, Lcom/unity3d/ads/RewardedOffersAd$Companion;->a(Lcom/unity3d/ads/LoadListener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LIy0;->b:Lcom/unity3d/ads/LoadListener;

    invoke-static {v0}, Lcom/unity3d/ads/RewardedAd$Companion;->a(Lcom/unity3d/ads/LoadListener;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LIy0;->b:Lcom/unity3d/ads/LoadListener;

    invoke-static {v0}, Lcom/unity3d/ads/InterstitialAd$Companion;->a(Lcom/unity3d/ads/LoadListener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
