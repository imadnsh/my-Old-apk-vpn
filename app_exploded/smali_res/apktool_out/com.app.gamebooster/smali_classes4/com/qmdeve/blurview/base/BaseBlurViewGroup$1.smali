.class Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qmdeve/blurview/base/BaseBlurViewGroup;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;


# direct methods
.method public constructor <init>(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)V
    .locals 0

    iput-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 4

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->d(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->e(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)V

    return v1

    :cond_1
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->performBlurSync(II)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;->this$0:Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    :cond_2
    :goto_0
    return v1
.end method
