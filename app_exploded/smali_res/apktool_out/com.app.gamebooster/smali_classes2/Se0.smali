.class public final LSe0;
.super LO;
.source "SourceFile"


# static fields
.field public static final l:Lkx;

.field public static final m:Lkx;


# instance fields
.field public final e:LyR0;

.field public final f:LUj1;

.field public final g:Lgf0;

.field public final h:I

.field public final i:LRe0;

.field public final j:LUe0;

.field public final k:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lkx;

    sget-object v1, LGZ1;->l:LRc0;

    const-string v2, "Function"

    invoke-static {v2}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lkx;-><init>(LRc0;Lo41;)V

    sput-object v0, LSe0;->l:Lkx;

    new-instance v0, Lkx;

    sget-object v1, LGZ1;->i:LRc0;

    const-string v2, "KFunction"

    invoke-static {v2}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lkx;-><init>(LRc0;Lo41;)V

    sput-object v0, LSe0;->m:Lkx;

    return-void
.end method

.method public constructor <init>(LyR0;Lzr;Lgf0;I)V
    .locals 3

    const-string v0, "containingDeclaration"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Lgf0;->a(I)Lo41;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LO;-><init>(LV02;Lo41;)V

    iput-object p1, p0, LSe0;->e:LyR0;

    iput-object p2, p0, LSe0;->f:LUj1;

    iput-object p3, p0, LSe0;->g:Lgf0;

    iput p4, p0, LSe0;->h:I

    new-instance p2, LRe0;

    invoke-direct {p2, p0}, LRe0;-><init>(LSe0;)V

    iput-object p2, p0, LSe0;->i:LRe0;

    new-instance p2, LUe0;

    invoke-direct {p2, p1, p0}, LFg0;-><init>(LyR0;LO;)V

    iput-object p2, p0, LSe0;->j:LUe0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance p2, LBx0;

    const/4 p3, 0x1

    invoke-direct {p2, p3, p4, p3}, Lzx0;-><init>(III)V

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

    sget-object v0, LRl2;->d:LRl2;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "P"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget-object v2, p0, LSe0;->e:LyR0;

    invoke-static {p0, v0, p4, v1, v2}, LFg2;->K0(LO;LRl2;Lo41;ILV02;)LFg2;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object p4, LTi2;->a:LTi2;

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object p2, LRl2;->e:LRl2;

    const-string p3, "R"

    invoke-static {p3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p3

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p4

    iget-object v0, p0, LSe0;->e:LyR0;

    invoke-static {p0, p2, p3, p4, v0}, LFg2;->K0(LO;LRl2;Lo41;ILV02;)LFg2;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LSe0;->k:Ljava/util/List;

    sget-object p1, LTe0;->a:Lbz2;

    iget-object p2, p0, LSe0;->g:Lgf0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "functionTypeKind"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lcf0;->c:Lcf0;

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, Lff0;->c:Lff0;

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    sget-object p1, Ldf0;->c:Ldf0;

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    sget-object p1, Lef0;->c:Lef0;

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    :goto_1
    return-void
.end method


# virtual methods
.method public final G(LzI0;)LaZ0;
    .locals 0

    iget-object p1, p0, LSe0;->j:LUe0;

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

    sget-object v0, Lmx;->b:Lmx;

    return-object v0
.end method

.method public final bridge synthetic d()Ljava/util/Collection;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method public final f()LlM;
    .locals 1

    iget-object v0, p0, LSe0;->f:LUj1;

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    sget-object v0, LW81;->c:LTd;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 1

    sget-object v0, LIX1;->j9:Ltd1;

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

    iget-object v0, p0, LSe0;->k:Ljava/util/List;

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

    sget-object v0, LN01;->e:LN01;

    return-object v0
.end method

.method public final l()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final o()Lig2;
    .locals 1

    iget-object v0, p0, LSe0;->i:LRe0;

    return-object v0
.end method

.method public final p0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final r()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LO;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final bridge synthetic v()LYw;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
