.class public final LZo1;
.super Llp1;
.source "SourceFile"


# instance fields
.field public final synthetic k:Lnp1;


# direct methods
.method public constructor <init>(Lnp1;)V
    .locals 0

    iput-object p1, p0, LZo1;->k:Lnp1;

    invoke-direct {p0, p1}, Llp1;-><init>(Lnp1;)V

    return-void
.end method


# virtual methods
.method public final b(Lhp1;)V
    .locals 2

    iget-object v0, p1, Lhp1;->b:Landroid/widget/TextView;

    const v1, 0x7f1300f2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object v0, p0, LZo1;->k:Lnp1;

    iget-object v0, v0, Lnp1;->j0:Landroidx/media3/common/Player;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Player;

    invoke-interface {v0}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v0

    invoke-virtual {p0, v0}, LZo1;->d(Landroidx/media3/common/TrackSelectionParameters;)Z

    move-result v0

    iget-object v1, p1, Lhp1;->c:Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p1, Landroidx/recyclerview/widget/q;->itemView:Landroid/view/View;

    new-instance v0, Lpv;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final c(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, LZo1;->k:Lnp1;

    iget-object v0, v0, Lnp1;->f:Lgp1;

    const/4 v1, 0x1

    iget-object v0, v0, Lgp1;->j:[Ljava/lang/String;

    aput-object p1, v0, v1

    return-void
.end method

.method public final d(Landroidx/media3/common/TrackSelectionParameters;)Z
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Llp1;->i:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Llp1;->i:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljp1;

    iget-object v2, v2, Ljp1;->a:Landroidx/media3/common/Tracks$Group;

    invoke-virtual {v2}, Landroidx/media3/common/Tracks$Group;->getMediaTrackGroup()Landroidx/media3/common/TrackGroup;

    move-result-object v2

    iget-object v3, p1, Landroidx/media3/common/TrackSelectionParameters;->overrides:Lrs0;

    invoke-virtual {v3, v2}, Lrs0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method
