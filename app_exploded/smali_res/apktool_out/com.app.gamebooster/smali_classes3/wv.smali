.class public abstract Lwv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnf0;


# instance fields
.field public final a:LHG;

.field public final b:I

.field public final c:Lcr;


# direct methods
.method public constructor <init>(LHG;ILcr;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lwv;->a:LHG;

    iput p2, p0, Lwv;->b:I

    iput-object p3, p0, Lwv;->c:Lcr;

    return-void
.end method


# virtual methods
.method public final a(LHG;ILcr;)Ly90;
    .locals 4

    iget-object v0, p0, Lwv;->a:LHG;

    invoke-interface {p1, v0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    sget-object v1, Lcr;->a:Lcr;

    iget-object v2, p0, Lwv;->c:Lcr;

    iget v3, p0, Lwv;->b:I

    if-eq p3, v1, :cond_0

    goto :goto_2

    :cond_0
    const/4 p3, -0x3

    if-ne v3, p3, :cond_1

    goto :goto_1

    :cond_1
    if-ne p2, p3, :cond_2

    :goto_0
    move p2, v3

    goto :goto_1

    :cond_2
    const/4 p3, -0x2

    if-ne v3, p3, :cond_3

    goto :goto_1

    :cond_3
    if-ne p2, p3, :cond_4

    goto :goto_0

    :cond_4
    add-int/2addr p2, v3

    if-ltz p2, :cond_5

    goto :goto_1

    :cond_5
    const p2, 0x7fffffff

    :goto_1
    move-object p3, v2

    :goto_2
    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    if-ne p2, v3, :cond_6

    if-ne p3, v2, :cond_6

    return-object p0

    :cond_6
    invoke-virtual {p0, p1, p2, p3}, Lwv;->f(LHG;ILcr;)Lwv;

    move-result-object p1

    return-object p1
.end method

.method public collect(LA90;LyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Luv;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Luv;-><init>(LA90;Lwv;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public d()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract e(Lzs1;LyF;)Ljava/lang/Object;
.end method

.method public abstract f(LHG;ILcr;)Lwv;
.end method

.method public g()Ly90;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public h(LSG;)Lws1;
    .locals 5

    const/4 v0, -0x3

    iget v1, p0, Lwv;->b:I

    if-ne v1, v0, :cond_0

    const/4 v1, -0x2

    :cond_0
    sget-object v0, LVG;->c:LVG;

    new-instance v2, Lvv;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lvv;-><init>(Lwv;LyF;)V

    const/4 v3, 0x4

    iget-object v4, p0, Lwv;->c:Lcr;

    invoke-static {v1, v3, v4}, Luh0;->a(IILcr;)Ljr;

    move-result-object v1

    iget-object v3, p0, Lwv;->a:LHG;

    invoke-static {p1, v3}, LK8;->T(LSG;LHG;)LHG;

    move-result-object p1

    new-instance v3, Lws1;

    invoke-direct {v3, p1, v1}, Lws1;-><init>(LHG;Ljr;)V

    invoke-virtual {v3, v0, v3, v2}, Lq0;->i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V

    return-object v3
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Lwv;->d()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    sget-object v1, Lp00;->a:Lp00;

    iget-object v2, p0, Lwv;->a:LHG;

    if-eq v2, v1, :cond_1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "context="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    const/4 v1, -0x3

    iget v2, p0, Lwv;->b:I

    if-eq v2, v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "capacity="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    sget-object v1, Lcr;->a:Lcr;

    iget-object v2, p0, Lwv;->c:Lcr;

    if-eq v2, v1, :cond_3

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "onBufferOverflow="

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5b

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x0

    const/16 v5, 0x3e

    const-string v1, ", "

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x5d

    invoke-static {v6, v0, v1}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
