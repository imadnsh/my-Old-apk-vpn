.class public final synthetic Lcp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I)V
    .locals 0

    iput p2, p0, Lcp;->a:I

    iput-object p1, p0, Lcp;->b:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 1

    iget v0, p0, Lcp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcp;->b:Landroid/view/View;

    check-cast v0, Lcom/applovin/impl/adview/b;

    invoke-static {v0, p1}, Lcom/applovin/impl/adview/b;->b(Lcom/applovin/impl/adview/b;Landroid/view/View;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, Lcp;->b:Landroid/view/View;

    check-cast v0, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;->f(Lcom/qmdeve/blurview/widget/BlurFloatingButtonView;Landroid/view/View;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
