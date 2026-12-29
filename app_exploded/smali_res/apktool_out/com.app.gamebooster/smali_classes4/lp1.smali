.class public abstract Llp1;
.super Landroidx/recyclerview/widget/j;
.source "SourceFile"


# instance fields
.field public i:Ljava/util/List;

.field public final synthetic j:Lnp1;


# direct methods
.method public constructor <init>(Lnp1;)V
    .locals 0

    iput-object p1, p0, Llp1;->j:Lnp1;

    invoke-direct {p0}, Landroidx/recyclerview/widget/j;-><init>()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llp1;->i:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public a(Lhp1;I)V
    .locals 7

    iget-object v0, p0, Llp1;->j:Lnp1;

    iget-object v3, v0, Lnp1;->j0:Landroidx/media3/common/Player;

    if-nez v3, :cond_0

    return-void

    :cond_0
    if-nez p2, :cond_1

    invoke-virtual {p0, p1}, Llp1;->b(Lhp1;)V

    return-void

    :cond_1
    iget-object v0, p0, Llp1;->i:Ljava/util/List;

    const/4 v1, 0x1

    sub-int/2addr p2, v1

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    move-object v5, p2

    check-cast v5, Ljp1;

    iget-object p2, v5, Ljp1;->a:Landroidx/media3/common/Tracks$Group;

    invoke-virtual {p2}, Landroidx/media3/common/Tracks$Group;->getMediaTrackGroup()Landroidx/media3/common/TrackGroup;

    move-result-object v4

    invoke-interface {v3}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object p2

    iget-object p2, p2, Landroidx/media3/common/TrackSelectionParameters;->overrides:Lrs0;

    invoke-virtual {p2, v4}, Lrs0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    const/4 v0, 0x0

    if-eqz p2, :cond_2

    iget-object p2, v5, Ljp1;->a:Landroidx/media3/common/Tracks$Group;

    iget v2, v5, Ljp1;->b:I

    invoke-virtual {p2, v2}, Landroidx/media3/common/Tracks$Group;->isTrackSelected(I)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_0

    :cond_2
    move v1, v0

    :goto_0
    iget-object p2, p1, Lhp1;->b:Landroid/widget/TextView;

    iget-object v2, v5, Ljp1;->c:Ljava/lang/String;

    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p1, Lhp1;->c:Landroid/view/View;

    if-eqz v1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v0, 0x4

    :goto_1
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p1, Landroidx/recyclerview/widget/q;->itemView:Landroid/view/View;

    new-instance v1, Lkp1;

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Lkp1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public abstract b(Lhp1;)V
.end method

.method public abstract c(Ljava/lang/String;)V
.end method

.method public final getItemCount()I
    .locals 1

    iget-object v0, p0, Llp1;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Llp1;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/q;I)V
    .locals 0

    check-cast p1, Lhp1;

    invoke-virtual {p0, p1, p2}, Llp1;->a(Lhp1;I)V

    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/q;
    .locals 2

    iget-object p2, p0, Llp1;->j:Lnp1;

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d0160

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lhp1;

    invoke-direct {p2, p1}, Lhp1;-><init>(Landroid/view/View;)V

    return-object p2
.end method
