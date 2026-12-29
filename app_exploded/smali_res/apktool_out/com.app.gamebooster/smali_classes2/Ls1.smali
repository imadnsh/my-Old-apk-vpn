.class public final LLs1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:J

.field public final synthetic j:LF12;

.field public final synthetic k:Ld02;

.field public final synthetic l:Ld02;

.field public final synthetic m:Ld02;

.field public final synthetic n:Ld02;

.field public final synthetic o:F

.field public final synthetic p:J


# direct methods
.method public constructor <init>(JLF12;Ldv0;Ldv0;Ldv0;Ldv0;FJ)V
    .locals 0

    iput-wide p1, p0, LLs1;->i:J

    iput-object p3, p0, LLs1;->j:LF12;

    iput-object p4, p0, LLs1;->k:Ld02;

    iput-object p5, p0, LLs1;->l:Ld02;

    iput-object p6, p0, LLs1;->m:Ld02;

    iput-object p7, p0, LLs1;->n:Ld02;

    iput p8, p0, LLs1;->o:F

    iput-wide p9, p0, LLs1;->p:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v0, p1

    check-cast v0, LIW;

    const/4 v1, 0x0

    const/high16 v2, 0x43b40000    # 360.0f

    iget-wide v3, p0, LLs1;->i:J

    iget-object v5, p0, LLs1;->j:LF12;

    invoke-static/range {v0 .. v5}, LNs1;->b(LIW;FFJLF12;)V

    iget-object p1, p0, LLs1;->k:Ld02;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    const/high16 v1, 0x43580000    # 216.0f

    mul-float/2addr p1, v1

    const/high16 v1, 0x43b40000    # 360.0f

    rem-float/2addr p1, v1

    iget-object v1, p0, LLs1;->l:Ld02;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget-object v2, p0, LLs1;->m:Ld02;

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    sub-float/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v3, -0x3d4c0000    # -90.0f

    add-float/2addr p1, v3

    iget-object v3, p0, LLs1;->n:Ld02;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    add-float/2addr v3, p1

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    add-float/2addr p1, v3

    iget v2, v5, LF12;->c:I

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    sget v2, LNs1;->b:F

    const/4 v3, 0x2

    int-to-float v3, v3

    div-float/2addr v2, v3

    iget v3, p0, LLs1;->o:F

    div-float/2addr v3, v2

    const v2, 0x42652ee1

    mul-float/2addr v3, v2

    const/high16 v2, 0x40000000    # 2.0f

    div-float v2, v3, v2

    :goto_0
    add-float/2addr p1, v2

    const v2, 0x3dcccccd    # 0.1f

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    iget-wide v3, p0, LLs1;->p:J

    move v1, p1

    invoke-static/range {v0 .. v5}, LNs1;->b(LIW;FFJLF12;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
