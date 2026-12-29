.class public final synthetic LQx1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaPlayer$OnPreparedListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LQx1;->a:I

    iput-object p1, p0, LQx1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPrepared(Landroid/media/MediaPlayer;)V
    .locals 3

    iget v0, p0, LQx1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQx1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/view/d;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/ui/view/d;->a(Lcom/vungle/ads/internal/ui/view/d;Landroid/media/MediaPlayer;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LQx1;->b:Ljava/lang/Object;

    check-cast v0, LSx1;

    invoke-virtual {p1}, Landroid/media/MediaPlayer;->getDuration()I

    move-result v1

    int-to-double v1, v1

    iput-wide v1, v0, LSx1;->f:D

    const/4 v1, 0x1

    iput-boolean v1, v0, LSx1;->m:Z

    iget-boolean v2, v0, LSx1;->l:Z

    invoke-virtual {p1, v2}, Landroid/media/MediaPlayer;->setLooping(Z)V

    iget-boolean v2, v0, LSx1;->n:Z

    if-eqz v2, :cond_0

    invoke-virtual {p1}, Landroid/media/MediaPlayer;->start()V

    iput-boolean v1, v0, LSx1;->k:Z

    const/4 p1, 0x0

    iput-boolean p1, v0, LSx1;->n:Z

    :cond_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
