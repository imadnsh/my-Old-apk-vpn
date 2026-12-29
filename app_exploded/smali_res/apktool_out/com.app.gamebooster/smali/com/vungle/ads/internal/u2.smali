.class public final Lcom/vungle/ads/internal/u2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/x2;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/x2;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/u2;->a:Lcom/vungle/ads/internal/x2;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/u2;->a:Lcom/vungle/ads/internal/x2;

    new-instance v1, Lcom/vungle/ads/SdkNotInitialized;

    const-string v2, "Network permissions not granted"

    invoke-direct {v1, v2}, Lcom/vungle/ads/SdkNotInitialized;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/x2;->a(Lcom/vungle/ads/VungleError;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
