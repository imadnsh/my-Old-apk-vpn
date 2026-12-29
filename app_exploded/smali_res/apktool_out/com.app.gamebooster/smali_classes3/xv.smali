.class public Lxv;
.super Lwv;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;LHG;ILcr;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lxv;->d:I

    .line 1
    invoke-direct {p0, p2, p3, p4}, Lwv;-><init>(LHG;ILcr;)V

    .line 2
    iput-object p1, p0, Lxv;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lxv;->d:I

    .line 3
    invoke-direct {p0, p2, p3, p4}, Lwv;-><init>(LHG;ILcr;)V

    .line 4
    check-cast p1, LP32;

    iput-object p1, p0, Lxv;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public e(Lzs1;LyF;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lxv;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance p2, LiQ1;

    invoke-direct {p2, p1}, LiQ1;-><init>(Lzs1;)V

    iget-object v0, p0, Lxv;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly90;

    new-instance v2, LJv;

    const/4 v3, 0x0

    invoke-direct {v2, v1, p2, v3}, LJv;-><init>(Ly90;LiQ1;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v3, v3, v2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lxv;->e:Ljava/lang/Object;

    check-cast v0, LP32;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public f(LHG;ILcr;)Lwv;
    .locals 2

    iget v0, p0, Lxv;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lxv;

    iget-object v1, p0, Lxv;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Iterable;

    invoke-direct {v0, v1, p1, p2, p3}, Lxv;-><init>(Ljava/lang/Iterable;LHG;ILcr;)V

    return-object v0

    :pswitch_0
    new-instance v0, Lxv;

    iget-object v1, p0, Lxv;->e:Ljava/lang/Object;

    check-cast v1, LP32;

    invoke-direct {v0, v1, p1, p2, p3}, Lxv;-><init>(Lkotlin/jvm/functions/Function2;LHG;ILcr;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public h(LSG;)Lws1;
    .locals 5

    iget v0, p0, Lxv;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Lwv;->h(LSG;)Lws1;

    move-result-object p1

    return-object p1

    :pswitch_0
    new-instance v0, Lvv;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lvv;-><init>(Lwv;LyF;)V

    sget-object v1, Lcr;->a:Lcr;

    sget-object v2, LVG;->a:LVG;

    const/4 v3, 0x4

    iget v4, p0, Lwv;->b:I

    invoke-static {v4, v3, v1}, Luh0;->a(IILcr;)Ljr;

    move-result-object v1

    iget-object v3, p0, Lwv;->a:LHG;

    invoke-static {p1, v3}, LK8;->T(LSG;LHG;)LHG;

    move-result-object p1

    new-instance v3, Lws1;

    invoke-direct {v3, p1, v1}, Lws1;-><init>(LHG;Ljr;)V

    invoke-virtual {v3, v2, v3, v0}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    return-object v3

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, Lxv;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Lwv;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "block["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lxv;->e:Ljava/lang/Object;

    check-cast v1, LP32;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "] -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, Lwv;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
