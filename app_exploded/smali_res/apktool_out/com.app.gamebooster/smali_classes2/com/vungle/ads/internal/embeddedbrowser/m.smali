.class public final Lcom/vungle/ads/internal/embeddedbrowser/m;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/m;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/m;->a:Ljava/lang/Object;

    if-eq v0, v2, :cond_1

    goto :goto_2

    :cond_1
    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz v0, :cond_2

    invoke-static {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;)Lcom/vungle/ads/internal/embeddedbrowser/i;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->d:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    if-eqz v0, :cond_4

    iget-object v2, v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz v2, :cond_3

    invoke-static {v2}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;)Lcom/vungle/ads/internal/embeddedbrowser/i;

    move-result-object v1

    :cond_3
    iput-object v1, v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    :cond_4
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "EmbeddedBrowser"

    const-string v1, "[release] ad released, the browser stays open"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
