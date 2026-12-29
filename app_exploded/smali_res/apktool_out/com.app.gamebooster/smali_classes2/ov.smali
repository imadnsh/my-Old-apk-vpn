.class public final synthetic Lov;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lm;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/app/AlertDialog;


# direct methods
.method public synthetic constructor <init>(Lm;Landroid/widget/EditText;Landroid/app/AlertDialog;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lov;->a:Lm;

    iput-object p2, p0, Lov;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lov;->c:Landroid/app/AlertDialog;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lov;->b:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lov;->a:Lm;

    iget-object v0, v0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LJS;

    const-string v1, "host"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, LJS;->g:LoS;

    iget-object v1, v1, LoS;->c:LTs;

    invoke-virtual {v1, p1}, LTs;->i0(Ljava/lang/String;)V

    check-cast v0, Lqq;

    invoke-virtual {v0}, Lqq;->u()V

    iget-object p1, p0, Lov;->c:Landroid/app/AlertDialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
