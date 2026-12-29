.class public final Lrz1;
.super Lvy1;
.source "SourceFile"


# instance fields
.field public final synthetic x:Lsz1;


# direct methods
.method public constructor <init>(Lsz1;ZI)V
    .locals 0

    iput-object p1, p0, Lrz1;->x:Lsz1;

    invoke-direct {p0, p1, p3, p2}, Lvy1;-><init>(Landroid/view/View;IZ)V

    return-void
.end method


# virtual methods
.method public final g(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 1

    const-string v0, "host"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x10

    if-ne p2, v0, :cond_2

    iget-object p1, p0, Lrz1;->x:Lsz1;

    invoke-virtual {p1}, Lsf;->getText()Landroid/text/Editable;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result p2

    if-lez p2, :cond_0

    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setSelection(I)V

    :cond_0
    invoke-virtual {p1}, Lsz1;->i()Z

    move-result p1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-super {p0, p1, p2, p3}, Lvy1;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
