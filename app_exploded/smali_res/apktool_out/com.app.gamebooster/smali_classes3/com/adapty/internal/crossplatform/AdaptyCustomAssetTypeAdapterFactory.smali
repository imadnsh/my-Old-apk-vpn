.class public final Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000c\u001a\u0004\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J3\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f\"\u0004\u0008\u0000\u0010\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;",
        "Lqf2;",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "transformFileLocation",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V",
        "LgC0;",
        "",
        "key",
        "getStringOrNull",
        "(LgC0;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "getFloatOrNull",
        "(LgC0;Ljava/lang/String;)Ljava/lang/Float;",
        "Landroid/graphics/Bitmap;",
        "asBitmapOrNull",
        "(Ljava/lang/String;)Landroid/graphics/Bitmap;",
        "",
        "asColorOrNull",
        "(Ljava/lang/String;)Ljava/lang/Integer;",
        "colorString",
        "extractColor",
        "(Ljava/lang/String;)I",
        "rgbaColorString",
        "rgbaToArgbStr",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "T",
        "LTi0;",
        "gson",
        "LRg2;",
        "type",
        "Lpf2;",
        "create",
        "(LTi0;LRg2;)Lpf2;",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "Companion",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$Companion;

.field public static final INVALID_COLOR:I = -0x1

.field public static final POINTS:Ljava/lang/String; = "points"

.field public static final TYPE:Ljava/lang/String; = "type"

.field public static final VALUE:Ljava/lang/String; = "value"

.field public static final VALUES:Ljava/lang/String; = "values"


# instance fields
.field private final transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->Companion:Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V
    .locals 1

    const-string v0, "transformFileLocation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    return-void
.end method

.method public static final synthetic access$asBitmapOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->asBitmapOrNull(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$asColorOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Ljava/lang/String;)Ljava/lang/Integer;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->asColorOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getFloatOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/Float;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->getFloatOrNull(LgC0;Ljava/lang/String;)Ljava/lang/Float;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getStringOrNull(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;LgC0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->getStringOrNull(LgC0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getTransformFileLocation$p(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;)Lcom/adapty/internal/crossplatform/FileLocationTransformer;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    return-object p0
.end method

.method private final asBitmapOrNull(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object p1

    array-length v1, p1

    invoke-static {p1, v0, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    check-cast p1, Landroid/graphics/Bitmap;

    return-object p1
.end method

.method private final asColorOrNull(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 2

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->extractColor(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final extractColor(Ljava/lang/String;)I
    .locals 2

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x9

    if-ne v0, v1, :cond_0

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;->rgbaToArgbStr(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    :cond_1
    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_3

    :cond_2
    const/4 p1, -0x1

    :goto_3
    return p1
.end method

.method private final getFloatOrNull(LgC0;Ljava/lang/String;)Ljava/lang/Float;
    .locals 1

    :try_start_0
    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->m()Ljava/lang/Number;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of p2, p1, LiI1;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    move-object p1, v0

    :cond_0
    check-cast p1, Ljava/lang/Number;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    :cond_1
    return-object v0
.end method

.method private final getStringOrNull(LgC0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    :try_start_0
    invoke-virtual {p1, p2}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object p1

    invoke-virtual {p1}, LlC0;->n()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method private final rgbaToArgbStr(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    const-string v0, "this as java.lang.String).toCharArray()"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x7

    aget-char v0, p1, v0

    const/16 v1, 0x8

    aget-char v2, p1, v1

    :goto_0
    const/4 v3, 0x2

    if-ge v3, v1, :cond_0

    add-int/lit8 v3, v1, -0x2

    aget-char v3, p1, v3

    aput-char v3, p1, v1

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    aput-char v0, p1, v1

    aput-char v2, p1, v3

    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([C)V

    return-object v0
.end method


# virtual methods
.method public create(LTi0;LRg2;)Lpf2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LTi0;",
            "LRg2<",
            "TT;>;)",
            "Lpf2;"
        }
    .end annotation

    const-string v0, "gson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, Lcom/adapty/ui/AdaptyCustomAsset;

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const-class p2, LPB0;

    invoke-virtual {p1, p2}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;

    invoke-direct {v0, p0, p2, p1}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory$create$result$1;-><init>(Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;Lpf2;LTi0;)V

    invoke-virtual {v0}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory.create>"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
