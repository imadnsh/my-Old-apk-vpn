.class public final Lcom/vungle/ads/internal/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/InitializationListener;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/u;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/vungle/ads/VungleCSBData;

.field public final synthetic e:Lcom/vungle/ads/internal/load/a;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/u;Lcom/vungle/ads/internal/load/a;Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/l;->a:Lcom/vungle/ads/internal/u;

    iput-object p3, p0, Lcom/vungle/ads/internal/l;->b:Ljava/lang/String;

    iput-object p4, p0, Lcom/vungle/ads/internal/l;->c:Ljava/lang/String;

    iput-object p5, p0, Lcom/vungle/ads/internal/l;->d:Lcom/vungle/ads/VungleCSBData;

    iput-object p2, p0, Lcom/vungle/ads/internal/l;->e:Lcom/vungle/ads/internal/load/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onError(Lcom/vungle/ads/VungleError;)V
    .locals 1

    const-string v0, "vungleError"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/l;->e:Lcom/vungle/ads/internal/load/a;

    invoke-interface {v0, p1}, Lcom/vungle/ads/internal/load/a;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void
.end method

.method public final onSuccess()V
    .locals 5

    iget-object v0, p0, Lcom/vungle/ads/internal/l;->a:Lcom/vungle/ads/internal/u;

    iget-object v1, p0, Lcom/vungle/ads/internal/l;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/vungle/ads/internal/l;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/vungle/ads/internal/l;->d:Lcom/vungle/ads/VungleCSBData;

    iget-object v4, p0, Lcom/vungle/ads/internal/l;->e:Lcom/vungle/ads/internal/load/a;

    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/vungle/ads/internal/u;->b(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/VungleCSBData;Lcom/vungle/ads/internal/load/a;)V

    return-void
.end method
