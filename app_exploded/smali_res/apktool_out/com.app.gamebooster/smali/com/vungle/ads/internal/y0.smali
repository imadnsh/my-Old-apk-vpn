.class public final Lcom/vungle/ads/internal/y0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/a1;

.field public final synthetic b:Lcom/vungle/ads/internal/z0;

.field public final synthetic c:Lcom/vungle/ads/internal/model/m0;

.field public final synthetic d:Lcom/vungle/ads/internal/model/w3;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/a1;Lcom/vungle/ads/internal/z0;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/y0;->a:Lcom/vungle/ads/internal/a1;

    iput-object p2, p0, Lcom/vungle/ads/internal/y0;->b:Lcom/vungle/ads/internal/z0;

    iput-object p3, p0, Lcom/vungle/ads/internal/y0;->c:Lcom/vungle/ads/internal/model/m0;

    iput-object p4, p0, Lcom/vungle/ads/internal/y0;->d:Lcom/vungle/ads/internal/model/w3;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/y0;->a:Lcom/vungle/ads/internal/a1;

    iget-object v1, p0, Lcom/vungle/ads/internal/y0;->b:Lcom/vungle/ads/internal/z0;

    iget-object v2, p0, Lcom/vungle/ads/internal/y0;->c:Lcom/vungle/ads/internal/model/m0;

    iget-object v3, p0, Lcom/vungle/ads/internal/y0;->d:Lcom/vungle/ads/internal/model/w3;

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/a1;->a(Lcom/vungle/ads/internal/a1;Lcom/vungle/ads/internal/z0;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
