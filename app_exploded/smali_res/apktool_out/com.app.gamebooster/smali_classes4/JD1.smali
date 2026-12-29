.class public final synthetic LJD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LAh0;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LAh0;Ljava/util/List;FLjava/util/Map;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p6, p0, LJD1;->a:I

    iput-object p1, p0, LJD1;->b:LAh0;

    iput-object p2, p0, LJD1;->c:Ljava/util/List;

    iput p3, p0, LJD1;->d:F

    iput-object p4, p0, LJD1;->e:Ljava/lang/Object;

    iput-object p5, p0, LJD1;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;LAh0;FLjava/util/Map;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p6, p0, LJD1;->a:I

    iput-object p1, p0, LJD1;->c:Ljava/util/List;

    iput-object p2, p0, LJD1;->b:LAh0;

    iput p3, p0, LJD1;->d:F

    iput-object p4, p0, LJD1;->e:Ljava/lang/Object;

    iput-object p5, p0, LJD1;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LJD1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LlK1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    const-string v0, "$this$Row"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const v0, 0x4a911f20    # 4755344.0f

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    iget-object v0, p0, LJD1;->c:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    iget v5, p0, LJD1;->d:F

    iget-object v7, p0, LJD1;->f:Ljava/lang/String;

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LNs2;

    iget-object v2, v4, LNs2;->b:Ljava/lang/String;

    new-instance v3, LFD1;

    const/4 v8, 0x0

    iget-object v6, p0, LJD1;->e:Ljava/lang/Object;

    invoke-direct/range {v3 .. v8}, LFD1;-><init>(LNs2;FLjava/util/Map;Ljava/lang/String;I)V

    const v4, -0x61319180

    invoke-static {v4, v3, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    and-int/lit8 v4, p3, 0xe

    or-int/lit16 v4, v4, 0x180

    invoke-static {p1, v2, v3, p2, v4}, LLD1;->c(LlK1;Ljava/lang/String;LwB;LXB;I)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {p2, v1}, LfC;->p(Z)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x2

    if-ge v2, v3, :cond_2

    const v2, 0x79552ca

    invoke-virtual {p2, v2}, LfC;->Y(I)V

    iget-object v2, p0, LJD1;->b:LAh0;

    iget-object v2, v2, LAh0;->a:Ljava/util/Map;

    const-string v4, "addButton"

    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_1

    const-string v2, "Add"

    :cond_1
    new-instance v4, LGD1;

    const/4 v6, 0x0

    const/4 v8, 0x0

    invoke-direct {v4, v5, v7, v6, v8}, LGD1;-><init>(FLjava/lang/String;IB)V

    const v5, -0x75215542

    invoke-static {v5, v4, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    and-int/lit8 p3, p3, 0xe

    or-int/lit16 p3, p3, 0x180

    invoke-static {p1, v2, v4, p2, p3}, LLD1;->c(LlK1;Ljava/lang/String;LwB;LXB;I)V

    :goto_1
    invoke-virtual {p2, v1}, LfC;->p(Z)V

    goto :goto_2

    :cond_2
    const p3, 0x72b4e2b

    invoke-virtual {p2, p3}, LfC;->Y(I)V

    goto :goto_1

    :goto_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p3

    rsub-int/lit8 p3, p3, 0x2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v0, v3, :cond_3

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    move v0, v1

    :goto_3
    sub-int/2addr p3, v0

    if-gez p3, :cond_4

    move p3, v1

    :cond_4
    move v0, v1

    :goto_4
    if-ge v0, p3, :cond_5

    invoke-virtual {p1}, LlK1;->a()Lfh0;

    move-result-object v2

    invoke-static {v2, p2, v1}, Lbz0;->d(Lfh0;LXB;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LlK1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    const-string v0, "$this$Row"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const v0, -0x2442aab8

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    iget-object v0, p0, LJD1;->c:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    iget v5, p0, LJD1;->d:F

    iget-object v7, p0, LJD1;->f:Ljava/lang/String;

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LNs2;

    iget-object v2, v4, LNs2;->b:Ljava/lang/String;

    new-instance v3, LFD1;

    const/4 v8, 0x1

    iget-object v6, p0, LJD1;->e:Ljava/lang/Object;

    invoke-direct/range {v3 .. v8}, LFD1;-><init>(LNs2;FLjava/util/Map;Ljava/lang/String;I)V

    const v4, -0x6f454d8a

    invoke-static {v4, v3, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    and-int/lit8 v4, p3, 0xe

    or-int/lit16 v4, v4, 0x180

    invoke-static {p1, v2, v3, p2, v4}, LLD1;->c(LlK1;Ljava/lang/String;LwB;LXB;I)V

    goto :goto_5

    :cond_6
    const/4 v1, 0x0

    invoke-virtual {p2, v1}, LfC;->p(Z)V

    iget-object v2, p0, LJD1;->b:LAh0;

    iget-object v2, v2, LAh0;->a:Ljava/util/Map;

    const-string v3, "addButton"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_7

    const-string v2, "Add"

    :cond_7
    new-instance v3, LGD1;

    const/4 v4, 0x1

    const/4 v6, 0x0

    invoke-direct {v3, v5, v7, v4, v6}, LGD1;-><init>(FLjava/lang/String;IB)V

    const v4, -0x7f702b23

    invoke-static {v4, v3, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    and-int/lit8 p3, p3, 0xe

    or-int/lit16 p3, p3, 0x180

    invoke-static {p1, v2, v3, p2, p3}, LLD1;->c(LlK1;Ljava/lang/String;LwB;LXB;I)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p3

    rsub-int/lit8 p3, p3, 0x3

    if-gez p3, :cond_8

    move p3, v1

    :cond_8
    move v0, v1

    :goto_6
    if-ge v0, p3, :cond_9

    invoke-virtual {p1}, LlK1;->a()Lfh0;

    move-result-object v2

    invoke-static {v2, p2, v1}, Lbz0;->d(Lfh0;LXB;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LcA;

    move-object v3, p2

    check-cast v3, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LJD1;->b:LAh0;

    iget-object p3, p2, LAh0;->a:Ljava/util/Map;

    const-string v0, "gamesTitle"

    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    if-nez p3, :cond_a

    const-string p3, "Recently optimized"

    :cond_a
    move-object v0, p3

    const/16 p3, 0x10

    invoke-static {p3}, LyB2;->E(I)J

    move-result-wide v1

    const/16 p3, 0x20

    int-to-float p3, p3

    const/16 v5, 0x1b0

    const/4 v6, 0x0

    move-object v4, v3

    move v3, p3

    invoke-static/range {v0 .. v6}, LRs2;->a(Ljava/lang/String;JFLXB;II)V

    move-object v3, v4

    invoke-virtual {p1}, LcA;->a()Lfh0;

    move-result-object p3

    const/4 v11, 0x0

    invoke-static {p3, v3, v11}, Lbz0;->d(Lfh0;LXB;I)V

    sget-object p3, Ldh0;->a:Ldh0;

    invoke-static {p3}, LsC2;->v(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v4, LJD1;

    const/4 v10, 0x2

    iget-object v5, p0, LJD1;->c:Ljava/util/List;

    iget v7, p0, LJD1;->d:F

    iget-object v8, p0, LJD1;->e:Ljava/lang/Object;

    iget-object v9, p0, LJD1;->f:Ljava/lang/String;

    move-object v6, p2

    invoke-direct/range {v4 .. v10}, LJD1;-><init>(Ljava/util/List;LAh0;FLjava/util/Map;Ljava/lang/String;I)V

    const p2, 0x371ad5ff

    invoke-static {p2, v4, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x2

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    invoke-virtual {p1}, LcA;->a()Lfh0;

    move-result-object p1

    invoke-static {p1, v3, v11}, Lbz0;->d(Lfh0;LXB;I)V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LcA;

    move-object v3, p2

    check-cast v3, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LJD1;->b:LAh0;

    iget-object p3, p2, LAh0;->a:Ljava/util/Map;

    const-string v0, "gamesTitleShort"

    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    if-nez p3, :cond_b

    const-string p3, "Recent"

    :cond_b
    move-object v0, p3

    const/16 p3, 0xf

    invoke-static {p3}, LyB2;->E(I)J

    move-result-wide v1

    const/16 p3, 0x20

    int-to-float p3, p3

    const/16 v5, 0x1b0

    const/4 v6, 0x0

    move-object v4, v3

    move v3, p3

    invoke-static/range {v0 .. v6}, LRs2;->a(Ljava/lang/String;JFLXB;II)V

    move-object v3, v4

    invoke-virtual {p1}, LcA;->a()Lfh0;

    move-result-object p3

    const/4 v11, 0x0

    invoke-static {p3, v3, v11}, Lbz0;->d(Lfh0;LXB;I)V

    sget-object p3, Ldh0;->a:Ldh0;

    invoke-static {p3}, LsC2;->v(Lfh0;)Lfh0;

    move-result-object v0

    new-instance v4, LJD1;

    const/4 v10, 0x3

    iget-object v5, p0, LJD1;->c:Ljava/util/List;

    iget v7, p0, LJD1;->d:F

    iget-object v8, p0, LJD1;->e:Ljava/lang/Object;

    iget-object v9, p0, LJD1;->f:Ljava/lang/String;

    move-object v6, p2

    invoke-direct/range {v4 .. v10}, LJD1;-><init>(Ljava/util/List;LAh0;FLjava/util/Map;Ljava/lang/String;I)V

    const p2, 0xf8735d7

    invoke-static {p2, v4, v3}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/16 v4, 0xc00

    const/4 v5, 0x2

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Ls81;->f(Lfh0;ILwB;LXB;II)V

    invoke-virtual {p1}, LcA;->a()Lfh0;

    move-result-object p1

    invoke-static {p1, v3, v11}, Lbz0;->d(Lfh0;LXB;I)V

    goto :goto_7

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
