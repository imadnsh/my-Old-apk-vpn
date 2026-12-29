.class public final Lz91;
.super Lex;
.source "SourceFile"


# instance fields
.field public final g:Z

.field public final h:Ljava/util/ArrayList;

.field public final i:Lsx;


# direct methods
.method public constructor <init>(LyR0;Lpx;Lo41;ZI)V
    .locals 2

    const-string v0, "container"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIX1;->j9:Ltd1;

    invoke-direct {p0, p1, p2, p3, v0}, Lex;-><init>(LV02;LlM;Lo41;LIX1;)V

    iput-boolean p4, p0, Lz91;->g:Z

    const/4 p2, 0x0

    invoke-static {p2, p5}, Lfk0;->w0(II)LBx0;

    move-result-object p2

    new-instance p3, Ljava/util/ArrayList;

    const/16 p4, 0xa

    invoke-static {p2, p4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p4

    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p2}, Lzx0;->a()LAx0;

    move-result-object p2

    :goto_0
    iget-boolean p4, p2, LAx0;->c:Z

    if-eqz p4, :cond_0

    invoke-virtual {p2}, LAx0;->nextInt()I

    move-result p4

    sget-object p5, LRl2;->c:LRl2;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "T"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    invoke-static {p0, p5, v0, p4, p1}, LFg2;->K0(LO;LRl2;Lo41;ILV02;)LFg2;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iput-object p3, p0, Lz91;->h:Ljava/util/ArrayList;

    new-instance p2, Lsx;

    invoke-static {p0}, LGa2;->r(LAx;)Ljava/util/List;

    move-result-object p3

    invoke-static {p0}, LIR;->j(LlM;)Ls11;

    move-result-object p4

    invoke-interface {p4}, Ls11;->e()LhI0;

    move-result-object p4

    invoke-virtual {p4}, LhI0;->e()LKU1;

    move-result-object p4

    invoke-static {p4}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p4

    check-cast p4, Ljava/util/Collection;

    invoke-direct {p2, p0, p3, p4, p1}, Lsx;-><init>(Lo11;Ljava/util/List;Ljava/util/Collection;LV02;)V

    iput-object p2, p0, Lz91;->i:Lsx;

    return-void
.end method


# virtual methods
.method public final G(LzI0;)LaZ0;
    .locals 0

    sget-object p1, LZY0;->b:LZY0;

    return-object p1
.end method

.method public final N()LAl2;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final P()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final S()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final V()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final bridge synthetic a0()LaZ0;
    .locals 1

    sget-object v0, LZY0;->b:LZY0;

    return-object v0
.end method

.method public final b()Lmx;
    .locals 1

    sget-object v0, Lmx;->a:Lmx;

    return-object v0
.end method

.method public final d()Ljava/util/Collection;
    .locals 1

    sget-object v0, Ly00;->a:Ly00;

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    sget-object v0, LW81;->c:LTd;

    return-object v0
.end method

.method public final getVisibility()LJR;
    .locals 2

    sget-object v0, LKR;->e:LJR;

    const-string v1, "PUBLIC"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lz91;->h:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final isExternal()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k()LN01;
    .locals 1

    sget-object v0, LN01;->b:LN01;

    return-object v0
.end method

.method public final l()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, Lz91;->i:Lsx;

    return-object v0
.end method

.method public final p0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-boolean v0, p0, Lz91;->g:Z

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "class "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LO;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " (not found)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final v()LYw;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
