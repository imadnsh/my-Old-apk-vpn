.class public final synthetic LMc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LNc0;


# direct methods
.method public synthetic constructor <init>(LNc0;I)V
    .locals 0

    iput p2, p0, LMc0;->a:I

    iput-object p1, p0, LMc0;->b:LNc0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LMc0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    iget-object v1, p0, LMc0;->b:LNc0;

    iput-object v0, v1, LNc0;->b:Landroid/view/Choreographer;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_0
    return-void

    :pswitch_0
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    iget-object v1, p0, LMc0;->b:LNc0;

    iput-object v0, v1, LNc0;->b:Landroid/view/Choreographer;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
