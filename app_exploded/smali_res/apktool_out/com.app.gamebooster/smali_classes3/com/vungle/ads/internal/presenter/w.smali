.class public final Lcom/vungle/ads/internal/presenter/w;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/b0;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/b0;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/w;->a:Lcom/vungle/ads/internal/presenter/b0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/w;->a:Lcom/vungle/ads/internal/presenter/b0;

    iget-object v0, v0, Lcom/vungle/ads/internal/presenter/b0;->c:Lcom/vungle/ads/internal/model/m0;

    iget-object v0, v0, Lcom/vungle/ads/internal/model/m0;->h:Lcom/vungle/ads/internal/util/u;

    return-object v0
.end method
