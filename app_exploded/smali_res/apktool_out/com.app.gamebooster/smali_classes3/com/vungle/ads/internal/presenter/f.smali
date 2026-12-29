.class public final Lcom/vungle/ads/internal/presenter/f;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/u;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/f;->a:Lcom/vungle/ads/internal/presenter/u;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/f;->a:Lcom/vungle/ads/internal/presenter/u;

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/u;->a:Lcom/vungle/ads/internal/ui/view/j;

    iget-object v0, v0, Lcom/vungle/ads/internal/ui/view/j;->d:Lcom/vungle/ads/internal/ui/view/f;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/vungle/ads/internal/ui/view/f;->close()V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
