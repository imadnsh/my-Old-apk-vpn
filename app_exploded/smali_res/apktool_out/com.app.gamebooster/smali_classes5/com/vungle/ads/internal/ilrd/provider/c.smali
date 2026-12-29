.class public final Lcom/vungle/ads/internal/ilrd/provider/c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

.field public final synthetic b:LrN0;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;LrN0;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/ilrd/provider/c;->a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

    iput-object p2, p0, Lcom/vungle/ads/internal/ilrd/provider/c;->b:LrN0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/vungle/ads/internal/ilrd/provider/c;->a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

    iget-object v1, p0, Lcom/vungle/ads/internal/ilrd/provider/c;->b:LrN0;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->a(Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;LrN0;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    return-object v0
.end method
