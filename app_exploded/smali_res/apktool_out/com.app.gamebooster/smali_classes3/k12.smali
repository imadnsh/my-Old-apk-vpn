.class public final Lk12;
.super LIK1;
.source "SourceFile"

# interfaces
.implements LVB0;


# instance fields
.field public final f:LOp;

.field public final g:LtB0;

.field public final h:LQv2;

.field public final i:[LVB0;

.field public final j:Lyj1;

.field public final k:LEB0;

.field public l:Z

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;


# direct methods
.method public constructor <init>(LOp;LtB0;LQv2;[LVB0;)V
    .locals 1

    const-string v0, "composer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk12;->f:LOp;

    iput-object p2, p0, Lk12;->g:LtB0;

    iput-object p3, p0, Lk12;->h:LQv2;

    iput-object p4, p0, Lk12;->i:[LVB0;

    iget-object p1, p2, LtB0;->b:Lyj1;

    iput-object p1, p0, Lk12;->j:Lyj1;

    iget-object p1, p2, LtB0;->a:LEB0;

    iput-object p1, p0, Lk12;->k:LEB0;

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p4, :cond_1

    aget-object p2, p4, p1

    if-nez p2, :cond_0

    if-eq p2, p0, :cond_1

    :cond_0
    aput-object p0, p4, p1

    :cond_1
    return-void
.end method


# virtual methods
.method public final A(C)V
    .locals 0

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void
.end method

.method public final D(I)V
    .locals 1

    iget-boolean v0, p0, Lk12;->l:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lk12;->f:LOp;

    invoke-virtual {v0, p1}, LOp;->o(I)V

    return-void
.end method

.method public final E(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lk12;->f:LOp;

    invoke-virtual {v0, p1}, LOp;->s(Ljava/lang/String;)V

    return-void
.end method

.method public final Y(LAQ1;I)V
    .locals 7

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lk12;->h:LQv2;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/16 v1, 0x2c

    iget-object v2, p0, Lk12;->f:LOp;

    const/4 v3, 0x1

    if-eq v0, v3, :cond_7

    const/16 v4, 0x3a

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eq v0, v6, :cond_4

    const/4 v6, 0x3

    if-eq v0, v6, :cond_1

    iget-boolean v0, v2, LOp;->b:Z

    if-nez v0, :cond_0

    invoke-virtual {v2, v1}, LOp;->n(C)V

    :cond_0
    invoke-virtual {v2}, LOp;->k()V

    iget-object v0, p0, Lk12;->g:LtB0;

    invoke-static {v0, p1}, LLV1;->N(LtB0;LAQ1;)V

    invoke-interface {p1, p2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, LOp;->n(C)V

    invoke-virtual {v2}, LOp;->w()V

    return-void

    :cond_1
    if-nez p2, :cond_2

    iput-boolean v3, p0, Lk12;->l:Z

    :cond_2
    if-ne p2, v3, :cond_3

    invoke-virtual {v2, v1}, LOp;->n(C)V

    invoke-virtual {v2}, LOp;->w()V

    iput-boolean v5, p0, Lk12;->l:Z

    :cond_3
    return-void

    :cond_4
    iget-boolean p1, v2, LOp;->b:Z

    if-nez p1, :cond_6

    rem-int/2addr p2, v6

    if-nez p2, :cond_5

    invoke-virtual {v2, v1}, LOp;->n(C)V

    invoke-virtual {v2}, LOp;->k()V

    goto :goto_0

    :cond_5
    invoke-virtual {v2, v4}, LOp;->n(C)V

    invoke-virtual {v2}, LOp;->w()V

    move v3, v5

    :goto_0
    iput-boolean v3, p0, Lk12;->l:Z

    return-void

    :cond_6
    iput-boolean v3, p0, Lk12;->l:Z

    invoke-virtual {v2}, LOp;->k()V

    return-void

    :cond_7
    iget-boolean p1, v2, LOp;->b:Z

    if-nez p1, :cond_8

    invoke-virtual {v2, v1}, LOp;->n(C)V

    :cond_8
    invoke-virtual {v2}, LOp;->k()V

    return-void
.end method

.method public final a()Lyj1;
    .locals 1

    iget-object v0, p0, Lk12;->j:Lyj1;

    return-object v0
.end method

.method public final b(LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lk12;->f:LOp;

    invoke-virtual {p1}, LOp;->y()V

    invoke-virtual {p1}, LOp;->l()V

    iget-object v0, p0, Lk12;->h:LQv2;

    iget-char v0, v0, LQv2;->b:C

    invoke-virtual {p1, v0}, LOp;->n(C)V

    return-void
.end method

.method public final c(LAQ1;)LlC;
    .locals 5

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lk12;->g:LtB0;

    invoke-static {v0, p1}, LZo2;->d(LtB0;LAQ1;)LQv2;

    move-result-object v1

    iget-char v2, v1, LQv2;->a:C

    iget-object v3, p0, Lk12;->f:LOp;

    invoke-virtual {v3, v2}, LOp;->n(C)V

    invoke-virtual {v3}, LOp;->g()V

    iget-object v2, p0, Lk12;->m:Ljava/lang/String;

    if-eqz v2, :cond_1

    iget-object v4, p0, Lk12;->n:Ljava/lang/String;

    if-nez v4, :cond_0

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v4

    :cond_0
    invoke-virtual {v3}, LOp;->k()V

    invoke-virtual {p0, v2}, Lk12;->E(Ljava/lang/String;)V

    const/16 p1, 0x3a

    invoke-virtual {v3, p1}, LOp;->n(C)V

    invoke-virtual {v3}, LOp;->w()V

    invoke-virtual {p0, v4}, Lk12;->E(Ljava/lang/String;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lk12;->m:Ljava/lang/String;

    iput-object p1, p0, Lk12;->n:Ljava/lang/String;

    :cond_1
    iget-object p1, p0, Lk12;->h:LQv2;

    if-ne p1, v1, :cond_2

    return-object p0

    :cond_2
    iget-object p1, p0, Lk12;->i:[LVB0;

    if-eqz p1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget-object v2, p1, v2

    if-eqz v2, :cond_3

    return-object v2

    :cond_3
    new-instance v2, Lk12;

    invoke-direct {v2, v3, v0, v1, p1}, Lk12;-><init>(LOp;LtB0;LQv2;[LVB0;)V

    return-object v2
.end method

.method public final d()LtB0;
    .locals 1

    iget-object v0, p0, Lk12;->g:LtB0;

    return-object v0
.end method

.method public final e(LAQ1;)Z
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lk12;->k:LEB0;

    iget-boolean p1, p1, LEB0;->a:Z

    return p1
.end method

.method public final f(D)V
    .locals 3

    iget-boolean v0, p0, Lk12;->l:Z

    iget-object v1, p0, Lk12;->f:LOp;

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lk12;->E(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, v1, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ldm;->L(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iget-object p2, v1, LOp;->c:Ljava/lang/Object;

    check-cast p2, Ldm;

    invoke-virtual {p2}, Ldm;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lfk0;->c(Ljava/lang/Number;Ljava/lang/String;)Lkotlinx/serialization/json/internal/JsonEncodingException;

    move-result-object p1

    throw p1
.end method

.method public final h(B)V
    .locals 1

    iget-boolean v0, p0, Lk12;->l:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lk12;->f:LOp;

    invoke-virtual {v0, p1}, LOp;->m(B)V

    return-void
.end method

.method public final i(LAQ1;)LI00;
    .locals 5

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Ll12;->a(LAQ1;)Z

    move-result v0

    const/4 v1, 0x0

    iget-object v2, p0, Lk12;->h:LQv2;

    iget-object v3, p0, Lk12;->g:LtB0;

    iget-object v4, p0, Lk12;->f:LOp;

    if-eqz v0, :cond_1

    instance-of p1, v4, LaC;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, v4, LOp;->c:Ljava/lang/Object;

    check-cast p1, Ldm;

    iget-boolean v0, p0, Lk12;->l:Z

    new-instance v4, LaC;

    invoke-direct {v4, p1, v0}, LaC;-><init>(Ldm;Z)V

    :goto_0
    new-instance p1, Lk12;

    invoke-direct {p1, v4, v3, v2, v1}, Lk12;-><init>(LOp;LtB0;LQv2;[LVB0;)V

    return-object p1

    :cond_1
    invoke-interface {p1}, LAQ1;->isInline()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, LQB0;->a:Low0;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    instance-of p1, v4, LZB;

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object p1, v4, LOp;->c:Ljava/lang/Object;

    check-cast p1, Ldm;

    iget-boolean v0, p0, Lk12;->l:Z

    new-instance v4, LZB;

    invoke-direct {v4, p1, v0}, LZB;-><init>(Ldm;Z)V

    :goto_1
    new-instance p1, Lk12;

    invoke-direct {p1, v4, v3, v2, v1}, Lk12;-><init>(LOp;LtB0;LQv2;[LVB0;)V

    return-object p1

    :cond_3
    iget-object v0, p0, Lk12;->m:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lk12;->n:Ljava/lang/String;

    :cond_4
    return-object p0
.end method

.method public final n(LAQ1;I)V
    .locals 1

    const-string v0, "enumDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void
.end method

.method public final q(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p4, :cond_1

    iget-object v0, p0, Lk12;->k:LEB0;

    iget-boolean v0, v0, LEB0;->e:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, LIK1;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final r(J)V
    .locals 1

    iget-boolean v0, p0, Lk12;->l:Z

    if-eqz v0, :cond_0

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lk12;->f:LOp;

    invoke-virtual {v0, p1, p2}, LOp;->p(J)V

    return-void
.end method

.method public final u()V
    .locals 2

    iget-object v0, p0, Lk12;->f:LOp;

    const-string v1, "null"

    invoke-virtual {v0, v1}, LOp;->q(Ljava/lang/String;)V

    return-void
.end method

.method public final v(LyF0;Ljava/lang/Object;)V
    .locals 5

    const-string v0, "serializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lk12;->g:LtB0;

    iget-object v1, v0, LtB0;->a:LEB0;

    instance-of v2, p1, Lhq1;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v1, v1, LEB0;->i:Ljx;

    sget-object v4, Ljx;->a:Ljx;

    if-eq v1, v4, :cond_4

    goto :goto_0

    :cond_0
    iget-object v1, v1, LEB0;->i:Ljx;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_4

    const/4 v4, 0x1

    if-eq v1, v4, :cond_2

    const/4 v0, 0x2

    if-ne v1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {v1}, LAQ1;->b()LQF0;

    move-result-object v1

    sget-object v4, LH12;->f:LH12;

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    sget-object v4, LH12;->i:LH12;

    invoke-static {v1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    :goto_0
    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {v0, v1}, Ls81;->n(LtB0;LAQ1;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_4
    :goto_1
    move-object v0, v3

    :goto_2
    if-eqz v2, :cond_6

    check-cast p1, Lhq1;

    if-nez p2, :cond_5

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Value for serializer "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lhq1;->getDescriptor()LAQ1;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " should always be non-null. Please report issue to the kotlinx.serialization tracker."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    invoke-static {p1, p0, p2}, LR81;->z(Lhq1;LI00;Ljava/lang/Object;)V

    throw v3

    :cond_6
    if-eqz v0, :cond_7

    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {v1}, LAQ1;->i()Ljava/lang/String;

    move-result-object v1

    iput-object v0, p0, Lk12;->m:Ljava/lang/String;

    iput-object v1, p0, Lk12;->n:Ljava/lang/String;

    :cond_7
    invoke-interface {p1, p0, p2}, LyF0;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method

.method public final w(S)V
    .locals 1

    iget-boolean v0, p0, Lk12;->l:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lk12;->f:LOp;

    invoke-virtual {v0, p1}, LOp;->r(S)V

    return-void
.end method

.method public final x(Z)V
    .locals 1

    iget-boolean v0, p0, Lk12;->l:Z

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk12;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lk12;->f:LOp;

    iget-object v0, v0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public final y(LOB0;)V
    .locals 1

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lk12;->m:Ljava/lang/String;

    if-eqz v0, :cond_1

    instance-of v0, p1, LfC0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lk12;->n:Ljava/lang/String;

    invoke-static {p1, v0}, Ls81;->i0(LOB0;Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    :goto_0
    sget-object v0, LTB0;->a:LTB0;

    invoke-virtual {p0, v0, p1}, Lk12;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final z(F)V
    .locals 3

    iget-boolean v0, p0, Lk12;->l:Z

    iget-object v1, p0, Lk12;->f:LOp;

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lk12;->E(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, v1, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ldm;->L(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object v0, v1, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-virtual {v0}, Ldm;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lfk0;->c(Ljava/lang/Number;Ljava/lang/String;)Lkotlinx/serialization/json/internal/JsonEncodingException;

    move-result-object p1

    throw p1
.end method
