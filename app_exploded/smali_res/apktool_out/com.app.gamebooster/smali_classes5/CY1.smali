.class public LCY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr90;
.implements LMX0;
.implements LnZ0;
.implements LHx2;
.implements LNw2;
.implements LrB2;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, LtQ;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LtQ;-><init>(I)V

    .line 11
    iput-object v0, p0, LCY1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LcR;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LpY;

    .line 4
    sget v1, LDY1;->a:F

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput v1, v0, LpY;->a:F

    .line 6
    invoke-interface {p1}, LcR;->getDensity()F

    move-result p1

    sget v1, Lc90;->a:F

    const v1, 0x43c10b3d

    mul-float/2addr p1, v1

    const/high16 v1, 0x43200000    # 160.0f

    mul-float/2addr p1, v1

    const v1, 0x3f570a3d    # 0.84f

    mul-float/2addr p1, v1

    .line 7
    iput p1, v0, LpY;->b:F

    .line 8
    iput-object v0, p0, LCY1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCY1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILJH;JI)V
    .locals 8

    .line 1
    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/media/MediaCodec;

    .line 2
    iget-object v4, p2, LJH;->i:Landroid/media/MediaCodec$CryptoInfo;

    const/4 v3, 0x0

    move v2, p1

    move-wide v5, p3

    move v7, p5

    .line 3
    invoke-virtual/range {v1 .. v7}, Landroid/media/MediaCodec;->queueSecureInputBuffer(IILandroid/media/MediaCodec$CryptoInfo;JI)V

    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 2

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SCOldLocationManagerHelper:requestOneTimeLocation():onFailed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LNy2;

    .line 6
    iget-object v1, v0, LNy2;->e:LDh2;

    if-eqz v1, :cond_0

    .line 7
    invoke-virtual {v1, p1}, LDh2;->a(Ljava/lang/String;)V

    .line 8
    :cond_0
    invoke-virtual {v0}, LNy2;->a()V

    return-void
.end method

.method public a(Z)V
    .locals 1

    .line 9
    const-string p1, "AkamaiTest::TCP test finished!"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, LCY1;->a:Ljava/lang/Object;

    check-cast p1, Lig;

    .line 11
    iget-object v0, p1, Lig;->d:Ljava/lang/Object;

    check-cast v0, Lnx2;

    .line 12
    invoke-static {p1, v0}, Lig;->a(Lig;LKx2;)V

    return-void
.end method

.method public b(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/media/MediaCodec;

    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setParameters(Landroid/os/Bundle;)V

    return-void
.end method

.method public c(IIIJ)V
    .locals 8

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/media/MediaCodec;

    const/4 v3, 0x0

    move v2, p1

    move v4, p2

    move v7, p3

    move-wide v5, p4

    invoke-virtual/range {v1 .. v7}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    return-void
.end method

.method public d(FJ)F
    .locals 4

    const-wide/32 v0, 0xf4240

    div-long/2addr p2, v0

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LpY;

    invoke-virtual {v0, p1}, LpY;->a(F)Lb90;

    move-result-object p1

    iget-wide v0, p1, Lb90;->c:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-lez v2, :cond_0

    long-to-float p2, p2

    long-to-float p3, v0

    div-float/2addr p2, p3

    goto :goto_0

    :cond_0
    const/high16 p2, 0x3f800000    # 1.0f

    :goto_0
    invoke-static {p2}, LA9;->a(F)Lz9;

    move-result-object p2

    iget p2, p2, Lz9;->b:F

    iget p3, p1, Lb90;->a:F

    invoke-static {p3}, Ljava/lang/Math;->signum(F)F

    move-result p3

    mul-float/2addr p3, p2

    iget p1, p1, Lb90;->b:F

    mul-float/2addr p3, p1

    long-to-float p1, v0

    div-float/2addr p3, p1

    const/high16 p1, 0x447a0000    # 1000.0f

    mul-float/2addr p3, p1

    return p3
.end method

.method public e(FFJ)F
    .locals 4

    const-wide/32 v0, 0xf4240

    div-long/2addr p3, v0

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LpY;

    invoke-virtual {v0, p2}, LpY;->a(F)Lb90;

    move-result-object p2

    iget-wide v0, p2, Lb90;->c:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-lez v2, :cond_0

    long-to-float p3, p3

    long-to-float p4, v0

    div-float/2addr p3, p4

    goto :goto_0

    :cond_0
    const/high16 p3, 0x3f800000    # 1.0f

    :goto_0
    iget p4, p2, Lb90;->b:F

    iget p2, p2, Lb90;->a:F

    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    move-result p2

    mul-float/2addr p2, p4

    invoke-static {p3}, LA9;->a(F)Lz9;

    move-result-object p3

    iget p3, p3, Lz9;->a:F

    mul-float/2addr p2, p3

    add-float/2addr p2, p1

    return p2
.end method

.method public f()V
    .locals 0

    return-void
.end method

.method public flush()V
    .locals 0

    return-void
.end method

.method public g()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public h(LpZ0;)V
    .locals 3

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    iget-object v1, v0, Landroidx/appcompat/widget/Toolbar;->a:Landroidx/appcompat/widget/ActionMenuView;

    iget-object v1, v1, Landroidx/appcompat/widget/ActionMenuView;->t:LK3;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LK3;->m()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, v0, Landroidx/appcompat/widget/Toolbar;->G:LtZ0;

    iget-object v1, v1, LtZ0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJZ0;

    check-cast v2, Lfd0;

    iget-object v2, v2, Lfd0;->a:Landroidx/fragment/app/x;

    invoke-virtual {v2, p1}, Landroidx/fragment/app/x;->t(Landroid/view/Menu;)Z

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->O:Li62;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Li62;->h(LpZ0;)V

    :cond_2
    return-void
.end method

.method public i(LpZ0;Landroid/view/MenuItem;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public j(F)J
    .locals 6

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LpY;

    invoke-virtual {v0, p1}, LpY;->b(F)D

    move-result-wide v0

    sget p1, Lc90;->a:F

    float-to-double v2, p1

    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    sub-double/2addr v2, v4

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->exp(D)D

    move-result-wide v0

    const-wide v2, 0x408f400000000000L    # 1000.0

    mul-double/2addr v0, v2

    double-to-long v0, v0

    const-wide/32 v2, 0xf4240

    mul-long/2addr v0, v2

    return-wide v0
.end method

.method public k(FF)F
    .locals 9

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LpY;

    invoke-virtual {v0, p2}, LpY;->b(F)D

    move-result-wide v1

    sget v3, Lc90;->a:F

    float-to-double v3, v3

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    sub-double v5, v3, v5

    iget v7, v0, LpY;->a:F

    iget v0, v0, LpY;->b:F

    mul-float/2addr v7, v0

    float-to-double v7, v7

    div-double/2addr v3, v5

    mul-double/2addr v3, v1

    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    move-result-wide v0

    mul-double/2addr v0, v7

    double-to-float v0, v0

    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    move-result p2

    mul-float/2addr p2, v0

    add-float/2addr p2, p1

    return p2
.end method

.method public l(J)J
    .locals 3

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LtQ;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, Ltm2;->b(J)F

    move-result v1

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-lez v1, :cond_0

    invoke-static {p1, p2}, Ltm2;->c(J)F

    move-result v1

    cmpl-float v1, v1, v2

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "maximumVelocity should be a positive value. You specified="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Ltm2;->g(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget-object v1, v0, LtQ;->b:Ljava/lang/Object;

    check-cast v1, Lwm2;

    invoke-static {p1, p2}, Ltm2;->b(J)F

    move-result v2

    invoke-virtual {v1, v2}, Lwm2;->b(F)F

    move-result v1

    iget-object v0, v0, LtQ;->c:Ljava/lang/Object;

    check-cast v0, Lwm2;

    invoke-static {p1, p2}, Ltm2;->c(J)F

    move-result p1

    invoke-virtual {v0, p1}, Lwm2;->b(F)F

    move-result p1

    invoke-static {v1, p1}, LIK1;->J(FF)J

    move-result-wide p1

    return-wide p1
.end method

.method public m(I)V
    .locals 1

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    invoke-interface {v0, p1}, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;->setForceDark(I)V

    return-void
.end method

.method public n(Landroid/location/Location;)V
    .locals 2

    const-string v0, "SCOldLocationManagerHelper:requestOneTimeLocation():onNewLocation"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LNy2;

    iget-object v1, v0, LNy2;->e:LDh2;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, LDh2;->n(Landroid/location/Location;)V

    :cond_0
    invoke-virtual {v0}, LNy2;->a()V

    return-void
.end method

.method public o()V
    .locals 2

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    const/4 v1, 0x2

    invoke-interface {v0, v1}, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;->setForceDarkBehavior(I)V

    return-void
.end method

.method public p(Z)V
    .locals 1

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;

    invoke-interface {v0, p1}, Lorg/chromium/support_lib_boundary/WebSettingsBoundaryInterface;->setPaymentRequestEnabled(Z)V

    return-void
.end method

.method public shutdown()V
    .locals 0

    return-void
.end method

.method public start()V
    .locals 0

    return-void
.end method

.method public zza()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LCY1;->a:Ljava/lang/Object;

    check-cast v0, LrB2;

    invoke-interface {v0}, LrB2;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZB2;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Cannot return null from a non-@Nullable @Provides method"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
