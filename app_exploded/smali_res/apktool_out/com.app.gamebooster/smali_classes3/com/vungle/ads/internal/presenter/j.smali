.class public final Lcom/vungle/ads/internal/presenter/j;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/u;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/u;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/j;->a:Lcom/vungle/ads/internal/presenter/u;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/j;->a:Lcom/vungle/ads/internal/presenter/u;

    iget-object v1, v0, Lcom/vungle/ads/internal/presenter/u;->i:Lcom/vungle/ads/internal/presenter/a;

    if-eqz v1, :cond_0

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/u;->c:Lcom/vungle/ads/internal/model/w3;

    iget-object v0, v0, Lcom/vungle/ads/internal/model/w3;->a:Ljava/lang/String;

    const-string v2, "open"

    const-string v3, "adLeftApplication"

    invoke-virtual {v1, v2, v3, v0}, Lcom/vungle/ads/internal/presenter/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
