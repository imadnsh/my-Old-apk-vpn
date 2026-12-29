.class public final synthetic Lfm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    iput p3, p0, Lfm;->a:I

    iput-object p1, p0, Lfm;->c:Ljava/lang/Object;

    iput p2, p0, Lfm;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 2

    iget v0, p0, Lfm;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lfm;->c:Ljava/lang/Object;

    check-cast v0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    iget v1, p0, Lfm;->b:I

    invoke-static {v0, v1, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->a(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;II)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lfm;->c:Ljava/lang/Object;

    check-cast v0, Lcom/qmdeve/blurview/base/BaseBlurView;

    iget v1, p0, Lfm;->b:I

    invoke-static {v0, v1, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->a(Lcom/qmdeve/blurview/base/BaseBlurView;II)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
