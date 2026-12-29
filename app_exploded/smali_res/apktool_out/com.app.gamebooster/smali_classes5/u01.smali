.class public final Lu01;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static h:Lu01;


# instance fields
.field public final a:LbJ0;

.field public final b:LF92;

.field public final c:LdR;

.field public final d:LHb0;

.field public final e:LF92;

.field public f:F

.field public g:F


# direct methods
.method public constructor <init>(LbJ0;LF92;LdR;LHb0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu01;->a:LbJ0;

    iput-object p2, p0, Lu01;->b:LF92;

    iput-object p3, p0, Lu01;->c:LdR;

    iput-object p4, p0, Lu01;->d:LHb0;

    invoke-static {p2, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object p1

    iput-object p1, p0, Lu01;->e:LF92;

    const/high16 p1, 0x7fc00000    # Float.NaN

    iput p1, p0, Lu01;->f:F

    iput p1, p0, Lu01;->g:F

    return-void
.end method


# virtual methods
.method public final a(IJ)J
    .locals 23

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget v2, v0, Lu01;->g:F

    iget v3, v0, Lu01;->f:F

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    const/4 v5, 0x0

    if-nez v4, :cond_0

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    sget-object v6, Lv01;->a:Ljava/lang/String;

    const/16 v2, 0xf

    invoke-static {v5, v5, v2}, LtE;->b(III)J

    move-result-wide v8

    const/4 v12, 0x1

    const/16 v13, 0x60

    iget-object v7, v0, Lu01;->e:LF92;

    iget-object v10, v0, Lu01;->c:LdR;

    iget-object v11, v0, Lu01;->d:LHb0;

    invoke-static/range {v6 .. v13}, LZI;->d(Ljava/lang/String;LF92;JLcR;LHb0;II)Lda;

    move-result-object v3

    move-object/from16 v18, v10

    invoke-virtual {v3}, Lda;->b()F

    move-result v3

    sget-object v14, Lv01;->b:Ljava/lang/String;

    invoke-static {v5, v5, v2}, LtE;->b(III)J

    move-result-wide v16

    const/16 v20, 0x2

    const/16 v21, 0x60

    iget-object v15, v0, Lu01;->e:LF92;

    iget-object v2, v0, Lu01;->d:LHb0;

    move-object/from16 v19, v2

    invoke-static/range {v14 .. v21}, LZI;->d(Ljava/lang/String;LF92;JLcR;LHb0;II)Lda;

    move-result-object v2

    invoke-virtual {v2}, Lda;->b()F

    move-result v2

    sub-float/2addr v2, v3

    iput v3, v0, Lu01;->g:F

    iput v2, v0, Lu01;->f:F

    move/from16 v22, v3

    move v3, v2

    move/from16 v2, v22

    :cond_1
    const/4 v4, 0x1

    if-eq v1, v4, :cond_3

    sub-int/2addr v1, v4

    int-to-float v1, v1

    mul-float/2addr v3, v1

    add-float/2addr v3, v2

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-gez v1, :cond_2

    goto :goto_0

    :cond_2
    move v5, v1

    :goto_0
    invoke-static/range {p2 .. p3}, LqE;->g(J)I

    move-result v1

    if-le v5, v1, :cond_4

    move v5, v1

    goto :goto_1

    :cond_3
    invoke-static/range {p2 .. p3}, LqE;->i(J)I

    move-result v5

    :cond_4
    :goto_1
    invoke-static/range {p2 .. p3}, LqE;->g(J)I

    move-result v1

    invoke-static/range {p2 .. p3}, LqE;->j(J)I

    move-result v2

    invoke-static/range {p2 .. p3}, LqE;->h(J)I

    move-result v3

    invoke-static {v2, v3, v5, v1}, LtE;->a(IIII)J

    move-result-wide v1

    return-wide v1
.end method
