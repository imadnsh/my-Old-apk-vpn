.class public final LvJ0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Leo1;

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Lu7;

.field public final g:Ljava/util/HashMap;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Lu7;I)V
    .locals 0

    iput p2, p0, LvJ0;->h:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Leo1;

    iput-object p1, p0, LvJ0;->a:Leo1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvJ0;->b:Z

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LvJ0;->g:Ljava/util/HashMap;

    return-void
.end method

.method public static final a(LvJ0;LXk0;ILk91;)V
    .locals 9

    iget-object v0, p0, LvJ0;->g:Ljava/util/HashMap;

    int-to-float p2, p2

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v3, p2

    const/16 p2, 0x20

    shl-long/2addr v1, p2

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    :goto_0
    or-long/2addr v1, v3

    :cond_0
    iget v3, p0, LvJ0;->h:I

    packed-switch v3, :pswitch_data_0

    invoke-virtual {p3}, Lk91;->S0()LaU0;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v3, v3, LaU0;->p:J

    shr-long v7, v3, p2

    long-to-int v7, v7

    int-to-float v7, v7

    and-long/2addr v3, v5

    long-to-int v3, v3

    int-to-float v3, v3

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v7, v4

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    shl-long/2addr v7, p2

    and-long/2addr v3, v5

    or-long/2addr v3, v7

    invoke-static {v3, v4, v1, v2}, Lsd1;->g(JJ)J

    move-result-wide v1

    goto :goto_1

    :pswitch_0
    iget-object v3, p3, Lk91;->L:LFj1;

    if-eqz v3, :cond_1

    const/4 v4, 0x0

    check-cast v3, Lui0;

    invoke-virtual {v3, v1, v2, v4}, Lui0;->c(JZ)J

    move-result-wide v1

    :cond_1
    iget-wide v3, p3, Lk91;->z:J

    invoke-static {v1, v2, v3, v4}, LFB1;->t0(JJ)J

    move-result-wide v1

    :goto_1
    iget-object p3, p3, Lk91;->q:Lk91;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, LvJ0;->a:Leo1;

    invoke-interface {v3}, Lu7;->J()LCw0;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {p0, p3}, LvJ0;->b(Lk91;)Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p0, p3, p1}, LvJ0;->c(Lk91;LXk0;)I

    move-result v1

    int-to-float v1, v1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v7, v1

    shl-long v1, v2, p2

    and-long v3, v7, v5

    goto :goto_0

    :cond_2
    instance-of p0, p1, LXk0;

    if-eqz p0, :cond_3

    and-long p2, v1, v5

    long-to-int p0, p2

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    goto :goto_2

    :cond_3
    shr-long p2, v1, p2

    long-to-int p0, p2

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    :goto_2
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-static {p1, v0}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    sget-object p3, Ls7;->a:LXk0;

    iget-object p3, p1, LXk0;->a:Lbf0;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {p3, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    :cond_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {v0, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final b(Lk91;)Ljava/util/Map;
    .locals 1

    iget v0, p0, LvJ0;->h:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Lk91;->S0()LaU0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, LaU0;->C0()LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->a()Ljava/util/Map;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-virtual {p1}, Lk91;->C0()LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->a()Ljava/util/Map;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Lk91;LXk0;)I
    .locals 1

    iget v0, p0, LvJ0;->h:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Lk91;->S0()LaU0;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, LYT0;->x0(LXk0;)I

    move-result p1

    return p1

    :pswitch_0
    invoke-virtual {p1, p2}, LYT0;->x0(LXk0;)I

    move-result p1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()Z
    .locals 1

    iget-boolean v0, p0, LvJ0;->c:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LvJ0;->d:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LvJ0;->e:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final e()Z
    .locals 1

    invoke-virtual {p0}, LvJ0;->h()V

    iget-object v0, p0, LvJ0;->f:Lu7;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final f()V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, LvJ0;->b:Z

    iget-object v0, p0, LvJ0;->a:Leo1;

    invoke-interface {v0}, Lu7;->j()Lu7;

    move-result-object v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-boolean v2, p0, LvJ0;->c:Z

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1}, Lu7;->requestLayout()V

    :goto_0
    iget-boolean v2, p0, LvJ0;->d:Z

    if-eqz v2, :cond_2

    invoke-interface {v0}, Lu7;->g0()V

    :cond_2
    iget-boolean v2, p0, LvJ0;->e:Z

    if-eqz v2, :cond_3

    invoke-interface {v0}, Lu7;->requestLayout()V

    :cond_3
    invoke-interface {v1}, Lu7;->a()LvJ0;

    move-result-object v0

    invoke-virtual {v0}, LvJ0;->f()V

    return-void
.end method

.method public final g()V
    .locals 3

    iget-object v0, p0, LvJ0;->g:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    new-instance v1, Lt7;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lt7;-><init>(Ljava/lang/Object;I)V

    iget-object v2, p0, LvJ0;->a:Leo1;

    invoke-interface {v2, v1}, Lu7;->V(Lt7;)V

    invoke-interface {v2}, Lu7;->J()LCw0;

    move-result-object v1

    invoke-virtual {p0, v1}, LvJ0;->b(Lk91;)Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvJ0;->b:Z

    return-void
.end method

.method public final h()V
    .locals 2

    invoke-virtual {p0}, LvJ0;->d()Z

    move-result v0

    iget-object v1, p0, LvJ0;->a:Leo1;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Lu7;->j()Lu7;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Lu7;->a()LvJ0;

    move-result-object v0

    iget-object v1, v0, LvJ0;->f:Lu7;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Lu7;->a()LvJ0;

    move-result-object v0

    invoke-virtual {v0}, LvJ0;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LvJ0;->f:Lu7;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Lu7;->a()LvJ0;

    move-result-object v1

    invoke-virtual {v1}, LvJ0;->d()Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v0}, Lu7;->j()Lu7;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-interface {v1}, Lu7;->a()LvJ0;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LvJ0;->h()V

    :cond_4
    invoke-interface {v0}, Lu7;->j()Lu7;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lu7;->a()LvJ0;

    move-result-object v0

    if-eqz v0, :cond_5

    iget-object v1, v0, LvJ0;->f:Lu7;

    goto :goto_0

    :cond_5
    const/4 v1, 0x0

    :goto_0
    iput-object v1, p0, LvJ0;->f:Lu7;

    :cond_6
    :goto_1
    return-void
.end method
