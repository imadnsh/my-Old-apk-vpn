.class public final synthetic Ld6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;I)V
    .locals 0

    iput p2, p0, Ld6;->a:I

    iput-object p1, p0, Ld6;->b:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget v0, p0, Ld6;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ld6;->b:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;

    invoke-static {v0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->i(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ld6;->b:Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;

    invoke-static {v0, p1, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;->j(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;Landroid/content/DialogInterface;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
