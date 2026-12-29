.class public final LQo2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:Landroid/graphics/Canvas;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Landroid/graphics/Bitmap;

.field public final synthetic e:Landroid/graphics/Paint;

.field public final synthetic f:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public constructor <init>(LUo2;Landroid/graphics/Canvas;Landroid/view/View;Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/graphics/Paint;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LQo2;->a:Landroid/graphics/Canvas;

    iput-object p3, p0, LQo2;->b:Landroid/view/View;

    iput-object p4, p0, LQo2;->c:Landroid/view/View;

    iput-object p5, p0, LQo2;->d:Landroid/graphics/Bitmap;

    iput-object p6, p0, LQo2;->e:Landroid/graphics/Paint;

    iput-object p7, p0, LQo2;->f:Ljava/util/concurrent/CountDownLatch;

    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 4

    iget-object p1, p0, LQo2;->a:Landroid/graphics/Canvas;

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    iget-object v1, p0, LQo2;->b:Landroid/view/View;

    iget-object v2, p0, LQo2;->c:Landroid/view/View;

    invoke-static {p1, v1, v2}, LUo2;->f(Landroid/graphics/Canvas;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Matrix;

    const/4 v1, 0x0

    iget-object v2, p0, LQo2;->e:Landroid/graphics/Paint;

    iget-object v3, p0, LQo2;->d:Landroid/graphics/Bitmap;

    invoke-virtual {p1, v3, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    invoke-static {v3}, LUo2;->m(Landroid/graphics/Bitmap;)V

    iget-object p1, p0, LQo2;->f:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
