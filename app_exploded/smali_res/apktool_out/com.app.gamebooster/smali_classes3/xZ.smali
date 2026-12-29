.class public final synthetic LxZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LxZ;->a:Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    return-void
.end method


# virtual methods
.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 1

    iget-object v0, p0, LxZ;->a:Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-static {v0, p1, p2, p3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Landroid/view/View;ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
