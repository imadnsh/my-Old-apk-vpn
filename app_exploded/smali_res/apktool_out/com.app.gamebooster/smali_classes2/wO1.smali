.class public final LwO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic a:LwI;


# direct methods
.method public constructor <init>(LwI;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwO1;->a:LwI;

    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 6

    iget-object p2, p0, LwO1;->a:LwI;

    iget-object p3, p2, LHO1;->p:Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p3

    iput-object p3, p2, LHO1;->b0:Ljava/lang/CharSequence;

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    xor-int/lit8 p4, p3, 0x1

    invoke-virtual {p2, p4}, LHO1;->w(Z)V

    iget-boolean p4, p2, LHO1;->W:Z

    const/16 v0, 0x8

    if-eqz p4, :cond_0

    iget-boolean p4, p2, LHO1;->P:Z

    if-nez p4, :cond_0

    if-eqz p3, :cond_0

    iget-object p3, p2, LHO1;->u:Landroid/widget/ImageView;

    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    const/4 v0, 0x0

    :cond_0
    iget-object p3, p2, LHO1;->w:Landroid/widget/ImageView;

    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    invoke-virtual {p2}, LHO1;->s()V

    invoke-virtual {p2}, LHO1;->v()V

    iget-object p3, p2, LHO1;->K:LDO1;

    if-eqz p3, :cond_1

    iget-object p3, p2, LHO1;->a0:Ljava/lang/String;

    invoke-static {p1, p3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p3

    if-nez p3, :cond_1

    iget-object p3, p2, LHO1;->K:LDO1;

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast p3, LO5;

    iget-object p3, p3, LO5;->b:Ljava/lang/Object;

    check-cast p3, LvO1;

    new-instance v0, Lyb0;

    iget v2, p3, LvO1;->m:I

    invoke-virtual {p3}, Landroid/view/View;->getId()I

    move-result v3

    const/4 v4, 0x5

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lyb0;-><init>(Ljava/lang/String;IIIZ)V

    invoke-virtual {p3, v0}, LvO1;->r(Ld20;)V

    :cond_1
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p2, LHO1;->a0:Ljava/lang/String;

    return-void
.end method
