.class public final synthetic Lnv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lnv;->a:I

    iput-object p2, p0, Lnv;->b:Ljava/lang/Object;

    iput-object p3, p0, Lnv;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget v0, p0, Lnv;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lnv;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/W8;

    iget-object v1, p0, Lnv;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/W8$b;

    invoke-static {v0, v1, p1}, Lcom/ironsource/W8;->b(Lcom/ironsource/W8;Lcom/ironsource/W8$b;Landroid/view/View;)V

    return-void

    :pswitch_0
    iget-object p1, p0, Lnv;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    iget-object v0, p0, Lnv;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :pswitch_1
    iget-object p1, p0, Lnv;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/EditText;

    iget-object v0, p0, Lnv;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
