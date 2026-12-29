.class public interface abstract Lcom/unity3d/ads/core/domain/RecoverAdPlayer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Companion;,
        Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008`\u0018\u0000 \u00072\u00020\u0001:\u0002\u0008\u0007J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u00a6B\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/RecoverAdPlayer;",
        "",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Result;",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "Companion",
        "Result",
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


# static fields
.field public static final Companion:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Companion;

.field public static final REASON_AD_VIEWER_ERROR:Ljava/lang/String; = "ad_viewer_error"

.field public static final REASON_EXCEPTION:Ljava/lang/String; = "exception"

.field public static final REASON_NO_LOAD_DATA:Ljava/lang/String; = "no_load_data"

.field public static final REASON_TIMEOUT:Ljava/lang/String; = "timeout"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Companion;->$$INSTANCE:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Companion;

    sput-object v0, Lcom/unity3d/ads/core/domain/RecoverAdPlayer;->Companion:Lcom/unity3d/ads/core/domain/RecoverAdPlayer$Companion;

    return-void
.end method


# virtual methods
.method public abstract invoke(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
