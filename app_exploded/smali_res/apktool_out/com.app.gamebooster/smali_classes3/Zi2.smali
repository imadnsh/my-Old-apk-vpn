.class public final synthetic LZi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/services/core/properties/ApplicationContextProvider;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;I)V
    .locals 0

    iput p2, p0, LZi2;->a:I

    iput-object p1, p0, LZi2;->b:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZi2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZi2;->b:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    invoke-static {v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->d(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LZi2;->b:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    invoke-static {v0}, Lcom/unity3d/services/core/di/UnityAdsModule;->c(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Ljava/io/File;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
