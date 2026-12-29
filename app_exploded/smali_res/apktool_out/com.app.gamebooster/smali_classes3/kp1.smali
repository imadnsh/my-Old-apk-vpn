.class public final synthetic Lkp1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, Lkp1;->a:I

    iput-object p1, p0, Lkp1;->b:Ljava/lang/Object;

    iput-object p2, p0, Lkp1;->c:Ljava/lang/Object;

    iput-object p3, p0, Lkp1;->d:Ljava/lang/Object;

    iput-object p4, p0, Lkp1;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    iget v0, p0, Lkp1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lkp1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/c2;

    iget-object v1, p0, Lkp1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/ad/b;

    iget-object v2, p0, Lkp1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/l;

    iget-object v3, p0, Lkp1;->e:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/applovin/impl/c2;->W(Lcom/applovin/impl/c2;Lcom/applovin/impl/sdk/ad/b;Lcom/applovin/impl/sdk/l;Landroid/app/Activity;Landroid/view/View;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lkp1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/b2;

    iget-object v1, p0, Lkp1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/ad/b;

    iget-object v2, p0, Lkp1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/l;

    iget-object v3, p0, Lkp1;->e:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/applovin/impl/b2;->U(Lcom/applovin/impl/b2;Lcom/applovin/impl/sdk/ad/b;Lcom/applovin/impl/sdk/l;Landroid/app/Activity;Landroid/view/View;)V

    return-void

    :pswitch_1
    iget-object p1, p0, Lkp1;->b:Ljava/lang/Object;

    check-cast p1, Llp1;

    iget-object v0, p0, Lkp1;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Player;

    iget-object v1, p0, Lkp1;->d:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/TrackGroup;

    iget-object v2, p0, Lkp1;->e:Ljava/lang/Object;

    check-cast v2, Ljp1;

    const/16 v3, 0x1d

    invoke-interface {v0, v3}, Landroidx/media3/common/Player;->isCommandAvailable(I)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Landroidx/media3/common/Player;->getTrackSelectionParameters()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/TrackSelectionParameters;->buildUpon()Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v3

    new-instance v4, Landroidx/media3/common/TrackSelectionOverride;

    iget v5, v2, Ljp1;->b:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v5

    invoke-direct {v4, v1, v5}, Landroidx/media3/common/TrackSelectionOverride;-><init>(Landroidx/media3/common/TrackGroup;Ljava/util/List;)V

    invoke-virtual {v3, v4}, Landroidx/media3/common/TrackSelectionParameters$Builder;->setOverrideForType(Landroidx/media3/common/TrackSelectionOverride;)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v1

    iget-object v3, v2, Ljp1;->a:Landroidx/media3/common/Tracks$Group;

    invoke-virtual {v3}, Landroidx/media3/common/Tracks$Group;->getType()I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Landroidx/media3/common/TrackSelectionParameters$Builder;->setTrackTypeDisabled(IZ)Landroidx/media3/common/TrackSelectionParameters$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/TrackSelectionParameters$Builder;->build()Landroidx/media3/common/TrackSelectionParameters;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->setTrackSelectionParameters(Landroidx/media3/common/TrackSelectionParameters;)V

    iget-object v0, v2, Ljp1;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Llp1;->c(Ljava/lang/String;)V

    iget-object p1, p1, Llp1;->j:Lnp1;

    iget-object p1, p1, Lnp1;->k:Landroid/widget/PopupWindow;

    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
