.class public final Lcom/vungle/ads/internal/j1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/j1;->a:Landroid/widget/ImageView;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Landroid/graphics/Bitmap;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/j1;->a:Landroid/widget/ImageView;

    if-eqz v0, :cond_0

    sget-object v1, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance v1, Lcom/vungle/ads/internal/i1;

    invoke-direct {v1, v0, p1}, Lcom/vungle/ads/internal/i1;-><init>(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    invoke-static {v1}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
