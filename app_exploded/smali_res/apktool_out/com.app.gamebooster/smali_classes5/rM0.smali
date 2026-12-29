.class public final LrM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFN1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LFN1;

.field public final synthetic c:LdO1;


# direct methods
.method public synthetic constructor <init>(LFN1;LdO1;I)V
    .locals 0

    iput p3, p0, LrM0;->a:I

    iput-object p2, p0, LrM0;->c:LdO1;

    iput-object p1, p0, LrM0;->b:LFN1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 1

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrM0;->b:LFN1;

    invoke-interface {v0, p1}, LFN1;->a(F)F

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LrM0;->b:LFN1;

    invoke-interface {v0, p1}, LFN1;->a(F)F

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(I)I
    .locals 11

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LXk1;

    iget-object v1, v0, LXk1;->d:LjG0;

    iget-object v1, v1, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    sub-int/2addr p1, v1

    invoke-virtual {v0}, LXk1;->o()I

    move-result v1

    mul-int/2addr v1, p1

    int-to-float p1, v1

    iget-object v1, v0, LXk1;->d:LjG0;

    iget-object v1, v1, LjG0;->d:Ljava/lang/Object;

    check-cast v1, LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    invoke-virtual {v0}, LXk1;->o()I

    move-result v2

    int-to-float v2, v2

    mul-float/2addr v1, v2

    sub-float/2addr p1, v1

    const/4 v1, 0x0

    int-to-float v1, v1

    add-float/2addr p1, v1

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p1

    invoke-static {v0}, LyB2;->p(LXk1;)J

    move-result-wide v1

    int-to-long v3, p1

    add-long v5, v1, v3

    iget-wide v7, v0, LXk1;->h:J

    iget-wide v9, v0, LXk1;->g:J

    invoke-static/range {v5 .. v10}, Lfk0;->s(JJJ)J

    move-result-wide v1

    invoke-static {v0}, LyB2;->p(LXk1;)J

    move-result-wide v3

    sub-long/2addr v1, v3

    long-to-int p1, v1

    return p1

    :pswitch_0
    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    iget-object v1, v0, LoM0;->k:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {p0}, LrM0;->c()I

    move-result v1

    invoke-virtual {p0}, LrM0;->e()I

    move-result v3

    if-gt p1, v3, :cond_3

    if-gt v1, p1, :cond_3

    iget-object v0, v0, LoM0;->k:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LpM0;

    iget v5, v5, LpM0;->a:I

    if-ne v5, p1, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    const/4 v4, 0x0

    :goto_1
    check-cast v4, LpM0;

    if-eqz v4, :cond_4

    iget v2, v4, LpM0;->l:I

    goto :goto_2

    :cond_3
    invoke-static {v0}, Lgw2;->g0(LoM0;)I

    move-result v0

    invoke-virtual {p0}, LrM0;->c()I

    move-result v1

    sub-int/2addr p1, v1

    mul-int/2addr p1, v0

    invoke-virtual {p0}, LrM0;->d()I

    move-result v0

    sub-int v2, p1, v0

    :cond_4
    :goto_2
    return v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()I
    .locals 1

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LXk1;

    iget v0, v0, LXk1;->e:I

    return v0

    :pswitch_0
    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LxM0;

    iget-object v0, v0, LxM0;->e:LzK0;

    iget-object v0, v0, LzK0;->b:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()I
    .locals 1

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LXk1;

    iget v0, v0, LXk1;->f:I

    return v0

    :pswitch_0
    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LxM0;

    iget-object v0, v0, LxM0;->e:LzK0;

    iget-object v0, v0, LzK0;->c:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()I
    .locals 1

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LXk1;

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v0

    iget-object v0, v0, LKk1;->a:Ljava/util/List;

    invoke-static {v0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqX0;

    iget v0, v0, LqX0;->a:I

    return v0

    :pswitch_0
    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LxM0;

    invoke-virtual {v0}, LxM0;->h()LoM0;

    move-result-object v0

    iget-object v0, v0, LoM0;->k:Ljava/lang/Object;

    invoke-static {v0}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    if-eqz v0, :cond_0

    iget v0, v0, LpM0;->a:I

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f(I)V
    .locals 3

    iget v0, p0, LrM0;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    int-to-float v0, v0

    iget-object v1, p0, LrM0;->c:LdO1;

    check-cast v1, LXk1;

    invoke-virtual {v1}, LXk1;->o()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v0, v2

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, LXk1;->u(IFZ)V

    return-void

    :pswitch_0
    iget-object v0, p0, LrM0;->c:LdO1;

    check-cast v0, LxM0;

    invoke-virtual {v0, p1}, LxM0;->k(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
