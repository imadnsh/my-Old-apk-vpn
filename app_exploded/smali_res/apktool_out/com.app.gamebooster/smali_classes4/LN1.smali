.class public final LLN1;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LNC;
.implements Lnd1;


# instance fields
.field public c:LdO1;

.field public d:LFg1;

.field public e:Z

.field public f:Z

.field public g:La90;

.field public h:Ls31;

.field public i:LJq;

.field public j:Z

.field public k:Ls9;

.field public l:LcO1;

.field public m:LLQ;

.field public n:Lt9;

.field public o:Ls9;

.field public p:Z


# virtual methods
.method public final E()V
    .locals 11

    sget-object v0, LEj1;->a:LYC;

    invoke-static {p0, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt9;

    iget-object v1, p0, LLN1;->n:Lt9;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iput-object v0, p0, LLN1;->n:Lt9;

    const/4 v0, 0x0

    iput-object v0, p0, LLN1;->o:Ls9;

    iget-object v1, p0, LLN1;->m:LLQ;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v1}, LLQ;->s0(LJQ;)V

    :cond_0
    iput-object v0, p0, LLN1;->m:LLQ;

    invoke-virtual {p0}, LLN1;->u0()V

    iget-object v2, p0, LLN1;->l:LcO1;

    if-eqz v2, :cond_2

    iget-object v8, p0, LLN1;->c:LdO1;

    iget-object v7, p0, LLN1;->d:LFg1;

    iget-boolean v0, p0, LLN1;->j:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LLN1;->o:Ls9;

    :goto_0
    move-object v3, v0

    goto :goto_1

    :cond_1
    iget-object v0, p0, LLN1;->k:Ls9;

    goto :goto_0

    :goto_1
    iget-boolean v9, p0, LLN1;->e:Z

    iget-boolean v10, p0, LLN1;->p:Z

    iget-object v5, p0, LLN1;->g:La90;

    iget-object v6, p0, LLN1;->h:Ls31;

    iget-object v4, p0, LLN1;->i:LJq;

    invoke-virtual/range {v2 .. v10}, LcO1;->M0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V

    :cond_2
    return-void
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onAttach()V
    .locals 10

    invoke-virtual {p0}, LLN1;->v0()Z

    move-result v0

    iput-boolean v0, p0, LLN1;->p:Z

    invoke-virtual {p0}, LLN1;->u0()V

    iget-object v0, p0, LLN1;->l:LcO1;

    if-nez v0, :cond_1

    new-instance v1, LcO1;

    iget-object v7, p0, LLN1;->c:LdO1;

    iget-boolean v0, p0, LLN1;->j:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LLN1;->o:Ls9;

    :goto_0
    move-object v2, v0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LLN1;->k:Ls9;

    goto :goto_0

    :goto_1
    iget-object v4, p0, LLN1;->g:La90;

    iget-object v6, p0, LLN1;->d:LFg1;

    iget-boolean v8, p0, LLN1;->e:Z

    iget-boolean v9, p0, LLN1;->p:Z

    iget-object v5, p0, LLN1;->h:Ls31;

    iget-object v3, p0, LLN1;->i:LJq;

    invoke-direct/range {v1 .. v9}, LcO1;-><init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V

    invoke-virtual {p0, v1}, LLQ;->r0(LJQ;)V

    iput-object v1, p0, LLN1;->l:LcO1;

    :cond_1
    return-void
.end method

.method public final onDetach()V
    .locals 1

    iget-object v0, p0, LLN1;->m:LLQ;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, LLQ;->s0(LJQ;)V

    :cond_0
    return-void
.end method

.method public final onLayoutDirectionChange()V
    .locals 12

    invoke-virtual {p0}, LLN1;->v0()Z

    move-result v0

    iget-boolean v1, p0, LLN1;->p:Z

    if-eq v1, v0, :cond_1

    iput-boolean v0, p0, LLN1;->p:Z

    iget-object v8, p0, LLN1;->c:LdO1;

    iget-object v7, p0, LLN1;->d:LFg1;

    iget-boolean v9, p0, LLN1;->j:Z

    if-eqz v9, :cond_0

    iget-object v0, p0, LLN1;->o:Ls9;

    :goto_0
    move-object v3, v0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LLN1;->k:Ls9;

    goto :goto_0

    :goto_1
    iget-boolean v10, p0, LLN1;->e:Z

    iget-boolean v11, p0, LLN1;->f:Z

    iget-object v5, p0, LLN1;->g:La90;

    iget-object v6, p0, LLN1;->h:Ls31;

    iget-object v4, p0, LLN1;->i:LJq;

    move-object v2, p0

    invoke-virtual/range {v2 .. v11}, LLN1;->w0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V

    :cond_1
    return-void
.end method

.method public final u0()V
    .locals 2

    iget-object v0, p0, LLN1;->m:LLQ;

    if-nez v0, :cond_2

    iget-boolean v0, p0, LLN1;->j:Z

    if-eqz v0, :cond_0

    new-instance v0, LKN1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    :cond_0
    iget-boolean v0, p0, LLN1;->j:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LLN1;->o:Ls9;

    goto :goto_0

    :cond_1
    iget-object v0, p0, LLN1;->k:Ls9;

    :goto_0
    if-eqz v0, :cond_3

    iget-object v0, v0, Ls9;->i:LLQ;

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, p0, LLN1;->m:LLQ;

    return-void

    :cond_2
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    :cond_3
    return-void
.end method

.method public final v0()Z
    .locals 5

    sget-object v0, LbJ0;->a:LbJ0;

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    :cond_0
    iget-object v1, p0, LLN1;->d:LFg1;

    iget-boolean v2, p0, LLN1;->f:Z

    xor-int/lit8 v3, v2, 0x1

    sget-object v4, LbJ0;->b:LbJ0;

    if-ne v0, v4, :cond_1

    sget-object v0, LFg1;->a:LFg1;

    if-eq v1, v0, :cond_1

    return v2

    :cond_1
    return v3
.end method

.method public final w0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V
    .locals 9

    move/from16 v0, p7

    iput-object p6, p0, LLN1;->c:LdO1;

    iput-object p5, p0, LLN1;->d:LFg1;

    iget-boolean v1, p0, LLN1;->j:Z

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v1, v0, :cond_0

    iput-boolean v0, p0, LLN1;->j:Z

    move v1, v2

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    iget-object v4, p0, LLN1;->k:Ls9;

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    iput-object p1, p0, LLN1;->k:Ls9;

    goto :goto_1

    :cond_1
    move v2, v3

    :goto_1
    if-nez v1, :cond_3

    if-eqz v2, :cond_2

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    :goto_2
    move/from16 v7, p8

    goto :goto_4

    :cond_3
    :goto_3
    iget-object p1, p0, LLN1;->m:LLQ;

    if-eqz p1, :cond_4

    invoke-virtual {p0, p1}, LLQ;->s0(LJQ;)V

    :cond_4
    const/4 p1, 0x0

    iput-object p1, p0, LLN1;->m:LLQ;

    invoke-virtual {p0}, LLN1;->u0()V

    goto :goto_2

    :goto_4
    iput-boolean v7, p0, LLN1;->e:Z

    move/from16 p1, p9

    iput-boolean p1, p0, LLN1;->f:Z

    iput-object p3, p0, LLN1;->g:La90;

    iput-object p4, p0, LLN1;->h:Ls31;

    iput-object p2, p0, LLN1;->i:LJq;

    invoke-virtual {p0}, LLN1;->v0()Z

    move-result v8

    iput-boolean v8, p0, LLN1;->p:Z

    iget-object v0, p0, LLN1;->l:LcO1;

    if-eqz v0, :cond_6

    iget-boolean p1, p0, LLN1;->j:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, LLN1;->o:Ls9;

    :goto_5
    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    goto :goto_6

    :cond_5
    iget-object p1, p0, LLN1;->k:Ls9;

    goto :goto_5

    :goto_6
    invoke-virtual/range {v0 .. v8}, LcO1;->M0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V

    :cond_6
    return-void
.end method
