.class public abstract LJm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public a:I

.field public b:LnU;

.field public c:Lbs1;

.field public d:Z

.field public e:I

.field public f:I

.field public g:LKF0;

.field public h:Z

.field public i:LBg1;

.field public j:LVs;

.field public k:Ljava/lang/Class;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LnU;->d:LnU;

    iput-object v0, p0, LJm;->b:LnU;

    sget-object v0, Lbs1;->c:Lbs1;

    iput-object v0, p0, LJm;->c:Lbs1;

    const/4 v0, 0x1

    iput-boolean v0, p0, LJm;->d:Z

    const/4 v1, -0x1

    iput v1, p0, LJm;->e:I

    iput v1, p0, LJm;->f:I

    sget-object v1, Lz00;->b:Lz00;

    iput-object v1, p0, LJm;->g:LKF0;

    new-instance v1, LBg1;

    invoke-direct {v1}, LBg1;-><init>()V

    iput-object v1, p0, LJm;->i:LBg1;

    new-instance v1, LVs;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LcU1;-><init>(I)V

    iput-object v1, p0, LJm;->j:LVs;

    const-class v1, Ljava/lang/Object;

    iput-object v1, p0, LJm;->k:Ljava/lang/Class;

    iput-boolean v0, p0, LJm;->n:Z

    return-void
.end method

.method public static f(II)Z
    .locals 0

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public a(LJm;)LJm;
    .locals 2

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1}, LJm;->a(LJm;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    iget v0, p1, LJm;->a:I

    iget v0, p1, LJm;->a:I

    const/high16 v1, 0x100000

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p1, LJm;->o:Z

    iput-boolean v0, p0, LJm;->o:Z

    :cond_1
    iget v0, p1, LJm;->a:I

    const/4 v1, 0x4

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, LJm;->b:LnU;

    iput-object v0, p0, LJm;->b:LnU;

    :cond_2
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x8

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p1, LJm;->c:Lbs1;

    iput-object v0, p0, LJm;->c:Lbs1;

    :cond_3
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x10

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_4

    iget v0, p0, LJm;->a:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, LJm;->a:I

    :cond_4
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x20

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_5

    iget v0, p0, LJm;->a:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, LJm;->a:I

    :cond_5
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x40

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_6

    iget v0, p0, LJm;->a:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, LJm;->a:I

    :cond_6
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x80

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_7

    iget v0, p0, LJm;->a:I

    and-int/lit8 v0, v0, -0x41

    iput v0, p0, LJm;->a:I

    :cond_7
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x100

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-boolean v0, p1, LJm;->d:Z

    iput-boolean v0, p0, LJm;->d:Z

    :cond_8
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x200

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_9

    iget v0, p1, LJm;->f:I

    iput v0, p0, LJm;->f:I

    iget v0, p1, LJm;->e:I

    iput v0, p0, LJm;->e:I

    :cond_9
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x400

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p1, LJm;->g:LKF0;

    iput-object v0, p0, LJm;->g:LKF0;

    :cond_a
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x1000

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, p1, LJm;->k:Ljava/lang/Class;

    iput-object v0, p0, LJm;->k:Ljava/lang/Class;

    :cond_b
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x2000

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_c

    iget v0, p0, LJm;->a:I

    and-int/lit16 v0, v0, -0x4001

    iput v0, p0, LJm;->a:I

    :cond_c
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x4000

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_d

    iget v0, p0, LJm;->a:I

    and-int/lit16 v0, v0, -0x2001

    iput v0, p0, LJm;->a:I

    :cond_d
    iget v0, p1, LJm;->a:I

    const/high16 v1, 0x20000

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-boolean v0, p1, LJm;->h:Z

    iput-boolean v0, p0, LJm;->h:Z

    :cond_e
    iget v0, p1, LJm;->a:I

    const/16 v1, 0x800

    invoke-static {v0, v1}, LJm;->f(II)Z

    move-result v0

    if-eqz v0, :cond_f

    iget-object v0, p0, LJm;->j:LVs;

    iget-object v1, p1, LJm;->j:LVs;

    invoke-virtual {v0, v1}, Lbi;->putAll(Ljava/util/Map;)V

    iget-boolean v0, p1, LJm;->n:Z

    iput-boolean v0, p0, LJm;->n:Z

    :cond_f
    iget v0, p0, LJm;->a:I

    iget v1, p1, LJm;->a:I

    or-int/2addr v0, v1

    iput v0, p0, LJm;->a:I

    iget-object v0, p0, LJm;->i:LBg1;

    iget-object p1, p1, LJm;->i:LBg1;

    iget-object v0, v0, LBg1;->b:LVs;

    iget-object p1, p1, LBg1;->b:LVs;

    invoke-virtual {v0, p1}, LVs;->g(LcU1;)V

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public b()LJm;
    .locals 4

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJm;

    new-instance v1, LBg1;

    invoke-direct {v1}, LBg1;-><init>()V

    iput-object v1, v0, LJm;->i:LBg1;

    iget-object v2, p0, LJm;->i:LBg1;

    iget-object v1, v1, LBg1;->b:LVs;

    iget-object v2, v2, LBg1;->b:LVs;

    invoke-virtual {v1, v2}, LVs;->g(LcU1;)V

    new-instance v1, LVs;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LcU1;-><init>(I)V

    iput-object v1, v0, LJm;->j:LVs;

    iget-object v3, p0, LJm;->j:LVs;

    invoke-virtual {v1, v3}, Lbi;->putAll(Ljava/util/Map;)V

    iput-boolean v2, v0, LJm;->l:Z

    iput-boolean v2, v0, LJm;->m:Z
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final c(Ljava/lang/Class;)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1}, LJm;->c(Ljava/lang/Class;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    iput-object p1, p0, LJm;->k:Ljava/lang/Class;

    iget p1, p0, LJm;->a:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    return-object v0
.end method

.method public final d(LnU;)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1}, LJm;->d(LnU;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    iput-object p1, p0, LJm;->b:LnU;

    iget p1, p0, LJm;->a:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final e(LJm;)Z
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lfl2;->a:[C

    iget-boolean v0, p0, LJm;->d:Z

    iget-boolean v1, p1, LJm;->d:Z

    if-ne v0, v1, :cond_0

    iget v0, p0, LJm;->e:I

    iget v1, p1, LJm;->e:I

    if-ne v0, v1, :cond_0

    iget v0, p0, LJm;->f:I

    iget v1, p1, LJm;->f:I

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, LJm;->h:Z

    iget-boolean v1, p1, LJm;->h:Z

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LJm;->b:LnU;

    iget-object v1, p1, LJm;->b:LnU;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LJm;->c:Lbs1;

    iget-object v1, p1, LJm;->c:Lbs1;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LJm;->i:LBg1;

    iget-object v1, p1, LJm;->i:LBg1;

    invoke-virtual {v0, v1}, LBg1;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LJm;->j:LVs;

    iget-object v1, p1, LJm;->j:LVs;

    invoke-virtual {v0, v1}, LcU1;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LJm;->k:Ljava/lang/Class;

    iget-object v1, p1, LJm;->k:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LJm;->g:LKF0;

    iget-object p1, p1, LJm;->g:LKF0;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LJm;

    if-eqz v0, :cond_0

    check-cast p1, LJm;

    invoke-virtual {p0, p1}, LJm;->e(LJm;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final g(LCV;LLo;)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LJm;->g(LCV;LLo;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object v0, LCV;->g:Lyg1;

    invoke-virtual {p0, v0, p1}, LJm;->k(Lyg1;LCV;)LJm;

    const/4 p1, 0x0

    invoke-virtual {p0, p2, p1}, LJm;->n(LId2;Z)LJm;

    move-result-object p1

    return-object p1
.end method

.method public final h(II)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LJm;->h(II)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    iput p1, p0, LJm;->f:I

    iput p2, p0, LJm;->e:I

    iget p1, p0, LJm;->a:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public hashCode()I
    .locals 4

    sget-object v0, Lfl2;->a:[C

    const/16 v0, 0x11

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v1

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    invoke-static {v0, v2}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    invoke-static {v0, v2}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-boolean v3, p0, LJm;->d:Z

    invoke-static {v3, v0}, Lfl2;->g(II)I

    move-result v0

    iget v3, p0, LJm;->e:I

    invoke-static {v3, v0}, Lfl2;->g(II)I

    move-result v0

    iget v3, p0, LJm;->f:I

    invoke-static {v3, v0}, Lfl2;->g(II)I

    move-result v0

    iget-boolean v3, p0, LJm;->h:Z

    invoke-static {v3, v0}, Lfl2;->g(II)I

    move-result v0

    const/4 v3, 0x1

    invoke-static {v3, v0}, Lfl2;->g(II)I

    move-result v0

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    invoke-static {v1, v0}, Lfl2;->g(II)I

    move-result v0

    iget-object v1, p0, LJm;->b:LnU;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LJm;->c:Lbs1;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LJm;->i:LBg1;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LJm;->j:LVs;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LJm;->k:Ljava/lang/Class;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LJm;->g:LKF0;

    invoke-static {v0, v1}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    invoke-static {v0, v2}, Lfl2;->h(ILjava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final i()LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0}, LJm;->i()LJm;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lbs1;->d:Lbs1;

    iput-object v0, p0, LJm;->c:Lbs1;

    iget v0, p0, LJm;->a:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final j()V
    .locals 2

    iget-boolean v0, p0, LJm;->l:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You cannot modify locked T, consider clone()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final k(Lyg1;LCV;)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LJm;->k(Lyg1;LCV;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {p1}, LH02;->o(Ljava/lang/Object;)V

    iget-object v0, p0, LJm;->i:LBg1;

    iget-object v0, v0, LBg1;->b:LVs;

    invoke-virtual {v0, p1, p2}, LVs;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final l(LTc1;)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1}, LJm;->l(LTc1;)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    iput-object p1, p0, LJm;->g:LKF0;

    iget p1, p0, LJm;->a:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final m()LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0}, LJm;->m()LJm;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LJm;->d:Z

    iget v0, p0, LJm;->a:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final n(LId2;Z)LJm;
    .locals 2

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LJm;->n(LId2;Z)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, LRW;

    invoke-direct {v0, p1, p2}, LRW;-><init>(LId2;Z)V

    const-class v1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, v1, p1, p2}, LJm;->o(Ljava/lang/Class;LId2;Z)LJm;

    const-class v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0, v1, v0, p2}, LJm;->o(Ljava/lang/Class;LId2;Z)LJm;

    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p0, v1, v0, p2}, LJm;->o(Ljava/lang/Class;LId2;Z)LJm;

    new-instance v0, Lvg0;

    invoke-direct {v0, p1}, Lvg0;-><init>(LId2;)V

    const-class p1, Ltg0;

    invoke-virtual {p0, p1, v0, p2}, LJm;->o(Ljava/lang/Class;LId2;Z)LJm;

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final o(Ljava/lang/Class;LId2;Z)LJm;
    .locals 1

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, LJm;->o(Ljava/lang/Class;LId2;Z)LJm;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {p2}, LH02;->o(Ljava/lang/Object;)V

    iget-object v0, p0, LJm;->j:LVs;

    invoke-virtual {v0, p1, p2}, LVs;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, p0, LJm;->a:I

    const p2, 0x10800

    or-int/2addr p2, p1

    iput p2, p0, LJm;->a:I

    const/4 p2, 0x0

    iput-boolean p2, p0, LJm;->n:Z

    if-eqz p3, :cond_1

    const p2, 0x30800

    or-int/2addr p1, p2

    iput p1, p0, LJm;->a:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LJm;->h:Z

    :cond_1
    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method

.method public final p()LJm;
    .locals 2

    iget-boolean v0, p0, LJm;->m:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LJm;->b()LJm;

    move-result-object v0

    invoke-virtual {v0}, LJm;->p()LJm;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LJm;->o:Z

    iget v0, p0, LJm;->a:I

    const/high16 v1, 0x100000

    or-int/2addr v0, v1

    iput v0, p0, LJm;->a:I

    invoke-virtual {p0}, LJm;->j()V

    return-object p0
.end method
