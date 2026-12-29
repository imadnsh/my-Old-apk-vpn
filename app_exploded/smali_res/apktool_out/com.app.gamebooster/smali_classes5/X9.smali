.class public final synthetic LX9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/ads/InitializationListener;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/InitializationListener;I)V
    .locals 0

    iput p2, p0, LX9;->a:I

    iput-object p1, p0, LX9;->b:Lcom/unity3d/ads/InitializationListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LX9;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX9;->b:Lcom/unity3d/ads/InitializationListener;

    invoke-static {v0}, Lcom/unity3d/services/core/properties/SdkProperties;->e(Lcom/unity3d/ads/InitializationListener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LX9;->b:Lcom/unity3d/ads/InitializationListener;

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->a(Lcom/unity3d/ads/InitializationListener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
