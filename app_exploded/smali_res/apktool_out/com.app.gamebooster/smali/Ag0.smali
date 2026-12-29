.class public final LAg0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LDZ1;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/ArrayList;

.field public final d:LuH1;

.field public final e:LJo;

.field public f:Z

.field public g:Z

.field public h:LnH1;

.field public i:Lxg0;

.field public j:Z

.field public k:Lxg0;

.field public l:Landroid/graphics/Bitmap;

.field public m:Lxg0;

.field public n:I

.field public o:I

.field public p:I


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/a;LDZ1;IILandroid/graphics/Bitmap;)V
    .locals 6

    iget-object v0, p1, Lcom/bumptech/glide/a;->a:LJo;

    iget-object p1, p1, Lcom/bumptech/glide/a;->c:Lvh0;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/bumptech/glide/a;->c(Landroid/content/Context;)LuH1;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/bumptech/glide/a;->c(Landroid/content/Context;)LuH1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LnH1;

    iget-object v3, p1, LuH1;->a:Lcom/bumptech/glide/a;

    iget-object v4, p1, LuH1;->b:Landroid/content/Context;

    const-class v5, Landroid/graphics/Bitmap;

    invoke-direct {v2, v3, p1, v5, v4}, LnH1;-><init>(Lcom/bumptech/glide/a;LuH1;Ljava/lang/Class;Landroid/content/Context;)V

    sget-object p1, LuH1;->k:LxH1;

    invoke-virtual {v2, p1}, LnH1;->r(LJm;)LnH1;

    move-result-object p1

    new-instance v2, LxH1;

    invoke-direct {v2}, LJm;-><init>()V

    sget-object v3, LnU;->b:LnU;

    invoke-virtual {v2, v3}, LJm;->d(LnU;)LJm;

    move-result-object v2

    check-cast v2, LxH1;

    invoke-virtual {v2}, LJm;->p()LJm;

    move-result-object v2

    check-cast v2, LxH1;

    invoke-virtual {v2}, LJm;->m()LJm;

    move-result-object v2

    check-cast v2, LxH1;

    invoke-virtual {v2, p3, p4}, LJm;->h(II)LJm;

    move-result-object p3

    invoke-virtual {p1, p3}, LnH1;->r(LJm;)LnH1;

    move-result-object p1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, LAg0;->c:Ljava/util/ArrayList;

    iput-object v1, p0, LAg0;->d:LuH1;

    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    new-instance v1, Lzg0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lzg0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p3, p4, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v0, p0, LAg0;->e:LJo;

    iput-object p3, p0, LAg0;->b:Landroid/os/Handler;

    iput-object p1, p0, LAg0;->h:LnH1;

    iput-object p2, p0, LAg0;->a:LDZ1;

    sget-object p1, LWi2;->b:LWi2;

    invoke-virtual {p0, p1, p5}, LAg0;->c(LId2;Landroid/graphics/Bitmap;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    iget-boolean v0, p0, LAg0;->f:Z

    if-eqz v0, :cond_5

    iget-boolean v0, p0, LAg0;->g:Z

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, LAg0;->m:Lxg0;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    iput-object v1, p0, LAg0;->m:Lxg0;

    invoke-virtual {p0, v0}, LAg0;->b(Lxg0;)V

    return-void

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, LAg0;->g:Z

    iget-object v1, p0, LAg0;->a:LDZ1;

    iget-object v2, v1, LDZ1;->l:LBg0;

    iget v3, v2, LBg0;->c:I

    if-lez v3, :cond_4

    iget v4, v1, LDZ1;->k:I

    if-gez v4, :cond_2

    goto :goto_0

    :cond_2
    if-ltz v4, :cond_3

    if-ge v4, v3, :cond_3

    iget-object v2, v2, LBg0;->e:Ljava/util/ArrayList;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lwg0;

    iget v2, v2, Lwg0;->i:I

    goto :goto_1

    :cond_3
    const/4 v2, -0x1

    goto :goto_1

    :cond_4
    :goto_0
    const/4 v2, 0x0

    :goto_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    int-to-long v5, v2

    add-long/2addr v3, v5

    iget v2, v1, LDZ1;->k:I

    add-int/2addr v2, v0

    iget-object v0, v1, LDZ1;->l:LBg0;

    iget v0, v0, LBg0;->c:I

    rem-int/2addr v2, v0

    iput v2, v1, LDZ1;->k:I

    new-instance v0, Lxg0;

    iget-object v5, p0, LAg0;->b:Landroid/os/Handler;

    invoke-direct {v0, v5, v2, v3, v4}, Lxg0;-><init>(Landroid/os/Handler;IJ)V

    iput-object v0, p0, LAg0;->k:Lxg0;

    iget-object v0, p0, LAg0;->h:LnH1;

    new-instance v2, LTc1;

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-direct {v2, v3}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance v3, LxH1;

    invoke-direct {v3}, LJm;-><init>()V

    invoke-virtual {v3, v2}, LJm;->l(LTc1;)LJm;

    move-result-object v2

    check-cast v2, LxH1;

    invoke-virtual {v0, v2}, LnH1;->r(LJm;)LnH1;

    move-result-object v0

    invoke-virtual {v0, v1}, LnH1;->w(Ljava/lang/Object;)LnH1;

    move-result-object v0

    iget-object v1, p0, LAg0;->k:Lxg0;

    invoke-virtual {v0, v1, v0}, LnH1;->u(Lh62;LJm;)V

    :cond_5
    :goto_2
    return-void
.end method

.method public final b(Lxg0;)V
    .locals 8

    const/4 v0, 0x0

    iput-boolean v0, p0, LAg0;->g:Z

    iget-boolean v0, p0, LAg0;->j:Z

    const/4 v1, 0x2

    iget-object v2, p0, LAg0;->b:Landroid/os/Handler;

    if-eqz v0, :cond_0

    invoke-virtual {v2, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void

    :cond_0
    iget-boolean v0, p0, LAg0;->f:Z

    if-nez v0, :cond_1

    iput-object p1, p0, LAg0;->m:Lxg0;

    return-void

    :cond_1
    iget-object v0, p1, Lxg0;->g:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_9

    iget-object v0, p0, LAg0;->l:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_2

    iget-object v3, p0, LAg0;->e:LJo;

    invoke-interface {v3, v0}, LJo;->b(Landroid/graphics/Bitmap;)V

    const/4 v0, 0x0

    iput-object v0, p0, LAg0;->l:Landroid/graphics/Bitmap;

    :cond_2
    iget-object v0, p0, LAg0;->i:Lxg0;

    iput-object p1, p0, LAg0;->i:Lxg0;

    iget-object p1, p0, LAg0;->c:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    :goto_0
    if-ltz v3, :cond_8

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lyg0;

    check-cast v4, Ltg0;

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v5

    :goto_1
    instance-of v6, v5, Landroid/graphics/drawable/Drawable;

    if-eqz v6, :cond_3

    check-cast v5, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v5

    goto :goto_1

    :cond_3
    if-nez v5, :cond_4

    invoke-virtual {v4}, Ltg0;->stop()V

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    goto :goto_3

    :cond_4
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    iget-object v5, v4, Ltg0;->a:LHc;

    iget-object v5, v5, LHc;->b:Ljava/lang/Object;

    check-cast v5, LAg0;

    iget-object v6, v5, LAg0;->i:Lxg0;

    const/4 v7, -0x1

    if-eqz v6, :cond_5

    iget v6, v6, Lxg0;->e:I

    goto :goto_2

    :cond_5
    move v6, v7

    :goto_2
    iget-object v5, v5, LAg0;->a:LDZ1;

    iget-object v5, v5, LDZ1;->l:LBg0;

    iget v5, v5, LBg0;->c:I

    add-int/lit8 v5, v5, -0x1

    if-ne v6, v5, :cond_6

    iget v5, v4, Ltg0;->f:I

    add-int/lit8 v5, v5, 0x1

    iput v5, v4, Ltg0;->f:I

    :cond_6
    iget v5, v4, Ltg0;->g:I

    if-eq v5, v7, :cond_7

    iget v6, v4, Ltg0;->f:I

    if-lt v6, v5, :cond_7

    invoke-virtual {v4}, Ltg0;->stop()V

    :cond_7
    :goto_3
    add-int/lit8 v3, v3, -0x1

    goto :goto_0

    :cond_8
    if-eqz v0, :cond_9

    invoke-virtual {v2, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_9
    invoke-virtual {p0}, LAg0;->a()V

    return-void
.end method

.method public final c(LId2;Landroid/graphics/Bitmap;)V
    .locals 3

    const-string v0, "Argument must not be null"

    invoke-static {p1, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LAg0;->l:Landroid/graphics/Bitmap;

    iget-object v0, p0, LAg0;->h:LnH1;

    new-instance v1, LxH1;

    invoke-direct {v1}, LJm;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, LJm;->n(LId2;Z)LJm;

    move-result-object p1

    invoke-virtual {v0, p1}, LnH1;->r(LJm;)LnH1;

    move-result-object p1

    iput-object p1, p0, LAg0;->h:LnH1;

    invoke-static {p2}, Lfl2;->c(Landroid/graphics/Bitmap;)I

    move-result p1

    iput p1, p0, LAg0;->n:I

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p1

    iput p1, p0, LAg0;->o:I

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    iput p1, p0, LAg0;->p:I

    return-void
.end method
