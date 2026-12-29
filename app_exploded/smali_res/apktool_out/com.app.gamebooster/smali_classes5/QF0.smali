.class public abstract LQF0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lds0;

.field public static final c:LpV;

.field public static final d:LiE1;

.field public static final e:Lx80;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lds0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lds0;-><init>(Z)V

    sput-object v0, LQF0;->b:Lds0;

    new-instance v0, LpV;

    const-string v1, "NO_OWNER"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQF0;->c:LpV;

    new-instance v0, LiE1;

    const/4 v1, 0x0

    const/high16 v2, 0x41200000    # 10.0f

    invoke-direct {v0, v1, v1, v2, v2}, LiE1;-><init>(FFFF)V

    sput-object v0, LQF0;->d:LiE1;

    new-instance v0, Lx80;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LQF0;->e:Lx80;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LQF0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final A(LQP1;)Z
    .locals 5

    iget-object v0, p0, LQP1;->d:LKP1;

    sget-object v1, LUP1;->J:LXP1;

    iget-object v0, v0, LKP1;->a:LO31;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    :cond_0
    check-cast v0, Lkc2;

    iget-object p0, p0, LQP1;->d:LKP1;

    iget-object p0, p0, LKP1;->a:LO31;

    sget-object v2, LUP1;->y:LXP1;

    invoke-virtual {p0, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1

    move-object v2, v1

    :cond_1
    check-cast v2, LqJ1;

    const/4 v3, 0x1

    if-eqz v0, :cond_2

    move v0, v3

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    sget-object v4, LUP1;->I:LXP1;

    invoke-virtual {p0, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, p0

    :goto_1
    check-cast v1, Ljava/lang/Boolean;

    if-eqz v1, :cond_6

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    iget p0, v2, LqJ1;->a:I

    const/4 v1, 0x4

    if-ne p0, v1, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    return v3

    :cond_6
    :goto_3
    return v0
.end method

.method public static final B(LQP1;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 9

    iget-object v0, p0, LQP1;->d:LKP1;

    iget-object v1, p0, LQP1;->d:LKP1;

    sget-object v2, LUP1;->b:LXP1;

    iget-object v0, v0, LKP1;->a:LO31;

    invoke-virtual {v0, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v0, v2

    :cond_0
    iget-object v3, v1, LKP1;->a:LO31;

    sget-object v4, LUP1;->J:LXP1;

    invoke-virtual {v3, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_1

    move-object v4, v2

    :cond_1
    check-cast v4, Lkc2;

    sget-object v5, LUP1;->y:LXP1;

    invoke-virtual {v3, v5}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2

    move-object v5, v2

    :cond_2
    check-cast v5, LqJ1;

    const/4 v6, 0x1

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    const/4 v7, 0x2

    if-eqz v4, :cond_6

    if-eq v4, v6, :cond_4

    if-ne v4, v7, :cond_3

    if-nez v0, :cond_8

    const v0, 0x7f13012a

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    if-nez v5, :cond_5

    goto :goto_0

    :cond_5
    iget v4, v5, LqJ1;->a:I

    if-ne v4, v7, :cond_8

    if-nez v0, :cond_8

    const v0, 0x7f13026c

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_6
    if-nez v5, :cond_7

    goto :goto_0

    :cond_7
    iget v4, v5, LqJ1;->a:I

    if-ne v4, v7, :cond_8

    if-nez v0, :cond_8

    const v0, 0x7f13026e

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    :cond_8
    :goto_0
    sget-object v4, LUP1;->I:LXP1;

    invoke-virtual {v3, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_9

    move-object v4, v2

    :cond_9
    check-cast v4, Ljava/lang/Boolean;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v5, :cond_a

    goto :goto_1

    :cond_a
    iget v5, v5, LqJ1;->a:I

    const/4 v7, 0x4

    if-ne v5, v7, :cond_b

    goto :goto_2

    :cond_b
    :goto_1
    if-nez v0, :cond_d

    if-eqz v4, :cond_c

    const v0, 0x7f130260

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_c
    const v0, 0x7f1301fc

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    :cond_d
    :goto_2
    sget-object v4, LUP1;->c:LXP1;

    invoke-virtual {v3, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_e

    move-object v4, v2

    :cond_e
    check-cast v4, LIs1;

    if-eqz v4, :cond_15

    sget-object v5, LIs1;->d:LIs1;

    if-eq v4, v5, :cond_14

    if-nez v0, :cond_15

    iget-object v0, v4, LIs1;->b:Lbz;

    iget v5, v0, Lbz;->b:F

    iget v0, v0, Lbz;->a:F

    sub-float v7, v5, v0

    const/4 v8, 0x0

    cmpg-float v7, v7, v8

    if-nez v7, :cond_f

    move v4, v8

    goto :goto_3

    :cond_f
    iget v4, v4, LIs1;->a:F

    sub-float/2addr v4, v0

    sub-float/2addr v5, v0

    div-float/2addr v4, v5

    :goto_3
    cmpg-float v0, v4, v8

    if-gez v0, :cond_10

    move v4, v8

    :cond_10
    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v5, v4, v0

    if-lez v5, :cond_11

    move v4, v0

    :cond_11
    cmpg-float v5, v4, v8

    if-nez v5, :cond_12

    const/4 v0, 0x0

    goto :goto_4

    :cond_12
    cmpg-float v0, v4, v0

    const/16 v5, 0x64

    if-nez v0, :cond_13

    move v0, v5

    goto :goto_4

    :cond_13
    int-to-float v0, v5

    mul-float/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v0

    const/16 v4, 0x63

    invoke-static {v0, v6, v4}, Lfk0;->r(III)I

    move-result v0

    :goto_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v4, 0x7f130277

    invoke-virtual {p1, v4, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :cond_14
    if-nez v0, :cond_15

    const v0, 0x7f130129

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    :cond_15
    :goto_5
    sget-object v4, LUP1;->F:LXP1;

    invoke-virtual {v3, v4}, LO31;->c(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1d

    new-instance v0, LQP1;

    iget-object v3, p0, LQP1;->a:Lg11;

    iget-object p0, p0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v0, v3, v6, p0, v1}, LQP1;-><init>(Lg11;ZLandroidx/compose/ui/node/LayoutNode;LKP1;)V

    invoke-virtual {v0}, LQP1;->k()LKP1;

    move-result-object p0

    iget-object p0, p0, LKP1;->a:LO31;

    sget-object v0, LUP1;->a:LXP1;

    invoke-virtual {p0, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_16

    move-object v0, v2

    :cond_16
    check-cast v0, Ljava/util/Collection;

    if-eqz v0, :cond_17

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1c

    :cond_17
    sget-object v0, LUP1;->B:LXP1;

    invoke-virtual {p0, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_18

    move-object v0, v2

    :cond_18
    check-cast v0, Ljava/util/Collection;

    if-eqz v0, :cond_19

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1c

    :cond_19
    invoke-virtual {p0, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_1a

    move-object p0, v2

    :cond_1a
    check-cast p0, Ljava/lang/CharSequence;

    if-eqz p0, :cond_1b

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    if-nez p0, :cond_1c

    :cond_1b
    const p0, 0x7f130269

    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    :cond_1c
    move-object v0, v2

    :cond_1d
    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public static final C(LQP1;)Lwd;
    .locals 2

    iget-object v0, p0, LQP1;->d:LKP1;

    sget-object v1, LUP1;->a:LXP1;

    sget-object v1, LUP1;->F:LXP1;

    invoke-static {v0, v1}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lwd;

    iget-object p0, p0, LQP1;->d:LKP1;

    sget-object v1, LUP1;->B:LXP1;

    invoke-static {p0, v1}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    if-eqz p0, :cond_0

    invoke-static {p0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lwd;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-object p0

    :cond_1
    return-object v0
.end method

.method public static final D(Landroid/view/KeyEvent;)J
    .locals 2

    invoke-virtual {p0}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p0

    invoke-static {p0}, LK8;->i(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public static E(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1, p2}, LV2;->b(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final F(Landroid/view/KeyEvent;)I
    .locals 1

    invoke-virtual {p0}, Landroid/view/KeyEvent;->getAction()I

    move-result p0

    if-eqz p0, :cond_1

    const/4 v0, 0x1

    if-eq p0, v0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    return v0

    :cond_1
    const/4 p0, 0x2

    return p0
.end method

.method public static final G(LAQ1;[LAQ1;)I
    .locals 7

    const-string v0, "typeParams"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LAQ1;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-static {p1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    invoke-interface {p0}, LAQ1;->e()I

    move-result p1

    const/4 v1, 0x1

    move v2, v1

    :goto_0
    const/4 v3, 0x0

    if-lez p1, :cond_0

    move v4, v1

    goto :goto_1

    :cond_0
    move v4, v3

    :goto_1
    if-eqz v4, :cond_2

    invoke-interface {p0}, LAQ1;->e()I

    move-result v4

    add-int/lit8 v5, p1, -0x1

    sub-int/2addr v4, p1

    invoke-interface {p0, v4}, LAQ1;->h(I)LAQ1;

    move-result-object p1

    mul-int/lit8 v2, v2, 0x1f

    invoke-interface {p1}, LAQ1;->i()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :cond_1
    add-int/2addr v2, v3

    move p1, v5

    goto :goto_0

    :cond_2
    invoke-interface {p0}, LAQ1;->e()I

    move-result p1

    move v4, v1

    :goto_2
    if-lez p1, :cond_3

    move v5, v1

    goto :goto_3

    :cond_3
    move v5, v3

    :goto_3
    if-eqz v5, :cond_5

    invoke-interface {p0}, LAQ1;->e()I

    move-result v5

    add-int/lit8 v6, p1, -0x1

    sub-int/2addr v5, p1

    invoke-interface {p0, v5}, LAQ1;->h(I)LAQ1;

    move-result-object p1

    mul-int/lit8 v4, v4, 0x1f

    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, LQF0;->hashCode()I

    move-result p1

    goto :goto_4

    :cond_4
    move p1, v3

    :goto_4
    add-int/2addr v4, p1

    move p1, v6

    goto :goto_2

    :cond_5
    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v4

    return v0
.end method

.method public static final H(II)I
    .locals 0

    shr-int/2addr p0, p1

    and-int/lit8 p0, p0, 0x1f

    return p0
.end method

.method public static final I(Landroid/widget/RemoteViews;Lpe2;IILjava/lang/Integer;)I
    .locals 1

    const/4 v0, -0x1

    if-eq p2, v0, :cond_3

    if-eqz p4, :cond_0

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lpe2;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result p1

    :goto_0
    if-eq p1, v0, :cond_1

    const-string p4, "setInflatedId"

    invoke-virtual {p0, p2, p4, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    :cond_1
    if-eqz p3, :cond_2

    const-string p4, "setLayoutResource"

    invoke-virtual {p0, p2, p4, p3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    :cond_2
    const/4 p3, 0x0

    invoke-virtual {p0, p2, p3}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    return p1

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "viewStubId must not be View.NO_ID"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final J(LNT;)Z
    .locals 3

    instance-of v0, p0, LJT;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    sget-object v0, LKT;->a:LKT;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    sget-object v0, LLT;->a:LLT;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    sget-object v0, LMT;->a:LMT;

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/4 v2, 0x0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    if-nez p0, :cond_4

    goto :goto_2

    :cond_4
    move v1, v2

    :goto_2
    if-eqz v1, :cond_5

    return v2

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final K(LQP1;)Z
    .locals 3

    invoke-virtual {p0}, LQP1;->d()Lk91;

    move-result-object v0

    iget-object p0, p0, LQP1;->d:LKP1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lk91;->c1()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-nez v0, :cond_2

    sget-object v0, LUP1;->a:LXP1;

    sget-object v0, LUP1;->p:LXP1;

    iget-object v2, p0, LKP1;->a:LO31;

    invoke-virtual {v2, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, LUP1;->o:LXP1;

    iget-object p0, p0, LKP1;->a:LO31;

    invoke-virtual {p0, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    goto :goto_1

    :cond_1
    return v1

    :cond_2
    :goto_1
    const/4 p0, 0x1

    return p0
.end method

.method public static final L(LQP1;)Z
    .locals 14

    invoke-static {p0}, LQF0;->K(LQP1;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_4

    iget-object p0, p0, LQP1;->d:LKP1;

    iget-boolean v0, p0, LKP1;->c:Z

    if-nez v0, :cond_3

    iget-object p0, p0, LKP1;->a:LO31;

    iget-object v0, p0, LO31;->b:[Ljava/lang/Object;

    iget-object v2, p0, LO31;->c:[Ljava/lang/Object;

    iget-object p0, p0, LO31;->a:[J

    array-length v3, p0

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_4

    move v4, v1

    :goto_0
    aget-wide v5, p0, v4

    not-long v7, v5

    const/4 v9, 0x7

    shl-long/2addr v7, v9

    and-long/2addr v7, v5

    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v7, v9

    cmp-long v7, v7, v9

    if-eqz v7, :cond_2

    sub-int v7, v4, v3

    not-int v7, v7

    ushr-int/lit8 v7, v7, 0x1f

    const/16 v8, 0x8

    rsub-int/lit8 v7, v7, 0x8

    move v9, v1

    :goto_1
    if-ge v9, v7, :cond_1

    const-wide/16 v10, 0xff

    and-long/2addr v10, v5

    const-wide/16 v12, 0x80

    cmp-long v10, v10, v12

    if-gez v10, :cond_0

    shl-int/lit8 v10, v4, 0x3

    add-int/2addr v10, v9

    aget-object v11, v0, v10

    aget-object v10, v2, v10

    check-cast v11, LXP1;

    iget-boolean v10, v11, LXP1;->c:Z

    if-eqz v10, :cond_0

    goto :goto_2

    :cond_0
    shr-long/2addr v5, v8

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_1
    if-ne v7, v8, :cond_4

    :cond_2
    if-eq v4, v3, :cond_4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    const/4 p0, 0x1

    return p0

    :cond_4
    return v1
.end method

.method public static final M(FJ)J
    .locals 1

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p0, v0

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lzz;->d(J)F

    move-result v0

    mul-float/2addr v0, p0

    invoke-static {v0, p1, p2}, Lzz;->b(FJ)J

    move-result-wide p0

    return-wide p0

    :cond_1
    :goto_0
    return-wide p1
.end method

.method public static final N(II)I
    .locals 2

    const/16 v0, 0xff

    if-ne p1, v0, :cond_0

    return p0

    :cond_0
    const v0, 0xffffff

    if-nez p1, :cond_1

    and-int/2addr p0, v0

    return p0

    :cond_1
    shr-int/lit8 v1, p1, 0x7

    add-int/2addr p1, v1

    ushr-int/lit8 v1, p0, 0x18

    mul-int/2addr v1, p1

    shr-int/lit8 p1, v1, 0x8

    shl-int/lit8 p1, p1, 0x18

    and-int/2addr p0, v0

    or-int/2addr p0, p1

    return p0
.end method

.method public static final O(Lsn1;Ldv1;)Ljava/lang/Object;
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ldv1;->b()LEl2;

    move-result-object v0

    :cond_0
    check-cast v0, LEl2;

    invoke-interface {v0, p0}, LEl2;->a(Lsn1;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final P(JFLcR;)F
    .locals 4

    invoke-static {p0, p1}, LM92;->b(J)J

    move-result-wide v0

    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p3}, LcR;->d0()F

    move-result v0

    float-to-double v0, v0

    const-wide v2, 0x3ff0cccccccccccdL    # 1.05

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    invoke-interface {p3, p2}, LcR;->u(F)J

    move-result-wide v0

    invoke-static {p0, p1}, LM92;->c(J)F

    move-result p0

    invoke-static {v0, v1}, LM92;->c(J)F

    move-result p1

    div-float/2addr p0, p1

    :goto_0
    mul-float/2addr p0, p2

    return p0

    :cond_0
    invoke-interface {p3, p0, p1}, LcR;->I(J)F

    move-result p0

    return p0

    :cond_1
    const-wide v2, 0x200000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-static {p0, p1}, LM92;->c(J)F

    move-result p0

    goto :goto_0

    :cond_2
    const/high16 p0, 0x7fc00000    # Float.NaN

    return p0
.end method

.method public static final Q(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable$Callback;LCd2;)V
    .locals 0

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    instance-of p1, p0, LBd2;

    if-eqz p1, :cond_1

    check-cast p0, LBd2;

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_2

    invoke-interface {p0, p2}, LBd2;->f(LCd2;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public static final R(Landroid/text/Spannable;JII)V
    .locals 2

    const-wide/16 v0, 0x10

    cmp-long v0, p1, v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    invoke-static {p1, p2}, LyB2;->a0(J)I

    move-result p1

    invoke-direct {v0, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    const/16 p1, 0x21

    invoke-interface {p0, v0, p3, p4, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_0
    return-void
.end method

.method public static final S(Landroid/text/Spannable;JLcR;II)V
    .locals 6

    invoke-static {p1, p2}, LM92;->b(J)J

    move-result-wide v0

    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LN92;->a(JJ)Z

    move-result v2

    const/16 v3, 0x21

    if-eqz v2, :cond_0

    new-instance v0, Landroid/text/style/AbsoluteSizeSpan;

    invoke-interface {p3, p1, p2}, LcR;->I(J)F

    move-result p1

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p1

    const/4 p2, 0x0

    invoke-direct {v0, p1, p2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    invoke-interface {p0, v0, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    return-void

    :cond_0
    const-wide v4, 0x200000000L

    invoke-static {v0, v1, v4, v5}, LN92;->a(JJ)Z

    move-result p3

    if-eqz p3, :cond_1

    new-instance p3, Landroid/text/style/RelativeSizeSpan;

    invoke-static {p1, p2}, LM92;->c(J)F

    move-result p1

    invoke-direct {p3, p1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    invoke-interface {p0, p3, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_1
    return-void
.end method

.method public static final T(Landroid/text/Spannable;LJQ0;II)V
    .locals 2

    if-eqz p1, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object p1, p1, LJQ0;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIQ0;

    iget-object v1, v1, LIQ0;->a:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    new-array p1, p1, [Ljava/util/Locale;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/util/Locale;

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/util/Locale;

    new-instance v0, Landroid/os/LocaleList;

    invoke-direct {v0, p1}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    new-instance p1, Landroid/text/style/LocaleSpan;

    invoke-direct {p1, v0}, Landroid/text/style/LocaleSpan;-><init>(Landroid/os/LocaleList;)V

    const/16 v0, 0x21

    invoke-interface {p0, p1, p2, p3, v0}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_1
    return-void
.end method

.method public static final U(Landroid/text/Spannable;Ljava/lang/Object;II)V
    .locals 1

    const/16 v0, 0x21

    invoke-interface {p0, p1, p2, p3, v0}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    return-void
.end method

.method public static final V([Lfv1;Lsn1;Lsn1;)Lrn1;
    .locals 6

    sget-object v0, Lrn1;->d:Lrn1;

    new-instance v1, Lqn1;

    invoke-direct {v1, v0}, Lqn1;-><init>(Lrn1;)V

    array-length v0, p0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v3, p0, v2

    iget-object v4, v3, Lfv1;->a:Ldv1;

    iget-boolean v5, v3, Lfv1;->f:Z

    if-nez v5, :cond_0

    invoke-interface {p1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    :cond_0
    invoke-interface {p2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEl2;

    invoke-virtual {v4, v3, v5}, Ldv1;->c(Lfv1;LEl2;)LEl2;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Lqn1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Lqn1;->a()Lrn1;

    move-result-object p0

    return-object p0
.end method

.method public static final a(LyF0;Ljava/lang/String;)Low0;
    .locals 2

    new-instance v0, Low0;

    new-instance v1, Lpw0;

    invoke-direct {v1, p0}, Lpw0;-><init>(LyF0;)V

    invoke-direct {v0, p1, v1}, Low0;-><init>(Ljava/lang/String;Lpw0;)V

    return-object v0
.end method

.method public static final b(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;II)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v6, p5

    move/from16 v0, p11

    move-object/from16 v12, p10

    check-cast v12, LfC;

    const v2, -0x7b81c7d6

    invoke-virtual {v12, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v0, 0x6

    const/4 v3, 0x2

    if-nez v2, :cond_1

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int/2addr v2, v0

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    and-int/lit8 v5, v0, 0x30

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-virtual {v12, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v2, v8

    goto :goto_3

    :cond_3
    move-object/from16 v5, p1

    :goto_3
    and-int/lit16 v8, v0, 0x180

    if-nez v8, :cond_5

    move-object/from16 v8, p2

    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/16 v9, 0x100

    goto :goto_4

    :cond_4
    const/16 v9, 0x80

    :goto_4
    or-int/2addr v2, v9

    goto :goto_5

    :cond_5
    move-object/from16 v8, p2

    :goto_5
    and-int/lit16 v9, v0, 0xc00

    if-nez v9, :cond_7

    move-object/from16 v9, p3

    invoke-virtual {v12, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    const/16 v10, 0x800

    goto :goto_6

    :cond_6
    const/16 v10, 0x400

    :goto_6
    or-int/2addr v2, v10

    goto :goto_7

    :cond_7
    move-object/from16 v9, p3

    :goto_7
    and-int/lit16 v10, v0, 0x6000

    const/4 v11, 0x0

    if-nez v10, :cond_9

    invoke-virtual {v12, v11}, LfC;->g(Z)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x4000

    goto :goto_8

    :cond_8
    const/16 v10, 0x2000

    :goto_8
    or-int/2addr v2, v10

    :cond_9
    const/high16 v10, 0x30000

    and-int v13, v0, v10

    if-nez v13, :cond_b

    move-object/from16 v13, p4

    invoke-virtual {v12, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_a

    const/high16 v14, 0x20000

    goto :goto_9

    :cond_a
    const/high16 v14, 0x10000

    :goto_9
    or-int/2addr v2, v14

    goto :goto_a

    :cond_b
    move-object/from16 v13, p4

    :goto_a
    const/high16 v14, 0x180000

    and-int/2addr v14, v0

    if-nez v14, :cond_d

    invoke-virtual {v12, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_c

    const/high16 v14, 0x100000

    goto :goto_b

    :cond_c
    const/high16 v14, 0x80000

    :goto_b
    or-int/2addr v2, v14

    :cond_d
    const/high16 v14, 0xc00000

    and-int/2addr v14, v0

    if-nez v14, :cond_f

    move-object/from16 v14, p6

    invoke-virtual {v12, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_e

    const/high16 v15, 0x800000

    goto :goto_c

    :cond_e
    const/high16 v15, 0x400000

    :goto_c
    or-int/2addr v2, v15

    goto :goto_d

    :cond_f
    move-object/from16 v14, p6

    :goto_d
    const/high16 v15, 0x6000000

    and-int/2addr v15, v0

    if-nez v15, :cond_11

    move/from16 v15, p7

    invoke-virtual {v12, v15}, LfC;->g(Z)Z

    move-result v16

    if-eqz v16, :cond_10

    const/high16 v16, 0x4000000

    goto :goto_e

    :cond_10
    const/high16 v16, 0x2000000

    :goto_e
    or-int v2, v2, v16

    goto :goto_f

    :cond_11
    move/from16 v15, p7

    :goto_f
    const/high16 v16, 0x30000000

    and-int v16, v0, v16

    move/from16 p10, v10

    move-object/from16 v10, p8

    if-nez v16, :cond_13

    invoke-virtual {v12, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x20000000

    goto :goto_10

    :cond_12
    const/high16 v16, 0x10000000

    :goto_10
    or-int v2, v2, v16

    :cond_13
    and-int/lit8 v16, p12, 0x6

    move-object/from16 v11, p9

    if-nez v16, :cond_15

    invoke-virtual {v12, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_14

    const/16 v17, 0x4

    goto :goto_11

    :cond_14
    move/from16 v17, v3

    :goto_11
    or-int v17, p12, v17

    goto :goto_12

    :cond_15
    move/from16 v17, p12

    :goto_12
    const v18, 0x12492493

    and-int v7, v2, v18

    const v4, 0x12492492

    const/16 v19, 0x1

    if-ne v7, v4, :cond_17

    and-int/lit8 v4, v17, 0x3

    if-eq v4, v3, :cond_16

    goto :goto_13

    :cond_16
    const/4 v3, 0x0

    goto :goto_14

    :cond_17
    :goto_13
    move/from16 v3, v19

    :goto_14
    and-int/lit8 v4, v2, 0x1

    invoke-virtual {v12, v4, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_22

    invoke-virtual {v12}, LfC;->T()V

    and-int/lit8 v3, v0, 0x1

    if-eqz v3, :cond_19

    invoke-virtual {v12}, LfC;->y()Z

    move-result v3

    if-eqz v3, :cond_18

    goto :goto_15

    :cond_18
    invoke-virtual {v12}, LfC;->R()V

    :cond_19
    :goto_15
    invoke-virtual {v12}, LfC;->q()V

    and-int/lit8 v3, v2, 0xe

    shr-int/lit8 v4, v2, 0xf

    and-int/lit8 v4, v4, 0x70

    or-int/2addr v3, v4

    and-int/lit8 v4, v3, 0xe

    xor-int/lit8 v4, v4, 0x6

    const/4 v7, 0x4

    if-le v4, v7, :cond_1a

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1b

    :cond_1a
    and-int/lit8 v4, v3, 0x6

    if-ne v4, v7, :cond_1c

    :cond_1b
    move/from16 v4, v19

    goto :goto_16

    :cond_1c
    const/4 v4, 0x0

    :goto_16
    and-int/lit8 v7, v3, 0x70

    xor-int/lit8 v7, v7, 0x30

    const/16 v0, 0x20

    if-le v7, v0, :cond_1d

    invoke-virtual {v12, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    :cond_1d
    and-int/lit8 v3, v3, 0x30

    if-ne v3, v0, :cond_1e

    goto :goto_17

    :cond_1e
    const/16 v19, 0x0

    :cond_1f
    :goto_17
    or-int v0, v4, v19

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_20

    sget-object v0, LWB;->a:LZ81;

    if-ne v3, v0, :cond_21

    :cond_20
    new-instance v3, LIi0;

    new-instance v0, Lca;

    invoke-direct {v0, v1, v6}, Lca;-><init>(LFi0;LIh;)V

    invoke-direct {v3, v0}, LIi0;-><init>(Lca;)V

    invoke-virtual {v12, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_21
    move-object v4, v3

    check-cast v4, LIi0;

    shr-int/lit8 v0, v2, 0x3

    and-int/lit8 v3, v0, 0xe

    or-int v3, v3, p10

    and-int/lit8 v7, v0, 0x70

    or-int/2addr v3, v7

    and-int/lit16 v7, v2, 0x1c00

    or-int/2addr v3, v7

    const v7, 0xe000

    and-int/2addr v7, v2

    or-int/2addr v3, v7

    const/high16 v7, 0x380000

    and-int/2addr v7, v0

    or-int/2addr v3, v7

    const/high16 v7, 0x1c00000

    and-int/2addr v7, v0

    or-int/2addr v3, v7

    const/high16 v7, 0xe000000

    and-int/2addr v0, v7

    or-int/2addr v0, v3

    shl-int/lit8 v3, v2, 0xc

    const/high16 v7, 0x70000000

    and-int/2addr v3, v7

    or-int/2addr v0, v3

    shr-int/lit8 v2, v2, 0x12

    and-int/lit8 v2, v2, 0xe

    shl-int/lit8 v3, v17, 0x3

    and-int/lit8 v3, v3, 0x70

    or-int/2addr v2, v3

    move-object v3, v8

    move-object v8, v10

    move v7, v15

    move-object v10, v6

    move-object v6, v14

    move v14, v2

    move-object v2, v5

    move-object v5, v9

    move-object v9, v13

    move v13, v0

    invoke-static/range {v2 .. v14}, Lfk0;->g(Lh11;LHK0;LIi0;Lrk1;La90;ZLs9;LKh;LIh;Lkotlin/jvm/functions/Function1;LXB;II)V

    goto :goto_18

    :cond_22
    invoke-virtual {v12}, LfC;->R()V

    :goto_18
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v13

    if-eqz v13, :cond_23

    new-instance v0, LmK0;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p11

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, LmK0;-><init>(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLs9;Lkotlin/jvm/functions/Function1;II)V

    iput-object v0, v13, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_23
    return-void
.end method

.method public static final c(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 22

    move-object/from16 v10, p9

    check-cast v10, LfC;

    const v0, 0x588990d0

    invoke-virtual {v10, v0}, LfC;->a0(I)LfC;

    move-object/from16 v12, p0

    invoke-virtual {v10, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p10, v0

    move-object/from16 v13, p1

    invoke-virtual {v10, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    move-object/from16 v14, p2

    invoke-virtual {v10, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    const v1, 0x6406c00

    or-int/2addr v0, v1

    move-object/from16 v9, p8

    invoke-virtual {v10, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/high16 v1, 0x20000000

    goto :goto_3

    :cond_3
    const/high16 v1, 0x10000000

    :goto_3
    or-int/2addr v0, v1

    const v1, 0x12492493

    and-int/2addr v1, v0

    const v2, 0x12492492

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_4

    :cond_4
    move v1, v4

    :goto_4
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {v10, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual {v10}, LfC;->T()V

    and-int/lit8 v1, p10, 0x1

    const v2, -0x1c00001

    if-eqz v1, :cond_6

    invoke-virtual {v10}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v10}, LfC;->R()V

    and-int/2addr v0, v2

    move-object/from16 v3, p3

    move-object/from16 v6, p6

    move/from16 v7, p7

    goto :goto_6

    :cond_6
    :goto_5
    int-to-float v1, v4

    new-instance v4, Ltk1;

    invoke-direct {v4, v1, v1, v1, v1}, Ltk1;-><init>(FFFF)V

    invoke-static {v10}, LDY1;->a(LXB;)LkM;

    move-result-object v1

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_7

    sget-object v5, LWB;->a:LZ81;

    if-ne v6, v5, :cond_8

    :cond_7
    new-instance v6, LmO;

    invoke-direct {v6, v1}, LmO;-><init>(LkM;)V

    invoke-virtual {v10, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    move-object v1, v6

    check-cast v1, LmO;

    and-int/2addr v0, v2

    move-object v6, v1

    move v7, v3

    move-object v3, v4

    :goto_6
    invoke-virtual {v10}, LfC;->q()V

    invoke-static {v10}, LEj1;->a(LXB;)Ls9;

    move-result-object v8

    const v1, 0xffffffe

    and-int v11, v0, v1

    shr-int/lit8 v0, v0, 0x1b

    and-int/lit8 v0, v0, 0xe

    move-object v1, v12

    move v12, v0

    move-object v0, v1

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object v1, v13

    move-object v2, v14

    invoke-static/range {v0 .. v12}, LQF0;->b(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;II)V

    move-object v15, v3

    move-object/from16 v18, v6

    move/from16 v19, v7

    goto :goto_7

    :cond_9
    invoke-virtual {v10}, LfC;->R()V

    move-object/from16 v15, p3

    move-object/from16 v18, p6

    move/from16 v19, p7

    :goto_7
    invoke-virtual {v10}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v11, LlK0;

    move-object/from16 v12, p0

    move-object/from16 v13, p1

    move-object/from16 v14, p2

    move-object/from16 v16, p4

    move-object/from16 v17, p5

    move-object/from16 v20, p8

    move/from16 v21, p10

    invoke-direct/range {v11 .. v21}, LlK0;-><init>(LFi0;Lh11;LHK0;Lrk1;LKh;LIh;La90;ZLkotlin/jvm/functions/Function1;I)V

    iput-object v11, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final d(LQP1;)Z
    .locals 1

    invoke-virtual {p0}, LQP1;->k()LKP1;

    move-result-object p0

    sget-object v0, LUP1;->i:LXP1;

    iget-object p0, p0, LKP1;->a:LO31;

    invoke-virtual {p0, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method

.method public static final e([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    array-length v0, p0

    add-int/lit8 v0, v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {p0, v1, v0, p1, v2}, Lli;->m0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    add-int/lit8 v1, p1, 0x2

    array-length v2, p0

    invoke-static {p0, v1, v0, p1, v2}, Lli;->j0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    aput-object p2, v0, p1

    add-int/lit8 p1, p1, 0x1

    aput-object p3, v0, p1

    return-object v0
.end method

.method public static final f(Ljava/lang/String;)Z
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_2

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x80

    invoke-static {v2, v3}, Lbz0;->u(II)I

    move-result v3

    if-gez v3, :cond_1

    invoke-static {v2}, Ljava/lang/Character;->isLetter(C)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_2
    return v0
.end method

.method public static final g(LQP1;Landroid/content/res/Resources;)Z
    .locals 3

    iget-object v0, p0, LQP1;->d:LKP1;

    sget-object v1, LUP1;->a:LXP1;

    iget-object v0, v0, LKP1;->a:LO31;

    invoke-virtual {v0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    :cond_0
    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    :cond_1
    const/4 v0, 0x1

    const/4 v2, 0x0

    if-nez v1, :cond_3

    invoke-static {p0}, LQF0;->C(LQP1;)Lwd;

    move-result-object v1

    if-nez v1, :cond_3

    invoke-static {p0, p1}, LQF0;->B(LQP1;Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    invoke-static {p0}, LQF0;->A(LQP1;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move p1, v2

    goto :goto_1

    :cond_3
    :goto_0
    move p1, v0

    :goto_1
    invoke-static {p0}, LQF0;->K(LQP1;)Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p0, LQP1;->d:LKP1;

    iget-boolean v1, v1, LKP1;->c:Z

    if-nez v1, :cond_4

    invoke-virtual {p0}, LQP1;->o()Z

    move-result p0

    if-eqz p0, :cond_5

    if-eqz p1, :cond_5

    :cond_4
    return v0

    :cond_5
    return v2
.end method

.method public static final h(I[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    array-length v0, p1

    add-int/lit8 v0, v0, -0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {p1, v1, v0, p0, v2}, Lli;->m0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    add-int/lit8 v1, p0, 0x2

    array-length v2, p1

    invoke-static {p1, p0, v0, v1, v2}, Lli;->j0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    return-object v0
.end method

.method public static final i(I[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    array-length v0, p1

    add-int/lit8 v0, v0, -0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {p1, v1, v0, p0, v2}, Lli;->m0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    add-int/lit8 v1, p0, 0x1

    array-length v2, p1

    invoke-static {p1, p0, v0, v1, v2}, Lli;->j0([Ljava/lang/Object;I[Ljava/lang/Object;II)V

    return-object v0
.end method

.method public static final j(III)I
    .locals 1

    const/4 v0, 0x0

    sub-int/2addr p2, p0

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0
.end method

.method public static final k(Lpe2;Landroid/widget/RemoteViews;Lfh0;LOw0;)V
    .locals 22

    move-object/from16 v10, p0

    iget-object v4, v10, Lpe2;->a:Landroid/content/Context;

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v7, LYE1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v9, LYE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v8, LYE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    sget-object v0, LNp2;->a:LNp2;

    iput-object v0, v8, LYE1;->a:Ljava/lang/Object;

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v12, LYE1;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    new-instance v11, LYE1;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    new-instance v13, LYE1;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    new-instance v0, LAh;

    move-object/from16 v5, p1

    move-object/from16 v6, p3

    invoke-direct/range {v0 .. v13}, LAh;-><init>(LYE1;LYE1;LYE1;Landroid/content/Context;Landroid/widget/RemoteViews;LOw0;LYE1;LYE1;LYE1;Lpe2;LYE1;LYE1;LYE1;)V

    move-object/from16 v21, v5

    move-object v5, v0

    move-object v0, v1

    move-object/from16 v1, v21

    sget-object v14, LTi2;->a:LTi2;

    move-object/from16 v15, p2

    invoke-interface {v15, v14, v5}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    iget-object v2, v2, LYE1;->a:Ljava/lang/Object;

    check-cast v2, LXs2;

    iget-object v3, v3, LYE1;->a:Ljava/lang/Object;

    check-cast v3, LUj0;

    sget-object v5, LWJ0;->a:Ljava/lang/Object;

    iget v5, v6, LOw0;->b:I

    iget v14, v6, LOw0;->a:I

    const/16 v16, 0x0

    const/4 v15, -0x1

    if-ne v5, v15, :cond_2

    if-eqz v2, :cond_0

    invoke-static {v1, v2, v14}, LQF0;->m(Landroid/widget/RemoteViews;LXs2;I)V

    :cond_0
    if-eqz v3, :cond_1

    invoke-static {v1, v3, v14}, LQF0;->l(Landroid/widget/RemoteViews;LUj0;I)V

    :cond_1
    :goto_0
    move-object/from16 v18, v4

    move-object/from16 v19, v8

    move-object/from16 v17, v12

    move-object/from16 v20, v13

    goto/16 :goto_11

    :cond_2
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v15, 0x1f

    if-ge v5, v15, :cond_25

    if-eqz v2, :cond_3

    iget-object v2, v2, LXs2;->a:LNT;

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_1
    if-eqz v3, :cond_4

    iget-object v3, v3, LUj0;->a:LNT;

    goto :goto_2

    :cond_4
    const/4 v3, 0x0

    :goto_2
    invoke-static {v2}, LQF0;->J(LNT;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-static {v3}, LQF0;->J(LNT;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_0

    :cond_5
    instance-of v5, v2, LLT;

    if-nez v5, :cond_7

    instance-of v5, v2, LKT;

    if-eqz v5, :cond_6

    goto :goto_3

    :cond_6
    move/from16 v5, v16

    goto :goto_4

    :cond_7
    :goto_3
    const/4 v5, 0x1

    :goto_4
    instance-of v15, v3, LLT;

    if-nez v15, :cond_9

    instance-of v15, v3, LKT;

    if-eqz v15, :cond_8

    goto :goto_5

    :cond_8
    move/from16 v15, v16

    goto :goto_6

    :cond_9
    :goto_5
    const/4 v15, 0x1

    :goto_6
    if-eqz v5, :cond_a

    if-eqz v15, :cond_a

    const v5, 0x7f0d052f

    goto :goto_7

    :cond_a
    if-eqz v5, :cond_b

    const v5, 0x7f0d0530

    goto :goto_7

    :cond_b
    if-eqz v15, :cond_c

    const v5, 0x7f0d0531

    goto :goto_7

    :cond_c
    const v5, 0x7f0d0532

    :goto_7
    const v15, 0x7f0a02e8

    move-object/from16 v18, v4

    const/4 v4, 0x0

    invoke-static {v1, v10, v15, v5, v4}, LQF0;->I(Landroid/widget/RemoteViews;Lpe2;IILjava/lang/Integer;)I

    move-result v4

    instance-of v5, v2, LJT;

    sget-object v15, LMT;->a:LMT;

    move/from16 v17, v5

    sget-object v5, LLT;->a:LLT;

    move-object/from16 v19, v8

    sget-object v8, LKT;->a:LKT;

    if-eqz v17, :cond_d

    check-cast v2, LJT;

    iget v2, v2, LJT;->a:F

    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v17

    move-object/from16 v20, v13

    invoke-virtual/range {v17 .. v17}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v13

    move-object/from16 v17, v12

    const/4 v12, 0x1

    invoke-static {v12, v2, v13}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v2

    float-to-int v2, v2

    const-string v12, "setWidth"

    invoke-virtual {v1, v4, v12, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto :goto_c

    :cond_d
    move-object/from16 v17, v12

    move-object/from16 v20, v13

    invoke-static {v2, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    const/4 v12, 0x1

    goto :goto_8

    :cond_e
    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    :goto_8
    if-eqz v12, :cond_f

    const/4 v12, 0x1

    goto :goto_9

    :cond_f
    invoke-static {v2, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    :goto_9
    if-eqz v12, :cond_10

    :goto_a
    const/4 v2, 0x1

    goto :goto_b

    :cond_10
    if-nez v2, :cond_11

    goto :goto_a

    :cond_11
    move/from16 v2, v16

    :goto_b
    if-eqz v2, :cond_24

    :goto_c
    instance-of v2, v3, LJT;

    if-eqz v2, :cond_12

    check-cast v3, LJT;

    iget v2, v3, LJT;->a:F

    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    const/4 v12, 0x1

    invoke-static {v12, v2, v3}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v2

    float-to-int v2, v2

    const-string v3, "setHeight"

    invoke-virtual {v1, v4, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto :goto_11

    :cond_12
    invoke-static {v3, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13

    const/4 v2, 0x1

    goto :goto_d

    :cond_13
    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :goto_d
    if-eqz v2, :cond_14

    const/4 v2, 0x1

    goto :goto_e

    :cond_14
    invoke-static {v3, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :goto_e
    if-eqz v2, :cond_15

    :goto_f
    const/4 v2, 0x1

    goto :goto_10

    :cond_15
    if-nez v3, :cond_16

    goto :goto_f

    :cond_16
    move/from16 v2, v16

    :goto_10
    if-eqz v2, :cond_23

    :goto_11
    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LP3;

    const-string v2, "GlanceAppWidget"

    if-eqz v0, :cond_19

    iget-object v3, v0, LP3;->a:Ls3;

    iget-object v0, v10, Lpe2;->m:Ljava/lang/Integer;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_12

    :cond_17
    move v0, v14

    :goto_12
    :try_start_0
    iget-boolean v4, v10, Lpe2;->f:Z

    if-eqz v4, :cond_18

    sget-object v4, Li3;->B:Li3;

    invoke-static {v3, v10, v0, v4}, LGz0;->N(Ls3;Lpe2;ILkotlin/jvm/functions/Function1;)Landroid/content/Intent;

    move-result-object v4

    invoke-virtual {v1, v0, v4}, Landroid/widget/RemoteViews;->setOnClickFillInIntent(ILandroid/content/Intent;)V

    goto :goto_14

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_18
    sget-object v4, Li3;->C:Li3;

    invoke-static {v3, v10, v0, v4}, LGz0;->P(Ls3;Lpe2;ILkotlin/jvm/functions/Function1;)Landroid/app/PendingIntent;

    move-result-object v4

    invoke-virtual {v1, v0, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_14

    :goto_13
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Unrecognized Action: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_19
    :goto_14
    iget-object v0, v9, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LNT;

    if-eqz v0, :cond_1b

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v15, 0x1f

    if-lt v3, v15, :cond_1a

    sget-object v2, Lzh;->a:Lzh;

    invoke-virtual {v2, v1, v14, v0}, Lzh;->a(Landroid/widget/RemoteViews;ILNT;)V

    goto :goto_15

    :cond_1a
    const-string v0, "Cannot set the rounded corner of views before Api 31."

    invoke-static {v2, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1b
    :goto_15
    iget-object v0, v7, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lpk1;

    if-eqz v0, :cond_1e

    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    iget-object v3, v0, Lpk1;->a:Llk1;

    iget v4, v3, Llk1;->a:F

    iget-object v3, v3, Llk1;->b:Ljava/util/List;

    invoke-static {v3, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v3

    add-float/2addr v3, v4

    iget-object v4, v0, Lpk1;->b:Llk1;

    iget v5, v4, Llk1;->a:F

    iget-object v4, v4, Llk1;->b:Ljava/util/List;

    invoke-static {v4, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v4

    add-float/2addr v4, v5

    iget-object v5, v0, Lpk1;->c:Llk1;

    iget v7, v5, Llk1;->a:F

    iget-object v5, v5, Llk1;->b:Ljava/util/List;

    invoke-static {v5, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v5

    add-float/2addr v5, v7

    iget-object v7, v0, Lpk1;->d:Llk1;

    iget v8, v7, Llk1;->a:F

    iget-object v7, v7, Llk1;->b:Ljava/util/List;

    invoke-static {v7, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v7

    add-float/2addr v7, v8

    iget-object v8, v0, Lpk1;->e:Llk1;

    iget v9, v8, Llk1;->a:F

    iget-object v8, v8, Llk1;->b:Ljava/util/List;

    invoke-static {v8, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v8

    add-float/2addr v8, v9

    iget-object v0, v0, Lpk1;->f:Llk1;

    iget v9, v0, Llk1;->a:F

    iget-object v0, v0, Llk1;->b:Ljava/util/List;

    invoke-static {v0, v2}, Lqh2;->g(Ljava/util/List;Landroid/content/res/Resources;)F

    move-result v0

    add-float/2addr v0, v9

    iget-boolean v2, v10, Lpe2;->c:Z

    if-eqz v2, :cond_1c

    move v9, v8

    goto :goto_16

    :cond_1c
    move v9, v4

    :goto_16
    add-float/2addr v3, v9

    if-eqz v2, :cond_1d

    goto :goto_17

    :cond_1d
    move v4, v8

    :goto_17
    add-float/2addr v7, v4

    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v4, v6, LOw0;->a:I

    const/4 v12, 0x1

    invoke-static {v12, v3, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v3

    float-to-int v3, v3

    invoke-static {v12, v5, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v5

    float-to-int v5, v5

    invoke-static {v12, v7, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v6

    float-to-int v6, v6

    invoke-static {v12, v0, v2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    float-to-int v0, v0

    move v2, v4

    move v4, v5

    move v5, v6

    move v6, v0

    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    :cond_1e
    iget-object v0, v11, LYE1;->a:Ljava/lang/Object;

    if-nez v0, :cond_22

    move-object/from16 v12, v17

    iget-object v0, v12, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LC00;

    move-object/from16 v13, v20

    iget-object v0, v13, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LLP1;

    move-object/from16 v8, v19

    iget-object v0, v8, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LNp2;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1f

    const/4 v12, 0x1

    if-eq v0, v12, :cond_21

    const/4 v2, 0x2

    if-ne v0, v2, :cond_20

    const/16 v16, 0x8

    :cond_1f
    :goto_18
    move/from16 v0, v16

    goto :goto_19

    :cond_20
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_21
    const/16 v16, 0x4

    goto :goto_18

    :goto_19
    invoke-virtual {v1, v14, v0}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    return-void

    :cond_22
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_23
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_24
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_25
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "There is currently no valid use case where a complex view is used on Android S"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final l(Landroid/widget/RemoteViews;LUj0;I)V
    .locals 7

    iget-object p1, p1, LUj0;->a:LNT;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    sget-object v5, LKT;->a:LKT;

    sget-object v6, LMT;->a:LMT;

    if-ge v0, v1, :cond_1

    const/4 p0, 0x3

    new-array p0, p0, [LNT;

    aput-object v6, p0, v4

    sget-object p2, LLT;->a:LLT;

    aput-object p2, p0, v3

    aput-object v5, p0, v2

    invoke-static {p0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    sget-object p2, LWJ0;->a:Ljava/lang/Object;

    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Using a height of "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " requires a complex layout before API 31"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    const/16 v1, 0x21

    if-ge v0, v1, :cond_2

    new-array v0, v2, [LNT;

    aput-object v6, v0, v4

    aput-object v5, v0, v3

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :goto_0
    return-void

    :cond_2
    sget-object v0, Lzh;->a:Lzh;

    invoke-virtual {v0, p0, p2, p1}, Lzh;->b(Landroid/widget/RemoteViews;ILNT;)V

    return-void
.end method

.method public static final m(Landroid/widget/RemoteViews;LXs2;I)V
    .locals 7

    iget-object p1, p1, LXs2;->a:LNT;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    sget-object v5, LKT;->a:LKT;

    sget-object v6, LMT;->a:LMT;

    if-ge v0, v1, :cond_1

    const/4 p0, 0x3

    new-array p0, p0, [LNT;

    aput-object v6, p0, v4

    sget-object p2, LLT;->a:LLT;

    aput-object p2, p0, v3

    aput-object v5, p0, v2

    invoke-static {p0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    sget-object p2, LWJ0;->a:Ljava/lang/Object;

    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Using a width of "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " requires a complex layout before API 31"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    const/16 v1, 0x21

    if-ge v0, v1, :cond_2

    new-array v0, v2, [LNT;

    aput-object v6, v0, v4

    aput-object v5, v0, v3

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :goto_0
    return-void

    :cond_2
    sget-object v0, Lzh;->a:Lzh;

    invoke-virtual {v0, p0, p2, p1}, Lzh;->c(Landroid/widget/RemoteViews;ILNT;)V

    return-void
.end method

.method public static final n(LGM;)LJB0;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LJB0;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LJB0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, p0, v1}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final o(LI00;)LVB0;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LVB0;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LVB0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, p0, v1}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final p(Lh11;Lxq;)Lh11;
    .locals 1

    new-instance v0, Lyq;

    invoke-direct {v0, p1}, Lyq;-><init>(Lxq;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final q(IIIII)V
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p3, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "count (%d) ! >= 0"

    invoke-static {v2, v4, v3}, LGa2;->m(ZLjava/lang/String;[Ljava/lang/Object;)V

    if-ltz p0, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "offset (%d) ! >= 0"

    invoke-static {v2, v4, v3}, LGa2;->m(ZLjava/lang/String;[Ljava/lang/Object;)V

    if-ltz p2, :cond_2

    move v2, v1

    goto :goto_2

    :cond_2
    move v2, v0

    :goto_2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "otherOffset (%d) ! >= 0"

    invoke-static {v2, v4, v3}, LGa2;->m(ZLjava/lang/String;[Ljava/lang/Object;)V

    add-int v2, p0, p3

    if-gt v2, p4, :cond_3

    move v2, v1

    goto :goto_3

    :cond_3
    move v2, v0

    :goto_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    filled-new-array {p0, v3, p4}, [Ljava/lang/Object;

    move-result-object p0

    const-string p4, "offset (%d) + count (%d) ! <= %d"

    invoke-static {v2, p4, p0}, LGa2;->m(ZLjava/lang/String;[Ljava/lang/Object;)V

    add-int p0, p2, p3

    if-gt p0, p1, :cond_4

    move v0, v1

    :cond_4
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p0, p2, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "otherOffset (%d) + count (%d) ! <= %d"

    invoke-static {v0, p1, p0}, LGa2;->m(ZLjava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public static final r(JLFg1;)V
    .locals 2

    sget-object v0, LFg1;->a:LFg1;

    const v1, 0x7fffffff

    if-ne p2, v0, :cond_1

    invoke-static {p0, p1}, LqE;->g(J)I

    move-result p0

    if-eq p0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string p0, "Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    invoke-static {p0}, Lvw0;->c(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {p0, p1}, LqE;->h(J)I

    move-result p0

    if-eq p0, v1, :cond_2

    :goto_0
    return-void

    :cond_2
    const-string p0, "Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    invoke-static {p0}, Lvw0;->c(Ljava/lang/String;)V

    return-void
.end method

.method public static s(LOJ;)V
    .locals 0

    if-eqz p0, :cond_0

    :try_start_0
    invoke-interface {p0}, LOJ;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public static final t(LxI0;Ljava/util/HashSet;)LxI0;
    .locals 4

    sget-object v0, LvU1;->a:LvU1;

    invoke-virtual {v0, p0}, LvU1;->f0(LxI0;)Lig2;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-static {v1}, La61;->O(Ljg2;)LEg2;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-static {v2}, LUv2;->J(LEg2;)LtI0;

    move-result-object v1

    invoke-static {v1, p1}, LQF0;->t(LxI0;Ljava/util/HashSet;)LxI0;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-virtual {v0, v1}, LvU1;->f0(LxI0;)Lig2;

    move-result-object v2

    invoke-static {v2}, La61;->b0(Ljg2;)Z

    move-result v2

    if-nez v2, :cond_2

    instance-of v2, v1, LMU1;

    if-eqz v2, :cond_1

    move-object v2, v1

    check-cast v2, LMU1;

    invoke-static {v2}, La61;->h0(LMU1;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v2, 0x1

    :goto_1
    instance-of v3, p1, LMU1;

    if-eqz v3, :cond_3

    move-object v3, p1

    check-cast v3, LMU1;

    invoke-static {v3}, La61;->h0(LMU1;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {p0}, La61;->g0(LxI0;)Z

    move-result v3

    if-eqz v3, :cond_3

    if-eqz v2, :cond_3

    invoke-virtual {v0, v1}, LvU1;->p0(LxI0;)LxI0;

    move-result-object p0

    return-object p0

    :cond_3
    invoke-static {p1}, La61;->g0(LxI0;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-static {p0}, La61;->e0(LxI0;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v0, p1}, LvU1;->p0(LxI0;)LxI0;

    move-result-object p0

    return-object p0

    :cond_5
    :goto_2
    return-object p1

    :cond_6
    invoke-static {v1}, La61;->b0(Ljg2;)Z

    move-result v1

    if-eqz v1, :cond_e

    const-string v1, "$receiver"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p0, LtI0;

    if-eqz v1, :cond_d

    move-object v1, p0

    check-cast v1, LtI0;

    invoke-static {v1}, Lxw0;->i(LtI0;)LKU1;

    move-result-object v1

    if-nez v1, :cond_7

    goto :goto_3

    :cond_7
    invoke-static {v1, p1}, LQF0;->t(LxI0;Ljava/util/HashSet;)LxI0;

    move-result-object p1

    if-nez p1, :cond_9

    :cond_8
    :goto_3
    const/4 p0, 0x0

    return-object p0

    :cond_9
    invoke-static {p0}, La61;->g0(LxI0;)Z

    move-result v1

    if-nez v1, :cond_a

    return-object p1

    :cond_a
    invoke-static {p1}, La61;->g0(LxI0;)Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_4

    :cond_b
    instance-of v1, p1, LMU1;

    if-eqz v1, :cond_c

    move-object v1, p1

    check-cast v1, LMU1;

    invoke-static {v1}, La61;->h0(LMU1;)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_4

    :cond_c
    invoke-virtual {v0, p1}, LvU1;->p0(LxI0;)LxI0;

    move-result-object p0

    return-object p0

    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ClassicTypeSystemContext couldn\'t handle: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    sget-object v0, LIF1;->a:LJF1;

    invoke-static {v0, p0, p1}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    :goto_4
    return-object p0
.end method

.method public static final u(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    if-eqz p1, :cond_1

    if-eqz p0, :cond_1

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getChangingConfigurations()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->setChangingConfigurations(I)V

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getLevel()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_1
    :goto_0
    return-void
.end method

.method public static v(Ljava/lang/String;)LNQ0;
    .locals 2

    new-instance v0, LNQ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-object v1, v0, LNQ0;->a:Landroid/icu/util/ULocale;

    iput-object v1, v0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    const/4 v1, 0x0

    iput-boolean v1, v0, LNQ0;->c:Z

    new-instance v1, Landroid/icu/util/ULocale$Builder;

    invoke-direct {v1}, Landroid/icu/util/ULocale$Builder;-><init>()V

    iput-object v1, v0, LNQ0;->b:Landroid/icu/util/ULocale$Builder;

    :try_start_0
    invoke-virtual {v1, p0}, Landroid/icu/util/ULocale$Builder;->setLanguageTag(Ljava/lang/String;)Landroid/icu/util/ULocale$Builder;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x1

    iput-boolean p0, v0, LNQ0;->c:Z

    return-object v0

    :catch_0
    move-exception p0

    new-instance v0, Lcom/facebook/hermes/intl/JSRangeErrorException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final w(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)LsJ1;
    .locals 1

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, LsJ1;

    invoke-direct {v0, p0, p1, p2}, LsJ1;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    return-object v0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final x(LTP1;Lkotlin/jvm/functions/Function1;)Lp31;
    .locals 7

    const-string v0, "getAllUncoveredSemanticsNodesToIntObjectMap"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, LTP1;->a()LQP1;

    move-result-object v2

    iget-object p0, v2, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, Lp31;

    const/16 p0, 0x30

    invoke-direct {v3, p0}, Lp31;-><init>(I)V

    new-instance v1, LT41;

    const/16 p0, 0x1b

    invoke-direct {v1, p0}, LT41;-><init>(I)V

    invoke-virtual {v2}, LQP1;->g()LiE1;

    move-result-object p0

    invoke-static {p0}, LIK1;->u0(LiE1;)LCx0;

    move-result-object p0

    iget-object v0, v1, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Region;

    iget v4, p0, LCx0;->a:I

    iget v5, p0, LCx0;->b:I

    iget v6, p0, LCx0;->c:I

    iget p0, p0, LCx0;->d:I

    invoke-virtual {v0, v4, v5, v6, p0}, Landroid/graphics/Region;->set(IIII)Z

    new-instance v6, LT41;

    const/16 p0, 0x1b

    invoke-direct {v6, p0}, LT41;-><init>(I)V

    move-object v5, v2

    move-object v4, p1

    invoke-static/range {v1 .. v6}, LQF0;->y(LT41;LQP1;Lp31;Lkotlin/jvm/functions/Function1;LQP1;LT41;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v3

    :cond_1
    :goto_0
    :try_start_1
    sget-object p0, Lxx0;->a:Lp31;

    const-string p1, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>"

    invoke-static {p0, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object p0

    :catchall_0
    move-exception v0

    move-object p0, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p0
.end method

.method public static final y(LT41;LQP1;Lp31;Lkotlin/jvm/functions/Function1;LQP1;LT41;)V
    .locals 16

    move-object/from16 v2, p2

    move-object/from16 v6, p4

    move-object/from16 v1, p1

    iget v0, v1, LQP1;->g:I

    move-object/from16 v5, p5

    iget-object v3, v5, LT41;->b:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Region;

    iget-object v4, v6, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget v7, v6, LQP1;->g:I

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v8, :cond_1

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v8

    if-nez v8, :cond_0

    goto :goto_1

    :cond_0
    move v11, v9

    :goto_0
    move-object/from16 v8, p0

    goto :goto_2

    :cond_1
    :goto_1
    move v11, v10

    goto :goto_0

    :goto_2
    iget-object v12, v8, LT41;->b:Ljava/lang/Object;

    check-cast v12, Landroid/graphics/Region;

    invoke-virtual {v12}, Landroid/graphics/Region;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_2

    if-ne v7, v0, :cond_f

    :cond_2
    if-eqz v11, :cond_3

    iget-boolean v11, v6, LQP1;->e:Z

    if-nez v11, :cond_3

    goto/16 :goto_7

    :cond_3
    invoke-virtual {v6}, LQP1;->f()LOP1;

    move-result-object v11

    if-nez v11, :cond_4

    iget-object v4, v4, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->d:Ljava/lang/Object;

    check-cast v4, LCw0;

    invoke-virtual {v4}, Lk91;->p1()LiE1;

    move-result-object v4

    goto :goto_3

    :cond_4
    check-cast v11, Lg11;

    invoke-virtual {v11}, Lg11;->getNode()Lg11;

    move-result-object v4

    iget-object v11, v6, LQP1;->d:LKP1;

    sget-object v13, LJP1;->b:LXP1;

    iget-object v11, v11, LKP1;->a:LO31;

    invoke-virtual {v11, v13}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-nez v11, :cond_5

    const/4 v11, 0x0

    :cond_5
    if-eqz v11, :cond_6

    move v9, v10

    :cond_6
    invoke-virtual {v4}, Lg11;->getNode()Lg11;

    move-result-object v11

    invoke-virtual {v11}, Lg11;->isAttached()Z

    move-result v11

    if-nez v11, :cond_7

    sget-object v4, LiE1;->e:LiE1;

    goto :goto_3

    :cond_7
    const/16 v11, 0x8

    if-nez v9, :cond_8

    invoke-static {v4, v11}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v4

    invoke-static {v4}, Lth0;->v(LYI0;)LYI0;

    move-result-object v9

    invoke-interface {v9, v4, v10}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object v4

    goto :goto_3

    :cond_8
    invoke-static {v4, v11}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v4

    invoke-virtual {v4}, Lk91;->p1()LiE1;

    move-result-object v4

    :goto_3
    invoke-static {v4}, LIK1;->u0(LiE1;)LCx0;

    move-result-object v9

    iget v4, v9, LCx0;->a:I

    iget v11, v9, LCx0;->b:I

    iget v13, v9, LCx0;->c:I

    iget v14, v9, LCx0;->d:I

    invoke-virtual {v3, v4, v11, v13, v14}, Landroid/graphics/Region;->set(IIII)Z

    const/4 v11, -0x1

    if-ne v7, v0, :cond_9

    move v7, v11

    :cond_9
    sget-object v0, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    invoke-virtual {v3, v12, v0}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    move-result v0

    if-eqz v0, :cond_c

    new-instance v0, LSP1;

    invoke-virtual {v3}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    new-instance v4, LCx0;

    iget v13, v3, Landroid/graphics/Rect;->left:I

    iget v14, v3, Landroid/graphics/Rect;->top:I

    iget v15, v3, Landroid/graphics/Rect;->right:I

    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v4, v13, v14, v15, v3}, LCx0;-><init>(IIII)V

    invoke-direct {v0, v6, v4}, LSP1;-><init>(LQP1;LCx0;)V

    invoke-virtual {v2, v7, v0}, Lp31;->i(ILjava/lang/Object;)V

    const/4 v0, 0x4

    invoke-static {v0, v6}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v0

    sub-int/2addr v0, v10

    move v10, v0

    :goto_4
    if-ge v11, v10, :cond_b

    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v3, p3

    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_5

    :cond_a
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LQP1;

    move-object v0, v8

    invoke-static/range {v0 .. v5}, LQF0;->y(LT41;LQP1;Lp31;Lkotlin/jvm/functions/Function1;LQP1;LT41;)V

    :goto_5
    add-int/lit8 v10, v10, -0x1

    move-object/from16 v8, p0

    move-object/from16 v1, p1

    move-object/from16 v5, p5

    goto :goto_4

    :cond_b
    invoke-static {v6}, LQF0;->L(LQP1;)Z

    move-result v0

    if-eqz v0, :cond_f

    iget v0, v9, LCx0;->a:I

    iget v1, v9, LCx0;->b:I

    iget v2, v9, LCx0;->c:I

    iget v3, v9, LCx0;->d:I

    sget-object v4, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    move/from16 p1, v0

    move/from16 p2, v1

    move/from16 p3, v2

    move/from16 p4, v3

    move-object/from16 p5, v4

    move-object/from16 p0, v12

    invoke-virtual/range {p0 .. p5}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    return-void

    :cond_c
    iget-boolean v0, v6, LQP1;->e:Z

    if-eqz v0, :cond_e

    invoke-virtual {v6}, LQP1;->l()LQP1;

    move-result-object v0

    if-eqz v0, :cond_d

    iget-object v1, v0, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v1, :cond_d

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v1

    if-ne v1, v10, :cond_d

    invoke-virtual {v0}, LQP1;->g()LiE1;

    move-result-object v0

    goto :goto_6

    :cond_d
    sget-object v0, LQF0;->d:LiE1;

    :goto_6
    new-instance v1, LSP1;

    invoke-static {v0}, LIK1;->u0(LiE1;)LCx0;

    move-result-object v0

    invoke-direct {v1, v6, v0}, LSP1;-><init>(LQP1;LCx0;)V

    invoke-virtual {v2, v7, v1}, Lp31;->i(ILjava/lang/Object;)V

    return-void

    :cond_e
    if-ne v7, v11, :cond_f

    new-instance v0, LSP1;

    invoke-virtual {v3}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    new-instance v3, LCx0;

    iget v4, v1, Landroid/graphics/Rect;->left:I

    iget v5, v1, Landroid/graphics/Rect;->top:I

    iget v8, v1, Landroid/graphics/Rect;->right:I

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v3, v4, v5, v8, v1}, LCx0;-><init>(IIII)V

    invoke-direct {v0, v6, v3}, LSP1;-><init>(LQP1;LCx0;)V

    invoke-virtual {v2, v7, v0}, Lp31;->i(ILjava/lang/Object;)V

    :cond_f
    :goto_7
    return-void
.end method

.method public static final z(Ljava/lang/CharSequence;Landroid/text/Layout;Landroid/content/Context;)Lcom/facebook/react/bridge/WritableArray;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "text"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "context"

    move-object/from16 v4, p2

    invoke-static {v4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    const-string v5, "createArray(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Landroid/text/TextPaint;

    invoke-virtual {v1}, Landroid/text/Layout;->getPaint()Landroid/text/TextPaint;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    invoke-virtual {v5}, Landroid/graphics/Paint;->getTextSize()F

    move-result v6

    const/high16 v7, 0x42c80000    # 100.0f

    mul-float/2addr v6, v7

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    new-instance v6, Landroid/graphics/Rect;

    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    const-string v8, "T"

    const/4 v9, 0x0

    const/4 v10, 0x1

    invoke-virtual {v5, v8, v9, v10, v6}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v6}, Landroid/graphics/Rect;->height()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v6, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v6, v8

    new-instance v8, Landroid/graphics/Rect;

    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    const-string v11, "x"

    invoke-virtual {v5, v11, v9, v10, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v5, v7

    iget v7, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v5, v7

    invoke-virtual {v1}, Landroid/text/Layout;->getLineCount()I

    move-result v7

    :goto_0
    if-ge v9, v7, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v8

    if-lez v8, :cond_0

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v8

    sub-int/2addr v8, v10

    invoke-interface {v0, v8}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v8

    const/16 v12, 0xa

    if-ne v8, v12, :cond_0

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineMax(I)F

    move-result v8

    goto :goto_1

    :cond_0
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v8

    :goto_1
    new-instance v12, Landroid/graphics/Rect;

    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v1, v9, v12}, Landroid/text/Layout;->getLineBounds(ILandroid/graphics/Rect;)I

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v13

    const-string v14, "createMap(...)"

    invoke-static {v13, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v14, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v14, v13}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v15

    iget v10, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v15, v10

    move v10, v7

    move/from16 v16, v8

    float-to-double v7, v15

    invoke-virtual {v14, v11, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v7, v12, Landroid/graphics/Rect;->top:I

    int-to-float v7, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v7, v8

    float-to-double v7, v7

    const-string v15, "y"

    invoke-virtual {v14, v15, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v7, v3, Landroid/util/DisplayMetrics;->density:F

    div-float v8, v16, v7

    float-to-double v7, v8

    const-string v15, "width"

    invoke-virtual {v14, v15, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    move-result v7

    int-to-float v7, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v7, v8

    float-to-double v7, v7

    const-string v12, "height"

    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineDescent(I)I

    move-result v7

    int-to-float v7, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v7, v8

    float-to-double v7, v7

    const-string v12, "descender"

    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineAscent(I)I

    move-result v7

    neg-int v7, v7

    int-to-float v7, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v7, v8

    float-to-double v7, v7

    const-string v12, "ascender"

    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineBaseline(I)I

    move-result v7

    int-to-float v7, v7

    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v7, v8

    float-to-double v7, v7

    const-string v12, "baseline"

    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v7, "capHeight"

    move v12, v10

    move-object v8, v11

    float-to-double v10, v6

    invoke-virtual {v14, v7, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v7, "xHeight"

    float-to-double v10, v5

    invoke-virtual {v14, v7, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineStart(I)I

    move-result v7

    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v10

    invoke-interface {v0, v7, v10}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v14, v2, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v4, v13}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    add-int/lit8 v9, v9, 0x1

    move-object v11, v8

    move v7, v12

    const/4 v10, 0x1

    goto/16 :goto_0

    :cond_1
    return-object v4
.end method


# virtual methods
.method public hashCode()I
    .locals 1

    iget v0, p0, LQF0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0

    :pswitch_0
    invoke-virtual {p0}, LQF0;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LQF0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_0
    .end packed-switch
.end method
