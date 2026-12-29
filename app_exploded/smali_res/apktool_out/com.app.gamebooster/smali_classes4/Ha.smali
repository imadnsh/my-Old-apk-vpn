.class public final synthetic LHa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Lte0;


# direct methods
.method public synthetic constructor <init>(Lte0;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LHa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHa;->c:Lte0;

    iput-boolean p2, p0, LHa;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLte0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LHa;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LHa;->b:Z

    iput-object p2, p0, LHa;->c:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LHa;->a:I

    check-cast p1, Lh11;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    check-cast p2, LfC;

    const p1, -0x2d10e1f7

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    sget-object p1, LJu0;->a:LYC;

    invoke-virtual {p2, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, LHu0;

    instance-of p1, v2, LNu0;

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    const p1, -0x5fa58202

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    const/4 p1, 0x0

    :goto_0
    move-object v1, p1

    goto :goto_1

    :cond_0
    const p1, -0x5fa37bf8

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LWB;->a:LZ81;

    if-ne p1, v0, :cond_1

    invoke-static {p2}, Lvk;->d(LfC;)Lt31;

    move-result-object p1

    :cond_1
    check-cast p1, Ls31;

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    goto :goto_0

    :goto_1
    sget-object v0, Le11;->a:Le11;

    iget-boolean v3, p0, LHa;->b:Z

    const/4 v4, 0x0

    iget-object v5, p0, LHa;->c:Lte0;

    invoke-static/range {v0 .. v5}, Ls81;->o(Lh11;Ls31;LHu0;ZLqJ1;Lte0;)Lh11;

    move-result-object p1

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p1

    :pswitch_0
    check-cast p2, LfC;

    const p3, -0xbba9706

    invoke-virtual {p2, p3}, LfC;->Y(I)V

    sget-object p3, LA92;->a:LYC;

    invoke-virtual {p2, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lz92;

    iget-wide v0, p3, Lz92;->a:J

    invoke-virtual {p2, v0, v1}, LfC;->e(J)Z

    move-result p3

    iget-object v2, p0, LHa;->c:Lte0;

    invoke-virtual {p2, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr p3, v3

    iget-boolean v3, p0, LHa;->b:Z

    invoke-virtual {p2, v3}, LfC;->g(Z)Z

    move-result v4

    or-int/2addr p3, v4

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez p3, :cond_2

    sget-object p3, LWB;->a:LZ81;

    if-ne v4, p3, :cond_3

    :cond_2
    new-instance v4, LIa;

    invoke-direct {v4, v0, v1, v2, v3}, LIa;-><init>(JLte0;Z)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v4}, Luh0;->s(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
