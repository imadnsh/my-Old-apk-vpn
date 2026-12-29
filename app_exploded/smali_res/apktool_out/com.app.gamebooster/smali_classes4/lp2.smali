.class public Llp2;
.super Lkp2;
.source "SourceFile"


# static fields
.field public static e:Z = true

.field public static f:Z = true

.field public static g:Z = true

.field public static h:Z = true


# virtual methods
.method public c(ILandroid/view/View;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ne v0, v1, :cond_0

    invoke-super {p0, p1, p2}, Lkp2;->c(ILandroid/view/View;)V

    return-void

    :cond_0
    sget-boolean v0, Llp2;->h:Z

    if-eqz v0, :cond_1

    :try_start_0
    invoke-static {p1, p2}, LBB1;->p(ILandroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    sput-boolean p1, Llp2;->h:Z

    :cond_1
    return-void
.end method

.method public d(Landroid/view/View;IIII)V
    .locals 1

    sget-boolean v0, Llp2;->g:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1, p2, p3, p4, p5}, LBB1;->y(Landroid/view/View;IIII)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    sput-boolean p1, Llp2;->g:Z

    :cond_0
    return-void
.end method

.method public e(Landroid/view/View;Landroid/graphics/Matrix;)V
    .locals 1

    sget-boolean v0, Llp2;->e:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1, p2}, Lb8;->q(Landroid/view/View;Landroid/graphics/Matrix;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    sput-boolean p1, Llp2;->e:Z

    :cond_0
    return-void
.end method

.method public f(Landroid/view/ViewGroup;Landroid/graphics/Matrix;)V
    .locals 1

    sget-boolean v0, Llp2;->f:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1, p2}, LBB1;->z(Landroid/view/View;Landroid/graphics/Matrix;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    const/4 p1, 0x0

    sput-boolean p1, Llp2;->f:Z

    :cond_0
    return-void
.end method
