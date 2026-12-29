.class public final Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/OpenUrlWithFlags;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B+\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ.\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013H\u0096B\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;",
        "Lcom/unity3d/ads/core/domain/OpenUrlWithFlags;",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "contextProvider",
        "Lcom/unity3d/ads/core/domain/IntentCreation;",
        "intentCreation",
        "Lcom/unity3d/ads/core/log/Logger;",
        "logger",
        "",
        "sdkInt",
        "<init>",
        "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;I)V",
        "mask",
        "withFlags",
        "(Lcom/unity3d/ads/core/domain/IntentCreation;I)Lcom/unity3d/ads/core/domain/IntentCreation;",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "",
        "url",
        "",
        "Lcom/unity3d/ads/core/domain/LaunchFlag;",
        "flags",
        "",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/util/List;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/services/core/properties/ApplicationContextProvider;",
        "Lcom/unity3d/ads/core/domain/IntentCreation;",
        "Lcom/unity3d/ads/core/log/Logger;",
        "I",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

.field private final intentCreation:Lcom/unity3d/ads/core/domain/IntentCreation;

.field private final logger:Lcom/unity3d/ads/core/log/Logger;

.field private final sdkInt:I


# direct methods
.method public constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;I)V
    .locals 1

    const-string v0, "contextProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "intentCreation"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    .line 3
    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->intentCreation:Lcom/unity3d/ads/core/domain/IntentCreation;

    .line 4
    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->logger:Lcom/unity3d/ads/core/log/Logger;

    .line 5
    iput p4, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->sdkInt:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 6
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;I)V

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/ads/core/domain/IntentCreation;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->withFlags$lambda$1(Lcom/unity3d/ads/core/domain/IntentCreation;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method

.method private final withFlags(Lcom/unity3d/ads/core/domain/IntentCreation;I)Lcom/unity3d/ads/core/domain/IntentCreation;
    .locals 1

    new-instance v0, LY9;

    invoke-direct {v0, p1, p2}, LY9;-><init>(Lcom/unity3d/ads/core/domain/IntentCreation;I)V

    return-object v0
.end method

.method private static final withFlags$lambda$1(Lcom/unity3d/ads/core/domain/IntentCreation;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;
    .locals 1

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p2, p3, p4, p5}, Lcom/unity3d/ads/core/domain/IntentCreation;->invoke(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p0

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_0
    return-object p0
.end method


# virtual methods
.method public invoke(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/unity3d/ads/core/domain/LaunchFlag;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget v0, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->sdkInt:I

    invoke-static {p3, v0}, Lcom/unity3d/ads/core/domain/OpenUrlWithFlagsKt;->maskFor(Ljava/util/List;I)Ljava/lang/Integer;

    move-result-object p3

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidHandleOpenUrl;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->contextProvider:Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->intentCreation:Lcom/unity3d/ads/core/domain/IntentCreation;

    invoke-direct {p0, v2, p3}, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->withFlags(Lcom/unity3d/ads/core/domain/IntentCreation;I)Lcom/unity3d/ads/core/domain/IntentCreation;

    move-result-object p3

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;->logger:Lcom/unity3d/ads/core/log/Logger;

    invoke-direct {v0, v1, p3, v2}, Lcom/unity3d/ads/core/domain/AndroidHandleOpenUrl;-><init>(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const-string v4, "android.intent.action.VIEW"

    move-object v1, p1

    move-object v2, p2

    move-object v7, p4

    invoke-virtual/range {v0 .. v7}, Lcom/unity3d/ads/core/domain/AndroidHandleOpenUrl;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method
