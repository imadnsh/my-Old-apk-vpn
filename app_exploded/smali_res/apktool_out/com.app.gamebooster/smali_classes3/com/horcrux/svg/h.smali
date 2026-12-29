.class public final Lcom/horcrux/svg/h;
.super Lnm;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/horcrux/svg/i;


# direct methods
.method public constructor <init>(Lcom/horcrux/svg/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/horcrux/svg/h;->a:Lcom/horcrux/svg/i;

    return-void
.end method


# virtual methods
.method public final d(LNJ;)V
    .locals 2

    iget-object v0, p0, Lcom/horcrux/svg/h;->a:Lcom/horcrux/svg/i;

    iget-object v0, v0, Lcom/horcrux/svg/i;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    check-cast p1, Lt0;

    invoke-virtual {p1}, Lt0;->c()Ljava/lang/Throwable;

    move-result-object p1

    const-string v0, "RNSVG: fetchDecodedImage failed!"

    new-array v1, v1, [Ljava/lang/Object;

    invoke-static {p1, v0, v1}, Lv50;->v(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final e(Lt0;)V
    .locals 1

    invoke-virtual {p1}, Lt0;->f()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p1}, LNJ;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LAN;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LYy;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYy;

    check-cast v0, LBN;

    iget-object v0, v0, LBN;->e:Landroid/graphics/Bitmap;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/horcrux/svg/h;->f(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p1}, LAN;->h(LAN;)V

    return-void

    :catchall_0
    move-exception v0

    invoke-static {p1}, LAN;->h(LAN;)V

    throw v0
.end method

.method public final f(Landroid/graphics/Bitmap;)V
    .locals 9

    iget-object v0, p0, Lcom/horcrux/svg/h;->a:Lcom/horcrux/svg/i;

    iget-object v1, v0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v1, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    new-instance v2, Lcom/horcrux/svg/events/SvgLoadEvent;

    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v4

    iget-object v5, v0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    iget-object v6, v0, Lcom/horcrux/svg/i;->e:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    int-to-float v8, p1

    invoke-direct/range {v2 .. v8}, Lcom/horcrux/svg/events/SvgLoadEvent;-><init>(IILcom/facebook/react/bridge/ReactContext;Ljava/lang/String;FF)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    iget-object p1, v0, Lcom/horcrux/svg/i;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v0}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/horcrux/svg/SvgView;->invalidate()V

    :cond_0
    return-void
.end method
