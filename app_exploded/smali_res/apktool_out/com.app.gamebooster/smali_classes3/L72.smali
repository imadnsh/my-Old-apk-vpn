.class public final LL72;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:F

.field public final synthetic j:LV31;


# direct methods
.method public constructor <init>(FLV31;)V
    .locals 0

    iput p1, p0, LL72;->i:F

    iput-object p2, p0, LL72;->j:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, LoV1;

    iget-wide v0, p1, LoV1;->a:J

    invoke-static {v0, v1}, LoV1;->d(J)F

    move-result p1

    iget v2, p0, LL72;->i:F

    mul-float/2addr p1, v2

    invoke-static {v0, v1}, LoV1;->b(J)F

    move-result v0

    mul-float/2addr v0, v2

    iget-object v1, p0, LL72;->j:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoV1;

    iget-wide v2, v2, LoV1;->a:J

    invoke-static {v2, v3}, LoV1;->d(J)F

    move-result v2

    cmpg-float v2, v2, p1

    if-nez v2, :cond_0

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoV1;

    iget-wide v2, v2, LoV1;->a:J

    invoke-static {v2, v3}, LoV1;->b(J)F

    move-result v2

    cmpg-float v2, v2, v0

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, v0}, LyB2;->i(FF)J

    move-result-wide v2

    new-instance p1, LoV1;

    invoke-direct {p1, v2, v3}, LoV1;-><init>(J)V

    invoke-interface {v1, p1}, LV31;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
