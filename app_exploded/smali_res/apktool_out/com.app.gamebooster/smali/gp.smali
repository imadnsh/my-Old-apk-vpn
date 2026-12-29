.class public final synthetic Lgp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;


# direct methods
.method public synthetic constructor <init>(Lcom/qmdeve/blurview/widget/BlurTitlebarView;I)V
    .locals 0

    iput p2, p0, Lgp;->a:I

    iput-object p1, p0, Lgp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    iget v0, p0, Lgp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->l(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Landroid/animation/ValueAnimator;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lgp;->b:Lcom/qmdeve/blurview/widget/BlurTitlebarView;

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/widget/BlurTitlebarView;->g(Lcom/qmdeve/blurview/widget/BlurTitlebarView;Landroid/animation/ValueAnimator;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
