.class public abstract LMz;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static final b:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQ4;->x:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LMz;->a:LD02;

    sget-object v0, LQ4;->y:LQ4;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LMz;->b:LD02;

    return-void
.end method

.method public static final a(JLXB;)J
    .locals 5

    check-cast p2, LfC;

    const v0, -0x64310eb0

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    sget-object v0, LMz;->a:LD02;

    invoke-virtual {p2, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    iget-wide v1, v0, LKz;->a:J

    iget-wide v3, v0, LKz;->q:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v3, v0, LKz;->b:J

    goto/16 :goto_0

    :cond_0
    iget-wide v1, v0, LKz;->f:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v3, v0, LKz;->g:J

    goto/16 :goto_0

    :cond_1
    iget-wide v1, v0, LKz;->j:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-wide v3, v0, LKz;->k:J

    goto/16 :goto_0

    :cond_2
    iget-wide v1, v0, LKz;->n:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-wide v3, v0, LKz;->o:J

    goto/16 :goto_0

    :cond_3
    iget-wide v1, v0, LKz;->w:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-wide v3, v0, LKz;->x:J

    goto/16 :goto_0

    :cond_4
    iget-wide v1, v0, LKz;->c:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-wide v3, v0, LKz;->d:J

    goto/16 :goto_0

    :cond_5
    iget-wide v1, v0, LKz;->h:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-wide v3, v0, LKz;->i:J

    goto/16 :goto_0

    :cond_6
    iget-wide v1, v0, LKz;->l:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-wide v3, v0, LKz;->m:J

    goto/16 :goto_0

    :cond_7
    iget-wide v1, v0, LKz;->y:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_8

    iget-wide v3, v0, LKz;->z:J

    goto :goto_0

    :cond_8
    iget-wide v1, v0, LKz;->u:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-wide v3, v0, LKz;->v:J

    goto :goto_0

    :cond_9
    iget-wide v1, v0, LKz;->p:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_0

    :cond_a
    iget-wide v1, v0, LKz;->r:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_b

    iget-wide v3, v0, LKz;->s:J

    goto :goto_0

    :cond_b
    iget-wide v1, v0, LKz;->D:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_0

    :cond_c
    iget-wide v1, v0, LKz;->F:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_d

    goto :goto_0

    :cond_d
    iget-wide v1, v0, LKz;->G:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_e

    goto :goto_0

    :cond_e
    iget-wide v1, v0, LKz;->H:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_0

    :cond_f
    iget-wide v1, v0, LKz;->I:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_0

    :cond_10
    iget-wide v0, v0, LKz;->J:J

    invoke-static {p0, p1, v0, v1}, Lzz;->c(JJ)Z

    move-result p0

    if-eqz p0, :cond_11

    goto :goto_0

    :cond_11
    sget-wide v3, Lzz;->g:J

    :goto_0
    const-wide/16 p0, 0x10

    cmp-long p0, v3, p0

    if-eqz p0, :cond_12

    goto :goto_1

    :cond_12
    sget-object p0, LIE;->a:LYC;

    invoke-virtual {p2, p0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lzz;

    iget-wide v3, p0, Lzz;->a:J

    :goto_1
    const/4 p0, 0x0

    invoke-virtual {p2, p0}, LfC;->p(Z)V

    return-wide v3
.end method

.method public static final b(LKz;I)J
    .locals 0

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    sget-wide p0, Lzz;->g:J

    return-wide p0

    :pswitch_1
    iget-wide p0, p0, LKz;->l:J

    return-wide p0

    :pswitch_2
    iget-wide p0, p0, LKz;->j:J

    return-wide p0

    :pswitch_3
    iget-wide p0, p0, LKz;->r:J

    return-wide p0

    :pswitch_4
    iget-wide p0, p0, LKz;->t:J

    return-wide p0

    :pswitch_5
    iget-wide p0, p0, LKz;->E:J

    return-wide p0

    :pswitch_6
    iget-wide p0, p0, LKz;->J:J

    return-wide p0

    :pswitch_7
    iget-wide p0, p0, LKz;->I:J

    return-wide p0

    :pswitch_8
    iget-wide p0, p0, LKz;->H:J

    return-wide p0

    :pswitch_9
    iget-wide p0, p0, LKz;->G:J

    return-wide p0

    :pswitch_a
    iget-wide p0, p0, LKz;->F:J

    return-wide p0

    :pswitch_b
    iget-wide p0, p0, LKz;->D:J

    return-wide p0

    :pswitch_c
    iget-wide p0, p0, LKz;->p:J

    return-wide p0

    :pswitch_d
    iget-wide p0, p0, LKz;->h:J

    return-wide p0

    :pswitch_e
    iget-wide p0, p0, LKz;->f:J

    return-wide p0

    :pswitch_f
    iget-wide p0, p0, LKz;->C:J

    return-wide p0

    :pswitch_10
    iget-wide p0, p0, LKz;->c:J

    return-wide p0

    :pswitch_11
    iget-wide p0, p0, LKz;->a:J

    return-wide p0

    :pswitch_12
    iget-wide p0, p0, LKz;->B:J

    return-wide p0

    :pswitch_13
    iget-wide p0, p0, LKz;->A:J

    return-wide p0

    :pswitch_14
    iget-wide p0, p0, LKz;->m:J

    return-wide p0

    :pswitch_15
    iget-wide p0, p0, LKz;->k:J

    return-wide p0

    :pswitch_16
    iget-wide p0, p0, LKz;->s:J

    return-wide p0

    :pswitch_17
    iget-wide p0, p0, LKz;->q:J

    return-wide p0

    :pswitch_18
    iget-wide p0, p0, LKz;->i:J

    return-wide p0

    :pswitch_19
    iget-wide p0, p0, LKz;->g:J

    return-wide p0

    :pswitch_1a
    iget-wide p0, p0, LKz;->d:J

    return-wide p0

    :pswitch_1b
    iget-wide p0, p0, LKz;->b:J

    return-wide p0

    :pswitch_1c
    iget-wide p0, p0, LKz;->z:J

    return-wide p0

    :pswitch_1d
    iget-wide p0, p0, LKz;->x:J

    return-wide p0

    :pswitch_1e
    iget-wide p0, p0, LKz;->o:J

    return-wide p0

    :pswitch_1f
    iget-wide p0, p0, LKz;->u:J

    return-wide p0

    :pswitch_20
    iget-wide p0, p0, LKz;->e:J

    return-wide p0

    :pswitch_21
    iget-wide p0, p0, LKz;->v:J

    return-wide p0

    :pswitch_22
    iget-wide p0, p0, LKz;->y:J

    return-wide p0

    :pswitch_23
    iget-wide p0, p0, LKz;->w:J

    return-wide p0

    :pswitch_24
    iget-wide p0, p0, LKz;->n:J

    return-wide p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_0
        :pswitch_0
        :pswitch_19
        :pswitch_18
        :pswitch_0
        :pswitch_0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_0
        :pswitch_0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_0
        :pswitch_0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_0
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
    .end packed-switch
.end method

.method public static final c(LXB;I)J
    .locals 1

    sget-object v0, LMz;->a:LD02;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LKz;

    invoke-static {p0, p1}, LMz;->b(LKz;I)J

    move-result-wide p0

    return-wide p0
.end method
