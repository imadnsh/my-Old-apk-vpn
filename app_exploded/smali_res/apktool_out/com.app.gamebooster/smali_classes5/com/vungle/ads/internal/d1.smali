.class public final Lcom/vungle/ads/internal/d1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/View$OnAttachStateChangeListener;

.field public b:I

.field public c:Lcom/vungle/ads/internal/c1;

.field public d:Landroid/view/ViewTreeObserver;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/b1;)V
    .locals 1

    const-string v0, "attachListener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/d1;->a:Landroid/view/View$OnAttachStateChangeListener;

    return-void
.end method


# virtual methods
.method public final a()Landroid/view/View$OnAttachStateChangeListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/vungle/ads/internal/d1;->a:Landroid/view/View$OnAttachStateChangeListener;

    return-object v0
.end method

.method public final a(Landroid/view/ViewTreeObserver;)V
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/c1;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/vungle/ads/internal/d1;->c:Lcom/vungle/ads/internal/c1;

    return-void
.end method

.method public final b()Lcom/vungle/ads/internal/c1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/d1;->c:Lcom/vungle/ads/internal/c1;

    return-object v0
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Lcom/vungle/ads/internal/d1;->b:I

    return v0
.end method

.method public final d()Landroid/view/ViewTreeObserver;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/d1;->d:Landroid/view/ViewTreeObserver;

    return-object v0
.end method

.method public final e()V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/vungle/ads/internal/d1;->b:I

    return-void
.end method
