.class public final synthetic Lcp1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ldp1;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldp1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcp1;->a:Ldp1;

    iput p2, p0, Lcp1;->b:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lcp1;->a:Ldp1;

    iget-object v0, p1, Ldp1;->l:Lnp1;

    iget v1, p1, Ldp1;->k:I

    iget v2, p0, Lcp1;->b:I

    if-eq v2, v1, :cond_0

    iget-object p1, p1, Ldp1;->j:[F

    aget p1, p1, v2

    invoke-static {v0, p1}, Lnp1;->b(Lnp1;F)V

    :cond_0
    iget-object p1, v0, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    return-void
.end method
