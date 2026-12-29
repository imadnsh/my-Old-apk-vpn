.class public final Lcom/vungle/ads/internal/embeddedbrowser/j;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/j;->a:Ljava/lang/Object;

    if-ne v0, v1, :cond_1

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->d:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    if-eqz v0, :cond_1

    const-string v1, "ad_dismissed"

    iput-object v1, v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    :cond_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
