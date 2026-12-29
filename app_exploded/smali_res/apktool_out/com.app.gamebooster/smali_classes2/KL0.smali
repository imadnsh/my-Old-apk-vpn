.class public final synthetic LKL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LXk1;


# direct methods
.method public synthetic constructor <init>(LXk1;I)V
    .locals 0

    iput p2, p0, LKL0;->a:I

    iput-object p1, p0, LKL0;->b:LXk1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LKL0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKL0;->b:LXk1;

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LKL0;->b:LXk1;

    iget-object v1, v0, LXk1;->s:LLl1;

    iget-object v2, v0, LXk1;->k:LFP;

    invoke-virtual {v2}, LFP;->a()Z

    move-result v2

    iget-object v3, v0, LXk1;->d:LjG0;

    if-nez v2, :cond_0

    iget-object v1, v3, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, LLl1;->h()I

    move-result v2

    const/4 v4, -0x1

    if-eq v2, v4, :cond_1

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    goto :goto_1

    :cond_1
    iget-object v1, v3, LjG0;->d:Ljava/lang/Object;

    check-cast v1, LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget-object v2, v0, LXk1;->q:LcR;

    sget v4, LZk1;->a:F

    invoke-interface {v2, v4}, LcR;->f0(F)F

    move-result v2

    invoke-virtual {v0}, LXk1;->n()I

    move-result v4

    int-to-float v4, v4

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v4, v5

    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    move-result v2

    invoke-virtual {v0}, LXk1;->n()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v2, v4

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_3

    iget-object v1, v0, LXk1;->G:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, v0, LXk1;->e:I

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    iget v1, v0, LXk1;->e:I

    goto :goto_1

    :cond_3
    iget-object v1, v3, LjG0;->c:Ljava/lang/Object;

    check-cast v1, LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    :goto_1
    invoke-virtual {v0, v1}, LXk1;->k(I)I

    move-result v0

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, LKL0;->b:LXk1;

    iget-object v1, v0, LXk1;->k:LFP;

    invoke-virtual {v1}, LFP;->a()Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v0, v0, LXk1;->t:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    goto :goto_2

    :cond_4
    iget-object v0, v0, LXk1;->d:LjG0;

    iget-object v0, v0, LjG0;->c:Ljava/lang/Object;

    check-cast v0, LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LKL0;->b:LXk1;

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    goto/16 :goto_0

    :pswitch_3
    iget-object v0, p0, LKL0;->b:LXk1;

    invoke-virtual {v0}, LXk1;->m()I

    move-result v0

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
