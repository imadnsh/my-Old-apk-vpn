.class public final Lcom/vungle/ads/internal/ilrd/d;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/ilrd/d;->a:Landroid/content/Context;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    iget-object v1, p0, Lcom/vungle/ads/internal/ilrd/d;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a(Landroid/content/Context;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
