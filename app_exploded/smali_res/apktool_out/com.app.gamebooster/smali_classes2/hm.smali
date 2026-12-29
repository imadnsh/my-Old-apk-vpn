.class public final synthetic Lhm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lhm;->a:I

    iput-object p1, p0, Lhm;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 1

    iget v0, p0, Lhm;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lhm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/j5;

    invoke-static {v0}, Lcom/applovin/impl/j5;->a(Lcom/applovin/impl/j5;)Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, Lhm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/f1;

    invoke-static {v0}, Lcom/vungle/ads/internal/f1;->d(Lcom/vungle/ads/internal/f1;)Z

    move-result v0

    return v0

    :pswitch_1
    iget-object v0, p0, Lhm;->b:Ljava/lang/Object;

    check-cast v0, LXA1;

    invoke-static {v0}, LXA1;->a(LXA1;)V

    const/4 v0, 0x1

    return v0

    :pswitch_2
    iget-object v0, p0, Lhm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/qmdeve/blurview/base/BaseBlurView;

    invoke-static {v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->d(Lcom/qmdeve/blurview/base/BaseBlurView;)Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
