.class public final Lcom/vungle/ads/internal/w2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/x2;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/x2;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/w2;->a:Lcom/vungle/ads/internal/x2;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/vungle/ads/internal/w2;->a:Lcom/vungle/ads/internal/x2;

    iget-object v0, v0, Lcom/vungle/ads/internal/x2;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/vungle/ads/InitializationListener;

    invoke-interface {v1}, Lcom/vungle/ads/InitializationListener;->onSuccess()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/w2;->a:Lcom/vungle/ads/internal/x2;

    iget-object v0, v0, Lcom/vungle/ads/internal/x2;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
