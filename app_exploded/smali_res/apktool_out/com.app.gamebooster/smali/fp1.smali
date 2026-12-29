.class public final Lfp1;
.super Landroidx/recyclerview/widget/q;
.source "SourceFile"


# instance fields
.field public final b:Landroid/widget/TextView;

.field public final c:Landroid/widget/TextView;

.field public final d:Landroid/widget/ImageView;

.field public final synthetic e:Lnp1;


# direct methods
.method public constructor <init>(Lnp1;Landroid/view/View;)V
    .locals 1

    iput-object p1, p0, Lfp1;->e:Lnp1;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/q;-><init>(Landroid/view/View;)V

    sget p1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v0, 0x1a

    if-ge p1, v0, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p2, p1}, Landroid/view/View;->setFocusable(Z)V

    :cond_0
    const p1, 0x7f0a017e

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lfp1;->b:Landroid/widget/TextView;

    const p1, 0x7f0a0194

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lfp1;->c:Landroid/widget/TextView;

    const p1, 0x7f0a017c

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, Lfp1;->d:Landroid/widget/ImageView;

    new-instance p1, Lpv;

    const/16 v0, 0xe

    invoke-direct {p1, p0, v0}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
