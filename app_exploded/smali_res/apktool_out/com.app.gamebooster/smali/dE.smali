.class public final LdE;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public final b:LgE;

.field public final c:LfE;

.field public final d:LeE;

.field public final e:LhE;

.field public f:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 9

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LgE;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput v1, v0, LgE;->a:I

    iput v1, v0, LgE;->b:I

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, v0, LgE;->c:F

    const/high16 v3, 0x7fc00000    # Float.NaN

    iput v3, v0, LgE;->d:F

    iput-object v0, p0, LdE;->b:LgE;

    new-instance v0, LfE;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v4, -0x1

    iput v4, v0, LfE;->a:I

    iput v1, v0, LfE;->b:I

    iput v4, v0, LfE;->c:I

    iput v3, v0, LfE;->d:F

    iput v3, v0, LfE;->e:F

    iput v3, v0, LfE;->f:F

    iput v4, v0, LfE;->g:I

    const/4 v5, 0x0

    iput-object v5, v0, LfE;->h:Ljava/lang/String;

    iput v4, v0, LfE;->i:I

    iput-object v0, p0, LdE;->c:LfE;

    new-instance v0, LeE;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, v0, LeE;->a:Z

    iput v4, v0, LeE;->d:I

    iput v4, v0, LeE;->e:I

    const/high16 v6, -0x40800000    # -1.0f

    iput v6, v0, LeE;->f:F

    const/4 v7, 0x1

    iput-boolean v7, v0, LeE;->g:Z

    iput v4, v0, LeE;->h:I

    iput v4, v0, LeE;->i:I

    iput v4, v0, LeE;->j:I

    iput v4, v0, LeE;->k:I

    iput v4, v0, LeE;->l:I

    iput v4, v0, LeE;->m:I

    iput v4, v0, LeE;->n:I

    iput v4, v0, LeE;->o:I

    iput v4, v0, LeE;->p:I

    iput v4, v0, LeE;->q:I

    iput v4, v0, LeE;->r:I

    iput v4, v0, LeE;->s:I

    iput v4, v0, LeE;->t:I

    iput v4, v0, LeE;->u:I

    iput v4, v0, LeE;->v:I

    const/high16 v8, 0x3f000000    # 0.5f

    iput v8, v0, LeE;->w:F

    iput v8, v0, LeE;->x:F

    iput-object v5, v0, LeE;->y:Ljava/lang/String;

    iput v4, v0, LeE;->z:I

    iput v1, v0, LeE;->A:I

    const/4 v5, 0x0

    iput v5, v0, LeE;->B:F

    iput v4, v0, LeE;->C:I

    iput v4, v0, LeE;->D:I

    iput v4, v0, LeE;->E:I

    iput v1, v0, LeE;->F:I

    iput v1, v0, LeE;->G:I

    iput v1, v0, LeE;->H:I

    iput v1, v0, LeE;->I:I

    iput v1, v0, LeE;->J:I

    iput v1, v0, LeE;->K:I

    iput v1, v0, LeE;->L:I

    const/high16 v8, -0x80000000

    iput v8, v0, LeE;->M:I

    iput v8, v0, LeE;->N:I

    iput v8, v0, LeE;->O:I

    iput v8, v0, LeE;->P:I

    iput v8, v0, LeE;->Q:I

    iput v8, v0, LeE;->R:I

    iput v8, v0, LeE;->S:I

    iput v6, v0, LeE;->T:F

    iput v6, v0, LeE;->U:F

    iput v1, v0, LeE;->V:I

    iput v1, v0, LeE;->W:I

    iput v1, v0, LeE;->X:I

    iput v1, v0, LeE;->Y:I

    iput v1, v0, LeE;->Z:I

    iput v1, v0, LeE;->a0:I

    iput v1, v0, LeE;->b0:I

    iput v1, v0, LeE;->c0:I

    iput v2, v0, LeE;->d0:F

    iput v2, v0, LeE;->e0:F

    iput v4, v0, LeE;->f0:I

    iput v1, v0, LeE;->g0:I

    iput v4, v0, LeE;->h0:I

    iput-boolean v1, v0, LeE;->l0:Z

    iput-boolean v1, v0, LeE;->m0:Z

    iput-boolean v7, v0, LeE;->n0:Z

    iput v1, v0, LeE;->o0:I

    iput-object v0, p0, LdE;->d:LeE;

    new-instance v0, LhE;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput v5, v0, LhE;->a:F

    iput v5, v0, LhE;->b:F

    iput v5, v0, LhE;->c:F

    iput v2, v0, LhE;->d:F

    iput v2, v0, LhE;->e:F

    iput v3, v0, LhE;->f:F

    iput v3, v0, LhE;->g:F

    iput v4, v0, LhE;->h:I

    iput v5, v0, LhE;->i:F

    iput v5, v0, LhE;->j:F

    iput v5, v0, LhE;->k:F

    iput-boolean v1, v0, LhE;->l:Z

    iput v5, v0, LhE;->m:F

    iput-object v0, p0, LdE;->e:LhE;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LdE;->f:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(LYD;)V
    .locals 2

    iget-object v0, p0, LdE;->d:LeE;

    iget v1, v0, LeE;->h:I

    iput v1, p1, LYD;->e:I

    iget v1, v0, LeE;->i:I

    iput v1, p1, LYD;->f:I

    iget v1, v0, LeE;->j:I

    iput v1, p1, LYD;->g:I

    iget v1, v0, LeE;->k:I

    iput v1, p1, LYD;->h:I

    iget v1, v0, LeE;->l:I

    iput v1, p1, LYD;->i:I

    iget v1, v0, LeE;->m:I

    iput v1, p1, LYD;->j:I

    iget v1, v0, LeE;->n:I

    iput v1, p1, LYD;->k:I

    iget v1, v0, LeE;->o:I

    iput v1, p1, LYD;->l:I

    iget v1, v0, LeE;->p:I

    iput v1, p1, LYD;->m:I

    iget v1, v0, LeE;->q:I

    iput v1, p1, LYD;->n:I

    iget v1, v0, LeE;->r:I

    iput v1, p1, LYD;->o:I

    iget v1, v0, LeE;->s:I

    iput v1, p1, LYD;->s:I

    iget v1, v0, LeE;->t:I

    iput v1, p1, LYD;->t:I

    iget v1, v0, LeE;->u:I

    iput v1, p1, LYD;->u:I

    iget v1, v0, LeE;->v:I

    iput v1, p1, LYD;->v:I

    iget v1, v0, LeE;->F:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v1, v0, LeE;->G:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget v1, v0, LeE;->H:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v1, v0, LeE;->I:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iget v1, v0, LeE;->R:I

    iput v1, p1, LYD;->A:I

    iget v1, v0, LeE;->Q:I

    iput v1, p1, LYD;->B:I

    iget v1, v0, LeE;->N:I

    iput v1, p1, LYD;->x:I

    iget v1, v0, LeE;->P:I

    iput v1, p1, LYD;->z:I

    iget v1, v0, LeE;->w:F

    iput v1, p1, LYD;->E:F

    iget v1, v0, LeE;->x:F

    iput v1, p1, LYD;->F:F

    iget v1, v0, LeE;->z:I

    iput v1, p1, LYD;->p:I

    iget v1, v0, LeE;->A:I

    iput v1, p1, LYD;->q:I

    iget v1, v0, LeE;->B:F

    iput v1, p1, LYD;->r:F

    iget-object v1, v0, LeE;->y:Ljava/lang/String;

    iput-object v1, p1, LYD;->G:Ljava/lang/String;

    iget v1, v0, LeE;->C:I

    iput v1, p1, LYD;->T:I

    iget v1, v0, LeE;->D:I

    iput v1, p1, LYD;->U:I

    iget v1, v0, LeE;->T:F

    iput v1, p1, LYD;->I:F

    iget v1, v0, LeE;->U:F

    iput v1, p1, LYD;->H:F

    iget v1, v0, LeE;->W:I

    iput v1, p1, LYD;->K:I

    iget v1, v0, LeE;->V:I

    iput v1, p1, LYD;->J:I

    iget-boolean v1, v0, LeE;->l0:Z

    iput-boolean v1, p1, LYD;->W:Z

    iget-boolean v1, v0, LeE;->m0:Z

    iput-boolean v1, p1, LYD;->X:Z

    iget v1, v0, LeE;->X:I

    iput v1, p1, LYD;->L:I

    iget v1, v0, LeE;->Y:I

    iput v1, p1, LYD;->M:I

    iget v1, v0, LeE;->Z:I

    iput v1, p1, LYD;->P:I

    iget v1, v0, LeE;->a0:I

    iput v1, p1, LYD;->Q:I

    iget v1, v0, LeE;->b0:I

    iput v1, p1, LYD;->N:I

    iget v1, v0, LeE;->c0:I

    iput v1, p1, LYD;->O:I

    iget v1, v0, LeE;->d0:F

    iput v1, p1, LYD;->R:F

    iget v1, v0, LeE;->e0:F

    iput v1, p1, LYD;->S:F

    iget v1, v0, LeE;->E:I

    iput v1, p1, LYD;->V:I

    iget v1, v0, LeE;->f:F

    iput v1, p1, LYD;->c:F

    iget v1, v0, LeE;->d:I

    iput v1, p1, LYD;->a:I

    iget v1, v0, LeE;->e:I

    iput v1, p1, LYD;->b:I

    iget v1, v0, LeE;->b:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    iget v1, v0, LeE;->c:I

    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iget-object v1, v0, LeE;->k0:Ljava/lang/String;

    if-eqz v1, :cond_0

    iput-object v1, p1, LYD;->Y:Ljava/lang/String;

    :cond_0
    iget v1, v0, LeE;->o0:I

    iput v1, p1, LYD;->Z:I

    iget v1, v0, LeE;->K:I

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    iget v0, v0, LeE;->J:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    invoke-virtual {p1}, LYD;->a()V

    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 5

    new-instance v0, LdE;

    invoke-direct {v0}, LdE;-><init>()V

    iget-object v1, v0, LdE;->d:LeE;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LdE;->d:LeE;

    iget-boolean v3, v2, LeE;->a:Z

    iput-boolean v3, v1, LeE;->a:Z

    iget v3, v2, LeE;->b:I

    iput v3, v1, LeE;->b:I

    iget v3, v2, LeE;->c:I

    iput v3, v1, LeE;->c:I

    iget v3, v2, LeE;->d:I

    iput v3, v1, LeE;->d:I

    iget v3, v2, LeE;->e:I

    iput v3, v1, LeE;->e:I

    iget v3, v2, LeE;->f:F

    iput v3, v1, LeE;->f:F

    iget-boolean v3, v2, LeE;->g:Z

    iput-boolean v3, v1, LeE;->g:Z

    iget v3, v2, LeE;->h:I

    iput v3, v1, LeE;->h:I

    iget v3, v2, LeE;->i:I

    iput v3, v1, LeE;->i:I

    iget v3, v2, LeE;->j:I

    iput v3, v1, LeE;->j:I

    iget v3, v2, LeE;->k:I

    iput v3, v1, LeE;->k:I

    iget v3, v2, LeE;->l:I

    iput v3, v1, LeE;->l:I

    iget v3, v2, LeE;->m:I

    iput v3, v1, LeE;->m:I

    iget v3, v2, LeE;->n:I

    iput v3, v1, LeE;->n:I

    iget v3, v2, LeE;->o:I

    iput v3, v1, LeE;->o:I

    iget v3, v2, LeE;->p:I

    iput v3, v1, LeE;->p:I

    iget v3, v2, LeE;->q:I

    iput v3, v1, LeE;->q:I

    iget v3, v2, LeE;->r:I

    iput v3, v1, LeE;->r:I

    iget v3, v2, LeE;->s:I

    iput v3, v1, LeE;->s:I

    iget v3, v2, LeE;->t:I

    iput v3, v1, LeE;->t:I

    iget v3, v2, LeE;->u:I

    iput v3, v1, LeE;->u:I

    iget v3, v2, LeE;->v:I

    iput v3, v1, LeE;->v:I

    iget v3, v2, LeE;->w:F

    iput v3, v1, LeE;->w:F

    iget v3, v2, LeE;->x:F

    iput v3, v1, LeE;->x:F

    iget-object v3, v2, LeE;->y:Ljava/lang/String;

    iput-object v3, v1, LeE;->y:Ljava/lang/String;

    iget v3, v2, LeE;->z:I

    iput v3, v1, LeE;->z:I

    iget v3, v2, LeE;->A:I

    iput v3, v1, LeE;->A:I

    iget v3, v2, LeE;->B:F

    iput v3, v1, LeE;->B:F

    iget v3, v2, LeE;->C:I

    iput v3, v1, LeE;->C:I

    iget v3, v2, LeE;->D:I

    iput v3, v1, LeE;->D:I

    iget v3, v2, LeE;->E:I

    iput v3, v1, LeE;->E:I

    iget v3, v2, LeE;->F:I

    iput v3, v1, LeE;->F:I

    iget v3, v2, LeE;->G:I

    iput v3, v1, LeE;->G:I

    iget v3, v2, LeE;->H:I

    iput v3, v1, LeE;->H:I

    iget v3, v2, LeE;->I:I

    iput v3, v1, LeE;->I:I

    iget v3, v2, LeE;->J:I

    iput v3, v1, LeE;->J:I

    iget v3, v2, LeE;->K:I

    iput v3, v1, LeE;->K:I

    iget v3, v2, LeE;->L:I

    iput v3, v1, LeE;->L:I

    iget v3, v2, LeE;->M:I

    iput v3, v1, LeE;->M:I

    iget v3, v2, LeE;->N:I

    iput v3, v1, LeE;->N:I

    iget v3, v2, LeE;->O:I

    iput v3, v1, LeE;->O:I

    iget v3, v2, LeE;->P:I

    iput v3, v1, LeE;->P:I

    iget v3, v2, LeE;->Q:I

    iput v3, v1, LeE;->Q:I

    iget v3, v2, LeE;->R:I

    iput v3, v1, LeE;->R:I

    iget v3, v2, LeE;->S:I

    iput v3, v1, LeE;->S:I

    iget v3, v2, LeE;->T:F

    iput v3, v1, LeE;->T:F

    iget v3, v2, LeE;->U:F

    iput v3, v1, LeE;->U:F

    iget v3, v2, LeE;->V:I

    iput v3, v1, LeE;->V:I

    iget v3, v2, LeE;->W:I

    iput v3, v1, LeE;->W:I

    iget v3, v2, LeE;->X:I

    iput v3, v1, LeE;->X:I

    iget v3, v2, LeE;->Y:I

    iput v3, v1, LeE;->Y:I

    iget v3, v2, LeE;->Z:I

    iput v3, v1, LeE;->Z:I

    iget v3, v2, LeE;->a0:I

    iput v3, v1, LeE;->a0:I

    iget v3, v2, LeE;->b0:I

    iput v3, v1, LeE;->b0:I

    iget v3, v2, LeE;->c0:I

    iput v3, v1, LeE;->c0:I

    iget v3, v2, LeE;->d0:F

    iput v3, v1, LeE;->d0:F

    iget v3, v2, LeE;->e0:F

    iput v3, v1, LeE;->e0:F

    iget v3, v2, LeE;->f0:I

    iput v3, v1, LeE;->f0:I

    iget v3, v2, LeE;->g0:I

    iput v3, v1, LeE;->g0:I

    iget v3, v2, LeE;->h0:I

    iput v3, v1, LeE;->h0:I

    iget-object v3, v2, LeE;->k0:Ljava/lang/String;

    iput-object v3, v1, LeE;->k0:Ljava/lang/String;

    iget-object v3, v2, LeE;->i0:[I

    if-eqz v3, :cond_0

    iget-object v4, v2, LeE;->j0:Ljava/lang/String;

    if-nez v4, :cond_0

    array-length v4, v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    iput-object v3, v1, LeE;->i0:[I

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    iput-object v3, v1, LeE;->i0:[I

    :goto_0
    iget-object v3, v2, LeE;->j0:Ljava/lang/String;

    iput-object v3, v1, LeE;->j0:Ljava/lang/String;

    iget-boolean v3, v2, LeE;->l0:Z

    iput-boolean v3, v1, LeE;->l0:Z

    iget-boolean v3, v2, LeE;->m0:Z

    iput-boolean v3, v1, LeE;->m0:Z

    iget-boolean v3, v2, LeE;->n0:Z

    iput-boolean v3, v1, LeE;->n0:Z

    iget v2, v2, LeE;->o0:I

    iput v2, v1, LeE;->o0:I

    iget-object v1, v0, LdE;->c:LfE;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LdE;->c:LfE;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, LfE;->a:I

    iput v3, v1, LfE;->a:I

    iget v3, v2, LfE;->c:I

    iput v3, v1, LfE;->c:I

    iget v3, v2, LfE;->e:F

    iput v3, v1, LfE;->e:F

    iget v2, v2, LfE;->d:F

    iput v2, v1, LfE;->d:F

    iget-object v1, p0, LdE;->b:LgE;

    iget v2, v1, LgE;->a:I

    iget-object v3, v0, LdE;->b:LgE;

    iput v2, v3, LgE;->a:I

    iget v2, v1, LgE;->c:F

    iput v2, v3, LgE;->c:F

    iget v2, v1, LgE;->d:F

    iput v2, v3, LgE;->d:F

    iget v1, v1, LgE;->b:I

    iput v1, v3, LgE;->b:I

    iget-object v1, v0, LdE;->e:LhE;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p0, LdE;->e:LhE;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v3, v2, LhE;->a:F

    iput v3, v1, LhE;->a:F

    iget v3, v2, LhE;->b:F

    iput v3, v1, LhE;->b:F

    iget v3, v2, LhE;->c:F

    iput v3, v1, LhE;->c:F

    iget v3, v2, LhE;->d:F

    iput v3, v1, LhE;->d:F

    iget v3, v2, LhE;->e:F

    iput v3, v1, LhE;->e:F

    iget v3, v2, LhE;->f:F

    iput v3, v1, LhE;->f:F

    iget v3, v2, LhE;->g:F

    iput v3, v1, LhE;->g:F

    iget v3, v2, LhE;->h:I

    iput v3, v1, LhE;->h:I

    iget v3, v2, LhE;->i:F

    iput v3, v1, LhE;->i:F

    iget v3, v2, LhE;->j:F

    iput v3, v1, LhE;->j:F

    iget v3, v2, LhE;->k:F

    iput v3, v1, LhE;->k:F

    iget-boolean v3, v2, LhE;->l:Z

    iput-boolean v3, v1, LhE;->l:Z

    iget v2, v2, LhE;->m:F

    iput v2, v1, LhE;->m:F

    iget v1, p0, LdE;->a:I

    iput v1, v0, LdE;->a:I

    return-object v0
.end method
