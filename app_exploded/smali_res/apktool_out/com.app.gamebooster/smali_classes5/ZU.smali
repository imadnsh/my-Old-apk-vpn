.class public final LZU;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:F

.field public final synthetic j:J


# direct methods
.method public constructor <init>(FJ)V
    .locals 0

    iput p1, p0, LZU;->i:F

    iput-wide p2, p0, LZU;->j:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v0, p1

    check-cast v0, LIW;

    iget p1, p0, LZU;->i:F

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result v7

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result v1

    const/4 v2, 0x2

    int-to-float v2, v2

    div-float/2addr v1, v2

    const/4 v3, 0x0

    invoke-static {v3, v1}, Lrh0;->d(FF)J

    move-result-wide v3

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, LoV1;->d(J)F

    move-result v1

    invoke-interface {v0, p1}, LcR;->f0(F)F

    move-result p1

    div-float/2addr p1, v2

    invoke-static {v1, p1}, Lrh0;->d(FF)J

    move-result-wide v5

    iget-wide v1, p0, LZU;->j:J

    const/4 v8, 0x3

    invoke-interface/range {v0 .. v8}, LIW;->p(JJJFI)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
