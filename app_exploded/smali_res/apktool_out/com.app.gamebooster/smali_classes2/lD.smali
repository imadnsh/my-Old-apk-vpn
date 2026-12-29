.class public final synthetic LlD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/Map;

.field public final synthetic c:Lcom/vungle/ads/internal/downloader/u;


# direct methods
.method public synthetic constructor <init>(Lcom/vungle/ads/internal/downloader/u;Ljava/util/Map;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LlD;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlD;->c:Lcom/vungle/ads/internal/downloader/u;

    iput-object p2, p0, LlD;->b:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;Lcom/vungle/ads/internal/downloader/u;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LlD;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlD;->b:Ljava/util/Map;

    iput-object p2, p0, LlD;->c:Lcom/vungle/ads/internal/downloader/u;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LlD;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LlD;->b:Ljava/util/Map;

    iget-object v1, p0, LlD;->c:Lcom/vungle/ads/internal/downloader/u;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ConfigManager;->a(Ljava/util/Map;Lcom/vungle/ads/internal/downloader/u;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LlD;->c:Lcom/vungle/ads/internal/downloader/u;

    iget-object v1, p0, LlD;->b:Ljava/util/Map;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ConfigManager;->a(Lcom/vungle/ads/internal/downloader/u;Ljava/util/Map;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
