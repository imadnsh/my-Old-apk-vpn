.class public final LFv2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LGv2;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(LGv2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    iput p3, p0, LFv2;->i:I

    iput-object p1, p0, LFv2;->j:LGv2;

    iput-object p2, p0, LFv2;->k:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LFv2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_d

    iget-object p2, p0, LFv2;->j:LGv2;

    iget-object v0, p2, LGv2;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    const v1, 0x7f0a01e1

    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/util/Set;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    instance-of v4, v3, LwE0;

    if-eqz v4, :cond_1

    instance-of v4, v3, LOE0;

    if-eqz v4, :cond_2

    :cond_1
    check-cast v3, Ljava/util/Set;

    goto :goto_1

    :cond_2
    move-object v3, v5

    :goto_1
    if-nez v3, :cond_7

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v4, v3, Landroid/view/View;

    if-eqz v4, :cond_3

    check-cast v3, Landroid/view/View;

    goto :goto_2

    :cond_3
    move-object v3, v5

    :goto_2
    if-eqz v3, :cond_4

    invoke-virtual {v3, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    goto :goto_3

    :cond_4
    move-object v1, v5

    :goto_3
    instance-of v3, v1, Ljava/util/Set;

    if-eqz v3, :cond_6

    instance-of v3, v1, LwE0;

    if-eqz v3, :cond_5

    instance-of v3, v1, LOE0;

    if-eqz v3, :cond_6

    :cond_5
    move-object v3, v1

    check-cast v3, Ljava/util/Set;

    goto :goto_4

    :cond_6
    move-object v3, v5

    :cond_7
    :goto_4
    if-eqz v3, :cond_8

    invoke-virtual {p1}, LfC;->w()LHC;

    move-result-object v1

    invoke-interface {v3, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput-boolean v2, p1, LfC;->q:Z

    iput-boolean v2, p1, LfC;->C:Z

    iget-object v1, p1, LfC;->c:LgW1;

    invoke-virtual {v1}, LgW1;->b()V

    iget-object v1, p1, LfC;->H:LgW1;

    invoke-virtual {v1}, LgW1;->b()V

    iget-object v1, p1, LfC;->I:LjW1;

    iget-object v2, v1, LjW1;->a:LgW1;

    iget-object v4, v2, LgW1;->j:Ljava/util/HashMap;

    iput-object v4, v1, LjW1;->e:Ljava/util/HashMap;

    iget-object v2, v2, LgW1;->k:Lp31;

    iput-object v2, v1, LjW1;->f:Lp31;

    :cond_8
    invoke-virtual {p1, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v4, LWB;->a:LZ81;

    if-nez v1, :cond_9

    if-ne v2, v4, :cond_a

    :cond_9
    new-instance v2, LDv2;

    invoke-direct {v2, p2, v5}, LDv2;-><init>(LGv2;LyF;)V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-static {p1, v0, v2}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p1, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_b

    if-ne v2, v4, :cond_c

    :cond_b
    new-instance v2, LEv2;

    invoke-direct {v2, p2, v5}, LEv2;-><init>(LGv2;LyF;)V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-static {p1, v0, v2}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, Lbx0;->a:LD02;

    invoke-virtual {v0, v3}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    new-instance v1, LFv2;

    iget-object v2, p0, LFv2;->k:Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x0

    invoke-direct {v1, p2, v2, v3}, LFv2;-><init>(LGv2;Lkotlin/jvm/functions/Function2;I)V

    const p2, -0x10b420f1

    invoke-static {p2, v1, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v1, 0x38

    invoke-static {v0, p2, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_5

    :cond_d
    invoke-virtual {p1}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_e

    move v0, v3

    goto :goto_6

    :cond_e
    move v0, v2

    :goto_6
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_f

    iget-object p2, p0, LFv2;->j:LGv2;

    iget-object p2, p2, LGv2;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v0, p0, LFv2;->k:Lkotlin/jvm/functions/Function2;

    invoke-static {p2, v0, p1, v2}, LP8;->a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_7

    :cond_f
    invoke-virtual {p1}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
