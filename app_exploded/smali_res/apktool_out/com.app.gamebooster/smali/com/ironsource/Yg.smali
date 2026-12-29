.class public final Lcom/ironsource/Yg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/F;
.implements Lcom/ironsource/ih;
.implements Lcom/ironsource/Tb$a;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/b1;

.field private final b:Lcom/ironsource/F0;

.field private final c:Lcom/ironsource/gh;

.field private final d:Lcom/ironsource/Td;

.field private final e:Lcom/ironsource/E;

.field private final f:Lcom/ironsource/Wf;

.field private final g:Lcom/ironsource/E4;

.field private final h:Lcom/ironsource/ph;

.field private final i:Lcom/ironsource/bh;

.field private j:Lcom/ironsource/G;

.field private k:Lcom/ironsource/Tb;

.field private l:Z

.field private m:Lcom/ironsource/jh;

.field private final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation
.end field

.field private o:Lcom/ironsource/A;

.field private p:Z

.field private q:Z

.field private r:I


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;ZLcom/ironsource/gh;Lcom/ironsource/Td;Lcom/ironsource/E;Lcom/ironsource/Wf;Lcom/ironsource/E4;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskScheduler"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Yg;->a:Lcom/ironsource/b1;

    .line 3
    iput-object p2, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    .line 4
    iput-object p4, p0, Lcom/ironsource/Yg;->c:Lcom/ironsource/gh;

    .line 5
    iput-object p5, p0, Lcom/ironsource/Yg;->d:Lcom/ironsource/Td;

    .line 6
    iput-object p6, p0, Lcom/ironsource/Yg;->e:Lcom/ironsource/E;

    .line 7
    iput-object p7, p0, Lcom/ironsource/Yg;->f:Lcom/ironsource/Wf;

    .line 8
    iput-object p8, p0, Lcom/ironsource/Yg;->g:Lcom/ironsource/E4;

    .line 9
    sget-object p4, Lcom/ironsource/ph$a;->a:Lcom/ironsource/ph$a$a;

    invoke-virtual {p4, p3, p0}, Lcom/ironsource/ph$a$a;->a(ZLcom/ironsource/ih;)Lcom/ironsource/ph;

    move-result-object p3

    iput-object p3, p0, Lcom/ironsource/Yg;->h:Lcom/ironsource/ph;

    .line 10
    sget-object p3, Lcom/ironsource/bh;->d:Lcom/ironsource/bh$a;

    invoke-virtual {p3, p1, p2}, Lcom/ironsource/bh$a;->a(Lcom/ironsource/b1;Lcom/ironsource/F0;)Lcom/ironsource/bh;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/Yg;->i:Lcom/ironsource/bh;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;ZLcom/ironsource/gh;Lcom/ironsource/Td;Lcom/ironsource/E;Lcom/ironsource/Wf;Lcom/ironsource/E4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x10

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v8, v2

    goto :goto_0

    :cond_0
    move-object/from16 v8, p5

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    move-object v9, v2

    goto :goto_1

    :cond_1
    move-object/from16 v9, p6

    :goto_1
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_2

    .line 12
    new-instance v2, Lcom/ironsource/Vf;

    const/4 v6, 0x7

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/ironsource/Vf;-><init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v10, v2

    goto :goto_2

    :cond_2
    move-object/from16 v10, p7

    :goto_2
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_3

    .line 13
    new-instance v0, Lcom/ironsource/E4$a;

    invoke-direct {v0}, Lcom/ironsource/E4$a;-><init>()V

    move-object v11, v0

    :goto_3
    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    move-object/from16 v7, p4

    goto :goto_4

    :cond_3
    move-object/from16 v11, p8

    goto :goto_3

    .line 14
    :goto_4
    invoke-direct/range {v3 .. v11}, Lcom/ironsource/Yg;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;ZLcom/ironsource/gh;Lcom/ironsource/Td;Lcom/ironsource/E;Lcom/ironsource/Wf;Lcom/ironsource/E4;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/Yg;)Lcom/ironsource/gh;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/Yg;->c:Lcom/ironsource/gh;

    return-object p0
.end method

.method private final a(Lcom/ironsource/G$b;)V
    .locals 2

    if-eqz p1, :cond_3

    .line 32
    invoke-virtual {p1}, Lcom/ironsource/G$b;->e()Z

    move-result v0

    if-nez v0, :cond_3

    .line 33
    invoke-virtual {p1}, Lcom/ironsource/G$b;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 34
    iget-object p1, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/ironsource/jh;->a()V

    return-void

    .line 35
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/G$b;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/A;

    .line 36
    iget v1, p0, Lcom/ironsource/Yg;->r:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/ironsource/Yg;->r:I

    .line 37
    invoke-virtual {v0}, Lcom/ironsource/A;->A()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    .line 38
    iput-boolean v1, p0, Lcom/ironsource/Yg;->q:Z

    .line 39
    invoke-virtual {p0, v0}, Lcom/ironsource/Yg;->b(Lcom/ironsource/A;)V

    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0, p0}, Lcom/ironsource/A;->a(Lcom/ironsource/F;)V

    goto :goto_0

    :cond_2
    return-void

    .line 41
    :cond_3
    iget-object p1, p0, Lcom/ironsource/Yg;->c:Lcom/ironsource/gh;

    const/16 v0, 0x1fd

    const-string v1, "Mediation No fill"

    invoke-interface {p1, v0, v1}, Lcom/ironsource/gh;->a(ILjava/lang/String;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/Yg;Lcom/ironsource/dh;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->a(Lcom/ironsource/dh;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/Yg;Z)V
    .locals 0

    .line 3
    iput-boolean p1, p0, Lcom/ironsource/Yg;->q:Z

    return-void
.end method

.method private final a(Lcom/ironsource/dh;)V
    .locals 8

    .line 19
    sget-object v0, Lcom/ironsource/G;->c:Lcom/ironsource/G$a;

    iget-object v1, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/G$a;->a(Lcom/ironsource/F0;Lcom/ironsource/dh;)Lcom/ironsource/G;

    move-result-object v7

    .line 20
    iput-object v7, p0, Lcom/ironsource/Yg;->j:Lcom/ironsource/G;

    .line 21
    sget-object v2, Lcom/ironsource/jh;->c:Lcom/ironsource/jh$a;

    .line 22
    iget-object v3, p0, Lcom/ironsource/Yg;->a:Lcom/ironsource/b1;

    iget-object v4, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    iget-object v0, p0, Lcom/ironsource/Yg;->i:Lcom/ironsource/bh;

    invoke-virtual {v0}, Lcom/ironsource/bh;->a()Lcom/ironsource/rd;

    move-result-object v5

    move-object v6, p1

    .line 23
    invoke-virtual/range {v2 .. v7}, Lcom/ironsource/jh$a;->a(Lcom/ironsource/b1;Lcom/ironsource/F0;Lcom/ironsource/rd;Lcom/ironsource/dh;Lcom/ironsource/G;)Lcom/ironsource/jh;

    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    .line 25
    invoke-virtual {v7}, Lcom/ironsource/G;->d()Lcom/ironsource/G$b;

    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->i()Lcom/ironsource/Rb;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 27
    new-instance v1, Lcom/ironsource/Tb;

    .line 28
    invoke-virtual {p1}, Lcom/ironsource/G$b;->a()Ljava/util/List;

    move-result-object v3

    iget-object v5, p0, Lcom/ironsource/Yg;->f:Lcom/ironsource/Wf;

    iget-object v6, p0, Lcom/ironsource/Yg;->g:Lcom/ironsource/E4;

    move-object v4, p0

    .line 29
    invoke-direct/range {v1 .. v6}, Lcom/ironsource/Tb;-><init>(Lcom/ironsource/Rb;Ljava/util/List;Lcom/ironsource/Tb$a;Lcom/ironsource/Wf;Lcom/ironsource/E4;)V

    goto :goto_0

    :cond_0
    move-object v4, p0

    const/4 v1, 0x0

    .line 30
    :goto_0
    iput-object v1, v4, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    .line 31
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->a(Lcom/ironsource/G$b;)V

    return-void
.end method

.method public static final synthetic b(Lcom/ironsource/Yg;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ironsource/Yg;->p:Z

    return p0
.end method

.method private final c(Lcom/ironsource/A;)V
    .locals 2

    .line 4
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    .line 5
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->f(Lcom/ironsource/A;)V

    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->e(Lcom/ironsource/A;)V

    return-void
.end method

.method private final d(Lcom/ironsource/A;)V
    .locals 2

    .line 2
    iget-boolean v0, p0, Lcom/ironsource/Yg;->p:Z

    if-nez v0, :cond_5

    invoke-direct {p0}, Lcom/ironsource/Yg;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg;->e:Lcom/ironsource/E;

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Lcom/ironsource/A;->a(Lcom/ironsource/E;)V

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Lcom/ironsource/jh;->a(Lcom/ironsource/A;)V

    .line 5
    :cond_2
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p0, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    if-nez v0, :cond_3

    .line 7
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->c(Lcom/ironsource/A;)V

    return-void

    .line 8
    :cond_3
    iget-boolean v1, p0, Lcom/ironsource/Yg;->l:Z

    if-eqz v1, :cond_4

    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->e(Lcom/ironsource/A;)V

    return-void

    .line 9
    :cond_4
    invoke-virtual {v0, p1}, Lcom/ironsource/Tb;->d(Lcom/ironsource/A;)V

    return-void

    .line 10
    :cond_5
    :goto_0
    invoke-virtual {p1}, Lcom/ironsource/A;->A()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 11
    iget-object p1, p0, Lcom/ironsource/Yg;->d:Lcom/ironsource/Td;

    if-eqz p1, :cond_6

    iget-object v0, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lcom/ironsource/Td;->a(Ljava/lang/String;Z)V

    :cond_6
    return-void

    .line 12
    :cond_7
    invoke-virtual {p1}, Lcom/ironsource/A;->c()V

    return-void
.end method

.method private final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/A;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/Yg;->j:Lcom/ironsource/G;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/G;->c()Lcom/ironsource/G$c;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/G$c;->d()Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method

.method private final e(Lcom/ironsource/A;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Yg;->j:Lcom/ironsource/G;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/ironsource/G;->a(Lcom/ironsource/A;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/ironsource/Yg;->c:Lcom/ironsource/gh;

    invoke-interface {v0, p1}, Lcom/ironsource/gh;->a(Lcom/ironsource/A;)V

    :cond_0
    return-void
.end method

.method private final f(Lcom/ironsource/A;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/ironsource/jh;->b(Lcom/ironsource/A;)V

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg;->c:Lcom/ironsource/gh;

    invoke-interface {v0, p1}, Lcom/ironsource/gh;->b(Lcom/ironsource/A;)V

    return-void
.end method

.method private final g()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/ironsource/Yg;->l:Z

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

.method private final i()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Yg;->o:Lcom/ironsource/A;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private final j()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Yg;->j:Lcom/ironsource/G;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/G;->d()Lcom/ironsource/G$b;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, v0}, Lcom/ironsource/Yg;->a(Lcom/ironsource/G$b;)V

    return-void
.end method


# virtual methods
.method public a(I)Lcom/ironsource/A;
    .locals 4

    .line 65
    invoke-direct {p0}, Lcom/ironsource/Yg;->e()Ljava/util/List;

    move-result-object v0

    .line 66
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 67
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ironsource/A;

    .line 68
    invoke-virtual {v3}, Lcom/ironsource/A;->x()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 69
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 70
    :cond_1
    invoke-static {p1, v1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/A;

    return-object p1
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    iput-object p1, p0, Lcom/ironsource/Yg;->o:Lcom/ironsource/A;

    .line 43
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public a(Lcom/ironsource/A;Lcom/ironsource/Sb;)V
    .locals 1

    const-string v0, "instanceToDeliver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/ironsource/Yg;->l:Z

    .line 13
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->f(Lcom/ironsource/A;)V

    .line 14
    iget-object p1, p0, Lcom/ironsource/Yg;->a:Lcom/ironsource/b1;

    invoke-virtual {p1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/ironsource/Gg;->a(Lcom/ironsource/Sb;)V

    return-void
.end method

.method public final a(Lcom/ironsource/D;)V
    .locals 2

    const-string v0, "adInstanceFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/Yg;->i:Lcom/ironsource/bh;

    .line 5
    new-instance v1, Lcom/ironsource/Yg$a;

    invoke-direct {v1, p0}, Lcom/ironsource/Yg$a;-><init>(Lcom/ironsource/Yg;)V

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/ironsource/bh;->a(Lcom/ironsource/D;Lcom/ironsource/ch;)V

    return-void
.end method

.method public final a(Lcom/ironsource/J;Z)V
    .locals 2

    const-string v0, "adInstancePresenter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/Yg;->h:Lcom/ironsource/ph;

    invoke-interface {v0}, Lcom/ironsource/ph;->c()Lcom/ironsource/A;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {v0, p2}, Lcom/ironsource/A;->b(Z)V

    .line 9
    iget-object v1, p0, Lcom/ironsource/Yg;->h:Lcom/ironsource/ph;

    invoke-interface {v1, v0}, Lcom/ironsource/ph;->a(Lcom/ironsource/A;)V

    if-nez p2, :cond_0

    .line 10
    iget-object p2, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    if-eqz p2, :cond_0

    invoke-direct {p0}, Lcom/ironsource/Yg;->e()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, Lcom/ironsource/jh;->a(Lcom/ironsource/A;Ljava/util/List;)V

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ironsource/A;->a(Lcom/ironsource/J;)V

    :cond_1
    return-void
.end method

.method public a(Lcom/ironsource/k5;)V
    .locals 5

    const-string v0, "reason"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 45
    iget-object v1, p0, Lcom/ironsource/Yg;->a:Lcom/ironsource/b1;

    invoke-virtual {p1}, Lcom/ironsource/k5;->a()Ljava/lang/String;

    move-result-object v2

    const-string v3, "destroyReadyToShowInstances reason="

    .line 46
    invoke-static {v3, v2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    const/4 v4, 0x0

    .line 47
    invoke-static {v1, v2, v4, v3, v4}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 49
    iget-object v0, p0, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Tb;->b()V

    .line 50
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    .line 53
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/A;

    .line 54
    invoke-virtual {v2}, Lcom/ironsource/A;->A()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 55
    iget-object v2, p0, Lcom/ironsource/Yg;->d:Lcom/ironsource/Td;

    if-eqz v2, :cond_2

    const/4 v3, 0x0

    invoke-interface {v2, v0, v3}, Lcom/ironsource/Td;->a(Ljava/lang/String;Z)V

    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {v2}, Lcom/ironsource/A;->c()V

    goto :goto_0

    .line 57
    :cond_4
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 58
    instance-of v0, p1, Lcom/ironsource/k5$a;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lcom/ironsource/k5$a;

    goto :goto_1

    :cond_5
    move-object v0, v4

    :goto_1
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lcom/ironsource/k5$a;->c()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 59
    :cond_6
    iget-object v0, p0, Lcom/ironsource/Yg;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    invoke-virtual {p1}, Lcom/ironsource/k5;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v4}, Lcom/ironsource/Gg;->a(Ljava/lang/String;Ljava/lang/Long;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/A;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "instance"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget p1, p0, Lcom/ironsource/Yg;->r:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/ironsource/Yg;->r:I

    .line 16
    iget-boolean p1, p0, Lcom/ironsource/Yg;->p:Z

    if-eqz p1, :cond_0

    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/ironsource/Yg;->j()V

    .line 18
    iget-object p1, p0, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    if-eqz p1, :cond_1

    invoke-virtual {p1, p2}, Lcom/ironsource/Tb;->c(Lcom/ironsource/A;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public a()Z
    .locals 1

    .line 64
    invoke-direct {p0}, Lcom/ironsource/Yg;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()V
    .locals 1

    .line 6
    iget-object v0, p0, Lcom/ironsource/Yg;->h:Lcom/ironsource/ph;

    invoke-interface {v0}, Lcom/ironsource/ph;->a()V

    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 2

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget v0, p0, Lcom/ironsource/Yg;->r:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/ironsource/Yg;->r:I

    .line 3
    invoke-direct {p0, p1}, Lcom/ironsource/Yg;->d(Lcom/ironsource/A;)V

    .line 4
    iget p1, p0, Lcom/ironsource/Yg;->r:I

    if-gtz p1, :cond_0

    iget-boolean p1, p0, Lcom/ironsource/Yg;->q:Z

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/ironsource/Yg;->d:Lcom/ironsource/Td;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lcom/ironsource/Td;->a(Ljava/lang/String;Z)V

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/ironsource/Yg;->p:Z

    .line 2
    iget-object v0, p0, Lcom/ironsource/Yg;->k:Lcom/ironsource/Tb;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Tb;->b()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg;->o:Lcom/ironsource/A;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/A;->b()V

    :cond_1
    return-void
.end method

.method public final d()Lcom/ironsource/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Yg;->j:Lcom/ironsource/G;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/G;->c()Lcom/ironsource/G$c;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/G$c;->c()Lcom/ironsource/A;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final f()Lcom/ironsource/fe;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/ironsource/Yg;->h:Lcom/ironsource/ph;

    invoke-interface {v0}, Lcom/ironsource/ph;->b()Lcom/ironsource/fe;

    move-result-object v0

    return-object v0
.end method

.method public final g(Lcom/ironsource/A;)V
    .locals 3

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/Yg;->m:Lcom/ironsource/jh;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->m()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/Yg;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->p()Lcom/ironsource/Fa;

    move-result-object v2

    .line 4
    invoke-virtual {v0, p1, v1, v2}, Lcom/ironsource/jh;->a(Lcom/ironsource/A;Ljava/lang/String;Lcom/ironsource/Fa;)V

    :cond_0
    return-void
.end method

.method public final h()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/Yg;->g()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lcom/ironsource/Yg;->n:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/A;

    invoke-virtual {v2}, Lcom/ironsource/A;->B()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_2
    return v1
.end method
