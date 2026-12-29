.class public final synthetic LEr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:[B


# direct methods
.method public synthetic constructor <init>([BI)V
    .locals 0

    iput p2, p0, LEr2;->a:I

    iput-object p1, p0, LEr2;->b:[B

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LEr2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEr2;->b:[B

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/WebViewAdPlayer;->k([B)Lcom/unity3d/ads/adplayer/model/WebViewEvent;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LEr2;->b:[B

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/WebViewAdPlayer;->l([B)Lcom/unity3d/ads/adplayer/model/WebViewEvent;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LEr2;->b:[B

    invoke-static {v0}, Lcom/unity3d/ads/adplayer/WebViewAdPlayer;->d([B)Lcom/unity3d/ads/adplayer/model/WebViewEvent;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
