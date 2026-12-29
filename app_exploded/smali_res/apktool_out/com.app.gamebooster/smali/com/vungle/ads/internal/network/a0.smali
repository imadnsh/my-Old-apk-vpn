.class public final Lcom/vungle/ads/internal/network/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/network/a;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/y;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/a0;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/network/a0;->a:Lcom/vungle/ads/internal/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/vungle/ads/internal/network/o;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/vungle/ads/internal/network/a0;->a:Lcom/vungle/ads/internal/y;

    invoke-interface {p1}, Lcom/vungle/ads/internal/y;->onSuccess()V

    return-void
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/vungle/ads/internal/network/a0;->a:Lcom/vungle/ads/internal/y;

    invoke-interface {p1}, Lcom/vungle/ads/internal/y;->a()V

    return-void
.end method
