.class public final Lu3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lu3;->a:I

    iput-object p1, p0, Lu3;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LpI1;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, Lu3;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lu3;->b:Ljava/lang/Object;

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    iget v0, p0, Lu3;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, Lu3;->b:Ljava/lang/Object;

    check-cast p1, LpI1;

    invoke-virtual {p1}, LpI1;->u()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lu3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/ui/TrackSelectionView;

    iget-object v1, v0, Landroidx/media3/ui/TrackSelectionView;->g:Ljava/util/HashMap;

    iget-object v2, v0, Landroidx/media3/ui/TrackSelectionView;->c:Landroid/widget/CheckedTextView;

    const/4 v3, 0x1

    if-ne p1, v2, :cond_0

    iput-boolean v3, v0, Landroidx/media3/ui/TrackSelectionView;->l:Z

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    goto/16 :goto_2

    :cond_0
    iget-object v2, v0, Landroidx/media3/ui/TrackSelectionView;->d:Landroid/widget/CheckedTextView;

    const/4 v4, 0x0

    if-ne p1, v2, :cond_1

    iput-boolean v4, v0, Landroidx/media3/ui/TrackSelectionView;->l:Z

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    goto/16 :goto_2

    :cond_1
    iput-boolean v4, v0, Landroidx/media3/ui/TrackSelectionView;->l:Z

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldd2;

    iget-object v5, v2, Ldd2;->a:Landroidx/media3/common/Tracks$Group;

    invoke-virtual {v5}, Landroidx/media3/common/Tracks$Group;->getMediaTrackGroup()Landroidx/media3/common/TrackGroup;

    move-result-object v5

    iget v6, v2, Ldd2;->b:I

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/media3/common/TrackSelectionOverride;

    if-nez v7, :cond_3

    iget-boolean p1, v0, Landroidx/media3/ui/TrackSelectionView;->i:Z

    if-nez p1, :cond_2

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result p1

    if-lez p1, :cond_2

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    :cond_2
    new-instance p1, Landroidx/media3/common/TrackSelectionOverride;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v2

    invoke-direct {p1, v5, v2}, Landroidx/media3/common/TrackSelectionOverride;-><init>(Landroidx/media3/common/TrackGroup;Ljava/util/List;)V

    invoke-virtual {v1, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_2

    :cond_3
    new-instance v8, Ljava/util/ArrayList;

    iget-object v7, v7, Landroidx/media3/common/TrackSelectionOverride;->trackIndices:Lns0;

    invoke-direct {v8, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    check-cast p1, Landroid/widget/CheckedTextView;

    invoke-virtual {p1}, Landroid/widget/CheckedTextView;->isChecked()Z

    move-result p1

    iget-object v2, v2, Ldd2;->a:Landroidx/media3/common/Tracks$Group;

    iget-boolean v7, v0, Landroidx/media3/ui/TrackSelectionView;->h:Z

    if-eqz v7, :cond_4

    invoke-virtual {v2}, Landroidx/media3/common/Tracks$Group;->isAdaptiveSupported()Z

    move-result v2

    if-eqz v2, :cond_4

    move v2, v3

    goto :goto_0

    :cond_4
    move v2, v4

    :goto_0
    if-nez v2, :cond_6

    iget-boolean v7, v0, Landroidx/media3/ui/TrackSelectionView;->i:Z

    if-eqz v7, :cond_5

    iget-object v7, v0, Landroidx/media3/ui/TrackSelectionView;->f:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-le v7, v3, :cond_5

    goto :goto_1

    :cond_5
    move v3, v4

    :cond_6
    :goto_1
    if-eqz p1, :cond_8

    if-eqz v3, :cond_8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v8, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_7
    new-instance p1, Landroidx/media3/common/TrackSelectionOverride;

    invoke-direct {p1, v5, v8}, Landroidx/media3/common/TrackSelectionOverride;-><init>(Landroidx/media3/common/TrackGroup;Ljava/util/List;)V

    invoke-virtual {v1, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_8
    if-nez p1, :cond_a

    if-eqz v2, :cond_9

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v8, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Landroidx/media3/common/TrackSelectionOverride;

    invoke-direct {p1, v5, v8}, Landroidx/media3/common/TrackSelectionOverride;-><init>(Landroidx/media3/common/TrackGroup;Ljava/util/List;)V

    invoke-virtual {v1, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_9
    new-instance p1, Landroidx/media3/common/TrackSelectionOverride;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v2

    invoke-direct {p1, v5, v2}, Landroidx/media3/common/TrackSelectionOverride;-><init>(Landroidx/media3/common/TrackGroup;Ljava/util/List;)V

    invoke-virtual {v1, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_2
    invoke-virtual {v0}, Landroidx/media3/ui/TrackSelectionView;->a()V

    return-void

    :pswitch_1
    iget-object p1, p0, Lu3;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->M:Loc2;

    if-nez p1, :cond_b

    const/4 p1, 0x0

    goto :goto_3

    :cond_b
    iget-object p1, p1, Loc2;->b:LvZ0;

    :goto_3
    if-eqz p1, :cond_c

    invoke-virtual {p1}, LvZ0;->collapseActionView()Z

    :cond_c
    return-void

    :pswitch_2
    iget-object v0, p0, Lu3;->b:Ljava/lang/Object;

    check-cast v0, LwI;

    iget-object v1, v0, LHO1;->p:Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    iget-object v2, v0, LHO1;->t:Landroid/widget/ImageView;

    if-ne p1, v2, :cond_d

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, LHO1;->x(Z)V

    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    const/4 p1, 0x1

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;->setImeVisibility(Z)V

    iget-object p1, v0, LHO1;->N:Landroid/view/View$OnClickListener;

    if-eqz p1, :cond_14

    invoke-interface {p1, v0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    goto :goto_5

    :cond_d
    iget-object v2, v0, LHO1;->v:Landroid/widget/ImageView;

    if-ne p1, v2, :cond_e

    invoke-virtual {v0}, LHO1;->m()V

    goto :goto_5

    :cond_e
    iget-object v2, v0, LHO1;->u:Landroid/widget/ImageView;

    if-ne p1, v2, :cond_f

    invoke-virtual {v0}, LHO1;->q()V

    goto :goto_5

    :cond_f
    iget-object v2, v0, LHO1;->w:Landroid/widget/ImageView;

    if-ne p1, v2, :cond_13

    iget-object p1, v0, LHO1;->e0:Landroid/app/SearchableInfo;

    if-nez p1, :cond_10

    goto :goto_5

    :cond_10
    :try_start_0
    invoke-virtual {p1}, Landroid/app/SearchableInfo;->getVoiceSearchLaunchWebSearch()Z

    move-result v1

    if-eqz v1, :cond_12

    iget-object v1, v0, LHO1;->H:Landroid/content/Intent;

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    invoke-virtual {p1}, Landroid/app/SearchableInfo;->getSearchActivity()Landroid/content/ComponentName;

    move-result-object p1

    const-string v1, "calling_package"

    if-nez p1, :cond_11

    const/4 p1, 0x0

    goto :goto_4

    :cond_11
    invoke-virtual {p1}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    move-result-object p1

    :goto_4
    invoke-virtual {v2, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v2}, Lu3;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    goto :goto_5

    :cond_12
    invoke-virtual {p1}, Landroid/app/SearchableInfo;->getVoiceSearchLaunchRecognizer()Z

    move-result v1

    if-eqz v1, :cond_14

    iget-object v1, v0, LHO1;->I:Landroid/content/Intent;

    invoke-virtual {v0, v1, p1}, LHO1;->k(Landroid/content/Intent;Landroid/app/SearchableInfo;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lu3;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    const-string p1, "SearchView"

    const-string v0, "Could not find voice search activity"

    invoke-static {p1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_5

    :cond_13
    if-ne p1, v1, :cond_14

    invoke-virtual {v0}, LHO1;->l()V

    :cond_14
    :goto_5
    return-void

    :pswitch_3
    check-cast p1, Ld71;

    invoke-virtual {p1}, Ld71;->getItemData()LvZ0;

    move-result-object p1

    iget-object v0, p0, Lu3;->b:Ljava/lang/Object;

    check-cast v0, LJp;

    iget-object v1, v0, Lh71;->M:Lf71;

    iget-object v2, v0, Lh71;->L:Lj71;

    const/4 v3, 0x0

    iget-object v1, v1, Lf71;->a:LpZ0;

    invoke-virtual {v1, p1, v2, v3}, LpZ0;->q(Landroid/view/MenuItem;LIZ0;I)Z

    move-result v1

    if-eqz p1, :cond_16

    invoke-virtual {p1}, LvZ0;->isCheckable()Z

    move-result v2

    if-eqz v2, :cond_16

    if-eqz v1, :cond_15

    invoke-virtual {p1}, LvZ0;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_16

    :cond_15
    invoke-virtual {v0, p1}, Lh71;->setCheckedItem(Landroid/view/MenuItem;)V

    :cond_16
    return-void

    :pswitch_4
    iget-object p1, p0, Lu3;->b:Ljava/lang/Object;

    check-cast p1, LHW0;

    iget v0, p1, LHW0;->e:I

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_17

    invoke-virtual {p1, v1}, LHW0;->k(I)V

    goto :goto_6

    :cond_17
    if-ne v0, v1, :cond_18

    invoke-virtual {p1, v2}, LHW0;->k(I)V

    :cond_18
    :goto_6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1, v0}, LHW0;->l(Landroid/view/View;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lu3;->b:Ljava/lang/Object;

    check-cast v0, LN6;

    iget-object v1, v0, LN6;->i:Landroid/widget/Button;

    if-ne p1, v1, :cond_19

    iget-object v1, v0, LN6;->k:Landroid/os/Message;

    if-eqz v1, :cond_19

    invoke-static {v1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_7

    :cond_19
    iget-object v1, v0, LN6;->l:Landroid/widget/Button;

    if-ne p1, v1, :cond_1a

    iget-object v1, v0, LN6;->n:Landroid/os/Message;

    if-eqz v1, :cond_1a

    invoke-static {v1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_7

    :cond_1a
    iget-object v1, v0, LN6;->o:Landroid/widget/Button;

    if-ne p1, v1, :cond_1b

    iget-object p1, v0, LN6;->q:Landroid/os/Message;

    if-eqz p1, :cond_1b

    invoke-static {p1}, Landroid/os/Message;->obtain(Landroid/os/Message;)Landroid/os/Message;

    move-result-object p1

    goto :goto_7

    :cond_1b
    const/4 p1, 0x0

    :goto_7
    if-eqz p1, :cond_1c

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_1c
    iget-object p1, v0, LN6;->E:LL6;

    const/4 v1, 0x1

    iget-object v0, v0, LN6;->b:LP6;

    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void

    :pswitch_6
    iget-object p1, p0, Lu3;->b:Ljava/lang/Object;

    check-cast p1, LO3;

    invoke-virtual {p1}, LO3;->b()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
