.class public final synthetic LyZ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLd1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LyZ;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 3

    iget v0, p0, LyZ;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p2, LQt2;->a:LMt2;

    const/16 v0, 0x287

    invoke-virtual {p2, v0}, LMt2;->g(I)LSw0;

    move-result-object p2

    const-string v0, "getInsets(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    iget v0, p2, LSw0;->a:I

    iget v1, p2, LSw0;->b:I

    iget v2, p2, LSw0;->c:I

    iget p2, p2, LSw0;->d:I

    invoke-virtual {p1, v0, v1, v2, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    sget-object p1, LQt2;->b:LQt2;

    return-object p1

    :pswitch_0
    invoke-static {p1, p2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Landroid/view/View;LQt2;)LQt2;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
