.class public final synthetic Lsf0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LJs2;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJs2;Ljava/util/Map;I)V
    .locals 0

    iput p3, p0, Lsf0;->a:I

    iput-object p1, p0, Lsf0;->b:LJs2;

    iput-object p2, p0, Lsf0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lsf0;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    packed-switch v0, :pswitch_data_0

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

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string v4, "optimization_small"

    const/16 v6, 0xd80

    iget-object v1, p0, Lsf0;->b:LJs2;

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, LLD1;->d(LJs2;Ljava/util/Map;ZLjava/lang/String;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v5}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    and-int/2addr p2, v2

    move-object v4, p1

    check-cast v4, LfC;

    invoke-virtual {v4, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-static {}, LLD1;->i()Lfh0;

    move-result-object p1

    iget-object p2, p0, Lsf0;->b:LJs2;

    if-eqz p2, :cond_3

    iget-boolean v0, p2, LJs2;->a:Z

    if-nez v0, :cond_3

    const-string v0, "error"

    goto :goto_4

    :cond_3
    if-eqz p2, :cond_5

    iget-boolean v0, p2, LJs2;->b:Z

    if-eqz v0, :cond_5

    iget-object v0, p2, LJs2;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    goto :goto_4

    :cond_5
    :goto_3
    const-string v0, "empty"

    :goto_4
    const-string v1, "app://route/Games?filter=A_Z"

    const-string v2, "optimization_small"

    invoke-static {v1, v2, v0}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object v0

    invoke-static {p1, v0}, LLV1;->m(Lfh0;LKZ1;)Lfh0;

    move-result-object v1

    new-instance p1, Lsf0;

    const/4 v0, 0x5

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    invoke-direct {p1, p2, v2, v0}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    const p2, -0x31220904

    invoke-static {p2, p1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    const/4 v6, 0x2

    const/4 v2, 0x0

    invoke-static/range {v1 .. v6}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_5

    :cond_6
    invoke-virtual {v4}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_7

    move v0, v2

    goto :goto_6

    :cond_7
    const/4 v0, 0x0

    :goto_6
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_8

    new-instance p2, Lsf0;

    const/4 v0, 0x4

    iget-object v1, p0, Lsf0;->b:LJs2;

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    invoke-direct {p2, v1, v2, v0}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    const v0, -0x1bce0fe2

    invoke-static {v0, p2, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v0, 0x30

    const/4 v1, 0x0

    invoke-static {v1, p2, p1, v0}, LLV1;->e(LCY;LwB;LXB;I)V

    goto :goto_7

    :cond_8
    invoke-virtual {p1}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_9

    move v0, v2

    goto :goto_8

    :cond_9
    const/4 v0, 0x0

    :goto_8
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_a

    const-string v4, "optimization_medium"

    const/16 v6, 0xd80

    iget-object v1, p0, Lsf0;->b:LJs2;

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    const/4 v3, 0x1

    invoke-static/range {v1 .. v6}, LLD1;->d(LJs2;Ljava/util/Map;ZLjava/lang/String;LXB;I)V

    goto :goto_9

    :cond_a
    invoke-virtual {v5}, LfC;->R()V

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_b

    move v0, v2

    goto :goto_a

    :cond_b
    const/4 v0, 0x0

    :goto_a
    and-int/2addr p2, v2

    move-object v4, p1

    check-cast v4, LfC;

    invoke-virtual {v4, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_f

    invoke-static {}, LLD1;->i()Lfh0;

    move-result-object p1

    iget-object p2, p0, Lsf0;->b:LJs2;

    if-eqz p2, :cond_c

    iget-boolean v0, p2, LJs2;->a:Z

    if-nez v0, :cond_c

    const-string v0, "error"

    goto :goto_c

    :cond_c
    if-eqz p2, :cond_e

    iget-boolean v0, p2, LJs2;->b:Z

    if-eqz v0, :cond_e

    iget-object v0, p2, LJs2;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_b

    :cond_d
    const/4 v0, 0x0

    goto :goto_c

    :cond_e
    :goto_b
    const-string v0, "empty"

    :goto_c
    const-string v1, "app://route/Games?filter=A_Z"

    const-string v2, "optimization_medium"

    invoke-static {v1, v2, v0}, LLs2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LLs2;->b(Ljava/lang/String;)LKZ1;

    move-result-object v0

    invoke-static {p1, v0}, LLV1;->m(Lfh0;LKZ1;)Lfh0;

    move-result-object v1

    new-instance p1, Lsf0;

    const/4 v0, 0x2

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    invoke-direct {p1, p2, v2, v0}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    const p2, 0x1fad1ce4

    invoke-static {p2, p1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0x180

    const/4 v6, 0x2

    const/4 v2, 0x0

    invoke-static/range {v1 .. v6}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_d

    :cond_f
    invoke-virtual {v4}, LfC;->R()V

    :goto_d
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_10

    move v0, v2

    goto :goto_e

    :cond_10
    const/4 v0, 0x0

    :goto_e
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_11

    new-instance p2, Lsf0;

    const/4 v0, 0x1

    iget-object v1, p0, Lsf0;->b:LJs2;

    iget-object v2, p0, Lsf0;->c:Ljava/lang/Object;

    invoke-direct {p2, v1, v2, v0}, Lsf0;-><init>(LJs2;Ljava/util/Map;I)V

    const v0, -0x4b27b7fe

    invoke-static {v0, p2, p1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p2

    const/16 v0, 0x30

    const/4 v1, 0x0

    invoke-static {v1, p2, p1, v0}, LLV1;->e(LCY;LwB;LXB;I)V

    goto :goto_f

    :cond_11
    invoke-virtual {p1}, LfC;->R()V

    :goto_f
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
