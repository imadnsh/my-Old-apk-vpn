.class public LOp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep2;
.implements Lu70;
.implements Ls71;
.implements LHZ0;


# instance fields
.field public final synthetic a:I

.field public b:Z

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, LOp;->a:I

    packed-switch p1, :pswitch_data_0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 10
    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, LOp;->b:Z

    return-void

    .line 12
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    return-void

    .line 14
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance p1, Landroid/os/Handler;

    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    new-instance v1, LNm;

    const/4 v2, 0x1

    .line 17
    invoke-direct {v1, v2}, LNm;-><init>(I)V

    .line 18
    invoke-direct {p1, v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LZ81;Z)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LOp;->a:I

    .line 19
    invoke-direct {p0, p1, v0}, LOp;-><init>(Ljava/lang/Object;I)V

    .line 20
    iput-boolean p2, p0, LOp;->b:Z

    return-void
.end method

.method public constructor <init>(Ldm;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LOp;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LOp;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LOp;->a:I

    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 2
    iput p3, p0, LOp;->a:I

    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    iput-boolean p2, p0, LOp;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Z)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LOp;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-boolean p2, p0, LOp;->b:Z

    .line 7
    iput-object p1, p0, LOp;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public F(IJJ)J
    .locals 0

    iget-boolean p1, p0, LOp;->b:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, LOp;->c:Ljava/lang/Object;

    check-cast p1, LlO1;

    iget-object p2, p1, LlO1;->a:LdO1;

    invoke-interface {p2}, LdO1;->a()Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p1, LlO1;->a:LdO1;

    invoke-virtual {p1, p4, p5}, LlO1;->g(J)F

    move-result p3

    invoke-virtual {p1, p3}, LlO1;->d(F)F

    move-result p3

    invoke-interface {p2, p3}, LdO1;->e(F)F

    move-result p2

    invoke-virtual {p1, p2}, LlO1;->d(F)F

    move-result p2

    invoke-virtual {p1, p2}, LlO1;->h(F)J

    move-result-wide p1

    return-wide p1

    :cond_1
    :goto_0
    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public P(JJLyF;)Ljava/lang/Object;
    .locals 4

    instance-of p1, p5, LSN1;

    if-eqz p1, :cond_0

    move-object p1, p5

    check-cast p1, LSN1;

    iget p2, p1, LSN1;->i:I

    const/high16 v0, -0x80000000

    and-int v1, p2, v0

    if-eqz v1, :cond_0

    sub-int/2addr p2, v0

    iput p2, p1, LSN1;->i:I

    goto :goto_0

    :cond_0
    new-instance p1, LSN1;

    check-cast p5, LAF;

    invoke-direct {p1, p0, p5}, LSN1;-><init>(LOp;LAF;)V

    :goto_0
    iget-object p2, p1, LSN1;->g:Ljava/lang/Object;

    sget-object p5, LTG;->a:LTG;

    iget v0, p1, LSN1;->i:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    iget-wide p3, p1, LSN1;->f:J

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p2, p0, LOp;->b:Z

    const-wide/16 v2, 0x0

    if-eqz p2, :cond_5

    iget-object p2, p0, LOp;->c:Ljava/lang/Object;

    check-cast p2, LlO1;

    iget-boolean v0, p2, LlO1;->i:Z

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    iput-wide p3, p1, LSN1;->f:J

    iput v1, p1, LSN1;->i:I

    invoke-virtual {p2, p3, p4, p1}, LlO1;->a(JLAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, p5, :cond_4

    return-object p5

    :cond_4
    :goto_1
    check-cast p2, Ltm2;

    iget-wide v2, p2, Ltm2;->a:J

    :goto_2
    invoke-static {p3, p4, v2, v3}, Ltm2;->d(JJ)J

    move-result-wide v2

    :cond_5
    new-instance p1, Ltm2;

    invoke-direct {p1, v2, v3}, Ltm2;-><init>(J)V

    return-object p1
.end method

.method public a()Ljava/util/HashMap;
    .locals 2

    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LOp;->b:Z

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Underlying map has already been built"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b()Z
    .locals 1

    iget-boolean v0, p0, LOp;->b:Z

    return v0
.end method

.method public c(LpZ0;Z)V
    .locals 2

    iget-object p2, p0, LOp;->c:Ljava/lang/Object;

    check-cast p2, Lsc2;

    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LOp;->b:Z

    iget-object v0, p2, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->a:Landroidx/appcompat/widget/ActionMenuView;

    if-eqz v0, :cond_1

    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->t:LK3;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LK3;->l()Z

    iget-object v0, v0, LK3;->u:LF3;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LCZ0;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, v0, LCZ0;->j:LAZ0;

    invoke-interface {v0}, LUT1;->dismiss()V

    :cond_1
    iget-object p2, p2, Lsc2;->x:Landroid/view/Window$Callback;

    const/16 v0, 0x6c

    invoke-interface {p2, v0, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LOp;->b:Z

    return-void
.end method

.method public d(Ljava/io/File;)V
    .locals 2

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, LRN;

    iget-object v1, v0, LRN;->a:Ljava/io/File;

    invoke-virtual {v1, p1}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-boolean v1, p0, LOp;->b:Z

    if-nez v1, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    :cond_0
    iget-boolean v1, p0, LOp;->b:Z

    if-eqz v1, :cond_1

    iget-object v0, v0, LRN;->c:Ljava/io/File;

    invoke-virtual {p1, v0}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    iput-boolean p1, p0, LOp;->b:Z

    :cond_1
    return-void
.end method

.method public e()[B
    .locals 4

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    array-length v3, v3

    add-int/2addr v2, v3

    goto :goto_0

    :cond_0
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LOp;->b:Z

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    const-string v1, "array(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public f(Ljava/io/File;)V
    .locals 7

    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, LRN;

    invoke-static {v0, p1}, LRN;->h(LRN;Ljava/io/File;)Lgz2;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, v1, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const-string v2, ".tmp"

    if-ne v1, v2, :cond_1

    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    move-result-wide v1

    iget-object v0, v0, LRN;->e:LX81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sget-wide v5, LRN;->f:J

    sub-long/2addr v3, v5

    cmp-long v0, v1, v3

    if-lez v0, :cond_3

    return-void

    :cond_1
    const-string p1, ".cnt"

    if-ne v1, p1, :cond_2

    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, LGa2;->o(Z)V

    return-void

    :cond_3
    :goto_1
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    return-void
.end method

.method public g()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LOp;->b:Z

    return-void
.end method

.method public h(Ljava/io/File;)V
    .locals 1

    iget-boolean v0, p0, LOp;->b:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, LRN;

    iget-object v0, v0, LRN;->c:Ljava/io/File;

    invoke-virtual {p1, v0}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LOp;->b:Z

    :cond_0
    return-void
.end method

.method public i(Landroid/view/View;LQt2;Lfp2;)LQt2;
    .locals 12

    iget-object v0, p2, LQt2;->a:LMt2;

    const/16 v1, 0x207

    invoke-virtual {v0, v1}, LMt2;->g(I)LSw0;

    move-result-object v1

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, LMt2;->g(I)LSw0;

    move-result-object v0

    iget-object v2, p0, LOp;->c:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget v3, v1, LSw0;->b:I

    iget v4, v1, LSw0;->c:I

    iget v5, v1, LSw0;->a:I

    iput v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x:I

    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    move-result v3

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-ne v3, v7, :cond_0

    move v3, v7

    goto :goto_0

    :cond_0
    move v3, v6

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v8

    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v9

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v10

    iget-boolean v11, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->p:Z

    if-eqz v11, :cond_1

    invoke-virtual {p2}, LQt2;->a()I

    move-result v8

    iput v8, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->w:I

    iget v11, p3, Lfp2;->d:I

    add-int/2addr v8, v11

    :cond_1
    iget-boolean v11, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q:Z

    if-eqz v11, :cond_3

    if-eqz v3, :cond_2

    iget v9, p3, Lfp2;->c:I

    goto :goto_1

    :cond_2
    iget v9, p3, Lfp2;->a:I

    :goto_1
    add-int/2addr v9, v5

    :cond_3
    iget-boolean v11, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->r:Z

    if-eqz v11, :cond_5

    if-eqz v3, :cond_4

    iget p3, p3, Lfp2;->a:I

    goto :goto_2

    :cond_4
    iget p3, p3, Lfp2;->c:I

    :goto_2
    add-int v10, p3, v4

    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p3

    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-boolean v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->t:Z

    if-eqz v3, :cond_6

    iget v3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-eq v3, v5, :cond_6

    iput v5, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    move v6, v7

    :cond_6
    iget-boolean v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->u:Z

    if-eqz v3, :cond_7

    iget v3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v3, v4, :cond_7

    iput v4, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move v6, v7

    :cond_7
    iget-boolean v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->v:Z

    if-eqz v3, :cond_8

    iget v3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v1, v1, LSw0;->b:I

    if-eq v3, v1, :cond_8

    iput v1, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    goto :goto_3

    :cond_8
    move v7, v6

    :goto_3
    if-eqz v7, :cond_9

    invoke-virtual {p1, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_9
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    move-result p3

    invoke-virtual {p1, v9, p3, v10, v8}, Landroid/view/View;->setPadding(IIII)V

    iget-boolean p1, p0, LOp;->b:Z

    if-eqz p1, :cond_a

    iget p3, v0, LSw0;->d:I

    iput p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n:I

    :cond_a
    iget-boolean p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->p:Z

    if-nez p3, :cond_c

    if-eqz p1, :cond_b

    goto :goto_4

    :cond_b
    return-object p2

    :cond_c
    :goto_4
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q()V

    return-object p2
.end method

.method public j(ILjava/lang/CharSequence;)Z
    .locals 6

    if-eqz p2, :cond_6

    if-ltz p1, :cond_6

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v0

    sub-int/2addr v0, p1

    if-ltz v0, :cond_6

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, LZ81;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LOp;->b()Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    const/4 v1, 0x2

    move v2, v0

    move v3, v1

    :goto_0
    const/4 v4, 0x1

    if-ge v2, p1, :cond_3

    if-ne v3, v1, :cond_3

    invoke-interface {p2, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v3}, Ljava/lang/Character;->getDirectionality(C)B

    move-result v3

    sget-object v5, LA72;->a:LOp;

    if-eqz v3, :cond_2

    if-eq v3, v4, :cond_1

    if-eq v3, v1, :cond_1

    packed-switch v3, :pswitch_data_0

    move v3, v1

    goto :goto_1

    :cond_1
    :pswitch_0
    move v3, v0

    goto :goto_1

    :cond_2
    :pswitch_1
    move v3, v4

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    if-eqz v3, :cond_5

    if-eq v3, v4, :cond_4

    invoke-virtual {p0}, LOp;->b()Z

    move-result p1

    return p1

    :cond_4
    return v0

    :cond_5
    return v4

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public k()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, LOp;->b:Z

    return-void
.end method

.method public l()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, LOp;->b:Z

    return-void
.end method

.method public m(B)V
    .locals 3

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    int-to-long v1, p1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public n(C)V
    .locals 4

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    const/4 v1, 0x1

    iget v2, v0, Ldm;->b:I

    invoke-virtual {v0, v2, v1}, Ldm;->v(II)V

    iget-object v1, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v1, [C

    iget v2, v0, Ldm;->b:I

    add-int/lit8 v3, v2, 0x1

    iput v3, v0, Ldm;->b:I

    aput-char p1, v1, v2

    return-void
.end method

.method public o(I)V
    .locals 3

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    int-to-long v1, p1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public p(J)V
    .locals 1

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public q(Ljava/lang/String;)V
    .locals 1

    const-string v0, "v"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public r(S)V
    .locals 3

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    int-to-long v1, p1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ldm;->L(Ljava/lang/String;)V

    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 11

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x2

    add-int/2addr v1, v2

    iget v3, v0, Ldm;->b:I

    invoke-virtual {v0, v3, v1}, Ldm;->v(II)V

    iget-object v1, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v1, [C

    iget v3, v0, Ldm;->b:I

    add-int/lit8 v4, v3, 0x1

    const/16 v5, 0x22

    aput-char v5, v1, v3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v6, 0x0

    invoke-virtual {p1, v6, v3, v1, v4}, Ljava/lang/String;->getChars(II[CI)V

    add-int/2addr v3, v4

    move v7, v4

    :goto_0
    if-ge v7, v3, :cond_5

    aget-char v8, v1, v7

    sget-object v9, Lt12;->b:[B

    array-length v10, v9

    if-ge v8, v10, :cond_4

    aget-byte v8, v9, v8

    if-eqz v8, :cond_4

    sub-int v1, v7, v4

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    :goto_1
    const/4 v4, 0x1

    if-ge v1, v3, :cond_3

    invoke-virtual {v0, v7, v2}, Ldm;->v(II)V

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v8

    sget-object v9, Lt12;->b:[B

    array-length v10, v9

    if-ge v8, v10, :cond_2

    aget-byte v9, v9, v8

    if-nez v9, :cond_0

    iget-object v4, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v4, [C

    add-int/lit8 v9, v7, 0x1

    int-to-char v8, v8

    aput-char v8, v4, v7

    :goto_2
    move v7, v9

    goto :goto_3

    :cond_0
    if-ne v9, v4, :cond_1

    sget-object v4, Lt12;->a:[Ljava/lang/String;

    aget-object v4, v4, v8

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v8

    invoke-virtual {v0, v7, v8}, Ldm;->v(II)V

    iget-object v8, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v8, [C

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v9

    invoke-virtual {v4, v6, v9, v8, v7}, Ljava/lang/String;->getChars(II[CI)V

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    add-int/2addr v4, v7

    iput v4, v0, Ldm;->b:I

    move v7, v4

    goto :goto_3

    :cond_1
    iget-object v4, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v4, [C

    const/16 v8, 0x5c

    aput-char v8, v4, v7

    add-int/lit8 v8, v7, 0x1

    int-to-char v9, v9

    aput-char v9, v4, v8

    add-int/lit8 v7, v7, 0x2

    iput v7, v0, Ldm;->b:I

    goto :goto_3

    :cond_2
    iget-object v4, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v4, [C

    add-int/lit8 v9, v7, 0x1

    int-to-char v8, v8

    aput-char v8, v4, v7

    goto :goto_2

    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v7, v4}, Ldm;->v(II)V

    iget-object p1, v0, Ldm;->c:Ljava/lang/Object;

    check-cast p1, [C

    add-int/lit8 v1, v7, 0x1

    aput-char v5, p1, v7

    iput v1, v0, Ldm;->b:I

    return-void

    :cond_4
    add-int/lit8 v7, v7, 0x1

    goto/16 :goto_0

    :cond_5
    add-int/lit8 p1, v3, 0x1

    aput-char v5, v1, v3

    iput p1, v0, Ldm;->b:I

    return-void
.end method

.method public t(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 1

    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Underlying map has already been built"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LOp;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_0

    const-string v0, "FALL_THROUGH"

    goto :goto_0

    :cond_0
    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public declared-synchronized u(LJH1;Z)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LOp;->b:Z

    const/4 v1, 0x1

    if-nez v0, :cond_1

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, LOp;->b:Z

    invoke-interface {p1}, LJH1;->recycle()V

    const/4 p1, 0x0

    iput-boolean p1, p0, LOp;->b:Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    iget-object p2, p0, LOp;->c:Ljava/lang/Object;

    check-cast p2, Landroid/os/Handler;

    invoke-virtual {p2, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-void

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public w()V
    .locals 0

    return-void
.end method

.method public x(LpZ0;)Z
    .locals 2

    iget-object v0, p0, LOp;->c:Ljava/lang/Object;

    check-cast v0, Lsc2;

    iget-object v0, v0, Lsc2;->x:Landroid/view/Window$Callback;

    const/16 v1, 0x6c

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public y()V
    .locals 0

    return-void
.end method
