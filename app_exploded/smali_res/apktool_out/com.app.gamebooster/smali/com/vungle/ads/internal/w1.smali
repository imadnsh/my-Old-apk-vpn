.class public final Lcom/vungle/ads/internal/w1;
.super Lcom/vungle/ads/internal/v1;
.source "SourceFile"


# instance fields
.field public final synthetic b:Lcom/vungle/ads/internal/ServiceLocator;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/ServiceLocator;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/w1;->b:Lcom/vungle/ads/internal/ServiceLocator;

    invoke-direct {p0}, Lcom/vungle/ads/internal/v1;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lcom/vungle/ads/internal/bidding/g;

    iget-object v1, p0, Lcom/vungle/ads/internal/w1;->b:Lcom/vungle/ads/internal/ServiceLocator;

    iget-object v1, v1, Lcom/vungle/ads/internal/ServiceLocator;->a:Landroid/content/Context;

    sget-object v2, Lcom/vungle/ads/internal/bidding/a;->a:Lcom/vungle/ads/internal/bidding/a;

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/internal/bidding/g;-><init>(Landroid/content/Context;Lte0;)V

    return-object v0
.end method
