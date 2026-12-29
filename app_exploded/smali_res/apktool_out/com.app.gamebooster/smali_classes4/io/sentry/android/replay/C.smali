.class public final Lio/sentry/android/replay/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/replay/E;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Lio/sentry/android/replay/E;Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/C;->a:Lio/sentry/android/replay/E;

    iput-object p2, p0, Lio/sentry/android/replay/C;->b:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 6

    iget-object v0, p0, Lio/sentry/android/replay/C;->a:Lio/sentry/android/replay/E;

    iget-object v1, v0, Lio/sentry/android/replay/E;->g:Ljava/util/ArrayList;

    invoke-static {v1}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lio/sentry/android/replay/C;->b:Landroid/view/View;

    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    if-nez v1, :cond_1

    invoke-static {v2, p0}, Lio/sentry/config/a;->N(Landroid/view/View;Lio/sentry/android/replay/C;)V

    return v3

    :cond_1
    const-string v1, "<this>"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v1

    if-lez v1, :cond_4

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v1

    if-lez v1, :cond_4

    invoke-static {v2, p0}, Lio/sentry/config/a;->N(Landroid/view/View;Lio/sentry/android/replay/C;)V

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v1

    iget-object v4, v0, Lio/sentry/android/replay/E;->h:Landroid/graphics/Point;

    iget v4, v4, Landroid/graphics/Point;->x:I

    if-ne v1, v4, :cond_3

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v1

    iget-object v4, v0, Lio/sentry/android/replay/E;->h:Landroid/graphics/Point;

    iget v4, v4, Landroid/graphics/Point;->y:I

    if-eq v1, v4, :cond_2

    goto :goto_1

    :cond_2
    return v3

    :cond_3
    :goto_1
    iget-object v1, v0, Lio/sentry/android/replay/E;->h:Landroid/graphics/Point;

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v5

    invoke-virtual {v1, v4, v5}, Landroid/graphics/Point;->set(II)V

    iget-object v0, v0, Lio/sentry/android/replay/E;->c:Lio/sentry/android/replay/ReplayIntegration;

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/ReplayIntegration;->i0(II)V

    :cond_4
    return v3
.end method
