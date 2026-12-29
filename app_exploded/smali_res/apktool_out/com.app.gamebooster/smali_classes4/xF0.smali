.class public abstract LxF0;
.super LWD0;
.source "SourceFile"

# interfaces
.implements LqF0;


# static fields
.field public static final m:Ljava/lang/Object;


# instance fields
.field public final g:LrE0;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/Object;

.field public final k:Ljava/lang/Object;

.field public final l:LHF1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LxF0;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LrE0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 7

    const-string v0, "container"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    .line 8
    invoke-direct/range {v1 .. v6}, LxF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Lzt1;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(LrE0;Ljava/lang/String;Ljava/lang/String;Lzt1;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LWD0;-><init>()V

    .line 2
    iput-object p1, p0, LxF0;->g:LrE0;

    .line 3
    iput-object p2, p0, LxF0;->h:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LxF0;->i:Ljava/lang/String;

    .line 5
    iput-object p5, p0, LxF0;->j:Ljava/lang/Object;

    .line 6
    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, LrF0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LrF0;-><init>(LxF0;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LxF0;->k:Ljava/lang/Object;

    .line 7
    new-instance p1, LrF0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LrF0;-><init>(LxF0;I)V

    invoke-static {p4, p1}, LYI;->w(Lmt;Lte0;)LHF1;

    move-result-object p1

    iput-object p1, p0, LxF0;->l:LHF1;

    return-void
.end method

.method public constructor <init>(LrE0;Lzt1;)V
    .locals 7

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-interface {p2}, LlM;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v3

    const-string v0, "asString(...)"

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p2}, LtK1;->b(Lzt1;)LIK1;

    move-result-object v0

    invoke-virtual {v0}, LIK1;->Q()Ljava/lang/String;

    move-result-object v4

    .line 11
    sget-object v6, Lot;->NO_RECEIVER:Ljava/lang/Object;

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    .line 12
    invoke-direct/range {v1 .. v6}, LxF0;-><init>(LrE0;Ljava/lang/String;Ljava/lang/String;Lzt1;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    invoke-static {p1}, Lil2;->c(Ljava/lang/Object;)LxF0;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, LxF0;->g:LrE0;

    iget-object v2, p1, LxF0;->g:LrE0;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LxF0;->h:Ljava/lang/String;

    iget-object v2, p1, LxF0;->h:Ljava/lang/String;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LxF0;->i:Ljava/lang/String;

    iget-object v2, p1, LxF0;->i:Ljava/lang/String;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LxF0;->j:Ljava/lang/Object;

    iget-object p1, p1, LxF0;->j:Ljava/lang/Object;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LxF0;->h:Ljava/lang/String;

    return-object v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LxF0;->g:LrE0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LxF0;->h:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, LxF0;->i:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final isConst()Z
    .locals 1

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, LPl2;->isConst()Z

    move-result v0

    return v0
.end method

.method public final isLateinit()Z
    .locals 1

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, LPl2;->g0()Z

    move-result v0

    return v0
.end method

.method public final isSuspend()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final m()LAt;
    .locals 1

    invoke-virtual {p0}, LxF0;->w()LuF0;

    move-result-object v0

    invoke-virtual {v0}, LuF0;->m()LAt;

    move-result-object v0

    return-object v0
.end method

.method public final n()LrE0;
    .locals 1

    iget-object v0, p0, LxF0;->g:LrE0;

    return-object v0
.end method

.method public final o()LAt;
    .locals 1

    invoke-virtual {p0}, LxF0;->w()LuF0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return-object v0
.end method

.method public final bridge synthetic p()Lmt;
    .locals 1

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    return-object v0
.end method

.method public final s()Z
    .locals 2

    iget-object v0, p0, LxF0;->j:Ljava/lang/Object;

    sget-object v1, Lot;->NO_RECEIVER:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final t()Ljava/lang/reflect/Member;
    .locals 6

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-interface {v0}, Lzt1;->t()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    sget-object v0, LtK1;->a:Lkx;

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-static {v0}, LtK1;->b(Lzt1;)LIK1;

    move-result-object v0

    instance-of v2, v0, LrD0;

    if-eqz v2, :cond_2

    check-cast v0, LrD0;

    iget-object v2, v0, LrD0;->i:Lq41;

    iget-object v0, v0, LrD0;->h:LyD0;

    iget v3, v0, LyD0;->b:I

    const/16 v4, 0x10

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_2

    iget-object v0, v0, LyD0;->g:LwD0;

    iget v3, v0, LwD0;->b:I

    and-int/lit8 v4, v3, 0x1

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1

    const/4 v4, 0x2

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_1

    iget v1, v0, LwD0;->c:I

    invoke-interface {v2, v1}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget v0, v0, LwD0;->d:I

    invoke-interface {v2, v0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LxF0;->g:LrE0;

    invoke-virtual {v2, v1, v0}, LrE0;->n(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v1

    :cond_2
    iget-object v0, p0, LxF0;->k:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    sget-object v0, LPF1;->a:LBR;

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v0

    invoke-static {v0}, LPF1;->c(Lzt1;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u(Ljava/lang/reflect/Member;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    const-string v0, "delegate field/method "

    const-string v1, "delegate method "

    const-string v2, "\'"

    :try_start_0
    sget-object v3, LxF0;->m:Ljava/lang/Object;

    if-eq p2, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v4

    invoke-interface {v4}, Lkt;->I()LhK0;

    move-result-object v4

    if-eqz v4, :cond_f

    :goto_0
    invoke-virtual {p0}, LxF0;->s()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, LxF0;->j:Ljava/lang/Object;

    invoke-virtual {p0}, LxF0;->v()Lzt1;

    move-result-object v4

    invoke-static {v2, v4}, Ls81;->s(Ljava/lang/Object;Lmt;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_1

    :cond_1
    move-object v2, p2

    :goto_1
    const/4 v4, 0x0

    if-eq v2, v3, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v4

    :goto_2
    invoke-virtual {p0}, LxF0;->s()Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_3

    :cond_3
    move-object p2, v4

    :goto_3
    if-eq p2, v3, :cond_4

    goto :goto_4

    :cond_4
    move-object p2, v4

    :goto_4
    instance-of v3, p1, Ljava/lang/reflect/AccessibleObject;

    if-eqz v3, :cond_5

    move-object v3, p1

    check-cast v3, Ljava/lang/reflect/AccessibleObject;

    goto :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_6

    :cond_5
    move-object v3, v4

    :goto_5
    if-eqz v3, :cond_6

    invoke-static {p0}, LGa2;->U(LxF0;)Z

    move-result v5

    invoke-virtual {v3, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_6
    if-nez p1, :cond_7

    return-object v4

    :cond_7
    instance-of v3, p1, Ljava/lang/reflect/Field;

    if-eqz v3, :cond_8

    check-cast p1, Ljava/lang/reflect/Field;

    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_8
    instance-of v3, p1, Ljava/lang/reflect/Method;

    if-eqz v3, :cond_e

    move-object v0, p1

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v0

    array-length v0, v0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_d

    const-string v3, "get(...)"

    const/4 v5, 0x1

    if-eq v0, v5, :cond_b

    const/4 v6, 0x2

    if-ne v0, v6, :cond_a

    :try_start_1
    move-object v0, p1

    check-cast v0, Ljava/lang/reflect/Method;

    if-nez p2, :cond_9

    check-cast p1, Ljava/lang/reflect/Method;

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object p1

    aget-object p1, p1, v5

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lil2;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p2

    :cond_9
    filled-new-array {v2, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_a
    new-instance p2, Ljava/lang/AssertionError;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " should take 0, 1, or 2 parameters"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p2

    :cond_b
    move-object p2, p1

    check-cast p2, Ljava/lang/reflect/Method;

    if-nez v2, :cond_c

    check-cast p1, Ljava/lang/reflect/Method;

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object p1

    const/4 v0, 0x0

    aget-object p1, p1, v0

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lil2;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2

    :cond_c
    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_d
    check-cast p1, Ljava/lang/reflect/Method;

    invoke-virtual {p1, v4, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_e
    new-instance p2, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " neither field nor method"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p2

    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "\' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_6
    new-instance p2, Lkotlin/reflect/full/IllegalPropertyDelegateAccessException;

    const-string v0, "Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible"

    invoke-direct {p2, v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final v()Lzt1;
    .locals 2

    iget-object v0, p0, LxF0;->l:LHF1;

    invoke-virtual {v0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "invoke(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lzt1;

    return-object v0
.end method

.method public abstract w()LuF0;
.end method
