.class public final Landroidx/fragment/app/v;
.super LMd1;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroidx/fragment/app/x;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/v;->a:Landroidx/fragment/app/x;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LMd1;-><init>(Z)V

    return-void
.end method


# virtual methods
.method public final handleOnBackCancelled()V
    .locals 5

    const/4 v0, 0x3

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v1

    iget-object v2, p0, Landroidx/fragment/app/v;->a:Landroidx/fragment/app/x;

    const-string v3, "FragmentManager"

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "cancelBackStackTransition for transition "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iget-object v0, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    if-eqz v0, :cond_2

    const/4 v1, 0x0

    iput-boolean v1, v0, Landroidx/fragment/app/a;->s:Z

    invoke-virtual {v0}, Landroidx/fragment/app/a;->g()V

    iget-object v0, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    new-instance v3, LPP;

    const/16 v4, 0x10

    invoke-direct {v3, v2, v4}, LPP;-><init>(Ljava/lang/Object;I)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4, v3}, Lxd0;->d(ZLjava/lang/Runnable;)V

    iget-object v0, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-virtual {v0, v1, v4}, Landroidx/fragment/app/a;->h(ZZ)I

    iput-boolean v4, v2, Landroidx/fragment/app/x;->i:Z

    invoke-virtual {v2, v4}, Landroidx/fragment/app/x;->z(Z)Z

    invoke-virtual {v2}, Landroidx/fragment/app/x;->G()V

    iput-boolean v1, v2, Landroidx/fragment/app/x;->i:Z

    const/4 v0, 0x0

    iput-object v0, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    :cond_2
    return-void
.end method

.method public final handleOnBackPressed()V
    .locals 12

    const/4 v0, 0x3

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v1

    iget-object v2, p0, Landroidx/fragment/app/v;->a:Landroidx/fragment/app/x;

    const-string v3, "FragmentManager"

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v1, v2, Landroidx/fragment/app/x;->j:Landroidx/fragment/app/v;

    iget-object v4, v2, Landroidx/fragment/app/x;->n:Ljava/util/ArrayList;

    const/4 v5, 0x1

    iput-boolean v5, v2, Landroidx/fragment/app/x;->i:Z

    invoke-virtual {v2, v5}, Landroidx/fragment/app/x;->z(Z)Z

    const/4 v6, 0x0

    iput-boolean v6, v2, Landroidx/fragment/app/x;->i:Z

    iget-object v7, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    if-eqz v7, :cond_a

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_2

    new-instance v7, Ljava/util/LinkedHashSet;

    iget-object v8, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-static {v8}, Landroidx/fragment/app/x;->H(Landroidx/fragment/app/a;)Ljava/util/HashSet;

    move-result-object v8

    invoke-direct {v7, v8}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkd0;

    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/fragment/app/o;

    move-object v11, v8

    check-cast v11, LYY1;

    invoke-virtual {v11, v10}, LYY1;->z(Landroidx/fragment/app/o;)V

    goto :goto_0

    :cond_2
    iget-object v4, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    iget-object v4, v4, Lxd0;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lwd0;

    iget-object v7, v7, Lwd0;->b:Landroidx/fragment/app/o;

    if-eqz v7, :cond_3

    iput-boolean v6, v7, Landroidx/fragment/app/o;->mTransitioning:Z

    goto :goto_1

    :cond_4
    new-instance v4, Ljava/util/ArrayList;

    iget-object v7, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v2, v4, v6, v5}, Landroidx/fragment/app/x;->f(Ljava/util/ArrayList;II)Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/h;

    iget-object v6, v5, Landroidx/fragment/app/h;->c:Ljava/util/ArrayList;

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v7

    if-eqz v7, :cond_5

    const-string v7, "SpecialEffectsController: Completing Back "

    invoke-static {v3, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    invoke-virtual {v5, v6}, Landroidx/fragment/app/h;->m(Ljava/util/List;)V

    invoke-virtual {v5, v6}, Landroidx/fragment/app/h;->c(Ljava/util/List;)V

    goto :goto_2

    :cond_6
    iget-object v4, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    iget-object v4, v4, Lxd0;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lwd0;

    iget-object v5, v5, Lwd0;->b:Landroidx/fragment/app/o;

    if-eqz v5, :cond_7

    iget-object v6, v5, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    if-nez v6, :cond_7

    invoke-virtual {v2, v5}, Landroidx/fragment/app/x;->g(Landroidx/fragment/app/o;)Landroidx/fragment/app/A;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/fragment/app/A;->k()V

    goto :goto_3

    :cond_8
    const/4 v4, 0x0

    iput-object v4, v2, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-virtual {v2}, Landroidx/fragment/app/x;->i0()V

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_9

    const-string v0, "Op is being set to null"

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "OnBackPressedCallback enabled="

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, LMd1;->isEnabled()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " for  FragmentManager "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    return-void

    :cond_a
    invoke-virtual {v1}, LMd1;->isEnabled()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_b

    const-string v0, "Calling popBackStackImmediate via onBackPressed callback"

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_b
    invoke-virtual {v2}, Landroidx/fragment/app/x;->T()Z

    return-void

    :cond_c
    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v0

    if-eqz v0, :cond_d

    const-string v0, "Calling onBackPressed via onBackPressed callback"

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_d
    iget-object v0, v2, Landroidx/fragment/app/x;->g:LUd1;

    invoke-virtual {v0}, LUd1;->d()V

    return-void
.end method

.method public final handleOnBackProgressed(Ltl;)V
    .locals 11

    const/4 v0, 0x2

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v1

    const-string v2, "FragmentManager"

    iget-object v3, p0, Landroidx/fragment/app/v;->a:Landroidx/fragment/app/x;

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v1, v3, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    if-eqz v1, :cond_5

    new-instance v1, Ljava/util/ArrayList;

    iget-object v4, v3, Landroidx/fragment/app/x;->h:Landroidx/fragment/app/a;

    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-virtual {v3, v1, v4, v5}, Landroidx/fragment/app/x;->f(Ljava/util/ArrayList;II)Ljava/util/HashSet;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/h;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "backEvent"

    invoke-static {p1, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Landroidx/fragment/app/x;->M(I)Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "SpecialEffectsController: Processing Progress "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, p1, Ltl;->c:F

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    iget-object v6, v5, Landroidx/fragment/app/h;->c:Ljava/util/ArrayList;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/fragment/app/E;

    iget-object v8, v8, Landroidx/fragment/app/E;->k:Ljava/util/ArrayList;

    invoke-static {v8, v7}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_3
    invoke-static {v7}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v7

    move v8, v4

    :goto_1
    if-ge v8, v7, :cond_1

    invoke-interface {v6, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LXX1;

    iget-object v10, v5, Landroidx/fragment/app/h;->a:Landroid/view/ViewGroup;

    invoke-virtual {v9, p1, v10}, LXX1;->d(Ltl;Landroid/view/ViewGroup;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_4
    iget-object p1, v3, Landroidx/fragment/app/x;->n:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkd0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_2

    :cond_5
    return-void
.end method

.method public final handleOnBackStarted(Ltl;)V
    .locals 2

    const/4 p1, 0x3

    invoke-static {p1}, Landroidx/fragment/app/x;->M(I)Z

    move-result p1

    iget-object v0, p0, Landroidx/fragment/app/v;->a:Landroidx/fragment/app/x;

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "FragmentManager"

    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/x;->w()V

    new-instance p1, Landroidx/fragment/app/w;

    invoke-direct {p1, v0}, Landroidx/fragment/app/w;-><init>(Landroidx/fragment/app/x;)V

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/x;->x(Lld0;Z)V

    return-void
.end method
