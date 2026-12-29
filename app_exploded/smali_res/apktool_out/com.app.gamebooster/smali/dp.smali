.class public final synthetic Ldp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Ldp;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldp;->f:Ljava/lang/Object;

    iput p2, p0, Ldp;->b:I

    iput p3, p0, Ldp;->c:I

    iput p4, p0, Ldp;->d:I

    iput p5, p0, Ldp;->e:I

    iput-object p6, p0, Ldp;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/modules/toast/ToastModule;Ljava/lang/String;IIII)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Ldp;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldp;->f:Ljava/lang/Object;

    iput-object p2, p0, Ldp;->g:Ljava/lang/Object;

    iput p3, p0, Ldp;->b:I

    iput p4, p0, Ldp;->c:I

    iput p5, p0, Ldp;->d:I

    iput p6, p0, Ldp;->e:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget v0, p0, Ldp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ldp;->f:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/facebook/react/modules/toast/ToastModule;

    iget-object v0, p0, Ldp;->g:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget v5, p0, Ldp;->d:I

    iget v6, p0, Ldp;->e:I

    iget v3, p0, Ldp;->b:I

    iget v4, p0, Ldp;->c:I

    invoke-static/range {v1 .. v6}, Lcom/facebook/react/modules/toast/ToastModule;->c(Lcom/facebook/react/modules/toast/ToastModule;Ljava/lang/String;IIII)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ldp;->f:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/graphics/Bitmap;

    iget-object v0, p0, Ldp;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Ljava/util/concurrent/CountDownLatch;

    iget v2, p0, Ldp;->b:I

    iget v3, p0, Ldp;->c:I

    iget v4, p0, Ldp;->d:I

    iget v5, p0, Ldp;->e:I

    invoke-static/range {v1 .. v6}, Lcom/qmdeve/blurview/BlurNative;->c(Landroid/graphics/Bitmap;IIIILjava/util/concurrent/CountDownLatch;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
