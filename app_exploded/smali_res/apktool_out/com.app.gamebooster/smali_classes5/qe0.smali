.class public final synthetic Lqe0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;I)V
    .locals 0

    iput p2, p0, Lqe0;->a:I

    iput-object p1, p0, Lqe0;->b:Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lqe0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lqe0;->b:Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;->g(Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lqe0;->b:Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;->f(Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
