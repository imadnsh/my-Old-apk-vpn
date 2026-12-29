.class public final synthetic LN00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llw;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LQ00;


# direct methods
.method public synthetic constructor <init>(LQ00;I)V
    .locals 0

    iput p2, p0, LN00;->a:I

    iput-object p1, p0, LN00;->b:LQ00;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()V
    .locals 2

    iget v0, p0, LN00;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LN00;->b:LQ00;

    iget-object v0, v0, LQ00;->g:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v0, v1}, LyB2;->b0(Lcom/google/android/material/internal/CheckableImageButton;Ljava/lang/CharSequence;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LN00;->b:LQ00;

    iget-object v0, v0, LQ00;->c:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v0, v1}, LyB2;->b0(Lcom/google/android/material/internal/CheckableImageButton;Ljava/lang/CharSequence;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
