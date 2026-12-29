.class public final Lcom/vungle/ads/internal/presenter/e;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/u;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/e;->a:Lcom/vungle/ads/internal/presenter/u;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lcom/vungle/ads/internal/r0;

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/e;->a:Lcom/vungle/ads/internal/presenter/u;

    invoke-static {v1}, Lcom/vungle/ads/internal/presenter/u;->a(Lcom/vungle/ads/internal/presenter/u;)Lcom/vungle/ads/internal/ui/view/j;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "adWidget.context"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/vungle/ads/internal/presenter/e;->a:Lcom/vungle/ads/internal/presenter/u;

    invoke-static {v2}, Lcom/vungle/ads/internal/presenter/u;->b(Lcom/vungle/ads/internal/presenter/u;)Lcom/vungle/ads/internal/model/m0;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/vungle/ads/internal/r0;-><init>(Landroid/content/Context;Lcom/vungle/ads/internal/model/m0;)V

    return-object v0
.end method
