.class public final synthetic Lza;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lza;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 8

    iget v0, p0, Lza;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lcom/applovin/impl/i8;

    check-cast p2, Lcom/applovin/impl/i8;

    invoke-static {p1, p2}, Lcom/applovin/impl/h8;->b(Lcom/applovin/impl/i8;Lcom/applovin/impl/i8;)I

    move-result p1

    return p1

    :pswitch_0
    check-cast p1, Ljava/util/ArrayList;

    check-cast p2, Ljava/util/ArrayList;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v1, v0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    add-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v0}, Ljava/lang/Long;->compareTo(Ljava/lang/Long;)I

    move-result p1

    return p1

    :pswitch_1
    check-cast p1, Lus2;

    check-cast p2, Lus2;

    iget-wide v0, p1, Lus2;->b:J

    iget-wide p1, p2, Lus2;->b:J

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    return p1

    :pswitch_2
    check-cast p1, Lvs2;

    check-cast p2, Lvs2;

    iget-object p1, p1, Lvs2;->a:Lws2;

    iget p1, p1, Lws2;->b:I

    iget-object p2, p2, Lvs2;->a:Lws2;

    iget p2, p2, Lws2;->b:I

    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    move-result p1

    return p1

    :pswitch_3
    check-cast p1, Lin2;

    check-cast p2, Lin2;

    iget p1, p1, Lin2;->b:I

    iget p2, p2, Lin2;->b:I

    sub-int/2addr p1, p2

    return p1

    :pswitch_4
    check-cast p1, LTX1;

    check-cast p2, LTX1;

    iget v0, p2, LTX1;->a:I

    iget v1, p1, LTX1;->a:I

    invoke-static {v0, v1}, Ljava/lang/Integer;->compare(II)I

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    iget-object v0, p2, LTX1;->c:Ljava/lang/String;

    iget-object v1, p1, LTX1;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    iget-object p2, p2, LTX1;->d:Ljava/lang/String;

    iget-object p1, p1, LTX1;->d:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v0

    :goto_2
    return v0

    :pswitch_5
    check-cast p1, LTX1;

    check-cast p2, LTX1;

    iget v0, p2, LTX1;->b:I

    iget v1, p1, LTX1;->b:I

    invoke-static {v0, v1}, Ljava/lang/Integer;->compare(II)I

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_3

    :cond_4
    iget-object v0, p1, LTX1;->c:Ljava/lang/String;

    iget-object v1, p2, LTX1;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_3

    :cond_5
    iget-object p1, p1, LTX1;->d:Ljava/lang/String;

    iget-object p2, p2, LTX1;->d:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v0

    :goto_3
    return v0

    :pswitch_6
    check-cast p1, LdW1;

    check-cast p2, LdW1;

    iget p1, p1, LdW1;->c:F

    iget p2, p2, LdW1;->c:F

    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    return p1

    :pswitch_7
    check-cast p1, LdW1;

    check-cast p2, LdW1;

    iget p1, p1, LdW1;->a:I

    iget p2, p2, LdW1;->a:I

    sub-int/2addr p1, p2

    return p1

    :pswitch_8
    check-cast p1, Landroid/view/View;

    check-cast p2, Landroid/view/View;

    invoke-static {p1, p2}, Lcom/swmansion/reanimated/layoutReanimation/SharedTransitionManager;->b(Landroid/view/View;Landroid/view/View;)I

    move-result p1

    return p1

    :pswitch_9
    check-cast p1, LQs;

    check-cast p2, LQs;

    iget-wide v0, p1, LQs;->f:J

    iget-wide v2, p2, LQs;->f:J

    sub-long v4, v0, v2

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-nez v4, :cond_6

    invoke-virtual {p1, p2}, LQs;->a(LQs;)I

    move-result p1

    goto :goto_4

    :cond_6
    cmp-long p1, v0, v2

    if-gez p1, :cond_7

    const/4 p1, -0x1

    goto :goto_4

    :cond_7
    const/4 p1, 0x1

    :goto_4
    return p1

    :pswitch_a
    check-cast p1, LIL0;

    check-cast p2, LIL0;

    invoke-interface {p1}, LIL0;->getIndex()I

    move-result p1

    invoke-interface {p2}, LIL0;->getIndex()I

    move-result p2

    invoke-static {p1, p2}, Lbz0;->u(II)I

    move-result p1

    return p1

    :pswitch_b
    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    check-cast p2, Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget v0, v0, LmX0;->D:F

    iget-object v1, p2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v1, v1, LyJ0;->p:LmX0;

    iget v1, v1, LmX0;->D:F

    cmpg-float v2, v0, v1

    if-nez v2, :cond_8

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result p1

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->x()I

    move-result p2

    invoke-static {p1, p2}, Lbz0;->u(II)I

    move-result p1

    goto :goto_5

    :cond_8
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    :goto_5
    return p1

    :pswitch_c
    check-cast p1, Lkotlin/Pair;

    check-cast p2, Lkotlin/Pair;

    iget-object v0, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object p1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    sub-int/2addr v0, p1

    iget-object p1, p2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object p2, p2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    sub-int/2addr p1, p2

    sub-int/2addr v0, p1

    return v0

    :pswitch_d
    check-cast p1, Ljg0;

    check-cast p2, Ljg0;

    iget-boolean v0, p1, Ljg0;->F:Z

    if-eqz v0, :cond_9

    iget-boolean v1, p2, Ljg0;->F:Z

    if-nez v1, :cond_a

    :cond_9
    iget-boolean v1, p1, Ljg0;->G:Z

    if-eqz v1, :cond_b

    iget-boolean v2, p2, Ljg0;->G:Z

    if-eqz v2, :cond_b

    :cond_a
    iget p2, p2, Ljg0;->E:I

    iget p1, p1, Ljg0;->E:I

    sub-int/2addr p2, p1

    invoke-static {p2}, Ljava/lang/Integer;->signum(I)I

    move-result p1

    goto :goto_8

    :cond_b
    if-eqz v0, :cond_c

    goto :goto_6

    :cond_c
    iget-boolean p1, p2, Ljg0;->F:Z

    if-eqz p1, :cond_d

    goto :goto_7

    :cond_d
    if-eqz v1, :cond_e

    :goto_6
    const/4 p1, -0x1

    goto :goto_8

    :cond_e
    iget-boolean p1, p2, Ljg0;->G:Z

    if-eqz p1, :cond_f

    :goto_7
    const/4 p1, 0x1

    goto :goto_8

    :cond_f
    const/4 p1, 0x0

    :goto_8
    return p1

    :pswitch_e
    check-cast p1, [B

    check-cast p2, [B

    array-length v0, p1

    array-length v1, p2

    if-eq v0, v1, :cond_10

    array-length p1, p1

    array-length p2, p2

    sub-int/2addr p1, p2

    goto :goto_a

    :cond_10
    const/4 v0, 0x0

    move v1, v0

    :goto_9
    array-length v2, p1

    if-ge v1, v2, :cond_12

    aget-byte v2, p1, v1

    aget-byte v3, p2, v1

    if-eq v2, v3, :cond_11

    sub-int p1, v2, v3

    goto :goto_a

    :cond_11
    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_12
    move p1, v0

    :goto_a
    return p1

    :pswitch_f
    check-cast p1, Ld20;

    check-cast p2, Ld20;

    if-nez p1, :cond_13

    if-nez p2, :cond_13

    goto :goto_b

    :cond_13
    if-nez p1, :cond_14

    goto :goto_c

    :cond_14
    if-nez p2, :cond_15

    goto :goto_d

    :cond_15
    invoke-virtual {p1}, Ld20;->getTimestampMs()J

    move-result-wide v0

    invoke-virtual {p2}, Ld20;->getTimestampMs()J

    move-result-wide p1

    sub-long/2addr v0, p1

    const-wide/16 p1, 0x0

    cmp-long p1, v0, p1

    if-nez p1, :cond_16

    :goto_b
    const/4 p1, 0x0

    goto :goto_e

    :cond_16
    if-gez p1, :cond_17

    :goto_c
    const/4 p1, -0x1

    goto :goto_e

    :cond_17
    :goto_d
    const/4 p1, 0x1

    :goto_e
    return p1

    :pswitch_10
    check-cast p1, LnQ;

    check-cast p2, LnQ;

    iget-boolean v0, p1, LnQ;->e:Z

    iget v1, p1, LnQ;->j:I

    if-eqz v0, :cond_18

    iget-boolean v0, p1, LnQ;->h:Z

    if-eqz v0, :cond_18

    sget-object v0, LoQ;->j:LEg1;

    goto :goto_f

    :cond_18
    sget-object v0, LoQ;->j:LEg1;

    invoke-virtual {v0}, LEg1;->a()LEg1;

    move-result-object v0

    :goto_f
    iget-object v2, p1, LnQ;->f:LhQ;

    iget-boolean v2, v2, Landroidx/media3/common/TrackSelectionParameters;->forceLowestBitrate:Z

    sget-object v3, LMA;->a:LKA;

    if-eqz v2, :cond_19

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v4, p2, LnQ;->j:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LoQ;->j:LEg1;

    invoke-virtual {v5}, LEg1;->a()LEg1;

    move-result-object v5

    invoke-virtual {v3, v2, v4, v5}, LKA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object v3

    :cond_19
    iget p1, p1, LnQ;->k:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget v2, p2, LnQ;->k:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, p1, v2, v0}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object p1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget p2, p2, LnQ;->j:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1, v1, p2, v0}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object p1

    invoke-virtual {p1}, LMA;->e()I

    move-result p1

    return p1

    :pswitch_11
    check-cast p1, LnQ;

    check-cast p2, LnQ;

    invoke-static {p1, p2}, LnQ;->c(LnQ;LnQ;)I

    move-result p1

    return p1

    :pswitch_12
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LkQ;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LkQ;

    invoke-virtual {p1, p2}, LkQ;->c(LkQ;)I

    move-result p1

    return p1

    :pswitch_13
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    new-instance v0, Lza;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    invoke-static {p1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnQ;

    new-instance v1, Lza;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lza;-><init>(I)V

    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnQ;

    invoke-static {v0, v1}, LnQ;->c(LnQ;LnQ;)I

    move-result v0

    invoke-static {v0}, LKA;->f(I)LMA;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v0, v1, v2}, LMA;->a(II)LMA;

    move-result-object v0

    new-instance v1, Lza;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, Lza;-><init>(I)V

    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnQ;

    new-instance v1, Lza;

    invoke-direct {v1, v2}, Lza;-><init>(I)V

    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LnQ;

    new-instance v1, Lza;

    invoke-direct {v1, v2}, Lza;-><init>(I)V

    invoke-virtual {v0, p1, p2, v1}, LMA;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LMA;

    move-result-object p1

    invoke-virtual {p1}, LMA;->e()I

    move-result p1

    return p1

    :pswitch_14
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LdQ;

    invoke-static {p2}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LdQ;

    invoke-virtual {p1, p2}, LdQ;->c(LdQ;)I

    move-result p1

    return p1

    :pswitch_15
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LeQ;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LeQ;

    iget p1, p1, LeQ;->f:I

    iget p2, p2, LeQ;->f:I

    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    move-result p1

    return p1

    :pswitch_16
    check-cast p1, Ljava/lang/Integer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1a

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-ne p1, v1, :cond_1c

    const/4 v1, 0x0

    goto :goto_10

    :cond_1a
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne v0, v1, :cond_1b

    const/4 v1, 0x1

    goto :goto_10

    :cond_1b
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sub-int v1, p1, p2

    :cond_1c
    :goto_10
    return v1

    :pswitch_17
    check-cast p1, Lkz0;

    check-cast p2, Lkz0;

    iget p1, p1, Lkz0;->b:I

    iget p2, p2, Lkz0;->b:I

    invoke-static {p1, p2}, Lbz0;->u(II)I

    move-result p1

    return p1

    :pswitch_18
    if-ne p1, p2, :cond_1d

    const/4 p1, 0x0

    goto :goto_11

    :cond_1d
    if-nez p1, :cond_1e

    const/4 p1, 0x1

    goto :goto_11

    :cond_1e
    if-nez p2, :cond_1f

    const/4 p1, -0x1

    goto :goto_11

    :cond_1f
    sget-object v0, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    invoke-interface {v0, p1, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    :goto_11
    return p1

    :pswitch_19
    check-cast p1, LVu;

    check-cast p2, LVu;

    iget p2, p2, LVu;->b:I

    iget p1, p1, LVu;->b:I

    invoke-static {p2, p1}, Ljava/lang/Integer;->compare(II)I

    move-result p1

    return p1

    :pswitch_1a
    check-cast p1, Landroidx/media3/common/Format;

    check-cast p2, Landroidx/media3/common/Format;

    iget p2, p2, Landroidx/media3/common/Format;->bitrate:I

    iget p1, p1, Landroidx/media3/common/Format;->bitrate:I

    sub-int/2addr p2, p1

    return p2

    :pswitch_1b
    check-cast p1, Les1;

    check-cast p2, Les1;

    iget p2, p2, Les1;->a:I

    iget p1, p1, Les1;->a:I

    invoke-static {p2, p1}, Lbz0;->u(II)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
