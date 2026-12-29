.class public final synthetic LcG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LeN0;LZa0;ZLq82;Lvd1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LcG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcG;->c:Ljava/lang/Object;

    iput-object p2, p0, LcG;->d:Ljava/lang/Object;

    iput-boolean p3, p0, LcG;->b:Z

    iput-object p4, p0, LcG;->e:Ljava/lang/Object;

    iput-object p5, p0, LcG;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ZLXi1;Ljava/util/ArrayList;Lnj1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LcG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LcG;->b:Z

    iput-object p2, p0, LcG;->c:Ljava/lang/Object;

    iput-object p3, p0, LcG;->d:Ljava/lang/Object;

    iput-object p4, p0, LcG;->e:Ljava/lang/Object;

    iput-object p5, p0, LcG;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LcG;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LcG;->c:Ljava/lang/Object;

    check-cast v0, LXi1;

    iget-object v1, p0, LcG;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    iget-object v2, p0, LcG;->e:Ljava/lang/Object;

    check-cast v2, Lnj1;

    iget-object v3, p0, LcG;->f:Ljava/lang/Object;

    check-cast v3, Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-boolean v4, p0, LcG;->b:Z

    if-nez v4, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v4, v0, LXi1;->j:Ljava/util/List;

    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    move-object v6, v4

    check-cast v6, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_1
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lnj1;

    invoke-interface {v5, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-static {v7}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v7

    if-eqz p1, :cond_4

    invoke-interface {v7}, Ljava/util/Set;->size()I

    move-result p1

    const/4 v8, 0x4

    if-lt p1, v8, :cond_3

    invoke-interface {v7, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_4

    :cond_3
    invoke-interface {v7, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-interface {v7, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :goto_1
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_5
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lnj1;

    invoke-interface {v7, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Lnj1;

    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    invoke-static {v1, p1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v4

    :goto_4
    iget-object p1, v0, LXi1;->j:Ljava/util/List;

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    new-instance p1, LJi1;

    invoke-direct {p1, v4}, LJi1;-><init>(Ljava/util/List;)V

    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LcG;->c:Ljava/lang/Object;

    check-cast v0, LeN0;

    iget-object v1, p0, LcG;->d:Ljava/lang/Object;

    check-cast v1, LZa0;

    iget-object v2, p0, LcG;->e:Ljava/lang/Object;

    check-cast v2, Lq82;

    iget-object v3, p0, LcG;->f:Ljava/lang/Object;

    check-cast v3, Lvd1;

    check-cast p1, Lsd1;

    invoke-virtual {v0}, LeN0;->b()Z

    move-result v4

    if-nez v4, :cond_a

    invoke-static {v1}, LZa0;->a(LZa0;)Z

    goto :goto_6

    :cond_a
    iget-object v1, v0, LeN0;->c:LuX1;

    if-eqz v1, :cond_b

    check-cast v1, LPQ;

    invoke-virtual {v1}, LPQ;->b()V

    :cond_b
    :goto_6
    invoke-virtual {v0}, LeN0;->b()Z

    move-result v1

    if-eqz v1, :cond_d

    iget-boolean v1, p0, LcG;->b:Z

    if-eqz v1, :cond_d

    invoke-virtual {v0}, LeN0;->a()Loj0;

    move-result-object v1

    sget-object v4, Loj0;->b:Loj0;

    if-eq v1, v4, :cond_c

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v1

    if-eqz v1, :cond_d

    iget-wide v4, p1, Lsd1;->a:J

    iget-object p1, v0, LeN0;->d:Lgz2;

    iget-object v2, v0, LeN0;->v:LjG;

    const/4 v6, 0x1

    invoke-virtual {v1, v4, v5, v6}, Lf92;->b(JZ)I

    move-result v1

    invoke-interface {v3, v1}, Lvd1;->A(I)I

    move-result v1

    iget-object p1, p1, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, LB82;

    invoke-static {v1, v1}, Lbv2;->g(II)J

    move-result-wide v3

    const/4 v1, 0x5

    const/4 v5, 0x0

    invoke-static {p1, v5, v3, v4, v1}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object p1

    invoke-virtual {v2, p1}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v0, LeN0;->a:Ly72;

    iget-object p1, p1, Ly72;->a:Lwd;

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_d

    sget-object p1, Loj0;->c:Loj0;

    iget-object v0, v0, LeN0;->k:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_7

    :cond_c
    invoke-virtual {v2, p1}, Lq82;->g(Lsd1;)V

    :cond_d
    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
