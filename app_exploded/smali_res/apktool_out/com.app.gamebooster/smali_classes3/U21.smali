.class public final LU21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX62;


# instance fields
.field public a:Le92;

.field public final synthetic b:LV21;


# direct methods
.method public constructor <init>(LV21;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU21;->b:LV21;

    return-void
.end method


# virtual methods
.method public final I(J)F
    .locals 5

    invoke-static {p1, p2}, LM92;->d(J)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LU21;->b:LV21;

    iget-object v1, v0, LV21;->l:LF92;

    iget-object v1, v1, LF92;->a:LPX1;

    iget-wide v1, v1, LPX1;->b:J

    invoke-static {v1, v2}, LM92;->d(J)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, LV21;->l:LF92;

    iget-object v1, v1, LF92;->a:LPX1;

    iget-wide v1, v1, LPX1;->b:J

    sget-object v3, LM92;->b:[LN92;

    sget-wide v3, LM92;->c:J

    invoke-static {v1, v2, v3, v4}, LM92;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, LV21;->l:LF92;

    iget-object v0, v0, LF92;->a:LPX1;

    iget-wide v0, v0, LPX1;->b:J

    invoke-virtual {p0, v0, v1}, LU21;->I(J)F

    move-result v0

    invoke-static {p1, p2}, LM92;->c(J)F

    move-result p1

    mul-float/2addr p1, v0

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable\'s style.fontSize with Sp units instead."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-interface {p0, p1, p2}, LcR;->n(J)F

    move-result p1

    invoke-virtual {p0}, LU21;->getDensity()F

    move-result p2

    mul-float/2addr p2, p1

    return p2
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LU21;->b:LV21;

    iget-object v0, v0, LV21;->k:LcR;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LU21;->b:LV21;

    iget-object v0, v0, LV21;->k:LcR;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method
