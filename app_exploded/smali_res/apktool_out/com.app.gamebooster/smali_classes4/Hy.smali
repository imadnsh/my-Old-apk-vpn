.class public final LHy;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public synthetic g:J

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LyF;I)V
    .locals 0

    iput p3, p0, LHy;->f:I

    iput-object p1, p0, LHy;->h:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LHy;->f:I

    check-cast p1, LDr1;

    check-cast p2, Lsd1;

    packed-switch v0, :pswitch_data_0

    iget-wide p1, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance v0, LHy;

    iget-object v1, p0, LHy;->h:Ljava/lang/Object;

    check-cast v1, LbW1;

    const/4 v2, 0x1

    invoke-direct {v0, v1, p3, v2}, LHy;-><init>(Ljava/lang/Object;LyF;I)V

    iput-wide p1, v0, LHy;->g:J

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, LHy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    :pswitch_0
    iget-wide p1, p2, Lsd1;->a:J

    check-cast p3, LyF;

    new-instance v0, LHy;

    iget-object v1, p0, LHy;->h:Ljava/lang/Object;

    check-cast v1, LLy;

    const/4 v2, 0x0

    invoke-direct {v0, v1, p3, v2}, LHy;-><init>(Ljava/lang/Object;LyF;I)V

    iput-wide p1, v0, LHy;->g:J

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, LHy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LHy;->f:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, LHy;->h:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v3, p0, LHy;->g:J

    check-cast v2, LbW1;

    iget-boolean p1, v2, LbW1;->g:Z

    if-eqz p1, :cond_0

    iget-object p1, v2, LbW1;->f:LLl1;

    invoke-virtual {p1}, LLl1;->h()I

    move-result p1

    int-to-float p1, p1

    invoke-static {v3, v4}, Lsd1;->d(J)F

    move-result v0

    sub-float/2addr p1, v0

    goto :goto_0

    :cond_0
    invoke-static {v3, v4}, Lsd1;->d(J)F

    move-result p1

    :goto_0
    iget-object v0, v2, LbW1;->l:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    sub-float/2addr p1, v0

    iget-object v0, v2, LbW1;->m:LKl1;

    invoke-virtual {v0, p1}, LKl1;->i(F)V

    return-object v1

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v3, p0, LHy;->g:J

    check-cast v2, LLy;

    invoke-static {v3, v4}, Lsd1;->d(J)F

    move-result p1

    iput p1, v2, LLy;->f:F

    invoke-static {v3, v4}, Lsd1;->e(J)F

    move-result p1

    iput p1, v2, LLy;->g:F

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
