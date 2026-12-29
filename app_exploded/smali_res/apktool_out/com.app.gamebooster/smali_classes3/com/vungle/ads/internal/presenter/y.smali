.class public final Lcom/vungle/ads/internal/presenter/y;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/b0;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/b0;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/y;->a:Lcom/vungle/ads/internal/presenter/b0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/y;->a:Lcom/vungle/ads/internal/presenter/b0;

    iget-object v1, v0, Lcom/vungle/ads/internal/presenter/b0;->f:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v1, :cond_0

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/b0;->b:Lcom/vungle/ads/internal/presenter/c0;

    check-cast v0, Lcom/vungle/ads/internal/r1;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/r1;->p()Ljava/lang/String;

    move-result-object v0

    const-string v2, "open"

    const-string v3, "adLeftApplication"

    invoke-virtual {v1, v2, v3, v0}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
