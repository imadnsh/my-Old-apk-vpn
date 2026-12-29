.class public final synthetic LPs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls50;
.implements Lcom/adapty/internal/crossplatform/ActivityProvider;
.implements LL11;
.implements LOe0;
.implements Lou;
.implements LwV;
.implements Lcom/google/firebase/components/ComponentRegistrarProcessor;
.implements Lcom/adapty/internal/crossplatform/FileLocationTransformer;
.implements Ljavax/inject/Provider;
.implements Landroidx/media3/common/DebugViewProvider;
.implements Landroidx/media3/common/util/ListenerSet$Event;


# static fields
.field public static final b:LPs;


# instance fields
.field public final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LPs;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LPs;-><init>(I)V

    sput-object v0, LPs;->b:LPs;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LPs;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static d(I[B)Landroid/graphics/Bitmap;
    .locals 4

    :try_start_0
    invoke-static {p0, p1}, LLV1;->r(I[B)Landroid/graphics/Bitmap;

    move-result-object p0
    :try_end_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    new-instance p1, Landroidx/media3/exoplayer/image/ImageDecoderException;

    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :catch_1
    move-exception v0

    new-instance v1, Landroidx/media3/exoplayer/image/ImageDecoderException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Could not decode image data with BitmapFactory. (data.length = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length p1, p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", input length = "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {p1}, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;->p(Lcom/applovin/impl/m5;)Lcom/applovin/impl/h1;

    move-result-object p1

    return-object p1
.end method

.method public c(D)D
    .locals 11

    iget v0, p0, LPs;->a:I

    const-wide/16 v1, 0x0

    const-wide v3, 0x3fb3d0722149b580L    # 0.07739938080495357

    const-wide v5, 0x3faab1232f514a03L    # 0.05213270142180095

    const-wide v7, 0x3fee54edcd0aeb60L    # 0.9478672985781991

    packed-switch v0, :pswitch_data_0

    sget-object v0, LPz;->a:[F

    sget-object v0, LPz;->d:Lvd2;

    invoke-static {v0, p1, p2}, LPz;->c(Lvd2;D)D

    move-result-wide p1

    return-wide p1

    :pswitch_0
    sget-object v0, LPz;->a:[F

    sget-object v0, LPz;->d:Lvd2;

    invoke-static {v0, p1, p2}, LPz;->d(Lvd2;D)D

    move-result-wide p1

    return-wide p1

    :pswitch_1
    sget-object v0, LPz;->a:[F

    sget-object v0, LPz;->c:Lvd2;

    invoke-static {v0, p1, p2}, LPz;->a(Lvd2;D)D

    move-result-wide p1

    return-wide p1

    :pswitch_2
    sget-object v0, LPz;->a:[F

    sget-object v0, LPz;->c:Lvd2;

    invoke-static {v0, p1, p2}, LPz;->b(Lvd2;D)D

    move-result-wide p1

    return-wide p1

    :pswitch_3
    cmpg-double v0, p1, v1

    if-gez v0, :cond_0

    neg-double v0, p1

    goto :goto_0

    :cond_0
    move-wide v0, p1

    :goto_0
    const-wide v9, 0x3fa4b5dcc63f1412L    # 0.04045

    cmpl-double v2, v0, v9

    if-ltz v2, :cond_1

    mul-double/2addr v7, v0

    add-double/2addr v7, v5

    const-wide v0, 0x4003333333333333L    # 2.4

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    goto :goto_1

    :cond_1
    mul-double/2addr v0, v3

    :goto_1
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->copySign(DD)D

    move-result-wide p1

    return-wide p1

    :pswitch_4
    cmpg-double v0, p1, v1

    if-gez v0, :cond_2

    neg-double v0, p1

    goto :goto_2

    :cond_2
    move-wide v0, p1

    :goto_2
    const-wide v9, 0x3f69a5c61c57a063L    # 0.0031308049535603718

    cmpl-double v2, v0, v9

    if-ltz v2, :cond_3

    const-wide v2, 0x3fdaaaaaaaaaaaabL    # 0.4166666666666667

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    sub-double/2addr v0, v5

    div-double/2addr v0, v7

    goto :goto_3

    :cond_3
    div-double/2addr v0, v3

    :goto_3
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->copySign(DD)D

    move-result-wide p1

    return-wide p1

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public cancel()V
    .locals 0

    return-void
.end method

.method public e()[Lo50;
    .locals 3

    iget v0, p0, LPs;->a:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    new-instance v0, LB7;

    invoke-direct {v0}, LB7;-><init>()V

    new-array v1, v1, [Lo50;

    aput-object v0, v1, v2

    return-object v1

    :pswitch_1
    new-instance v0, LA6;

    invoke-direct {v0, v2}, LA6;-><init>(I)V

    new-array v1, v1, [Lo50;

    aput-object v0, v1, v2

    return-object v1

    :pswitch_2
    new-instance v0, Lu2;

    invoke-direct {v0}, Lu2;-><init>()V

    new-array v1, v1, [Lo50;

    aput-object v0, v1, v2

    return-object v1

    :pswitch_3
    new-instance v0, Lr2;

    invoke-direct {v0}, Lr2;-><init>()V

    new-array v1, v1, [Lo50;

    aput-object v0, v1, v2

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public f(Ljavax/crypto/Cipher;Ljava/security/Key;Ljava/io/ByteArrayInputStream;)V
    .locals 3

    iget v0, p0, LPs;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    const/16 v0, 0xc

    new-array v1, v0, [B

    const/4 v2, 0x0

    invoke-virtual {p3, v1, v2, v0}, Ljava/io/InputStream;->read([BII)I

    move-result p3

    if-ne p3, v0, :cond_0

    new-instance p3, Ljavax/crypto/spec/GCMParameterSpec;

    const/16 v0, 0x80

    invoke-direct {p3, v0, v1}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    const/4 v0, 0x2

    invoke-virtual {p1, v0, p2, p3}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    return-void

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Input stream has insufficient data."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    const/16 v0, 0x10

    new-array v1, v0, [B

    const/4 v2, 0x0

    invoke-virtual {p3, v1, v2, v0}, Ljava/io/InputStream;->read([BII)I

    move-result p3

    if-ne p3, v0, :cond_1

    new-instance p3, Ljavax/crypto/spec/IvParameterSpec;

    invoke-direct {p3, v1}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    const/4 v0, 0x2

    invoke-virtual {p1, v0, p2, p3}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    return-void

    :cond_1
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Input stream has insufficient data."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    const/4 p3, 0x2

    invoke-virtual {p1, p3, p2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V

    return-void

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 1

    new-instance v0, Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;

    invoke-direct {v0}, Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;-><init>()V

    return-object v0
.end method

.method public getDebugPreviewSurfaceView(II)Landroid/view/SurfaceView;
    .locals 0

    invoke-static {p1, p2}, Landroidx/media3/common/DebugViewProvider;->a(II)Landroid/view/SurfaceView;

    move-result-object p1

    return-object p1
.end method

.method public invoke()Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-static {}, Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;->a()Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public invoke(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;
    .locals 1

    .line 2
    iget v0, p0, LPs;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;->b(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1}, Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;->a(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, LPs;->a:I

    check-cast p1, LO7;

    packed-switch v0, :pswitch_data_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    .line 4
    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public processRegistrar(Lcom/google/firebase/components/ComponentRegistrar;)Ljava/util/List;
    .locals 0

    invoke-interface {p1}, Lcom/google/firebase/components/ComponentRegistrar;->getComponents()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
