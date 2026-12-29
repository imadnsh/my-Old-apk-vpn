.class public final synthetic Lgm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:Lcom/qmdeve/blurview/base/BaseBlurView;

.field public final synthetic b:Landroid/view/SurfaceView;

.field public final synthetic c:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/qmdeve/blurview/base/BaseBlurView;Landroid/view/SurfaceView;Landroid/graphics/Bitmap;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgm;->a:Lcom/qmdeve/blurview/base/BaseBlurView;

    iput-object p2, p0, Lgm;->b:Landroid/view/SurfaceView;

    iput-object p3, p0, Lgm;->c:Landroid/graphics/Bitmap;

    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 3

    iget-object v0, p0, Lgm;->b:Landroid/view/SurfaceView;

    iget-object v1, p0, Lgm;->c:Landroid/graphics/Bitmap;

    iget-object v2, p0, Lgm;->a:Lcom/qmdeve/blurview/base/BaseBlurView;

    invoke-static {p1, v1, v0, v2}, Lcom/qmdeve/blurview/base/BaseBlurView;->e(ILandroid/graphics/Bitmap;Landroid/view/SurfaceView;Lcom/qmdeve/blurview/base/BaseBlurView;)V

    return-void
.end method
