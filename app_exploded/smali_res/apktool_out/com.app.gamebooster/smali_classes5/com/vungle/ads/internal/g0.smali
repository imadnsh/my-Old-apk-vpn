.class public final Lcom/vungle/ads/internal/g0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/k0;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/k0;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/g0;->a:Lcom/vungle/ads/internal/k0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/vungle/ads/internal/g0;->a:Lcom/vungle/ads/internal/k0;

    invoke-virtual {v0}, Lcom/vungle/ads/BaseAd;->getAdListener()Lcom/vungle/ads/BaseAdListener;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/vungle/ads/internal/g0;->a:Lcom/vungle/ads/internal/k0;

    invoke-interface {v0, v1}, Lcom/vungle/ads/BaseAdListener;->onAdLeftApplication(Lcom/vungle/ads/BaseAd;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
