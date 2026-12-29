.class public final synthetic Lcom/unity3d/services/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/unity3d/ads/core/domain/InternalLoadListener;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/domain/InternalLoadListener;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/services/a;->a:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/services/a;->a:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    invoke-static {v0}, Lcom/unity3d/services/UnityAdsSDK$load$1;->d(Lcom/unity3d/ads/core/domain/InternalLoadListener;)LTi2;

    move-result-object v0

    return-object v0
.end method
