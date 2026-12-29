.class public final LZT1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LCK0;ZZ)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LZT1;->c:Ljava/lang/Object;

    .line 9
    iput-object p2, p0, LZT1;->d:Ljava/lang/Object;

    .line 10
    iput-object p3, p0, LZT1;->e:Ljava/lang/Object;

    .line 11
    iput-boolean p4, p0, LZT1;->a:Z

    .line 12
    iput-boolean p5, p0, LZT1;->b:Z

    return-void
.end method

.method public constructor <init>(Lrd;ZLTs;LMd;Z)V
    .locals 1

    const-string v0, "containerContext"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LZT1;->c:Ljava/lang/Object;

    .line 3
    iput-boolean p2, p0, LZT1;->a:Z

    .line 4
    iput-object p3, p0, LZT1;->d:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, LZT1;->e:Ljava/lang/Object;

    .line 6
    iput-boolean p5, p0, LZT1;->b:Z

    return-void
.end method

.method public static a(Ljava/lang/Object;Ljava/util/ArrayList;LH;)V
    .locals 1

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2, p0}, LH;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p1, p2}, LZT1;->a(Ljava/lang/Object;Ljava/util/ArrayList;LH;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static b(LEg2;)Lyc1;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p0, LpL0;

    if-nez v1, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-interface {p0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object p0

    const-string v1, "getUpperBounds(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p0

    check-cast v1, Ljava/lang/Iterable;

    instance-of v2, v1, Ljava/util/Collection;

    if-eqz v2, :cond_1

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto/16 :goto_6

    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxI0;

    invoke-static {v4}, La61;->a0(LxI0;)Z

    move-result v4

    if-nez v4, :cond_2

    if-eqz v2, :cond_3

    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LxI0;

    invoke-static {v4}, LZT1;->d(LxI0;)Lxc1;

    move-result-object v4

    if-eqz v4, :cond_4

    move-object v2, p0

    goto :goto_2

    :cond_5
    :goto_0
    if-eqz v2, :cond_6

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    goto/16 :goto_6

    :cond_6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxI0;

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LtI0;

    invoke-static {v3}, Lgw2;->x(LtI0;)LtI0;

    move-result-object v3

    if-eqz v3, :cond_7

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxI0;

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LtI0;

    invoke-static {v3}, Lgw2;->x(LtI0;)LtI0;

    move-result-object v3

    if-eqz v3, :cond_8

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_9
    :goto_2
    move-object v0, v2

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_a

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_3

    :cond_a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LxI0;

    invoke-static {v1}, La61;->g0(LxI0;)Z

    move-result v1

    if-nez v1, :cond_b

    sget-object v0, Lxc1;->c:Lxc1;

    goto :goto_4

    :cond_c
    :goto_3
    sget-object v0, Lxc1;->b:Lxc1;

    :goto_4
    new-instance v1, Lyc1;

    if-eq v2, p0, :cond_d

    const/4 p0, 0x1

    goto :goto_5

    :cond_d
    const/4 p0, 0x0

    :goto_5
    invoke-direct {v1, v0, p0}, Lyc1;-><init>(Lxc1;Z)V

    return-object v1

    :cond_e
    :goto_6
    const/4 p0, 0x0

    return-object p0
.end method

.method public static c(LKU1;)LSc0;
    .locals 2

    sget-object v0, LUg2;->a:LT10;

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object p0

    invoke-interface {p0}, Lig2;->c()Lzx;

    move-result-object p0

    instance-of v0, p0, Ldx;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Ldx;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    invoke-static {p0}, LGR;->g(LlM;)LSc0;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v1
.end method

.method public static d(LxI0;)Lxc1;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, La61;->p(LxI0;)LW80;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, La61;->q0(LW80;)LKU1;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    invoke-static {p0}, La61;->q(LxI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_1
    invoke-static {v0}, La61;->e0(LxI0;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lxc1;->b:Lxc1;

    return-object p0

    :cond_2
    invoke-static {p0}, La61;->p(LxI0;)LW80;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, La61;->I0(LW80;)LKU1;

    move-result-object v0

    if-nez v0, :cond_4

    :cond_3
    invoke-static {p0}, La61;->q(LxI0;)LKU1;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_4
    invoke-static {v0}, La61;->e0(LxI0;)Z

    move-result p0

    if-nez p0, :cond_5

    sget-object p0, Lxc1;->c:Lxc1;

    return-object p0

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public e(LxI0;)Ljava/util/ArrayList;
    .locals 4

    new-instance v0, Le2;

    iget-object v1, p0, LZT1;->d:Ljava/lang/Object;

    check-cast v1, LTs;

    iget-object v2, v1, LTs;->d:Ljava/lang/Object;

    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSA0;

    iget-object v1, v1, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->q:LOd;

    const-string v3, "<this>"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v3, p1

    check-cast v3, LtI0;

    invoke-virtual {v3}, LtI0;->getAnnotations()LUd;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LOd;->b(LSA0;LUd;)LSA0;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2}, Le2;-><init>(LxI0;LSA0;LEg2;)V

    new-instance p1, LH;

    const/4 v1, 0x3

    invoke-direct {p1, p0, v1}, LH;-><init>(Ljava/lang/Object;I)V

    new-instance v1, Ljava/util/ArrayList;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-static {v0, v1, p1}, LZT1;->a(Ljava/lang/Object;Ljava/util/ArrayList;LH;)V

    return-object v1
.end method
