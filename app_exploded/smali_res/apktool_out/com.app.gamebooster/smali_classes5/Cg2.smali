.class public abstract LCg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;

.field public static final b:LwB;

.field public static c:LBI1;

.field public static final d:[Ljava/lang/StackTraceElement;

.field public static e:[B

.field public static f:Ljava/lang/String;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LBB;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LBB;-><init>(I)V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, 0x25ecfd93

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LCg2;->a:LwB;

    new-instance v0, LBB;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LBB;-><init>(I)V

    new-instance v1, LwB;

    const v3, -0x50ee6e26

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LCg2;->b:LwB;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/StackTraceElement;

    sput-object v0, LCg2;->d:[Ljava/lang/StackTraceElement;

    return-void
.end method

.method public static A(Ljava/lang/Object;Ljava/lang/String;Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 0

    if-eqz p2, :cond_0

    return-void

    :cond_0
    new-instance p2, Ljava/lang/NullPointerException;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public static B(II)V
    .locals 2

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index"

    invoke-static {p0, p1, v1}, LCg2;->o(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static C(III)V
    .locals 1

    if-ltz p0, :cond_1

    if-lt p1, p0, :cond_1

    if-le p1, p2, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    if-ltz p0, :cond_4

    if-gt p0, p2, :cond_4

    if-ltz p1, :cond_3

    if-le p1, p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "end index (%s) must not be less than start index (%s)"

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_3
    :goto_1
    const-string p0, "end index"

    invoke-static {p1, p2, p0}, LCg2;->o(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_4
    const-string p1, "start index"

    invoke-static {p0, p2, p1}, LCg2;->o(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static D(ZLjava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final E(LXj1;LRc0;Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1, p2}, LXj1;->b(LRc0;Ljava/util/ArrayList;)V

    return-void
.end method

.method public static final F(Ldx;LyV0;)Ljava/lang/String;
    .locals 3

    const-string v0, "klass"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeMappingConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LlM;->f()LlM;

    move-result-object v0

    const-string v1, "getContainingDeclaration(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, LlM;->getName()Lo41;

    move-result-object v1

    if-eqz v1, :cond_0

    sget-object v2, LfY1;->a:Lo41;

    iget-boolean v2, v1, Lo41;->b:Z

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LfY1;->c:Lo41;

    :goto_0
    invoke-virtual {v1}, Lo41;->c()Ljava/lang/String;

    move-result-object v1

    instance-of v2, v0, LUj1;

    if-eqz v2, :cond_2

    check-cast v0, LUj1;

    check-cast v0, LVj1;

    iget-object p0, v0, LVj1;->f:LRc0;

    iget-object p1, p0, LRc0;->a:LSc0;

    invoke-virtual {p1}, LSc0;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    return-object v1

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p0, p0, LRc0;->a:LSc0;

    iget-object p0, p0, LSc0;->a:Ljava/lang/String;

    const/16 v0, 0x2e

    const/16 v2, 0x2f

    invoke-static {p0, v0, v2}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v2, v0, Ldx;

    if-eqz v2, :cond_3

    move-object v2, v0

    check-cast v2, Ldx;

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_4

    invoke-static {v2, p1}, LCg2;->F(Ldx;LyV0;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x24

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected container: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " for "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static G(Ljava/lang/CharSequence;Landroid/text/TextPaint;IILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IIZIIII)Landroid/text/StaticLayout;
    .locals 1

    if-ltz p3, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "invalid start value"

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-ltz p3, :cond_1

    if-gt p3, v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "invalid end value"

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_1
    if-ltz p6, :cond_2

    goto :goto_2

    :cond_2
    const-string v0, "invalid maxLines value"

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_2
    if-ltz p2, :cond_3

    goto :goto_3

    :cond_3
    const-string v0, "invalid width value"

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_3
    if-ltz p8, :cond_4

    goto :goto_4

    :cond_4
    const-string v0, "invalid ellipsizedWidth value"

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_4
    const/4 v0, 0x0

    invoke-static {p0, v0, p3, p1, p2}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    move-result-object p0

    invoke-virtual {p0, p4}, Landroid/text/StaticLayout$Builder;->setTextDirection(Landroid/text/TextDirectionHeuristic;)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p5}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p6}, Landroid/text/StaticLayout$Builder;->setMaxLines(I)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p7}, Landroid/text/StaticLayout$Builder;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p8}, Landroid/text/StaticLayout$Builder;->setEllipsizedWidth(I)Landroid/text/StaticLayout$Builder;

    const/4 p1, 0x0

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1, p2}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p10}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p11}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    invoke-virtual {p0, p14}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    const/4 p1, 0x0

    invoke-virtual {p0, p1, p1}, Landroid/text/StaticLayout$Builder;->setIndents([I[I)Landroid/text/StaticLayout$Builder;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p0, p9}, Landroid/text/StaticLayout$Builder;->setJustificationMode(I)Landroid/text/StaticLayout$Builder;

    const/16 p2, 0x1c

    if-lt p1, p2, :cond_5

    invoke-static {p0}, LFo1;->y(Landroid/text/StaticLayout$Builder;)V

    :cond_5
    const/16 p2, 0x21

    if-lt p1, p2, :cond_6

    invoke-static {}, LZH;->c()Landroid/graphics/text/LineBreakConfig$Builder;

    move-result-object p2

    invoke-static {p2, p12}, LZH;->d(Landroid/graphics/text/LineBreakConfig$Builder;I)Landroid/graphics/text/LineBreakConfig$Builder;

    move-result-object p2

    invoke-static {p2, p13}, LC02;->f(Landroid/graphics/text/LineBreakConfig$Builder;I)Landroid/graphics/text/LineBreakConfig$Builder;

    move-result-object p2

    invoke-static {p2}, LC02;->g(Landroid/graphics/text/LineBreakConfig$Builder;)Landroid/graphics/text/LineBreakConfig;

    move-result-object p2

    invoke-static {p0, p2}, LC02;->m(Landroid/text/StaticLayout$Builder;Landroid/graphics/text/LineBreakConfig;)V

    :cond_6
    const/16 p2, 0x23

    if-lt p1, p2, :cond_7

    invoke-static {p0}, Lsg0;->o(Landroid/text/StaticLayout$Builder;)V

    :cond_7
    invoke-virtual {p0}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    move-result-object p0

    return-object p0
.end method

.method public static final I(LJs;F)LXq0;
    .locals 25

    move-object/from16 v0, p0

    move/from16 v3, p1

    float-to-double v1, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v1

    double-to-float v1, v1

    float-to-int v1, v1

    mul-int/lit8 v1, v1, 0x2

    sget-object v2, Lje0;->f:LG9;

    sget-object v4, Lje0;->g:Ld8;

    sget-object v5, Lje0;->h:Lvu;

    if-eqz v2, :cond_1

    if-eqz v4, :cond_1

    iget-object v6, v2, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-gt v1, v7, :cond_1

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    if-le v1, v6, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v8, v2

    move-object v9, v4

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v2, 0x1

    invoke-static {v1, v1, v2}, LLV1;->g(III)LG9;

    move-result-object v2

    sput-object v2, Lje0;->f:LG9;

    invoke-static {v2}, LLV1;->b(LG9;)Ld8;

    move-result-object v4

    sput-object v4, Lje0;->g:Ld8;

    goto :goto_0

    :goto_2
    if-nez v5, :cond_2

    new-instance v5, Lvu;

    invoke-direct {v5}, Lvu;-><init>()V

    sput-object v5, Lje0;->h:Lvu;

    :cond_2
    move-object v10, v5

    iget-object v1, v10, Lvu;->a:Luu;

    iget-object v2, v0, LJs;->a:Lrr;

    invoke-interface {v2}, Lrr;->getLayoutDirection()LbJ0;

    move-result-object v2

    iget-object v4, v8, LG9;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v11, v4

    const/16 v4, 0x20

    shl-long/2addr v5, v4

    const-wide v16, 0xffffffffL

    and-long v11, v11, v16

    or-long/2addr v5, v11

    iget-object v7, v1, Luu;->a:LcR;

    iget-object v11, v1, Luu;->b:LbJ0;

    iget-object v12, v1, Luu;->c:Ltu;

    iget-wide v13, v1, Luu;->d:J

    iput-object v0, v1, Luu;->a:LcR;

    iput-object v2, v1, Luu;->b:LbJ0;

    iput-object v9, v1, Luu;->c:Ltu;

    iput-wide v5, v1, Luu;->d:J

    invoke-virtual {v9}, Ld8;->n()V

    move-object v0, v11

    move-object v2, v12

    sget-wide v11, Lzz;->b:J

    move-wide v5, v13

    invoke-interface {v10}, LIW;->b()J

    move-result-wide v13

    const/16 v15, 0x3a

    invoke-static/range {v10 .. v15}, LIW;->l(LIW;JJI)V

    const-wide v18, 0xff000000L

    invoke-static/range {v18 .. v19}, LyB2;->f(J)J

    move-result-wide v11

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v13

    int-to-long v13, v13

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v15

    move/from16 v20, v4

    move-wide/from16 v21, v5

    int-to-long v4, v15

    shl-long v13, v13, v20

    and-long v4, v4, v16

    or-long/2addr v13, v4

    const/16 v15, 0x78

    invoke-static/range {v10 .. v15}, LIW;->l(LIW;JJI)V

    invoke-static/range {v18 .. v19}, LyB2;->f(J)J

    move-result-wide v4

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v11, v6

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v13, v6

    shl-long v11, v11, v20

    and-long v13, v13, v16

    or-long/2addr v11, v13

    const/4 v6, 0x0

    move-object v13, v7

    const/16 v7, 0x78

    move-wide/from16 v14, v21

    move-wide/from16 v23, v11

    move-object v11, v0

    move-object v12, v2

    move-object v0, v10

    move-object v10, v1

    move-wide v1, v4

    move-wide/from16 v4, v23

    invoke-static/range {v0 .. v7}, LIW;->g(LIW;JFJII)V

    invoke-virtual {v9}, Ld8;->h()V

    iput-object v13, v10, Luu;->a:LcR;

    iput-object v11, v10, Luu;->b:LbJ0;

    iput-object v12, v10, Luu;->c:Ltu;

    iput-wide v14, v10, Luu;->d:J

    return-object v8
.end method

.method public static final J(LeN0;)V
    .locals 7

    iget-object v0, p0, LeN0;->e:LR82;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v2, p0, LeN0;->d:Lgz2;

    iget-object v3, p0, LeN0;->v:LjG;

    iget-object v2, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, LB82;

    const-wide/16 v4, 0x0

    const/4 v6, 0x3

    invoke-static {v2, v1, v4, v5, v6}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v2

    invoke-virtual {v3, v2}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LR82;->a:LO82;

    iget-object v3, v2, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_0
    invoke-virtual {v3, v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v0, v2, LO82;->a:LUo1;

    invoke-interface {v0}, LUo1;->c()V

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v0, :cond_0

    :cond_2
    :goto_0
    iput-object v1, p0, LeN0;->e:LR82;

    return-void
.end method

.method public static final L(ILjava/lang/CharSequence;)I
    .locals 3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    :goto_0
    if-ge p0, v0, :cond_1

    invoke-interface {p1, p0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    const/16 v2, 0xa

    if-ne v1, v2, :cond_0

    return p0

    :cond_0
    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p0

    return p0
.end method

.method public static final M(ILjava/lang/CharSequence;)I
    .locals 2

    :goto_0
    if-lez p0, :cond_1

    add-int/lit8 v0, p0, -0x1

    invoke-interface {p1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_0

    return p0

    :cond_0
    add-int/lit8 p0, p0, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static synthetic N(Lnf0;LHG;ILcr;I)Ly90;
    .locals 1

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Lp00;->a:Lp00;

    :cond_0
    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_1

    const/4 p2, -0x3

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    sget-object p3, Lcr;->a:Lcr;

    :cond_2
    invoke-interface {p0, p1, p2, p3}, Lnf0;->a(LHG;ILcr;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final O(II[F)F
    .locals 0

    sub-int/2addr p0, p1

    mul-int/lit8 p0, p0, 0x2

    add-int/lit8 p0, p0, 0x1

    aget p0, p2, p0

    return p0
.end method

.method public static final Q(LXD0;)Ljava/util/ArrayList;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LfE0;

    iget-object p0, p0, LfE0;->c:Ljava/lang/Object;

    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LcE0;

    iget-object p0, p0, LcE0;->o:LHF1;

    sget-object v0, LcE0;->q:[LqF0;

    const/16 v1, 0xd

    aget-object v0, v0, v1

    invoke-virtual {p0}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object p0

    const-string v0, "getValue(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/util/Collection;

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LWD0;

    invoke-virtual {v2}, LWD0;->p()Lmt;

    move-result-object v3

    invoke-interface {v3}, Lkt;->I()LhK0;

    move-result-object v3

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-nez v3, :cond_0

    instance-of v2, v2, LhF0;

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public static final R(LXD0;)LtE0;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LfE0;

    invoke-virtual {p0}, LfE0;->d()Ljava/util/Collection;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LtE0;

    const-string v2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, LvE0;

    invoke-virtual {v1}, LvE0;->v()LWe0;

    move-result-object v1

    check-cast v1, LzE;

    invoke-interface {v1}, LzE;->T()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    check-cast v0, LtE0;

    return-object v0
.end method

.method public static final S(Ljava/lang/String;)I
    .locals 5

    sget-char v0, Ljava/io/File;->separatorChar:C

    const/4 v1, 0x0

    const/4 v2, 0x4

    invoke-static {p0, v0, v1, v2}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-le v1, v4, :cond_1

    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-ne v1, v0, :cond_1

    const/4 v1, 0x2

    invoke-static {p0, v0, v1, v2}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v1

    if-ltz v1, :cond_1

    add-int/2addr v1, v4

    invoke-static {p0, v0, v1, v2}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v0

    if-ltz v0, :cond_0

    add-int/2addr v0, v4

    return v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    return p0

    :cond_1
    return v4

    :cond_2
    const/16 v0, 0x3a

    if-lez v3, :cond_3

    add-int/lit8 v2, v3, -0x1

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v2, v0, :cond_3

    add-int/2addr v3, v4

    return v3

    :cond_3
    const/4 v2, -0x1

    if-ne v3, v2, :cond_4

    invoke-static {p0, v0}, Lx12;->D0(Ljava/lang/String;C)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    return p0

    :cond_4
    return v1
.end method

.method public static final T(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "No valid saved state was found for the key \'"

    const-string v1, "\'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final U(LY82;Landroid/text/Layout;LO02;ILandroid/graphics/RectF;LdP1;Lca;Z)I
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineTop(I)I

    move-result v7

    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineBottom(I)I

    move-result v8

    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineStart(I)I

    move-result v9

    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v1

    if-ne v9, v1, :cond_1

    :cond_0
    const/4 v10, -0x1

    goto/16 :goto_1e

    :cond_1
    sub-int/2addr v1, v9

    mul-int/lit8 v1, v1, 0x2

    new-array v11, v1, [F

    iget-object v12, v0, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v12, v3}, Landroid/text/Layout;->getLineStart(I)I

    move-result v13

    invoke-virtual {v0, v3}, LY82;->f(I)I

    move-result v14

    sub-int v15, v14, v13

    mul-int/lit8 v15, v15, 0x2

    if-lt v1, v15, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"

    invoke-static {v1}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    new-instance v1, LYk0;

    invoke-direct {v1, v0}, LYk0;-><init>(LY82;)V

    invoke-virtual {v12, v3}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v0

    const/4 v15, 0x0

    const/4 v10, 0x1

    if-ne v0, v10, :cond_3

    move v0, v10

    goto :goto_1

    :cond_3
    move v0, v15

    :goto_1
    move/from16 v16, v15

    :goto_2
    if-ge v13, v14, :cond_7

    invoke-virtual {v12, v13}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v17

    if-eqz v0, :cond_4

    if-nez v17, :cond_4

    invoke-virtual {v1, v13, v15, v15, v10}, LYk0;->a(IZZZ)F

    move-result v17

    add-int/lit8 v15, v13, 0x1

    invoke-virtual {v1, v15, v10, v10, v10}, LYk0;->a(IZZZ)F

    move-result v15

    move/from16 v18, v0

    goto :goto_4

    :cond_4
    if-eqz v0, :cond_5

    if-eqz v17, :cond_5

    const/4 v15, 0x0

    invoke-virtual {v1, v13, v15, v15, v15}, LYk0;->a(IZZZ)F

    move-result v17

    move/from16 v18, v0

    add-int/lit8 v0, v13, 0x1

    invoke-virtual {v1, v0, v10, v10, v15}, LYk0;->a(IZZZ)F

    move-result v0

    move/from16 v15, v17

    move/from16 v17, v0

    goto :goto_4

    :cond_5
    move/from16 v18, v0

    const/4 v15, 0x0

    if-eqz v17, :cond_6

    invoke-virtual {v1, v13, v15, v15, v10}, LYk0;->a(IZZZ)F

    move-result v0

    add-int/lit8 v15, v13, 0x1

    invoke-virtual {v1, v15, v10, v10, v10}, LYk0;->a(IZZZ)F

    move-result v17

    :goto_3
    move v15, v0

    goto :goto_4

    :cond_6
    invoke-virtual {v1, v13, v15, v15, v15}, LYk0;->a(IZZZ)F

    move-result v17

    add-int/lit8 v0, v13, 0x1

    invoke-virtual {v1, v0, v10, v10, v15}, LYk0;->a(IZZZ)F

    move-result v0

    goto :goto_3

    :goto_4
    aput v17, v11, v16

    add-int/lit8 v0, v16, 0x1

    aput v15, v11, v0

    add-int/lit8 v16, v16, 0x2

    add-int/lit8 v13, v13, 0x1

    move/from16 v0, v18

    const/4 v15, 0x0

    goto :goto_2

    :cond_7
    iget-object v0, v2, LO02;->a:Ljava/lang/Object;

    check-cast v0, Landroid/text/Layout;

    invoke-virtual {v0, v3}, Landroid/text/Layout;->getLineStart(I)I

    move-result v1

    invoke-virtual {v0, v3}, Landroid/text/Layout;->getLineEnd(I)I

    move-result v3

    const/4 v15, 0x0

    invoke-virtual {v2, v1, v15}, LO02;->e(IZ)I

    move-result v12

    invoke-virtual {v2, v12}, LO02;->f(I)I

    move-result v13

    sub-int v14, v1, v13

    sub-int v13, v3, v13

    invoke-virtual {v2, v12}, LO02;->b(I)Ljava/text/Bidi;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2, v14, v13}, Ljava/text/Bidi;->createLineBidi(II)Ljava/text/Bidi;

    move-result-object v2

    if-nez v2, :cond_8

    goto :goto_7

    :cond_8
    invoke-virtual {v2}, Ljava/text/Bidi;->getRunCount()I

    move-result v0

    new-array v3, v0, [LfJ0;

    const/4 v15, 0x0

    :goto_5
    if-ge v15, v0, :cond_b

    new-instance v12, LfJ0;

    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunStart(I)I

    move-result v13

    add-int/2addr v13, v1

    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunLimit(I)I

    move-result v14

    add-int/2addr v14, v1

    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v16

    move/from16 p2, v0

    rem-int/lit8 v0, v16, 0x2

    if-ne v0, v10, :cond_9

    move v0, v10

    goto :goto_6

    :cond_9
    const/4 v0, 0x0

    :goto_6
    invoke-direct {v12, v13, v14, v0}, LfJ0;-><init>(IIZ)V

    aput-object v12, v3, v15

    add-int/lit8 v15, v15, 0x1

    move/from16 v0, p2

    goto :goto_5

    :cond_a
    :goto_7
    new-instance v2, LfJ0;

    invoke-virtual {v0, v1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v0

    invoke-direct {v2, v1, v3, v0}, LfJ0;-><init>(IIZ)V

    filled-new-array {v2}, [LfJ0;

    move-result-object v3

    :cond_b
    if-eqz p7, :cond_c

    new-instance v0, LBx0;

    array-length v1, v3

    sub-int/2addr v1, v10

    const/4 v15, 0x0

    invoke-direct {v0, v15, v1, v10}, Lzx0;-><init>(III)V

    goto :goto_8

    :cond_c
    const/4 v15, 0x0

    array-length v0, v3

    sub-int/2addr v0, v10

    new-instance v1, Lzx0;

    const/4 v2, -0x1

    invoke-direct {v1, v0, v15, v2}, Lzx0;-><init>(III)V

    move-object v0, v1

    :goto_8
    iget v1, v0, Lzx0;->a:I

    iget v2, v0, Lzx0;->b:I

    iget v0, v0, Lzx0;->c:I

    if-lez v0, :cond_d

    if-le v1, v2, :cond_e

    :cond_d
    if-gez v0, :cond_0

    if-gt v2, v1, :cond_0

    :cond_e
    :goto_9
    aget-object v12, v3, v1

    iget-boolean v13, v12, LfJ0;->c:Z

    iget v14, v12, LfJ0;->a:I

    iget v12, v12, LfJ0;->b:I

    if-eqz v13, :cond_f

    add-int/lit8 v15, v12, -0x1

    sub-int/2addr v15, v9

    mul-int/lit8 v15, v15, 0x2

    aget v15, v11, v15

    goto :goto_a

    :cond_f
    sub-int v15, v14, v9

    mul-int/lit8 v15, v15, 0x2

    aget v15, v11, v15

    :goto_a
    if-eqz v13, :cond_10

    invoke-static {v14, v9, v11}, LCg2;->O(II[F)F

    move-result v16

    goto :goto_b

    :cond_10
    add-int/lit8 v10, v12, -0x1

    invoke-static {v10, v9, v11}, LCg2;->O(II[F)F

    move-result v16

    :goto_b
    if-eqz p7, :cond_25

    iget v10, v4, Landroid/graphics/RectF;->left:F

    cmpl-float v17, v16, v10

    if-ltz v17, :cond_24

    move/from16 v17, v0

    iget v0, v4, Landroid/graphics/RectF;->right:F

    cmpg-float v18, v15, v0

    if-gtz v18, :cond_19

    if-nez v13, :cond_11

    cmpg-float v10, v10, v15

    if-lez v10, :cond_12

    :cond_11
    if-eqz v13, :cond_13

    cmpl-float v0, v0, v16

    if-ltz v0, :cond_13

    :cond_12
    move v0, v14

    goto :goto_d

    :cond_13
    move v0, v12

    move v10, v14

    :goto_c
    sub-int v15, v0, v10

    move/from16 p3, v0

    const/4 v0, 0x1

    if-le v15, v0, :cond_17

    add-int v0, p3, v10

    div-int/lit8 v0, v0, 0x2

    sub-int v15, v0, v9

    mul-int/lit8 v15, v15, 0x2

    aget v15, v11, v15

    move/from16 v16, v0

    if-nez v13, :cond_14

    iget v0, v4, Landroid/graphics/RectF;->left:F

    cmpl-float v0, v15, v0

    if-gtz v0, :cond_15

    :cond_14
    if-eqz v13, :cond_16

    iget v0, v4, Landroid/graphics/RectF;->right:F

    cmpg-float v0, v15, v0

    if-gez v0, :cond_16

    :cond_15
    move/from16 v0, v16

    goto :goto_c

    :cond_16
    move/from16 v0, p3

    move/from16 v10, v16

    goto :goto_c

    :cond_17
    if-eqz v13, :cond_18

    move/from16 v0, p3

    goto :goto_d

    :cond_18
    move v0, v10

    :goto_d
    invoke-interface {v5, v0}, LdP1;->e(I)I

    move-result v0

    const/4 v10, -0x1

    if-ne v0, v10, :cond_1b

    :cond_19
    :goto_e
    move-object/from16 v18, v3

    :cond_1a
    :goto_f
    const/4 v14, -0x1

    goto/16 :goto_1d

    :cond_1b
    invoke-interface {v5, v0}, LdP1;->b(I)I

    move-result v10

    if-lt v10, v12, :cond_1c

    goto :goto_e

    :cond_1c
    if-ge v10, v14, :cond_1d

    goto :goto_10

    :cond_1d
    move v14, v10

    :goto_10
    if-le v0, v12, :cond_1e

    move v0, v12

    :cond_1e
    new-instance v10, Landroid/graphics/RectF;

    int-to-float v15, v7

    move/from16 p3, v0

    int-to-float v0, v8

    move-object/from16 v18, v3

    const/4 v3, 0x0

    invoke-direct {v10, v3, v15, v3, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    move/from16 v0, p3

    :cond_1f
    :goto_11
    if-eqz v13, :cond_20

    add-int/lit8 v3, v0, -0x1

    sub-int/2addr v3, v9

    mul-int/lit8 v3, v3, 0x2

    aget v3, v11, v3

    goto :goto_12

    :cond_20
    sub-int v3, v14, v9

    mul-int/lit8 v3, v3, 0x2

    aget v3, v11, v3

    :goto_12
    iput v3, v10, Landroid/graphics/RectF;->left:F

    if-eqz v13, :cond_21

    invoke-static {v14, v9, v11}, LCg2;->O(II[F)F

    move-result v0

    goto :goto_13

    :cond_21
    add-int/lit8 v0, v0, -0x1

    invoke-static {v0, v9, v11}, LCg2;->O(II[F)F

    move-result v0

    :goto_13
    iput v0, v10, Landroid/graphics/RectF;->right:F

    invoke-virtual {v6, v10, v4}, Lca;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_22

    goto/16 :goto_1d

    :cond_22
    invoke-interface {v5, v14}, LdP1;->a(I)I

    move-result v14

    const/4 v0, -0x1

    if-eq v14, v0, :cond_1a

    if-lt v14, v12, :cond_23

    goto :goto_f

    :cond_23
    invoke-interface {v5, v14}, LdP1;->e(I)I

    move-result v0

    if-le v0, v12, :cond_1f

    move v0, v12

    goto :goto_11

    :cond_24
    move/from16 v17, v0

    goto :goto_e

    :cond_25
    move/from16 v17, v0

    move-object/from16 v18, v3

    iget v0, v4, Landroid/graphics/RectF;->left:F

    cmpl-float v3, v16, v0

    if-ltz v3, :cond_2e

    iget v3, v4, Landroid/graphics/RectF;->right:F

    cmpg-float v10, v15, v3

    if-gtz v10, :cond_2e

    if-nez v13, :cond_26

    cmpl-float v3, v3, v16

    if-gez v3, :cond_27

    :cond_26
    if-eqz v13, :cond_28

    cmpg-float v0, v0, v15

    if-gtz v0, :cond_28

    :cond_27
    add-int/lit8 v0, v12, -0x1

    :goto_14
    const/4 v15, 0x1

    goto :goto_16

    :cond_28
    move v0, v12

    move v3, v14

    :goto_15
    sub-int v10, v0, v3

    const/4 v15, 0x1

    if-le v10, v15, :cond_2c

    add-int v10, v0, v3

    div-int/lit8 v10, v10, 0x2

    sub-int v15, v10, v9

    mul-int/lit8 v15, v15, 0x2

    aget v15, v11, v15

    move/from16 p3, v0

    if-nez v13, :cond_29

    iget v0, v4, Landroid/graphics/RectF;->right:F

    cmpl-float v0, v15, v0

    if-gtz v0, :cond_2a

    :cond_29
    if-eqz v13, :cond_2b

    iget v0, v4, Landroid/graphics/RectF;->left:F

    cmpg-float v0, v15, v0

    if-gez v0, :cond_2b

    :cond_2a
    move v0, v10

    goto :goto_15

    :cond_2b
    move/from16 v0, p3

    move v3, v10

    goto :goto_15

    :cond_2c
    move/from16 p3, v0

    if-eqz v13, :cond_2d

    move/from16 v0, p3

    goto :goto_14

    :cond_2d
    move v0, v3

    goto :goto_14

    :goto_16
    add-int/2addr v0, v15

    invoke-interface {v5, v0}, LdP1;->b(I)I

    move-result v0

    const/4 v10, -0x1

    if-ne v0, v10, :cond_2f

    :cond_2e
    :goto_17
    const/4 v12, -0x1

    goto :goto_1c

    :cond_2f
    invoke-interface {v5, v0}, LdP1;->e(I)I

    move-result v3

    if-gt v3, v14, :cond_30

    goto :goto_17

    :cond_30
    if-ge v0, v14, :cond_31

    move v0, v14

    :cond_31
    if-le v3, v12, :cond_32

    goto :goto_18

    :cond_32
    move v12, v3

    :goto_18
    new-instance v3, Landroid/graphics/RectF;

    int-to-float v10, v7

    int-to-float v15, v8

    move/from16 p3, v0

    const/4 v0, 0x0

    invoke-direct {v3, v0, v10, v0, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    move/from16 v0, p3

    :cond_33
    :goto_19
    if-eqz v13, :cond_34

    add-int/lit8 v10, v12, -0x1

    sub-int/2addr v10, v9

    mul-int/lit8 v10, v10, 0x2

    aget v10, v11, v10

    goto :goto_1a

    :cond_34
    sub-int v10, v0, v9

    mul-int/lit8 v10, v10, 0x2

    aget v10, v11, v10

    :goto_1a
    iput v10, v3, Landroid/graphics/RectF;->left:F

    if-eqz v13, :cond_35

    invoke-static {v0, v9, v11}, LCg2;->O(II[F)F

    move-result v0

    goto :goto_1b

    :cond_35
    add-int/lit8 v0, v12, -0x1

    invoke-static {v0, v9, v11}, LCg2;->O(II[F)F

    move-result v0

    :goto_1b
    iput v0, v3, Landroid/graphics/RectF;->right:F

    invoke-virtual {v6, v3, v4}, Lca;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_36

    goto :goto_1c

    :cond_36
    invoke-interface {v5, v12}, LdP1;->f(I)I

    move-result v12

    const/4 v10, -0x1

    if-eq v12, v10, :cond_2e

    if-gt v12, v14, :cond_37

    goto :goto_17

    :cond_37
    invoke-interface {v5, v12}, LdP1;->b(I)I

    move-result v0

    if-ge v0, v14, :cond_33

    move v0, v14

    goto :goto_19

    :goto_1c
    move v14, v12

    :goto_1d
    if-ltz v14, :cond_38

    return v14

    :cond_38
    if-eq v1, v2, :cond_0

    add-int v1, v1, v17

    move/from16 v0, v17

    move-object/from16 v3, v18

    const/4 v10, 0x1

    goto/16 :goto_9

    :goto_1e
    return v10
.end method

.method public static V(Landroid/graphics/RectF;Landroid/graphics/RectF;Ljava/lang/String;I)Landroid/graphics/Matrix;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    iget v4, v0, Landroid/graphics/RectF;->left:F

    float-to-double v4, v4

    iget v6, v0, Landroid/graphics/RectF;->top:F

    float-to-double v6, v6

    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    move-result v8

    float-to-double v8, v8

    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    move-result v0

    float-to-double v10, v0

    iget v0, v1, Landroid/graphics/RectF;->left:F

    float-to-double v12, v0

    iget v0, v1, Landroid/graphics/RectF;->top:F

    float-to-double v14, v0

    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    move-result v0

    float-to-double v0, v0

    move-wide/from16 v16, v0

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/RectF;->height()F

    move-result v0

    float-to-double v0, v0

    move-wide/from16 p0, v0

    div-double v0, v16, v8

    move-wide/from16 v18, v4

    div-double v4, p0, v10

    mul-double v20, v18, v0

    sub-double v20, v12, v20

    mul-double v22, v6, v4

    sub-double v22, v14, v22

    move-wide/from16 v24, v6

    const/4 v6, 0x2

    const-wide/high16 v26, 0x4000000000000000L    # 2.0

    if-ne v3, v6, :cond_2

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    cmpl-double v2, v0, v2

    if-lez v2, :cond_0

    div-double v2, v16, v0

    sub-double/2addr v2, v8

    div-double v2, v2, v26

    sub-double v20, v20, v2

    div-double v2, p0, v0

    sub-double/2addr v2, v10

    :goto_0
    div-double v2, v2, v26

    sub-double v22, v22, v2

    goto :goto_1

    :cond_0
    mul-double/2addr v8, v0

    sub-double v2, v16, v8

    div-double v2, v2, v26

    sub-double v20, v20, v2

    mul-double/2addr v10, v0

    sub-double v2, p0, v10

    goto :goto_0

    :goto_1
    move-wide v4, v0

    :cond_1
    :goto_2
    move-wide/from16 v2, v20

    move-wide/from16 v6, v22

    goto/16 :goto_7

    :cond_2
    const-string v6, "none"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3

    if-nez v3, :cond_3

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    :goto_3
    move-wide v4, v0

    goto :goto_4

    :cond_3
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    const/4 v6, 0x1

    if-ne v3, v6, :cond_4

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    goto :goto_3

    :cond_4
    :goto_4
    mul-double v6, v18, v0

    sub-double/2addr v12, v6

    mul-double v6, v24, v4

    sub-double/2addr v14, v6

    const-string v3, "xMid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    mul-double v6, v8, v0

    sub-double v6, v16, v6

    div-double v6, v6, v26

    add-double/2addr v12, v6

    :cond_5
    const-string v3, "xMax"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_6

    mul-double/2addr v8, v0

    sub-double v6, v16, v8

    add-double/2addr v6, v12

    move-wide/from16 v20, v6

    goto :goto_5

    :cond_6
    move-wide/from16 v20, v12

    :goto_5
    const-string v3, "YMid"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_7

    mul-double v6, v10, v4

    sub-double v6, p0, v6

    div-double v6, v6, v26

    add-double/2addr v6, v14

    move-wide/from16 v22, v6

    goto :goto_6

    :cond_7
    move-wide/from16 v22, v14

    :goto_6
    const-string v3, "YMax"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    mul-double/2addr v10, v4

    sub-double v2, p0, v10

    add-double v22, v2, v22

    goto :goto_2

    :goto_7
    new-instance v8, Landroid/graphics/Matrix;

    invoke-direct {v8}, Landroid/graphics/Matrix;-><init>()V

    double-to-float v2, v2

    double-to-float v3, v6

    invoke-virtual {v8, v2, v3}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    double-to-float v0, v0

    double-to-float v1, v4

    invoke-virtual {v8, v0, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    return-object v8
.end method

.method public static final W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, LWo;

    invoke-direct {v0, p1}, LWo;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static X(Lh11;FFFFFJLAS1;I)Lh11;
    .locals 17

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x1

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_0

    move v4, v2

    goto :goto_0

    :cond_0
    move/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move v5, v2

    goto :goto_1

    :cond_1
    move/from16 v5, p2

    :goto_1
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_2

    move v6, v2

    goto :goto_2

    :cond_2
    move/from16 v6, p3

    :goto_2
    and-int/lit8 v1, v0, 0x20

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    move v7, v2

    goto :goto_3

    :cond_3
    move/from16 v7, p4

    :goto_3
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_4

    move v8, v2

    goto :goto_4

    :cond_4
    move/from16 v8, p5

    :goto_4
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_5

    sget-wide v1, LGd2;->b:J

    move-wide v9, v1

    goto :goto_5

    :cond_5
    move-wide/from16 v9, p6

    :goto_5
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_6

    sget-object v0, LeM;->d:Lcl0;

    move-object v11, v0

    goto :goto_6

    :cond_6
    move-object/from16 v11, p8

    :goto_6
    sget-wide v13, Lwi0;->a:J

    new-instance v3, Lsi0;

    const/4 v12, 0x0

    move-wide v15, v13

    invoke-direct/range {v3 .. v16}, Lsi0;-><init>(FFFFFJLAS1;ZJJ)V

    move-object/from16 v0, p0

    invoke-interface {v0, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    return-object v0
.end method

.method public static Y(Lh11;FFLAS1;I)Lh11;
    .locals 18

    move/from16 v0, p4

    and-int/lit8 v1, v0, 0x1

    const v2, 0x3f4ccccd    # 0.8f

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v1, :cond_0

    move v5, v3

    goto :goto_0

    :cond_0
    move v5, v2

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    move v6, v3

    goto :goto_1

    :cond_1
    move v6, v2

    :goto_1
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_2

    move v7, v3

    goto :goto_2

    :cond_2
    move/from16 v7, p1

    :goto_2
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    move v9, v1

    goto :goto_3

    :cond_3
    move/from16 v9, p2

    :goto_3
    sget-wide v10, LGd2;->b:J

    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_4

    sget-object v1, LeM;->d:Lcl0;

    move-object v12, v1

    goto :goto_4

    :cond_4
    move-object/from16 v12, p3

    :goto_4
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    :goto_5
    move v13, v0

    goto :goto_6

    :cond_5
    const/4 v0, 0x1

    goto :goto_5

    :goto_6
    sget-wide v14, Lwi0;->a:J

    new-instance v4, Lsi0;

    const/4 v8, 0x0

    move-wide/from16 v16, v14

    invoke-direct/range {v4 .. v17}, Lsi0;-><init>(FFFFFJLAS1;ZJJ)V

    move-object/from16 v0, p0

    invoke-interface {v0, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    return-object v0
.end method

.method public static final Z(LXj1;LRc0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, LXj1;->a(LRc0;)Z

    move-result p0

    return p0
.end method

.method public static final a(LB82;Lkotlin/jvm/functions/Function1;Lh11;LF92;LPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;ZIILZr0;LdG0;ZLwB;LXB;II)V
    .locals 69

    move-object/from16 v3, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p2

    move-object/from16 v14, p3

    move-object/from16 v0, p4

    move-object/from16 v1, p6

    move/from16 v15, p8

    move/from16 v2, p9

    move-object/from16 v5, p11

    move-object/from16 v4, p12

    move/from16 v6, p13

    move/from16 v7, p16

    move/from16 v8, p17

    move-object/from16 v9, p15

    check-cast v9, LfC;

    const v12, 0x1d9f981

    invoke-virtual {v9, v12}, LfC;->a0(I)LfC;

    and-int/lit8 v12, v7, 0x6

    move/from16 p15, v12

    if-nez p15, :cond_1

    invoke-virtual {v9, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_0

    const/16 v16, 0x4

    goto :goto_0

    :cond_0
    const/16 v16, 0x2

    :goto_0
    or-int v16, v7, v16

    goto :goto_1

    :cond_1
    move/from16 v16, v7

    :goto_1
    and-int/lit8 v17, v7, 0x30

    if-nez v17, :cond_3

    invoke-virtual {v9, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_2

    const/16 v17, 0x20

    goto :goto_2

    :cond_2
    const/16 v17, 0x10

    :goto_2
    or-int v16, v16, v17

    :cond_3
    const/16 v17, 0x20

    and-int/lit16 v12, v7, 0x180

    const/16 v19, 0x80

    const/16 v20, 0x100

    if-nez v12, :cond_5

    invoke-virtual {v9, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    move/from16 v12, v20

    goto :goto_3

    :cond_4
    move/from16 v12, v19

    :goto_3
    or-int v16, v16, v12

    :cond_5
    and-int/lit16 v12, v7, 0xc00

    const/16 v21, 0x400

    if-nez v12, :cond_7

    invoke-virtual {v9, v14}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_6

    const/16 v12, 0x800

    goto :goto_4

    :cond_6
    move/from16 v12, v21

    :goto_4
    or-int v16, v16, v12

    :cond_7
    and-int/lit16 v12, v7, 0x6000

    const/16 v22, 0x2000

    if-nez v12, :cond_9

    invoke-virtual {v9, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x4000

    goto :goto_5

    :cond_8
    move/from16 v12, v22

    :goto_5
    or-int v16, v16, v12

    :cond_9
    const/high16 v12, 0x30000

    and-int v24, v7, v12

    const/high16 v25, 0x20000

    const/high16 v26, 0x10000

    move-object/from16 v11, p5

    if-nez v24, :cond_b

    invoke-virtual {v9, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_a

    move/from16 v27, v25

    goto :goto_6

    :cond_a
    move/from16 v27, v26

    :goto_6
    or-int v16, v16, v27

    :cond_b
    const/high16 v27, 0x180000

    and-int v28, v7, v27

    if-nez v28, :cond_d

    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_c

    const/high16 v28, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v28, 0x80000

    :goto_7
    or-int v16, v16, v28

    :cond_d
    const/high16 v28, 0xc00000

    and-int v28, v7, v28

    move-object/from16 v11, p7

    if-nez v28, :cond_f

    invoke-virtual {v9, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_e

    const/high16 v28, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v28, 0x400000

    :goto_8
    or-int v16, v16, v28

    :cond_f
    const/high16 v28, 0x6000000

    and-int v28, v7, v28

    if-nez v28, :cond_11

    invoke-virtual {v9, v15}, LfC;->g(Z)Z

    move-result v28

    if-eqz v28, :cond_10

    const/high16 v28, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v28, 0x2000000

    :goto_9
    or-int v16, v16, v28

    :cond_11
    const/high16 v28, 0x30000000

    and-int v28, v7, v28

    if-nez v28, :cond_13

    invoke-virtual {v9, v2}, LfC;->d(I)Z

    move-result v28

    if-eqz v28, :cond_12

    const/high16 v28, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v28, 0x10000000

    :goto_a
    or-int v16, v16, v28

    :cond_13
    and-int/lit8 v28, v8, 0x6

    move/from16 v11, p10

    if-nez v28, :cond_15

    invoke-virtual {v9, v11}, LfC;->d(I)Z

    move-result v28

    if-eqz v28, :cond_14

    const/16 v28, 0x4

    goto :goto_b

    :cond_14
    const/16 v28, 0x2

    :goto_b
    or-int v28, v8, v28

    goto :goto_c

    :cond_15
    move/from16 v28, v8

    :goto_c
    and-int/lit8 v29, v8, 0x30

    if-nez v29, :cond_17

    invoke-virtual {v9, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v29

    if-eqz v29, :cond_16

    move/from16 v29, v17

    goto :goto_d

    :cond_16
    const/16 v29, 0x10

    :goto_d
    or-int v28, v28, v29

    :cond_17
    move/from16 v29, v12

    and-int/lit16 v12, v8, 0x180

    if-nez v12, :cond_19

    invoke-virtual {v9, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_18

    move/from16 v19, v20

    :cond_18
    or-int v28, v28, v19

    :cond_19
    and-int/lit16 v12, v8, 0xc00

    if-nez v12, :cond_1b

    invoke-virtual {v9, v6}, LfC;->g(Z)Z

    move-result v12

    if-eqz v12, :cond_1a

    const/16 v21, 0x800

    :cond_1a
    or-int v28, v28, v21

    :cond_1b
    and-int/lit16 v12, v8, 0x6000

    const/4 v11, 0x0

    if-nez v12, :cond_1d

    invoke-virtual {v9, v11}, LfC;->g(Z)Z

    move-result v12

    if-eqz v12, :cond_1c

    const/16 v22, 0x4000

    :cond_1c
    or-int v28, v28, v22

    :cond_1d
    and-int v12, v8, v29

    if-nez v12, :cond_1f

    move-object/from16 v12, p14

    invoke-virtual {v9, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_1e

    goto :goto_e

    :cond_1e
    move/from16 v25, v26

    :goto_e
    or-int v28, v28, v25

    goto :goto_f

    :cond_1f
    move-object/from16 v12, p14

    :goto_f
    or-int v11, v28, v27

    const v20, 0x12492493

    and-int v13, v16, v20

    const v1, 0x12492492

    if-ne v13, v1, :cond_21

    const v1, 0x92493

    and-int/2addr v1, v11

    const v13, 0x92492

    if-eq v1, v13, :cond_20

    goto :goto_10

    :cond_20
    const/4 v1, 0x0

    goto :goto_11

    :cond_21
    :goto_10
    const/4 v1, 0x1

    :goto_11
    and-int/lit8 v13, v16, 0x1

    invoke-virtual {v9, v13, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_7b

    invoke-virtual {v9}, LfC;->T()V

    and-int/lit8 v1, v7, 0x1

    if-eqz v1, :cond_23

    invoke-virtual {v9}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_22

    goto :goto_12

    :cond_22
    invoke-virtual {v9}, LfC;->R()V

    :cond_23
    :goto_12
    invoke-virtual {v9}, LfC;->q()V

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v13, LWB;->a:LZ81;

    if-ne v1, v13, :cond_24

    new-instance v1, LZa0;

    invoke-direct {v1}, LZa0;-><init>()V

    invoke-virtual {v9, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    check-cast v1, LZa0;

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v13, :cond_25

    sget-object v6, LbN0;->a:LaN0;

    new-instance v6, LQ9;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v9, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_25
    check-cast v6, LQ9;

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v13, :cond_26

    new-instance v7, LO82;

    invoke-direct {v7, v6}, LO82;-><init>(LUo1;)V

    invoke-virtual {v9, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_26
    check-cast v7, LO82;

    move-object/from16 v22, v6

    sget-object v6, LTC;->h:LD02;

    invoke-virtual {v9, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LcR;

    move-object/from16 v25, v6

    sget-object v6, LTC;->k:LD02;

    invoke-virtual {v9, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LHb0;

    move-object/from16 v26, v6

    sget-object v6, LA92;->a:LYC;

    invoke-virtual {v9, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz92;

    move-object/from16 v27, v7

    iget-wide v6, v6, Lz92;->b:J

    sget-object v8, LTC;->i:LD02;

    invoke-virtual {v9, v8}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LSa0;

    sget-object v12, LTC;->t:LD02;

    invoke-virtual {v9, v12}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljt2;

    move-object/from16 v28, v12

    sget-object v12, LTC;->p:LD02;

    invoke-virtual {v9, v12}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LuX1;

    const/4 v14, 0x1

    if-ne v2, v14, :cond_27

    if-nez v15, :cond_27

    iget-boolean v14, v5, LZr0;->a:Z

    if-eqz v14, :cond_27

    sget-object v14, LFg1;->b:LFg1;

    goto :goto_13

    :cond_27
    sget-object v14, LFg1;->a:LFg1;

    :goto_13
    const v2, -0xcbd7bf2

    invoke-virtual {v9, v2}, LfC;->Y(I)V

    filled-new-array {v14}, [Ljava/lang/Object;

    move-result-object v2

    sget-object v15, Le82;->g:LPH1;

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v9, v5}, LfC;->d(I)Z

    move-result v5

    move/from16 v29, v5

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v29, :cond_29

    if-ne v5, v13, :cond_28

    goto :goto_14

    :cond_28
    move/from16 v29, v11

    goto :goto_15

    :cond_29
    :goto_14
    new-instance v5, LfG;

    move/from16 v29, v11

    const/4 v11, 0x1

    invoke-direct {v5, v14, v11}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v9, v5}, LfC;->j0(Ljava/lang/Object;)V

    :goto_15
    check-cast v5, Lte0;

    const/4 v11, 0x0

    invoke-static {v2, v15, v5, v9, v11}, LC90;->W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le82;

    invoke-virtual {v9, v11}, LfC;->p(Z)V

    iget-object v5, v2, Le82;->f:LOl1;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LFg1;

    if-eq v5, v14, :cond_2b

    new-instance v0, Ljava/lang/IllegalArgumentException;

    sget-object v1, LFg1;->a:LFg1;

    if-ne v14, v1, :cond_2a

    const-string v1, "only single-line, non-wrap text fields can scroll horizontally"

    goto :goto_16

    :cond_2a
    const-string v1, "single-line, non-wrap text fields can only scroll horizontally"

    :goto_16
    const-string v2, "Mismatching scroller orientation; "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2b
    and-int/lit8 v11, v16, 0xe

    const/4 v5, 0x4

    if-ne v11, v5, :cond_2c

    const/4 v14, 0x1

    goto :goto_17

    :cond_2c
    const/4 v14, 0x0

    :goto_17
    const v30, 0xe000

    and-int v15, v16, v30

    const/16 v5, 0x4000

    if-ne v15, v5, :cond_2d

    const/4 v5, 0x1

    goto :goto_18

    :cond_2d
    const/4 v5, 0x0

    :goto_18
    or-int/2addr v5, v14

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    const/16 v15, 0x8

    if-nez v5, :cond_2f

    if-ne v14, v13, :cond_2e

    goto :goto_19

    :cond_2e
    move-object/from16 v31, v1

    move-object/from16 v32, v2

    move-wide/from16 v37, v6

    goto/16 :goto_1b

    :cond_2f
    :goto_19
    iget-object v5, v3, LB82;->a:Lwd;

    invoke-static {v0, v5}, Lvl2;->a(LPp2;Lwd;)LMd2;

    move-result-object v5

    iget-object v14, v3, LB82;->c:Lv92;

    if-eqz v14, :cond_30

    move-object/from16 v31, v1

    move-object/from16 v32, v2

    iget-wide v1, v14, Lv92;->a:J

    iget-object v14, v5, LMd2;->b:Lvd1;

    sget v16, Lv92;->c:I

    move-wide/from16 v33, v1

    shr-long v1, v33, v17

    long-to-int v1, v1

    invoke-interface {v14, v1}, Lvd1;->N(I)I

    move-result v1

    const-wide v35, 0xffffffffL

    move-wide/from16 v37, v6

    and-long v6, v33, v35

    long-to-int v2, v6

    invoke-interface {v14, v2}, Lvd1;->N(I)I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    new-instance v2, Lud;

    iget-object v5, v5, LMd2;->a:Lwd;

    invoke-direct {v2, v5}, Lud;-><init>(Lwd;)V

    new-instance v39, LPX1;

    const/16 v57, 0x0

    const v58, 0xefff

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v49, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const-wide/16 v54, 0x0

    sget-object v56, Lv72;->c:Lv72;

    invoke-direct/range {v39 .. v58}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    move-object/from16 v5, v39

    new-instance v7, Ltd;

    invoke-direct {v7, v5, v6, v1, v15}, Ltd;-><init>(Lsd;III)V

    iget-object v1, v2, Lud;->c:Ljava/util/ArrayList;

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lud;->e()Lwd;

    move-result-object v1

    new-instance v2, LMd2;

    invoke-direct {v2, v1, v14}, LMd2;-><init>(Lwd;Lvd1;)V

    move-object v14, v2

    goto :goto_1a

    :cond_30
    move-object/from16 v31, v1

    move-object/from16 v32, v2

    move-wide/from16 v37, v6

    move-object v14, v5

    :goto_1a
    invoke-virtual {v9, v14}, LfC;->j0(Ljava/lang/Object;)V

    :goto_1b
    move-object v1, v14

    check-cast v1, LMd2;

    iget-object v2, v1, LMd2;->a:Lwd;

    iget-object v6, v1, LMd2;->b:Lvd1;

    invoke-virtual {v9}, LfC;->x()LND1;

    move-result-object v5

    if-eqz v5, :cond_7a

    iget v7, v5, LND1;->b:I

    const/16 v20, 0x1

    or-int/lit8 v7, v7, 0x1

    iput v7, v5, LND1;->b:I

    invoke-virtual {v9, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v7, :cond_32

    if-ne v14, v13, :cond_31

    goto :goto_1c

    :cond_31
    move/from16 v15, p8

    move-object/from16 p15, v1

    move-object v1, v13

    move-object v7, v14

    move-object/from16 v12, v25

    move-object/from16 v13, v26

    move-object/from16 v14, p3

    move/from16 v25, v11

    move-object v11, v2

    goto :goto_1d

    :cond_32
    :goto_1c
    new-instance v7, LeN0;

    move-object v14, v12

    new-instance v12, Ly72;

    const/16 v16, 0x10

    const/16 v18, 0x0

    move/from16 v15, p8

    move-object/from16 p15, v1

    move-object v1, v13

    move-object/from16 v16, v25

    move-object/from16 v17, v26

    move-object v13, v2

    move-object v2, v14

    move-object/from16 v14, p3

    invoke-direct/range {v12 .. v18}, Ly72;-><init>(Lwd;LF92;ZLcR;LHb0;I)V

    move/from16 v25, v11

    move-object v0, v12

    move-object v11, v13

    move-object/from16 v12, v16

    move-object/from16 v13, v17

    invoke-direct {v7, v0, v5, v2}, LeN0;-><init>(Ly72;LND1;LuX1;)V

    invoke-virtual {v9, v7}, LfC;->j0(Ljava/lang/Object;)V

    :goto_1d
    move-object v2, v7

    check-cast v2, LeN0;

    iget-object v0, v3, LB82;->a:Lwd;

    move-object v7, v6

    iget-wide v5, v3, LB82;->b:J

    iput-object v10, v2, LeN0;->u:Lkotlin/jvm/functions/Function1;

    move-object/from16 v26, v9

    move-wide/from16 v9, v37

    iput-wide v9, v2, LeN0;->z:J

    iget-object v9, v2, LeN0;->r:LbG0;

    iput-object v4, v9, LbG0;->b:LdG0;

    iput-object v8, v9, LbG0;->c:LSa0;

    iput-object v0, v2, LeN0;->j:Lwd;

    iget-object v0, v2, LeN0;->a:Ly72;

    iget-object v9, v0, Ly72;->a:Lwd;

    invoke-static {v9, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_33

    iget-object v9, v0, Ly72;->b:LF92;

    invoke-static {v9, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_33

    iget-boolean v9, v0, Ly72;->e:Z

    if-ne v9, v15, :cond_33

    iget v9, v0, Ly72;->f:I

    const/4 v10, 0x1

    if-ne v9, v10, :cond_33

    iget v9, v0, Ly72;->c:I

    const v10, 0x7fffffff

    if-ne v9, v10, :cond_33

    iget v9, v0, Ly72;->d:I

    const/4 v10, 0x1

    if-ne v9, v10, :cond_33

    iget-object v9, v0, Ly72;->g:LcR;

    invoke-static {v9, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_33

    iget-object v9, v0, Ly72;->i:Ljava/util/List;

    sget-object v10, Ls00;->a:Ls00;

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_33

    iget-object v9, v0, Ly72;->h:LHb0;

    if-eq v9, v13, :cond_34

    :cond_33
    move-object/from16 v16, v12

    goto :goto_1e

    :cond_34
    move-object/from16 v16, v12

    goto :goto_1f

    :goto_1e
    new-instance v12, Ly72;

    const/16 v18, 0x0

    move-object/from16 v17, v13

    move-object v13, v11

    invoke-direct/range {v12 .. v18}, Ly72;-><init>(Lwd;LF92;ZLcR;LHb0;I)V

    move-object v0, v12

    :goto_1f
    iget-object v9, v2, LeN0;->a:Ly72;

    const/4 v10, 0x1

    if-eq v9, v0, :cond_35

    iput-boolean v10, v2, LeN0;->p:Z

    :cond_35
    iput-object v0, v2, LeN0;->a:Ly72;

    iget-object v0, v2, LeN0;->d:Lgz2;

    iget-object v9, v2, LeN0;->e:LR82;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v11, v3, LB82;->c:Lv92;

    iget-object v12, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v12, Lbj;

    invoke-virtual {v12}, Lbj;->c()Lv92;

    move-result-object v12

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    iget-object v13, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v13, LB82;

    iget-object v13, v13, LB82;->a:Lwd;

    iget-object v13, v13, Lwd;->b:Ljava/lang/String;

    iget-object v15, v3, LB82;->a:Lwd;

    iget-object v10, v15, Lwd;->b:Ljava/lang/String;

    invoke-static {v13, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_36

    new-instance v10, Lbj;

    invoke-direct {v10, v15, v5, v6}, Lbj;-><init>(Lwd;J)V

    iput-object v10, v0, Lgz2;->c:Ljava/lang/Object;

    move-object/from16 v17, v7

    move-object v13, v8

    const/4 v7, 0x1

    :goto_20
    const/4 v8, 0x0

    goto :goto_21

    :cond_36
    iget-object v10, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v10, LB82;

    move-object/from16 v17, v7

    move-object v13, v8

    iget-wide v7, v10, LB82;->b:J

    invoke-static {v7, v8, v5, v6}, Lv92;->b(JJ)Z

    move-result v7

    if-nez v7, :cond_37

    iget-object v7, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v7, Lbj;

    invoke-static {v5, v6}, Lv92;->f(J)I

    move-result v8

    invoke-static {v5, v6}, Lv92;->e(J)I

    move-result v10

    invoke-virtual {v7, v8, v10}, Lbj;->f(II)V

    const/4 v7, 0x0

    const/4 v8, 0x1

    goto :goto_21

    :cond_37
    const/4 v7, 0x0

    goto :goto_20

    :goto_21
    const/4 v10, -0x1

    if-nez v11, :cond_38

    iget-object v11, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v11, Lbj;

    iput v10, v11, Lbj;->d:I

    iput v10, v11, Lbj;->e:I

    goto :goto_22

    :cond_38
    iget-wide v10, v11, Lv92;->a:J

    invoke-static {v10, v11}, Lv92;->c(J)Z

    move-result v18

    if-nez v18, :cond_39

    iget-object v15, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v15, Lbj;

    invoke-static {v10, v11}, Lv92;->f(J)I

    move-result v4

    invoke-static {v10, v11}, Lv92;->e(J)I

    move-result v10

    invoke-virtual {v15, v4, v10}, Lbj;->e(II)V

    :cond_39
    :goto_22
    const-wide/16 v10, 0x0

    const/4 v4, 0x0

    if-nez v7, :cond_3b

    if-nez v8, :cond_3a

    if-nez v12, :cond_3a

    goto :goto_23

    :cond_3a
    move-object v7, v3

    goto :goto_24

    :cond_3b
    :goto_23
    iget-object v7, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v7, Lbj;

    const/4 v8, -0x1

    iput v8, v7, Lbj;->d:I

    iput v8, v7, Lbj;->e:I

    const/4 v15, 0x3

    invoke-static {v3, v4, v10, v11, v15}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v7

    :goto_24
    iget-object v8, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v8, LB82;

    iput-object v7, v0, Lgz2;->b:Ljava/lang/Object;

    if-eqz v9, :cond_3c

    invoke-virtual {v9, v8, v7}, LR82;->a(LB82;LB82;)V

    :cond_3c
    invoke-virtual/range {v26 .. v26}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3d

    new-instance v0, LNi2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v7, v26

    invoke-virtual {v7, v0}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_25

    :cond_3d
    move-object/from16 v7, v26

    :goto_25
    move-object v12, v0

    check-cast v12, LNi2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-boolean v0, v12, LNi2;->e:Z

    if-nez v0, :cond_3f

    iget-object v0, v12, LNi2;->d:Ljava/lang/Long;

    if-eqz v0, :cond_3e

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    :cond_3e
    const/16 v0, 0x1388

    move-wide/from16 v33, v5

    int-to-long v4, v0

    add-long/2addr v10, v4

    cmp-long v0, v8, v10

    if-lez v0, :cond_40

    goto :goto_26

    :cond_3f
    move-wide/from16 v33, v5

    :goto_26
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v12, LNi2;->d:Ljava/lang/Long;

    invoke-virtual {v12, v3}, LNi2;->a(LB82;)V

    :cond_40
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_41

    invoke-static {v7}, LGz0;->H(LXB;)LSG;

    move-result-object v0

    invoke-virtual {v7, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_41
    move-object v8, v0

    check-cast v8, LSG;

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_42

    new-instance v0, LAq;

    invoke-direct {v0}, LAq;-><init>()V

    invoke-virtual {v7, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_42
    move-object v9, v0

    check-cast v9, Lxq;

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_43

    new-instance v0, Lq82;

    invoke-direct {v0, v12}, Lq82;-><init>(LNi2;)V

    invoke-virtual {v7, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_43
    move-object v4, v0

    check-cast v4, Lq82;

    move-object/from16 v5, v17

    iput-object v5, v4, Lq82;->b:Lvd1;

    move-object/from16 v0, p4

    iput-object v0, v4, Lq82;->f:LPp2;

    iget-object v10, v2, LeN0;->v:LjG;

    iput-object v10, v4, Lq82;->c:Lkotlin/jvm/functions/Function1;

    iput-object v2, v4, Lq82;->d:LeN0;

    iget-object v10, v4, Lq82;->e:LOl1;

    invoke-virtual {v10, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    new-instance v10, Lv92;

    move-object/from16 v26, v7

    move-wide/from16 v6, v33

    invoke-direct {v10, v6, v7}, Lv92;-><init>(J)V

    iput-object v10, v4, Lq82;->w:Lv92;

    sget-object v6, LTC;->f:LD02;

    move-object/from16 v7, v26

    invoke-virtual {v7, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lay;

    iput-object v6, v4, Lq82;->h:Lay;

    iput-object v8, v4, Lq82;->i:LSG;

    sget-object v6, LTC;->q:LD02;

    invoke-virtual {v7, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LG92;

    sget-object v6, LTC;->l:LD02;

    invoke-virtual {v7, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Luj0;

    iput-object v6, v4, Lq82;->k:Luj0;

    move-object/from16 v6, v31

    iput-object v6, v4, Lq82;->l:LZa0;

    iget-object v10, v4, Lq82;->m:LOl1;

    const/16 v17, 0x1

    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v10, v11}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v10, v4, Lq82;->n:LOl1;

    invoke-static/range {p13 .. p13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    invoke-virtual {v10, v11}, LOl1;->setValue(Ljava/lang/Object;)V

    const v10, 0x753a5109

    invoke-virtual {v7, v10}, LfC;->Y(I)V

    sget-object v10, LnP1;->a:LnP1;

    iget-object v10, v14, LF92;->a:LPX1;

    iget-object v10, v10, LPX1;->k:LJQ0;

    sget-object v11, LPo1;->a:LD02;

    sget-object v11, LnP1;->a:LnP1;

    const v15, 0x19a9604b

    invoke-virtual {v7, v15}, LfC;->Y(I)V

    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-ge v15, v0, :cond_44

    const/4 v0, 0x0

    invoke-virtual {v7, v0}, LfC;->p(Z)V

    move v11, v0

    const/4 v0, 0x0

    goto :goto_27

    :cond_44
    sget-object v0, LP8;->b:LD02;

    invoke-virtual {v7, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    sget-object v15, LPo1;->a:LD02;

    invoke-virtual {v7, v15}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LHG;

    invoke-virtual {v7, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    invoke-virtual {v7, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v31

    or-int v18, v18, v31

    invoke-virtual {v7, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v31

    or-int v18, v18, v31

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v18, :cond_45

    if-ne v3, v1, :cond_46

    :cond_45
    sget-object v3, LPo1;->b:LOo1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LNo1;

    invoke-direct {v3, v15, v0, v11, v10}, LNo1;-><init>(LHG;Landroid/content/Context;LnP1;LJQ0;)V

    invoke-virtual {v7, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_46
    move-object v0, v3

    check-cast v0, LNo1;

    const/4 v11, 0x0

    invoke-virtual {v7, v11}, LfC;->p(Z)V

    :goto_27
    iput-object v0, v4, Lq82;->j:LNo1;

    invoke-virtual {v7, v11}, LfC;->p(Z)V

    invoke-virtual {v2}, LeN0;->b()Z

    invoke-virtual {v7, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v10, v29

    and-int/lit16 v11, v10, 0x1c00

    const/16 v3, 0x800

    if-ne v11, v3, :cond_47

    const/4 v3, 0x1

    goto :goto_28

    :cond_47
    const/4 v3, 0x0

    :goto_28
    or-int/2addr v0, v3

    and-int v15, v10, v30

    const/16 v3, 0x4000

    if-ne v15, v3, :cond_48

    const/4 v3, 0x1

    goto :goto_29

    :cond_48
    const/4 v3, 0x0

    :goto_29
    or-int/2addr v0, v3

    move-object/from16 v3, v27

    invoke-virtual {v7, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    or-int v0, v0, v18

    move/from16 v18, v0

    move/from16 v29, v10

    move/from16 v10, v25

    const/4 v0, 0x4

    if-ne v10, v0, :cond_49

    const/16 v21, 0x1

    goto :goto_2a

    :cond_49
    const/16 v21, 0x0

    :goto_2a
    or-int v18, v18, v21

    and-int/lit8 v21, v29, 0x70

    move-object/from16 v25, v12

    xor-int/lit8 v12, v21, 0x30

    move-object/from16 v21, v13

    const/16 v13, 0x20

    move-object/from16 v0, p11

    if-le v12, v13, :cond_4a

    invoke-virtual {v7, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v30

    if-nez v30, :cond_4b

    :cond_4a
    and-int/lit8 v0, v29, 0x30

    if-ne v0, v13, :cond_4c

    :cond_4b
    const/4 v0, 0x1

    goto :goto_2b

    :cond_4c
    const/4 v0, 0x0

    :goto_2b
    or-int v0, v18, v0

    invoke-virtual {v7, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    or-int v0, v0, v18

    invoke-virtual {v7, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    or-int v0, v0, v18

    invoke-virtual {v7, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    or-int v0, v0, v18

    invoke-virtual {v7, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v18

    or-int v0, v0, v18

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_4e

    if-ne v13, v1, :cond_4d

    goto :goto_2c

    :cond_4d
    move-object v14, v7

    move-object/from16 v27, v9

    move/from16 v18, v10

    move-object v0, v13

    move-object/from16 v60, v21

    move-object/from16 v59, v22

    move-object/from16 v61, v28

    move-object/from16 v62, v32

    move-object/from16 v7, p0

    move-object/from16 v13, p6

    move-object/from16 v21, p15

    move-object v9, v5

    move-object v10, v6

    move/from16 v22, v11

    move-object/from16 v5, p11

    move-object v11, v1

    move-object v1, v2

    move-object v2, v8

    move/from16 v8, p13

    goto :goto_2d

    :cond_4e
    :goto_2c
    new-instance v0, LmG;

    move-object/from16 v13, p6

    move-object v14, v7

    move/from16 v18, v10

    move-object/from16 v60, v21

    move-object/from16 v59, v22

    move-object/from16 v61, v28

    move-object/from16 v62, v32

    move-object/from16 v21, p15

    move-object v7, v4

    move-object v10, v6

    move/from16 v22, v11

    move-object/from16 v4, p0

    move-object v11, v1

    move-object v1, v2

    move-object v6, v5

    move-object/from16 v5, p11

    move/from16 v2, p13

    invoke-direct/range {v0 .. v9}, LmG;-><init>(LeN0;ZLO82;LB82;LZr0;Lvd1;Lq82;LSG;Lxq;)V

    move-object/from16 v27, v8

    move v8, v2

    move-object/from16 v2, v27

    move-object/from16 v27, v7

    move-object v7, v4

    move-object/from16 v4, v27

    move-object/from16 v27, v9

    move-object v9, v6

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_2d
    check-cast v0, Lkotlin/jvm/functions/Function1;

    sget-object v6, Le11;->a:Le11;

    move-object/from16 v28, v2

    invoke-static {v6, v10}, LFB1;->b0(Lh11;LZa0;)Lh11;

    move-result-object v2

    invoke-static {v2, v0}, LR81;->M(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    invoke-static {v0, v8, v13}, LIK1;->b0(Lh11;ZLs31;)Lh11;

    move-result-object v0

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v2, v14}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v2

    invoke-virtual {v14, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v30

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v31

    or-int v30, v30, v31

    invoke-virtual {v14, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v31

    or-int v30, v30, v31

    invoke-virtual {v14, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v31

    or-int v30, v30, v31

    move-object/from16 v31, v0

    const/16 v0, 0x20

    if-le v12, v0, :cond_50

    invoke-virtual {v14, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v32

    if-nez v32, :cond_4f

    goto :goto_2e

    :cond_4f
    move-object/from16 v32, v1

    goto :goto_2f

    :cond_50
    :goto_2e
    move-object/from16 v32, v1

    and-int/lit8 v1, v29, 0x30

    if-ne v1, v0, :cond_51

    :goto_2f
    const/4 v0, 0x1

    goto :goto_30

    :cond_51
    const/4 v0, 0x0

    :goto_30
    or-int v0, v30, v0

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_53

    if-ne v1, v11, :cond_52

    goto :goto_31

    :cond_52
    move-object v0, v1

    move-object/from16 v30, v10

    move-object/from16 v63, v28

    move-object/from16 v64, v31

    move-object/from16 v1, v32

    move-object/from16 v28, v2

    move-object v10, v6

    move-object v6, v3

    goto :goto_32

    :cond_53
    :goto_31
    new-instance v0, LnG;

    move-object v1, v6

    const/4 v6, 0x0

    move-object/from16 v30, v10

    move-object/from16 v63, v28

    move-object/from16 v64, v31

    move-object v10, v1

    move-object/from16 v1, v32

    invoke-direct/range {v0 .. v6}, LnG;-><init>(LeN0;LV31;LO82;Lq82;LZr0;LyF;)V

    move-object/from16 v28, v2

    move-object v6, v3

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_32
    check-cast v0, Lkotlin/jvm/functions/Function2;

    sget-object v2, LTi2;->a:LTi2;

    invoke-static {v14, v2, v0}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_54

    if-ne v2, v11, :cond_55

    :cond_54
    new-instance v2, LjG;

    const/4 v0, 0x1

    invoke-direct {v2, v1, v0}, LjG;-><init>(LeN0;I)V

    invoke-virtual {v14, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_55
    check-cast v2, Lkotlin/jvm/functions/Function1;

    const v0, 0x845fed

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lr9;

    const/4 v5, 0x4

    invoke-direct {v3, v2, v5}, Lr9;-><init>(Ljava/lang/Object;I)V

    invoke-static {v10, v0, v3}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v0

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    const/16 v3, 0x4000

    if-ne v15, v3, :cond_56

    const/4 v3, 0x1

    goto :goto_33

    :cond_56
    const/4 v3, 0x0

    :goto_33
    or-int/2addr v2, v3

    move/from16 v15, v22

    const/16 v3, 0x800

    if-ne v15, v3, :cond_57

    const/4 v3, 0x1

    goto :goto_34

    :cond_57
    const/4 v3, 0x0

    :goto_34
    or-int/2addr v2, v3

    invoke-virtual {v14, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v14, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_58

    if-ne v3, v11, :cond_59

    :cond_58
    move-object v2, v0

    goto :goto_35

    :cond_59
    move-object v8, v0

    move-object v5, v9

    goto :goto_36

    :goto_35
    new-instance v0, LcG;

    move v3, v8

    move-object v5, v9

    move-object v8, v2

    move-object/from16 v2, v30

    invoke-direct/range {v0 .. v5}, LcG;-><init>(LeN0;LZa0;ZLq82;Lvd1;)V

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v0

    :goto_36
    check-cast v3, Lkotlin/jvm/functions/Function1;

    if-eqz p13, :cond_5a

    new-instance v0, LqF;

    const/16 v9, 0x8

    invoke-direct {v0, v9, v3, v13}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v8, v0}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v0

    goto :goto_37

    :cond_5a
    const/16 v9, 0x8

    move-object v0, v8

    :goto_37
    iget-object v2, v4, Lq82;->A:LiV1;

    iget-object v3, v4, Lq82;->z:Lo82;

    invoke-virtual {v14, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v8, :cond_5b

    if-ne v9, v11, :cond_5c

    :cond_5b
    new-instance v9, Lr9;

    const/4 v8, 0x2

    invoke-direct {v9, v4, v8}, Lr9;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v14, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5c
    check-cast v9, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    new-instance v8, LQ32;

    move-object/from16 v22, v6

    const/4 v6, 0x4

    invoke-direct {v8, v2, v3, v9, v6}, LQ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    invoke-interface {v0, v8}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    sget-object v2, LSp1;->a:LZ81;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LyB2;->e:Lpa;

    invoke-static {v0, v2}, LU51;->G(Lh11;Lpa;)Lh11;

    move-result-object v8

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v9, v18

    if-ne v9, v6, :cond_5d

    const/4 v2, 0x1

    goto :goto_38

    :cond_5d
    const/4 v2, 0x0

    :goto_38
    or-int/2addr v0, v2

    invoke-virtual {v14, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_5f

    if-ne v2, v11, :cond_5e

    goto :goto_39

    :cond_5e
    move v0, v15

    goto :goto_3a

    :cond_5f
    :goto_39
    new-instance v2, LIb;

    const/4 v0, 0x3

    invoke-direct {v2, v1, v7, v5, v0}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move v0, v15

    invoke-virtual {v14, v2}, LfC;->j0(Ljava/lang/Object;)V

    :goto_3a
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v2}, Luh0;->r(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v18

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    const/16 v3, 0x800

    if-ne v0, v3, :cond_60

    const/4 v0, 0x1

    goto :goto_3b

    :cond_60
    const/4 v0, 0x0

    :goto_3b
    or-int/2addr v0, v2

    move-object/from16 v3, v61

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v14, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    const/4 v6, 0x4

    if-ne v9, v6, :cond_61

    const/4 v2, 0x1

    goto :goto_3c

    :cond_61
    const/4 v2, 0x0

    :goto_3c
    or-int/2addr v0, v2

    invoke-virtual {v14, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_63

    if-ne v2, v11, :cond_62

    goto :goto_3d

    :cond_62
    move-object/from16 v61, v3

    move-object v6, v5

    goto :goto_3e

    :cond_63
    :goto_3d
    new-instance v0, LdG;

    move/from16 v2, p13

    move-object v6, v5

    move-object v5, v7

    invoke-direct/range {v0 .. v6}, LdG;-><init>(LeN0;ZLjt2;Lq82;LB82;Lvd1;)V

    move-object/from16 v61, v3

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v0

    :goto_3e
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v2}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v23

    move-object/from16 v0, p4

    instance-of v5, v0, Lim1;

    new-instance v0, LvG;

    move-object/from16 v2, p0

    move-object v3, v1

    move-object v7, v4

    move-object/from16 v65, v8

    move v13, v9

    move-object/from16 v1, v21

    move-object/from16 v15, v22

    move-object/from16 v9, v30

    move-object/from16 v8, p11

    move/from16 v4, p13

    invoke-direct/range {v0 .. v9}, LvG;-><init>(LMd2;LB82;LeN0;ZZLvd1;Lq82;LZr0;LZa0;)V

    move-object v9, v0

    move-object v1, v3

    if-eqz p13, :cond_65

    move-object/from16 v0, v61

    check-cast v0, LQM0;

    iget-object v0, v0, LQM0;->a:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_65

    iget-object v0, v1, LeN0;->A:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv92;

    iget-wide v2, v0, Lv92;->a:J

    invoke-static {v2, v3}, Lv92;->c(J)Z

    move-result v0

    if-eqz v0, :cond_65

    iget-object v0, v1, LeN0;->B:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv92;

    iget-wide v2, v0, Lv92;->a:J

    invoke-static {v2, v3}, Lv92;->c(J)Z

    move-result v0

    if-nez v0, :cond_64

    goto :goto_3f

    :cond_64
    const/4 v0, 0x1

    goto :goto_40

    :cond_65
    :goto_3f
    const/4 v0, 0x0

    :goto_40
    if-eqz v0, :cond_66

    new-instance v0, LFL0;

    const/4 v5, 0x3

    move-object/from16 v3, p0

    move-object v2, v1

    move-object v4, v6

    move-object/from16 v1, p7

    invoke-direct/range {v0 .. v5}, LFL0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v1, v2

    invoke-static {v10, v0}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v0

    move-object/from16 v21, v0

    goto :goto_41

    :cond_66
    move-object/from16 v21, v10

    :goto_41
    invoke-virtual {v14, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_67

    if-ne v2, v11, :cond_68

    :cond_67
    new-instance v2, LbG;

    const/4 v0, 0x0

    invoke-direct {v2, v7, v0}, LbG;-><init>(Lq82;I)V

    invoke-virtual {v14, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_68
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v7, v2, v14}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v14, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    const/4 v5, 0x4

    if-ne v13, v5, :cond_69

    const/4 v2, 0x1

    goto :goto_42

    :cond_69
    const/4 v2, 0x0

    :goto_42
    or-int/2addr v0, v2

    const/16 v13, 0x20

    if-le v12, v13, :cond_6a

    invoke-virtual {v14, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6b

    :cond_6a
    and-int/lit8 v2, v29, 0x30

    if-ne v2, v13, :cond_6c

    :cond_6b
    const/4 v2, 0x1

    goto :goto_43

    :cond_6c
    const/4 v2, 0x0

    :goto_43
    or-int/2addr v0, v2

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_6e

    if-ne v2, v11, :cond_6d

    goto :goto_44

    :cond_6d
    move-object v12, v8

    goto :goto_45

    :cond_6e
    :goto_44
    new-instance v0, LiG;

    const/4 v5, 0x0

    move-object/from16 v3, p0

    move-object v4, v8

    move-object v2, v15

    invoke-direct/range {v0 .. v5}, LiG;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object v12, v4

    invoke-virtual {v14, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v0

    :goto_45
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v12, v2, v14}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    iget-object v8, v1, LeN0;->v:LjG;

    move/from16 v13, p9

    const/4 v0, 0x1

    if-ne v13, v0, :cond_6f

    const/4 v5, 0x1

    :goto_46
    move-object v0, v9

    goto :goto_47

    :cond_6f
    const/4 v5, 0x0

    goto :goto_46

    :goto_47
    iget v9, v12, LZr0;->e:I

    move-object v2, v0

    new-instance v0, LV72;

    move-object/from16 v3, p0

    move/from16 v15, p13

    move-object v13, v2

    move-object v2, v7

    move/from16 v4, v17

    move-object/from16 v7, v25

    invoke-direct/range {v0 .. v9}, LV72;-><init>(LeN0;Lq82;LB82;ZZLvd1;LNi2;Lkotlin/jvm/functions/Function1;I)V

    move-object v4, v2

    invoke-static {v10, v0}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v0

    iget v2, v12, LZr0;->d:I

    const/4 v3, 0x7

    if-ne v2, v3, :cond_70

    goto :goto_48

    :cond_70
    const/16 v9, 0x8

    if-ne v2, v9, :cond_71

    :goto_48
    const/4 v2, 0x0

    goto :goto_49

    :cond_71
    const/4 v2, 0x1

    :goto_49
    invoke-interface/range {v28 .. v28}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-virtual {v14, v2}, LfC;->g(Z)Z

    move-result v5

    move-object/from16 v7, v59

    invoke-virtual {v14, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v5, v8

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v5, :cond_73

    if-ne v8, v11, :cond_72

    goto :goto_4a

    :cond_72
    const/4 v5, 0x1

    goto :goto_4b

    :cond_73
    :goto_4a
    new-instance v8, LrF;

    const/4 v5, 0x1

    invoke-direct {v8, v2, v7, v5}, LrF;-><init>(ZLjava/lang/Object;I)V

    invoke-virtual {v14, v8}, LfC;->j0(Ljava/lang/Object;)V

    :goto_4b
    check-cast v8, Lte0;

    invoke-static {v3, v2, v8}, LM12;->a(ZZLte0;)Lh11;

    move-result-object v2

    sget-object v3, Lal;->a:LYC;

    invoke-virtual {v14, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRq;

    sget-object v8, Lal;->b:LYC;

    invoke-virtual {v14, v8}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lzz;

    iget-wide v8, v8, Lzz;->a:J

    const v17, 0x4dffeb3b    # 5.36700768E8f

    move-object/from16 p15, v6

    invoke-static/range {v17 .. v17}, LyB2;->e(I)J

    move-result-wide v5

    invoke-static {v8, v9, v5, v6}, Lzz;->c(JJ)Z

    move-result v5

    if-nez v5, :cond_74

    new-instance v3, LAX1;

    invoke-direct {v3, v8, v9}, LAX1;-><init>(J)V

    :cond_74
    invoke-virtual {v14, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    const/4 v8, 0x6

    if-nez v5, :cond_75

    if-ne v6, v11, :cond_76

    :cond_75
    new-instance v6, LS;

    invoke-direct {v6, v8, v1, v3}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_76
    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v6}, Luh0;->t(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    move-object/from16 v11, p2

    invoke-interface {v11, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    invoke-static {v3, v7, v1, v4}, Lsh0;->O(Lh11;LQ9;LeN0;Lq82;)Lh11;

    move-result-object v3

    invoke-interface {v3, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    move-object/from16 v3, v64

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    new-instance v3, Ld2;

    const/16 v5, 0xd

    move-object/from16 v6, v60

    invoke-direct {v3, v5, v6, v1}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2, v3}, LYI;->D(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    new-instance v3, Ld2;

    const/4 v5, 0x3

    invoke-direct {v3, v5, v1, v4}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2, v3}, LYI;->D(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    invoke-interface {v2, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    new-instance v2, Lb82;

    move-object/from16 v7, p6

    move-object/from16 v6, v62

    invoke-direct {v2, v6, v15, v7}, Lb82;-><init>(Le82;ZLs31;)V

    new-instance v3, LVB;

    invoke-direct {v3, v2}, LVB;-><init>(LHe0;)V

    invoke-interface {v0, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    move-object/from16 v2, v65

    invoke-interface {v0, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    invoke-interface {v0, v13}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    new-instance v2, LjG;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LjG;-><init>(LeN0;I)V

    invoke-static {v0, v2}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    new-instance v2, Lhq;

    move-object/from16 v5, v63

    const/16 v9, 0x10

    invoke-direct {v2, v9, v4, v5}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, LLV1;->h(Lh11;Lhq;)Lh11;

    move-result-object v0

    if-eqz v15, :cond_77

    invoke-virtual {v1}, LeN0;->b()Z

    move-result v2

    if-eqz v2, :cond_77

    iget-object v2, v1, LeN0;->q:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_77

    move-object/from16 v2, v61

    check-cast v2, LQM0;

    iget-object v2, v2, LQM0;->a:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_77

    const/4 v3, 0x1

    :cond_77
    if-eqz v3, :cond_79

    invoke-static {}, LiV0;->a()Z

    move-result v2

    if-nez v2, :cond_78

    goto :goto_4d

    :cond_78
    new-instance v2, LyG;

    invoke-direct {v2, v4, v8}, LyG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v10, v2}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v2

    :goto_4c
    move-object v5, v0

    goto :goto_4e

    :cond_79
    :goto_4d
    move-object v2, v10

    goto :goto_4c

    :goto_4e
    new-instance v0, LkG;

    move-object/from16 v7, p0

    move-object/from16 v8, p4

    move-object/from16 v17, p15

    move-object v12, v2

    move v15, v3

    move-object/from16 v67, v5

    move-object/from16 v66, v14

    move-object/from16 v10, v18

    move-object/from16 v9, v21

    move-object/from16 v11, v23

    move-object/from16 v13, v27

    move-object/from16 v3, p3

    move/from16 v5, p9

    move-object v2, v1

    move-object v14, v4

    move-object/from16 v18, v16

    move-object/from16 v16, p5

    move/from16 v4, p10

    move-object/from16 v1, p14

    invoke-direct/range {v0 .. v18}, LkG;-><init>(LwB;LeN0;LF92;IILe82;LB82;LPp2;Lh11;Lh11;Lh11;Lh11;Lxq;Lq82;ZLkotlin/jvm/functions/Function1;Lvd1;LcR;)V

    move-object v4, v14

    const v1, -0x308d4209

    move-object/from16 v7, v66

    invoke-static {v1, v0, v7}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x180

    move-object/from16 v5, v67

    invoke-static {v5, v4, v0, v7, v1}, LCg2;->b(Lh11;Lq82;LwB;LXB;I)V

    goto :goto_4f

    :cond_7a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "no recompose scope found"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7b
    move-object v7, v9

    invoke-virtual {v7}, LfC;->R()V

    :goto_4f
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_7c

    move-object v1, v0

    new-instance v0, LlG;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move/from16 v17, p17

    move-object/from16 v68, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v17}, LlG;-><init>(LB82;Lkotlin/jvm/functions/Function1;Lh11;LF92;LPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;ZIILZr0;LdG0;ZLwB;II)V

    move-object/from16 v1, v68

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7c
    return-void
.end method

.method public static a0(ILjava/lang/Object;)Z
    .locals 4

    instance-of v0, p1, LGe0;

    const/4 v1, 0x0

    if-eqz v0, :cond_18

    instance-of v0, p1, LQe0;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    check-cast p1, LQe0;

    invoke-interface {p1}, LQe0;->getArity()I

    move-result p1

    goto/16 :goto_0

    :cond_0
    instance-of v0, p1, Lte0;

    if-eqz v0, :cond_1

    move p1, v1

    goto/16 :goto_0

    :cond_1
    instance-of v0, p1, Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_2

    move p1, v2

    goto/16 :goto_0

    :cond_2
    instance-of v0, p1, Lkotlin/jvm/functions/Function2;

    if-eqz v0, :cond_3

    const/4 p1, 0x2

    goto/16 :goto_0

    :cond_3
    instance-of v0, p1, LHe0;

    if-eqz v0, :cond_4

    const/4 p1, 0x3

    goto/16 :goto_0

    :cond_4
    instance-of v0, p1, LIe0;

    if-eqz v0, :cond_5

    const/4 p1, 0x4

    goto/16 :goto_0

    :cond_5
    instance-of v0, p1, LJe0;

    if-eqz v0, :cond_6

    const/4 p1, 0x5

    goto/16 :goto_0

    :cond_6
    instance-of v0, p1, LKe0;

    if-eqz v0, :cond_7

    const/4 p1, 0x6

    goto/16 :goto_0

    :cond_7
    instance-of v0, p1, LLe0;

    if-eqz v0, :cond_8

    const/4 p1, 0x7

    goto/16 :goto_0

    :cond_8
    instance-of v0, p1, LMe0;

    if-eqz v0, :cond_9

    const/16 p1, 0x8

    goto/16 :goto_0

    :cond_9
    instance-of v0, p1, LNe0;

    if-eqz v0, :cond_a

    const/16 p1, 0x9

    goto/16 :goto_0

    :cond_a
    instance-of v0, p1, Lue0;

    if-eqz v0, :cond_b

    const/16 p1, 0xa

    goto :goto_0

    :cond_b
    instance-of v0, p1, Lve0;

    if-eqz v0, :cond_c

    const/16 p1, 0xb

    goto :goto_0

    :cond_c
    instance-of v0, p1, Ljf0;

    if-eqz v0, :cond_d

    const/16 p1, 0xc

    goto :goto_0

    :cond_d
    instance-of v3, p1, Lwe0;

    if-eqz v3, :cond_e

    const/16 p1, 0xd

    goto :goto_0

    :cond_e
    instance-of v3, p1, Lxe0;

    if-eqz v3, :cond_f

    const/16 p1, 0xe

    goto :goto_0

    :cond_f
    instance-of v3, p1, Lye0;

    if-eqz v3, :cond_10

    const/16 p1, 0xf

    goto :goto_0

    :cond_10
    instance-of v3, p1, Lze0;

    if-eqz v3, :cond_11

    const/16 p1, 0x10

    goto :goto_0

    :cond_11
    instance-of v3, p1, LAe0;

    if-eqz v3, :cond_12

    const/16 p1, 0x11

    goto :goto_0

    :cond_12
    instance-of v3, p1, LBe0;

    if-eqz v3, :cond_13

    const/16 p1, 0x12

    goto :goto_0

    :cond_13
    instance-of v3, p1, LCe0;

    if-eqz v3, :cond_14

    const/16 p1, 0x13

    goto :goto_0

    :cond_14
    instance-of v3, p1, LEe0;

    if-eqz v3, :cond_15

    const/16 p1, 0x14

    goto :goto_0

    :cond_15
    instance-of p1, p1, LFe0;

    if-eqz p1, :cond_16

    const/16 p1, 0x15

    goto :goto_0

    :cond_16
    if-eqz v0, :cond_17

    const/16 p1, 0x16

    goto :goto_0

    :cond_17
    const/4 p1, -0x1

    :goto_0
    if-ne p1, p0, :cond_18

    return v2

    :cond_18
    return v1
.end method

.method public static final b(Lh11;Lq82;LwB;LXB;I)V
    .locals 8

    check-cast p3, LfC;

    const v0, 0x795d8dec

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    const/4 v3, 0x1

    if-eq v1, v2, :cond_2

    move v1, v3

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p3, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v1, LyV0;->b:LDn;

    invoke-static {v3, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    iget-wide v4, p3, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {p3}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p3, p0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    invoke-virtual {p3}, LfC;->c0()V

    iget-boolean v7, p3, LfC;->S:Z

    if-eqz v7, :cond_3

    invoke-virtual {p3, v6}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_3
    invoke-virtual {p3}, LfC;->m0()V

    :goto_3
    sget-object v6, LTB;->f:LAb;

    invoke-static {p3, v1, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p3, v4, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {p3, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {p3, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {p3, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p1, p2, p3, v0}, LGa2;->a(Lq82;LwB;LXB;I)V

    invoke-virtual {p3, v3}, LfC;->p(Z)V

    goto :goto_4

    :cond_4
    invoke-virtual {p3}, LfC;->R()V

    :goto_4
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_5

    new-instance v0, Lbb;

    const/4 v2, 0x1

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move v1, p4

    invoke-direct/range {v0 .. v5}, Lbb;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method

.method public static b0(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p0, Ljava/util/Map;

    if-eqz v0, :cond_1

    instance-of v0, p0, LwE0;

    if-eqz v0, :cond_0

    instance-of p0, p0, LBE0;

    if-eqz p0, :cond_1

    :cond_0
    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final c(Lwd1;Lp7;LwB;LXB;I)V
    .locals 12

    move/from16 v4, p4

    move-object v9, p3

    check-cast v9, LfC;

    const p3, -0x40fab302

    invoke-virtual {v9, p3}, LfC;->a0(I)LfC;

    and-int/lit8 p3, v4, 0x6

    const/4 v0, 0x4

    if-nez p3, :cond_2

    and-int/lit8 p3, v4, 0x8

    if-nez p3, :cond_0

    invoke-virtual {v9, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    goto :goto_0

    :cond_0
    invoke-virtual {v9, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    :goto_0
    if-eqz p3, :cond_1

    move p3, v0

    goto :goto_1

    :cond_1
    const/4 p3, 0x2

    :goto_1
    or-int/2addr p3, v4

    goto :goto_2

    :cond_2
    move p3, v4

    :goto_2
    and-int/lit8 v1, v4, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_4

    invoke-virtual {v9, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    move v1, v2

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr p3, v1

    :cond_4
    and-int/lit16 v1, v4, 0x180

    if-nez v1, :cond_6

    invoke-virtual {v9, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr p3, v1

    :cond_6
    and-int/lit16 v1, p3, 0x93

    const/16 v3, 0x92

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v1, v3, :cond_7

    move v1, v6

    goto :goto_5

    :cond_7
    move v1, v5

    :goto_5
    and-int/lit8 v3, p3, 0x1

    invoke-virtual {v9, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_d

    and-int/lit8 v1, p3, 0x70

    if-ne v1, v2, :cond_8

    move v1, v6

    goto :goto_6

    :cond_8
    move v1, v5

    :goto_6
    and-int/lit8 v2, p3, 0xe

    if-eq v2, v0, :cond_a

    and-int/lit8 v0, p3, 0x8

    if-eqz v0, :cond_9

    invoke-virtual {v9, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_7

    :cond_9
    move v6, v5

    :cond_a
    :goto_7
    or-int v0, v1, v6

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_b

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_c

    :cond_b
    new-instance v1, Lnj0;

    invoke-direct {v1, p1, p0}, Lnj0;-><init>(Lp7;Lwd1;)V

    invoke-virtual {v9, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v1, Lnj0;

    new-instance v7, LAq1;

    sget-object v0, LKO1;->a:LKO1;

    invoke-direct {v7, v5, v0, v5}, LAq1;-><init>(ZLKO1;Z)V

    shl-int/lit8 p3, p3, 0x3

    and-int/lit16 p3, p3, 0x1c00

    or-int/lit16 v10, p3, 0x180

    const/4 v11, 0x2

    const/4 v6, 0x0

    move-object v8, p2

    move-object v5, v1

    invoke-static/range {v5 .. v11}, Lya;->a(Lzq1;Lte0;LAq1;LwB;LXB;II)V

    goto :goto_8

    :cond_d
    invoke-virtual {v9}, LfC;->R()V

    :goto_8
    invoke-virtual {v9}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_e

    new-instance v0, LKa;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final c0(LDM1;)Z
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM1;->getStackPresentation()LBM1;

    move-result-object v0

    sget-object v1, LBM1;->d:LBM1;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LDM1;->getSheetDetents()LMT1;

    move-result-object v0

    iget-object v0, v0, LMT1;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LDM1;->getSheetDetents()LMT1;

    move-result-object p0

    iget-object p0, p0, LMT1;->a:Ljava/util/List;

    invoke-static {p0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v2

    const-wide/high16 v4, -0x4010000000000000L    # -1.0

    cmpg-double p0, v2, v4

    if-nez p0, :cond_0

    return v1

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final d(Lh11;LXk1;Ltk1;LGW1;ZLs9;IFLwk1;Ls71;LCn;LMW1;LwB;LXB;II)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v0, p3

    move/from16 v13, p4

    move/from16 v7, p6

    move/from16 v5, p7

    move-object/from16 v6, p8

    move-object/from16 v14, p9

    move-object/from16 v9, p10

    move-object/from16 v11, p11

    move/from16 v2, p14

    move/from16 v8, p15

    sget-object v10, LFg1;->b:LFg1;

    sget-object v12, LyV0;->o:LBn;

    move-object/from16 v16, v10

    move-object/from16 v10, p13

    check-cast v10, LfC;

    const v15, -0x22247a99

    invoke-virtual {v10, v15}, LfC;->a0(I)LfC;

    and-int/lit8 v15, v2, 0x6

    const/16 v17, 0x2

    move/from16 p13, v15

    if-nez p13, :cond_1

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_0

    const/16 v18, 0x4

    goto :goto_0

    :cond_0
    move/from16 v18, v17

    :goto_0
    or-int v18, v2, v18

    goto :goto_1

    :cond_1
    move/from16 v18, v2

    :goto_1
    and-int/lit8 v19, v2, 0x30

    const/16 v20, 0x10

    if-nez v19, :cond_3

    invoke-virtual {v10, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_2

    const/16 v19, 0x20

    goto :goto_2

    :cond_2
    move/from16 v19, v20

    :goto_2
    or-int v18, v18, v19

    :cond_3
    and-int/lit16 v15, v2, 0x180

    const/16 v21, 0x80

    move/from16 v22, v15

    if-nez v22, :cond_5

    invoke-virtual {v10, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_4

    const/16 v22, 0x100

    goto :goto_3

    :cond_4
    move/from16 v22, v21

    :goto_3
    or-int v18, v18, v22

    :cond_5
    and-int/lit16 v15, v2, 0xc00

    const/16 v23, 0x400

    move/from16 v24, v15

    const/4 v15, 0x0

    if-nez v24, :cond_7

    invoke-virtual {v10, v15}, LfC;->g(Z)Z

    move-result v24

    if-eqz v24, :cond_6

    const/16 v24, 0x800

    goto :goto_4

    :cond_6
    move/from16 v24, v23

    :goto_4
    or-int v18, v18, v24

    :cond_7
    and-int/lit16 v1, v2, 0x6000

    const/16 v25, 0x2000

    const/4 v15, 0x1

    if-nez v1, :cond_9

    invoke-virtual {v10, v15}, LfC;->d(I)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    move/from16 v1, v25

    :goto_5
    or-int v18, v18, v1

    :cond_9
    const/high16 v1, 0x30000

    and-int v27, v2, v1

    const/high16 v28, 0x10000

    move/from16 v29, v1

    if-nez v27, :cond_b

    invoke-virtual {v10, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_a

    const/high16 v27, 0x20000

    goto :goto_6

    :cond_a
    move/from16 v27, v28

    :goto_6
    or-int v18, v18, v27

    :cond_b
    const/high16 v27, 0x180000

    and-int v30, v2, v27

    const/high16 v31, 0x80000

    if-nez v30, :cond_d

    invoke-virtual {v10, v13}, LfC;->g(Z)Z

    move-result v30

    if-eqz v30, :cond_c

    const/high16 v30, 0x100000

    goto :goto_7

    :cond_c
    move/from16 v30, v31

    :goto_7
    or-int v18, v18, v30

    :cond_d
    const/high16 v30, 0xc00000

    and-int v32, v2, v30

    move-object/from16 v1, p5

    if-nez v32, :cond_f

    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_e

    const/high16 v33, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v33, 0x400000

    :goto_8
    or-int v18, v18, v33

    :cond_f
    const/high16 v33, 0x6000000

    and-int v34, v2, v33

    if-nez v34, :cond_11

    invoke-virtual {v10, v7}, LfC;->d(I)Z

    move-result v34

    if-eqz v34, :cond_10

    const/high16 v34, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v34, 0x2000000

    :goto_9
    or-int v18, v18, v34

    :cond_11
    const/high16 v34, 0x30000000

    and-int v36, v2, v34

    if-nez v36, :cond_13

    invoke-virtual {v10, v5}, LfC;->c(F)Z

    move-result v36

    if-eqz v36, :cond_12

    const/high16 v36, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v36, 0x10000000

    :goto_a
    or-int v18, v18, v36

    :cond_13
    and-int/lit8 v36, v8, 0x6

    if-nez v36, :cond_15

    invoke-virtual {v10, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_14

    const/16 v17, 0x4

    :cond_14
    or-int v17, v8, v17

    goto :goto_b

    :cond_15
    move/from16 v17, v8

    :goto_b
    and-int/lit8 v36, v8, 0x30

    if-nez v36, :cond_17

    invoke-virtual {v10, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v36

    if-eqz v36, :cond_16

    const/16 v20, 0x20

    :cond_16
    or-int v17, v17, v20

    :cond_17
    and-int/lit16 v15, v8, 0x180

    const/4 v1, 0x0

    if-nez v15, :cond_19

    invoke-virtual {v10, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_18

    const/16 v21, 0x100

    :cond_18
    or-int v17, v17, v21

    :cond_19
    and-int/lit16 v15, v8, 0xc00

    if-nez v15, :cond_1b

    invoke-virtual {v10, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_1a

    const/16 v23, 0x800

    :cond_1a
    or-int v17, v17, v23

    :cond_1b
    and-int/lit16 v15, v8, 0x6000

    if-nez v15, :cond_1d

    invoke-virtual {v10, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_1c

    const/16 v25, 0x4000

    :cond_1c
    or-int v17, v17, v25

    :cond_1d
    and-int v15, v8, v29

    if-nez v15, :cond_1f

    invoke-virtual {v10, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_1e

    const/high16 v28, 0x20000

    :cond_1e
    or-int v17, v17, v28

    :cond_1f
    and-int v15, v8, v27

    if-nez v15, :cond_21

    move-object/from16 v15, p12

    invoke-virtual {v10, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_20

    const/high16 v31, 0x100000

    :cond_20
    or-int v17, v17, v31

    :goto_c
    move/from16 v1, v17

    goto :goto_d

    :cond_21
    move-object/from16 v15, p12

    goto :goto_c

    :goto_d
    const v17, 0x12492493

    and-int v2, v18, v17

    const v8, 0x12492492

    if-ne v2, v8, :cond_23

    const v2, 0x92493

    and-int/2addr v2, v1

    const v8, 0x92492

    if-eq v2, v8, :cond_22

    goto :goto_e

    :cond_22
    const/4 v2, 0x0

    goto :goto_f

    :cond_23
    :goto_e
    const/4 v2, 0x1

    :goto_f
    and-int/lit8 v8, v18, 0x1

    invoke-virtual {v10, v8, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_67

    if-ltz v7, :cond_24

    goto :goto_10

    :cond_24
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v8, "beyondViewportPageCount should be greater than or equal to 0, you selected "

    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_10
    and-int/lit8 v2, v18, 0x70

    const/16 v8, 0x20

    if-ne v2, v8, :cond_25

    const/16 v17, 0x1

    goto :goto_11

    :cond_25
    const/16 v17, 0x0

    :goto_11
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v14, LWB;->a:LZ81;

    if-nez v17, :cond_26

    if-ne v8, v14, :cond_27

    :cond_26
    new-instance v8, LKL0;

    const/4 v13, 0x0

    invoke-direct {v8, v3, v13}, LKL0;-><init>(LXk1;I)V

    invoke-virtual {v10, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_27
    check-cast v8, Lte0;

    shr-int/lit8 v13, v18, 0x3

    and-int/lit8 v17, v13, 0xe

    shr-int/lit8 v23, v1, 0xf

    and-int/lit8 v25, v23, 0x70

    or-int v25, v17, v25

    move/from16 v28, v13

    and-int/lit16 v13, v1, 0x380

    or-int v13, v25, v13

    move/from16 v25, v1

    invoke-static {v15, v10}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v1

    move/from16 v31, v13

    const/4 v13, 0x0

    invoke-static {v13, v10}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v15

    and-int/lit8 v13, v31, 0xe

    xor-int/lit8 v13, v13, 0x6

    const/4 v0, 0x4

    if-le v13, v0, :cond_28

    invoke-virtual {v10, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_29

    :cond_28
    and-int/lit8 v13, v31, 0x6

    if-ne v13, v0, :cond_2a

    :cond_29
    const/4 v0, 0x1

    goto :goto_12

    :cond_2a
    const/4 v0, 0x0

    :goto_12
    invoke-virtual {v10, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v0, v13

    invoke-virtual {v10, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v0, v13

    invoke-virtual {v10, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v0, v13

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_2b

    if-ne v13, v14, :cond_2c

    :cond_2b
    sget-object v0, LeZ;->h:LeZ;

    new-instance v13, Lrl;

    const/4 v7, 0x4

    invoke-direct {v13, v1, v15, v8, v7}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v13, v0}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v1

    new-instance v7, LV9;

    const/16 v8, 0x11

    invoke-direct {v7, v8, v1, v3}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v7, v0}, Lje0;->u(Lte0;LbX1;)LrR;

    move-result-object v41

    new-instance v37, LqK0;

    const/16 v38, 0x0

    const/16 v39, 0x1

    const-class v40, Ld02;

    const-string v42, "value"

    const-string v43, "getValue()Ljava/lang/Object;"

    invoke-direct/range {v37 .. v43}, LqK0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v13, v37

    invoke-virtual {v10, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2c
    move-object v7, v13

    check-cast v7, LcF0;

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v14, :cond_2d

    invoke-static {v10}, LGz0;->H(LXB;)LSG;

    move-result-object v0

    invoke-virtual {v10, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2d
    check-cast v0, LSG;

    const/16 v8, 0x20

    if-ne v2, v8, :cond_2e

    const/4 v1, 0x1

    goto :goto_13

    :cond_2e
    const/4 v1, 0x0

    :goto_13
    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_2f

    if-ne v8, v14, :cond_30

    :cond_2f
    new-instance v8, LKL0;

    const/4 v1, 0x1

    invoke-direct {v8, v3, v1}, LKL0;-><init>(LXk1;I)V

    invoke-virtual {v10, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_30
    check-cast v8, Lte0;

    const v1, 0xfff0

    and-int v1, v18, v1

    shr-int/lit8 v13, v18, 0x9

    const/high16 v15, 0x70000

    and-int v31, v13, v15

    or-int v1, v1, v31

    const/high16 v31, 0x380000

    and-int v13, v13, v31

    or-int/2addr v1, v13

    shl-int/lit8 v13, v25, 0x15

    const/high16 v36, 0x1c00000

    and-int v13, v13, v36

    or-int/2addr v1, v13

    shl-int/lit8 v13, v25, 0xf

    const/high16 v25, 0xe000000

    and-int v37, v13, v25

    or-int v1, v1, v37

    const/high16 v37, 0x70000000

    and-int v13, v13, v37

    or-int/2addr v1, v13

    and-int/lit8 v13, v1, 0x70

    xor-int/lit8 v13, v13, 0x30

    move/from16 v38, v15

    const/16 v15, 0x20

    if-le v13, v15, :cond_31

    invoke-virtual {v10, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_32

    :cond_31
    and-int/lit8 v13, v1, 0x30

    if-ne v13, v15, :cond_33

    :cond_32
    const/4 v13, 0x1

    goto :goto_14

    :cond_33
    const/4 v13, 0x0

    :goto_14
    and-int/lit16 v15, v1, 0x380

    xor-int/lit16 v15, v15, 0x180

    move/from16 v39, v2

    const/16 v2, 0x100

    if-le v15, v2, :cond_34

    invoke-virtual {v10, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_35

    :cond_34
    and-int/lit16 v15, v1, 0x180

    if-ne v15, v2, :cond_36

    :cond_35
    const/4 v2, 0x1

    goto :goto_15

    :cond_36
    const/4 v2, 0x0

    :goto_15
    or-int/2addr v2, v13

    and-int/lit16 v13, v1, 0x1c00

    xor-int/lit16 v13, v13, 0xc00

    const/16 v15, 0x800

    if-le v13, v15, :cond_37

    const/4 v13, 0x0

    invoke-virtual {v10, v13}, LfC;->g(Z)Z

    move-result v22

    if-nez v22, :cond_38

    :cond_37
    and-int/lit16 v13, v1, 0xc00

    if-ne v13, v15, :cond_39

    :cond_38
    const/4 v13, 0x1

    goto :goto_16

    :cond_39
    const/4 v13, 0x0

    :goto_16
    or-int/2addr v2, v13

    const v13, 0xe000

    and-int/2addr v13, v1

    xor-int/lit16 v13, v13, 0x6000

    const/16 v15, 0x4000

    if-le v13, v15, :cond_3a

    const/4 v13, 0x1

    invoke-virtual {v10, v13}, LfC;->d(I)Z

    move-result v22

    if-nez v22, :cond_3b

    goto :goto_17

    :cond_3a
    const/4 v13, 0x1

    :goto_17
    and-int/lit16 v13, v1, 0x6000

    if-ne v13, v15, :cond_3c

    :cond_3b
    const/4 v13, 0x1

    goto :goto_18

    :cond_3c
    const/4 v13, 0x0

    :goto_18
    or-int/2addr v2, v13

    and-int v13, v1, v25

    xor-int v13, v13, v33

    const/high16 v15, 0x4000000

    if-le v13, v15, :cond_3d

    invoke-virtual {v10, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3e

    :cond_3d
    and-int v12, v1, v33

    if-ne v12, v15, :cond_3f

    :cond_3e
    const/4 v12, 0x1

    goto :goto_19

    :cond_3f
    const/4 v12, 0x0

    :goto_19
    or-int/2addr v2, v12

    and-int v12, v1, v37

    xor-int v12, v12, v34

    const/high16 v13, 0x20000000

    if-le v12, v13, :cond_40

    invoke-virtual {v10, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_41

    :cond_40
    and-int v12, v1, v34

    if-ne v12, v13, :cond_42

    :cond_41
    const/4 v12, 0x1

    goto :goto_1a

    :cond_42
    const/4 v12, 0x0

    :goto_1a
    or-int/2addr v2, v12

    and-int v12, v1, v31

    xor-int v12, v12, v27

    const/high16 v13, 0x100000

    if-le v12, v13, :cond_43

    invoke-virtual {v10, v5}, LfC;->c(F)Z

    move-result v12

    if-nez v12, :cond_44

    :cond_43
    and-int v12, v1, v27

    if-ne v12, v13, :cond_45

    :cond_44
    const/4 v12, 0x1

    goto :goto_1b

    :cond_45
    const/4 v12, 0x0

    :goto_1b
    or-int/2addr v2, v12

    and-int v12, v1, v36

    xor-int v12, v12, v30

    const/high16 v13, 0x800000

    if-le v12, v13, :cond_46

    invoke-virtual {v10, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_47

    :cond_46
    and-int v12, v1, v30

    if-ne v12, v13, :cond_48

    :cond_47
    const/4 v12, 0x1

    goto :goto_1c

    :cond_48
    const/4 v12, 0x0

    :goto_1c
    or-int/2addr v2, v12

    and-int/lit8 v12, v23, 0xe

    xor-int/lit8 v12, v12, 0x6

    const/4 v13, 0x4

    if-le v12, v13, :cond_49

    invoke-virtual {v10, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_4a

    :cond_49
    and-int/lit8 v12, v23, 0x6

    if-ne v12, v13, :cond_4b

    :cond_4a
    const/4 v12, 0x1

    goto :goto_1d

    :cond_4b
    const/4 v12, 0x0

    :goto_1d
    or-int/2addr v2, v12

    invoke-virtual {v10, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v2, v12

    and-int v12, v1, v38

    xor-int v12, v12, v29

    const/high16 v13, 0x20000

    if-le v12, v13, :cond_4c

    move/from16 v12, p6

    invoke-virtual {v10, v12}, LfC;->d(I)Z

    move-result v15

    if-nez v15, :cond_4d

    goto :goto_1e

    :cond_4c
    move/from16 v12, p6

    :goto_1e
    and-int v1, v1, v29

    if-ne v1, v13, :cond_4e

    :cond_4d
    const/4 v1, 0x1

    goto :goto_1f

    :cond_4e
    const/4 v1, 0x0

    :goto_1f
    or-int/2addr v1, v2

    invoke-virtual {v10, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v10}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_50

    if-ne v2, v14, :cond_4f

    goto :goto_20

    :cond_4f
    move-object v11, v7

    move-object v1, v10

    move v10, v12

    move/from16 v13, v39

    move-object v12, v0

    move-object/from16 v0, v16

    goto :goto_21

    :cond_50
    :goto_20
    new-instance v2, LJk1;

    move-object v1, v10

    move v10, v12

    move/from16 v13, v39

    move-object v12, v0

    move-object/from16 v0, v16

    invoke-direct/range {v2 .. v12}, LJk1;-><init>(LXk1;Ltk1;FLwk1;LcF0;Lte0;LCn;ILMW1;LSG;)V

    move-object v11, v7

    invoke-virtual {v1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :goto_21
    move-object v15, v2

    check-cast v15, LGL0;

    sget-object v2, LFg1;->a:LFg1;

    xor-int/lit8 v2, v17, 0x6

    const/4 v7, 0x4

    if-le v2, v7, :cond_51

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_52

    :cond_51
    and-int/lit8 v2, v28, 0x6

    if-ne v2, v7, :cond_53

    :cond_52
    const/16 v26, 0x1

    :goto_22
    const/4 v2, 0x0

    goto :goto_23

    :cond_53
    const/16 v26, 0x0

    goto :goto_22

    :goto_23
    invoke-virtual {v1, v2}, LfC;->g(Z)Z

    move-result v4

    or-int v4, v26, v4

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_54

    if-ne v5, v14, :cond_55

    :cond_54
    new-instance v5, LaM0;

    invoke-direct {v5, v3, v2}, LaM0;-><init>(LXk1;Z)V

    invoke-virtual {v1, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_55
    check-cast v5, LZL0;

    const/16 v8, 0x20

    if-ne v13, v8, :cond_56

    const/4 v2, 0x1

    goto :goto_24

    :cond_56
    const/4 v2, 0x0

    :goto_24
    and-int v4, v18, v38

    const/high16 v6, 0x20000

    if-ne v4, v6, :cond_57

    const/4 v4, 0x1

    goto :goto_25

    :cond_57
    const/4 v4, 0x0

    :goto_25
    or-int/2addr v2, v4

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_59

    if-ne v4, v14, :cond_58

    goto :goto_26

    :cond_58
    move-object/from16 v2, p3

    goto :goto_27

    :cond_59
    :goto_26
    new-instance v4, Lel1;

    move-object/from16 v2, p3

    invoke-direct {v4, v2, v3}, Lel1;-><init>(LGW1;LXk1;)V

    invoke-virtual {v1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :goto_27
    move-object v7, v4

    check-cast v7, Lel1;

    sget-object v4, LLq;->a:LYC;

    invoke-virtual {v1, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJq;

    const/16 v8, 0x20

    if-ne v13, v8, :cond_5a

    const/4 v13, 0x1

    goto :goto_28

    :cond_5a
    const/4 v13, 0x0

    :goto_28
    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v6, v13

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v6, :cond_5b

    if-ne v8, v14, :cond_5c

    :cond_5b
    new-instance v8, Lzk1;

    invoke-direct {v8, v3, v4}, Lzk1;-><init>(LXk1;LJq;)V

    invoke-virtual {v1, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5c
    move-object v9, v8

    check-cast v9, Lzk1;

    sget-object v13, Le11;->a:Le11;

    if-eqz p4, :cond_65

    const v4, -0x32e44cfd

    invoke-virtual {v1, v4}, LfC;->Y(I)V

    shr-int/lit8 v4, v18, 0x15

    and-int/lit8 v4, v4, 0x70

    or-int v4, v17, v4

    and-int/lit8 v6, v4, 0xe

    xor-int/lit8 v6, v6, 0x6

    const/4 v8, 0x4

    if-le v6, v8, :cond_5d

    invoke-virtual {v1, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5e

    :cond_5d
    and-int/lit8 v6, v4, 0x6

    if-ne v6, v8, :cond_5f

    :cond_5e
    const/4 v6, 0x1

    goto :goto_29

    :cond_5f
    const/4 v6, 0x0

    :goto_29
    and-int/lit8 v8, v4, 0x70

    xor-int/lit8 v8, v8, 0x30

    const/16 v2, 0x20

    if-le v8, v2, :cond_60

    invoke-virtual {v1, v10}, LfC;->d(I)Z

    move-result v8

    if-nez v8, :cond_61

    :cond_60
    and-int/lit8 v4, v4, 0x30

    if-ne v4, v2, :cond_62

    :cond_61
    const/16 v35, 0x1

    goto :goto_2a

    :cond_62
    const/16 v35, 0x0

    :goto_2a
    or-int v2, v6, v35

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_63

    if-ne v4, v14, :cond_64

    :cond_63
    new-instance v4, Lyk1;

    invoke-direct {v4, v3, v10}, Lyk1;-><init>(LXk1;I)V

    invoke-virtual {v1, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_64
    check-cast v4, Lyk1;

    iget-object v2, v3, LXk1;->w:LxZ1;

    invoke-static {v4, v2, v0}, Lje0;->D(LwL0;LxZ1;LFg1;)Lh11;

    move-result-object v2

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, LfC;->p(Z)V

    goto :goto_2b

    :cond_65
    const/4 v4, 0x0

    const v2, -0x32ddbe25

    invoke-virtual {v1, v2}, LfC;->Y(I)V

    invoke-virtual {v1, v4}, LfC;->p(Z)V

    move-object v2, v13

    :goto_2b
    iget-object v6, v3, LXk1;->z:LEK0;

    move-object/from16 v14, p0

    invoke-interface {v14, v6}, Lh11;->then(Lh11;)Lh11;

    move-result-object v6

    iget-object v8, v3, LXk1;->x:Lpl;

    invoke-interface {v6, v8}, Lh11;->then(Lh11;)Lh11;

    move-result-object v6

    move/from16 v8, p4

    invoke-static {v6, v11, v5, v0, v8}, Lrh0;->E(Lh11;LcF0;LZL0;LFg1;Z)Lh11;

    move-result-object v5

    if-eqz v8, :cond_66

    new-instance v6, LDk1;

    invoke-direct {v6, v4, v3, v12}, LDk1;-><init>(ZLXk1;LSG;)V

    invoke-static {v13, v4, v6}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    invoke-interface {v5, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    goto :goto_2c

    :cond_66
    invoke-interface {v5, v13}, Lh11;->then(Lh11;)Lh11;

    move-result-object v4

    :goto_2c
    invoke-interface {v4, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    iget-object v8, v3, LXk1;->r:Lt31;

    move/from16 v6, p4

    move-object/from16 v5, p5

    move-object v4, v0

    invoke-static/range {v2 .. v9}, Laz0;->G(Lh11;LdO1;LFg1;Ls9;ZLa90;Lt31;Lzk1;)Lh11;

    move-result-object v0

    move-object v8, v3

    new-instance v2, Lr9;

    const/4 v3, 0x3

    invoke-direct {v2, v8, v3}, Lr9;-><init>(Ljava/lang/Object;I)V

    invoke-static {v13, v8, v2}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object v2

    invoke-interface {v0, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    move-object/from16 v9, p9

    const/4 v13, 0x0

    invoke-static {v0, v9, v13}, LU51;->z(Lh11;Ls71;Lv71;)Lh11;

    move-result-object v3

    iget-object v4, v8, LXk1;->u:LSL0;

    const/4 v7, 0x0

    move-object v6, v1

    move-object v2, v11

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LGa2;->c(Lte0;Lh11;LSL0;LGL0;LXB;I)V

    goto :goto_2d

    :cond_67
    move-object v8, v3

    move-object v1, v10

    move-object v9, v14

    move-object/from16 v14, p0

    move v10, v7

    invoke-virtual {v1}, LfC;->R()V

    :goto_2d
    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_68

    move-object v1, v0

    new-instance v0, LLL0;

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v15, p15

    move-object/from16 v44, v1

    move-object v2, v8

    move v7, v10

    move-object v1, v14

    move/from16 v8, p7

    move/from16 v14, p14

    move-object v10, v9

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v15}, LLL0;-><init>(Lh11;LXk1;Ltk1;LGW1;ZLs9;IFLwk1;Ls71;LCn;LMW1;LwB;II)V

    move-object/from16 v1, v44

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_68
    return-void
.end method

.method public static final d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    sget-object v3, LyV0;->z:LyV0;

    const-string v4, "kotlinType"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v4, v1, LDg2;->c:Z

    const-string v5, "writeGenericType"

    invoke-static {v2, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LGa2;->Z(LtI0;)Z

    move-result v5

    const-string v6, "getType(...)"

    const/4 v7, 0x0

    if-eqz v5, :cond_1

    sget-object v3, LO32;->a:Lj31;

    invoke-static {v0}, LGa2;->Z(LtI0;)Z

    invoke-static {v0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v8

    invoke-virtual {v0}, LtI0;->getAnnotations()LUd;

    move-result-object v9

    invoke-static {v0}, LGa2;->Q(LtI0;)LtI0;

    move-result-object v10

    invoke-static {v0}, LGa2;->G(LtI0;)Ljava/util/List;

    move-result-object v11

    invoke-static {v0}, LGa2;->T(LtI0;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LIg2;

    invoke-virtual {v5}, LIg2;->b()LtI0;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object v3, Ldg2;->b:LhJ1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Ldg2;->c:Ldg2;

    sget-object v5, LO32;->a:Lj31;

    invoke-virtual {v5}, Lj31;->o()Lig2;

    move-result-object v5

    invoke-static {v0}, LGa2;->V(LtI0;)Z

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v12

    invoke-static {v12}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LIg2;

    invoke-virtual {v12}, LIg2;->b()LtI0;

    move-result-object v12

    invoke-static {v12, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12}, LUv2;->l(LtI0;)LIZ1;

    move-result-object v6

    invoke-static {v6}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-static {v3, v5, v6, v7}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v3

    invoke-static {v4, v3}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v12

    invoke-static {v0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v3

    invoke-virtual {v3}, LhI0;->p()LKU1;

    move-result-object v13

    const-string v3, "getNullableAnyType(...)"

    invoke-static {v13, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v14, 0x0

    invoke-static/range {v8 .. v14}, LGa2;->u(LhI0;LUd;LtI0;Ljava/util/List;Ljava/util/ArrayList;LtI0;Z)LKU1;

    move-result-object v3

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    invoke-virtual {v3, v0}, LKU1;->z0(Z)LKU1;

    move-result-object v0

    invoke-static {v0, v1, v2}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1
    invoke-static {v0}, La61;->q(LxI0;)LKU1;

    move-result-object v5

    if-nez v5, :cond_3

    invoke-static {v0}, La61;->p(LxI0;)LW80;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-static {v5}, La61;->q0(LW80;)LKU1;

    move-result-object v5

    if-nez v5, :cond_3

    :cond_2
    invoke-static {v0}, La61;->q(LxI0;)LKU1;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_3
    invoke-static {v5}, La61;->H0(LaJ1;)Lig2;

    move-result-object v5

    invoke-static {v5}, La61;->X(Ljg2;)Z

    move-result v8

    const-string v9, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    const-string v10, "["

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-nez v8, :cond_4

    goto/16 :goto_6

    :cond_4
    const-string v8, "$receiver"

    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v13, v5, Lig2;

    const-string v14, ", "

    const-string v15, "ClassicTypeSystemContext couldn\'t handle: "

    if-eqz v13, :cond_25

    move-object v13, v5

    check-cast v13, Lig2;

    invoke-interface {v13}, Lig2;->c()Lzx;

    move-result-object v13

    invoke-static {v13, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v13, Ldx;

    invoke-static {v13}, LhI0;->u(Ldx;)LXr1;

    move-result-object v13

    if-eqz v13, :cond_7

    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    packed-switch v5, :pswitch_data_0

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v5, LKD0;->h:LJD0;

    goto :goto_1

    :pswitch_1
    sget-object v5, LKD0;->g:LJD0;

    goto :goto_1

    :pswitch_2
    sget-object v5, LKD0;->f:LJD0;

    goto :goto_1

    :pswitch_3
    sget-object v5, LKD0;->e:LJD0;

    goto :goto_1

    :pswitch_4
    sget-object v5, LKD0;->d:LJD0;

    goto :goto_1

    :pswitch_5
    sget-object v5, LKD0;->c:LJD0;

    goto :goto_1

    :pswitch_6
    sget-object v5, LKD0;->b:LJD0;

    goto :goto_1

    :pswitch_7
    sget-object v5, LKD0;->a:LJD0;

    :goto_1
    invoke-static {v0}, La61;->g0(LxI0;)Z

    move-result v8

    if-nez v8, :cond_6

    sget-object v8, LKC0;->p:LRc0;

    const-string v11, "ENHANCED_NULLABILITY_ANNOTATION"

    invoke-static {v8, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v8}, La61;->Q(LxI0;LRc0;)Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_2

    :cond_5
    move v8, v7

    goto :goto_3

    :cond_6
    :goto_2
    move v8, v12

    :goto_3
    invoke-static {v5, v8}, LCg2;->q(Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v11

    goto/16 :goto_6

    :cond_7
    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v13, v5, Lig2;

    if-eqz v13, :cond_24

    move-object v13, v5

    check-cast v13, Lig2;

    invoke-interface {v13}, Lig2;->c()Lzx;

    move-result-object v13

    invoke-static {v13, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v13, Ldx;

    invoke-static {v13}, LhI0;->s(Lzx;)LXr1;

    move-result-object v13

    if-eqz v13, :cond_9

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v8, LnD0;->n:Ljava/util/EnumMap;

    invoke-virtual {v8, v13}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LnD0;

    if-eqz v8, :cond_8

    invoke-virtual {v8}, LnD0;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LTA1;->h(Ljava/lang/String;)LKD0;

    move-result-object v11

    goto/16 :goto_6

    :cond_8
    const/4 v0, 0x6

    invoke-static {v0}, LnD0;->a(I)V

    throw v11

    :cond_9
    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v13, v5, Lig2;

    if-eqz v13, :cond_23

    move-object v13, v5

    check-cast v13, Lig2;

    invoke-interface {v13}, Lig2;->c()Lzx;

    move-result-object v13

    if-eqz v13, :cond_a

    invoke-static {v13}, LhI0;->J(Lzx;)Z

    move-result v13

    if-ne v13, v12, :cond_a

    move v13, v12

    goto :goto_4

    :cond_a
    move v13, v7

    :goto_4
    if-eqz v13, :cond_f

    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v8, v5, Lig2;

    if-eqz v8, :cond_e

    check-cast v5, Lig2;

    invoke-interface {v5}, Lig2;->c()Lzx;

    move-result-object v5

    invoke-static {v5, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ldx;

    invoke-static {v5}, LIR;->h(LlM;)LSc0;

    move-result-object v5

    sget-object v8, LJA0;->a:Ljava/lang/String;

    invoke-static {v5}, LJA0;->f(LSc0;)Lkx;

    move-result-object v5

    if-eqz v5, :cond_f

    iget-boolean v8, v1, LDg2;->g:Z

    if-nez v8, :cond_d

    sget-object v8, LJA0;->n:Ljava/util/List;

    check-cast v8, Ljava/lang/Iterable;

    instance-of v13, v8, Ljava/util/Collection;

    if-eqz v13, :cond_b

    move-object v13, v8

    check-cast v13, Ljava/util/Collection;

    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_b

    goto :goto_5

    :cond_b
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LIA0;

    iget-object v13, v13, LIA0;->a:Lkx;

    invoke-virtual {v13, v5}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_c

    goto :goto_6

    :cond_d
    :goto_5
    invoke-static {v5}, LYC0;->e(Lkx;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object v11

    goto :goto_6

    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_f
    :goto_6
    if-eqz v11, :cond_10

    iget-boolean v3, v1, LDg2;->a:Z

    invoke-static {v11, v3}, LCg2;->q(Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v0, v3, v1}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_10
    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v5

    instance-of v8, v5, LHy0;

    if-eqz v8, :cond_12

    check-cast v5, LHy0;

    iget-object v0, v5, LHy0;->a:LtI0;

    if-eqz v0, :cond_11

    invoke-static {v0}, LUv2;->e0(LtI0;)Llk2;

    move-result-object v0

    invoke-static {v0, v1, v2}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_11
    iget-object v1, v5, LHy0;->b:Ljava/util/LinkedHashSet;

    const-string v0, "types"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/AssertionError;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v2, "There should be no intersection type in existing descriptors, but found: "

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v5, 0x0

    const/16 v6, 0x3f

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_12
    invoke-interface {v5}, Lig2;->c()Lzx;

    move-result-object v5

    if-eqz v5, :cond_22

    invoke-static {v5}, LX10;->f(LlM;)Z

    move-result v8

    if-eqz v8, :cond_13

    const-string v0, "error/NonExistentClass"

    invoke-static {v0}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object v0

    check-cast v5, Ldx;

    return-object v0

    :cond_13
    instance-of v8, v5, Ldx;

    if-eqz v8, :cond_1a

    invoke-static {v0}, LhI0;->z(LtI0;)Z

    move-result v11

    if-eqz v11, :cond_1a

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ne v3, v12, :cond_19

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIg2;

    invoke-virtual {v0}, LIg2;->b()LtI0;

    move-result-object v3

    invoke-static {v3, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LIg2;->a()LRl2;

    move-result-object v5

    sget-object v6, LRl2;->d:LRl2;

    if-ne v5, v6, :cond_14

    const-string v0, "java/lang/Object"

    invoke-static {v0}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object v0

    goto :goto_8

    :cond_14
    invoke-virtual {v0}, LIg2;->a()LRl2;

    move-result-object v0

    const-string v5, "getProjectionKind(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v4, :cond_15

    goto :goto_7

    :cond_15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_17

    if-eq v0, v12, :cond_16

    iget-object v0, v1, LDg2;->f:LDg2;

    if-nez v0, :cond_18

    goto :goto_7

    :cond_16
    iget-object v0, v1, LDg2;->h:LDg2;

    if-nez v0, :cond_18

    goto :goto_7

    :cond_17
    iget-object v0, v1, LDg2;->i:LDg2;

    if-nez v0, :cond_18

    :goto_7
    move-object v0, v1

    :cond_18
    invoke-static {v3, v0, v2}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    :goto_8
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, LKD0;

    invoke-static {v0}, LTA1;->r(LKD0;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LTA1;->h(Ljava/lang/String;)LKD0;

    move-result-object v0

    return-object v0

    :cond_19
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "arrays must have one type argument"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1a
    if-eqz v8, :cond_1e

    invoke-static {v5}, Lxw0;->b(LlM;)Z

    move-result v6

    if-eqz v6, :cond_1b

    iget-boolean v6, v1, LDg2;->b:Z

    if-nez v6, :cond_1b

    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    invoke-static {v0, v6}, LQF0;->t(LxI0;Ljava/util/HashSet;)LxI0;

    move-result-object v6

    check-cast v6, LtI0;

    if-eqz v6, :cond_1b

    new-instance v10, LDg2;

    iget-boolean v11, v1, LDg2;->a:Z

    iget-boolean v13, v1, LDg2;->c:Z

    iget-boolean v14, v1, LDg2;->d:Z

    iget-boolean v15, v1, LDg2;->e:Z

    iget-object v0, v1, LDg2;->f:LDg2;

    iget-boolean v3, v1, LDg2;->g:Z

    iget-object v4, v1, LDg2;->h:LDg2;

    iget-object v1, v1, LDg2;->i:LDg2;

    const/16 v20, 0x200

    const/4 v12, 0x1

    move-object/from16 v16, v0

    move-object/from16 v19, v1

    move/from16 v17, v3

    move-object/from16 v18, v4

    invoke-direct/range {v10 .. v20}, LDg2;-><init>(ZZZZZLDg2;ZLDg2;LDg2;I)V

    invoke-static {v6, v10, v2}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_1b
    if-eqz v4, :cond_1c

    move-object v4, v5

    check-cast v4, Ldx;

    sget-object v6, LhI0;->e:Lo41;

    sget-object v6, LFZ1;->Q:LSc0;

    invoke-static {v4, v6}, LhI0;->b(Ldx;LSc0;)Z

    move-result v4

    if-eqz v4, :cond_1c

    const-string v3, "java/lang/Class"

    invoke-static {v3}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object v3

    goto :goto_9

    :cond_1c
    check-cast v5, Ldx;

    invoke-interface {v5}, Ldx;->a()Ldx;

    move-result-object v4

    const-string v6, "getOriginal(...)"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v5}, Ldx;->b()Lmx;

    move-result-object v4

    sget-object v7, Lmx;->d:Lmx;

    if-ne v4, v7, :cond_1d

    invoke-interface {v5}, LlM;->f()LlM;

    move-result-object v4

    invoke-static {v4, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v5, v4

    check-cast v5, Ldx;

    :cond_1d
    invoke-interface {v5}, Ldx;->a()Ldx;

    move-result-object v4

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v3}, LCg2;->F(Ldx;LyV0;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object v3

    :goto_9
    invoke-interface {v2, v0, v3, v1}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_1e
    instance-of v3, v5, LEg2;

    if-eqz v3, :cond_20

    check-cast v5, LEg2;

    invoke-static {v5}, LUv2;->J(LEg2;)LtI0;

    move-result-object v2

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-static {v2}, LUv2;->U(LtI0;)Llk2;

    move-result-object v2

    :cond_1f
    sget-object v0, Llf0;->b:Llf0;

    invoke-static {v2, v1, v0}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_20
    instance-of v3, v5, Lag2;

    if-eqz v3, :cond_21

    iget-boolean v3, v1, LDg2;->j:Z

    if-eqz v3, :cond_21

    check-cast v5, Lag2;

    check-cast v5, LlS;

    invoke-virtual {v5}, LlS;->I0()LKU1;

    move-result-object v0

    invoke-static {v0, v1, v2}, LCg2;->d0(LtI0;LDg2;LHe0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_21
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unknown type "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_22
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "no descriptor for type constructor of "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_23
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_24
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_25
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final e(Lwd1;ZLIH1;ZJFLh11;LXB;I)V
    .locals 18

    move-object/from16 v6, p0

    move/from16 v7, p1

    move-object/from16 v8, p2

    move/from16 v9, p3

    move-object/from16 v10, p7

    move/from16 v11, p9

    move-object/from16 v12, p8

    check-cast v12, LfC;

    const v0, -0x1bcadee8

    invoke-virtual {v12, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v11, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_2

    and-int/lit8 v0, v11, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v12, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v12, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v11

    goto :goto_2

    :cond_2
    move v0, v11

    :goto_2
    and-int/lit8 v2, v11, 0x30

    const/16 v3, 0x20

    if-nez v2, :cond_4

    invoke-virtual {v12, v7}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_3

    move v2, v3

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, v11, 0x180

    if-nez v2, :cond_6

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-virtual {v12, v2}, LfC;->d(I)Z

    move-result v2

    if-eqz v2, :cond_5

    const/16 v2, 0x100

    goto :goto_4

    :cond_5
    const/16 v2, 0x80

    :goto_4
    or-int/2addr v0, v2

    :cond_6
    and-int/lit16 v2, v11, 0xc00

    if-nez v2, :cond_8

    invoke-virtual {v12, v9}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_7

    const/16 v2, 0x800

    goto :goto_5

    :cond_7
    const/16 v2, 0x400

    :goto_5
    or-int/2addr v0, v2

    :cond_8
    and-int/lit16 v2, v11, 0x6000

    if-nez v2, :cond_9

    or-int/lit16 v0, v0, 0x2000

    :cond_9
    const/high16 v2, 0x180000

    and-int/2addr v2, v11

    if-nez v2, :cond_b

    invoke-virtual {v12, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x100000

    goto :goto_6

    :cond_a
    const/high16 v2, 0x80000

    :goto_6
    or-int/2addr v0, v2

    :cond_b
    const v2, 0x82493

    and-int/2addr v2, v0

    const v4, 0x82492

    const/4 v5, 0x0

    if-eq v2, v4, :cond_c

    const/4 v2, 0x1

    goto :goto_7

    :cond_c
    move v2, v5

    :goto_7
    and-int/lit8 v4, v0, 0x1

    invoke-virtual {v12, v4, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-virtual {v12}, LfC;->T()V

    and-int/lit8 v2, v11, 0x1

    const v4, -0xe001

    if-eqz v2, :cond_e

    invoke-virtual {v12}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual {v12}, LfC;->R()V

    and-int/2addr v0, v4

    move-wide/from16 v14, p4

    goto :goto_9

    :cond_e
    :goto_8
    and-int/2addr v0, v4

    const-wide v14, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_9
    invoke-virtual {v12}, LfC;->q()V

    if-eqz v7, :cond_12

    sget v2, LCP1;->a:F

    sget-object v2, LIH1;->a:LIH1;

    if-ne v8, v2, :cond_f

    if-eqz v9, :cond_10

    :cond_f
    sget-object v2, LIH1;->b:LIH1;

    if-ne v8, v2, :cond_11

    if-eqz v9, :cond_11

    :cond_10
    const/4 v2, 0x1

    goto :goto_a

    :cond_11
    move v2, v5

    :goto_a
    move v4, v2

    goto :goto_c

    :cond_12
    sget v2, LCP1;->a:F

    sget-object v2, LIH1;->a:LIH1;

    if-ne v8, v2, :cond_13

    if-eqz v9, :cond_14

    :cond_13
    sget-object v2, LIH1;->b:LIH1;

    if-ne v8, v2, :cond_15

    if-eqz v9, :cond_15

    :cond_14
    const/4 v2, 0x1

    goto :goto_b

    :cond_15
    move v2, v5

    :goto_b
    if-nez v2, :cond_16

    const/4 v4, 0x1

    goto :goto_c

    :cond_16
    move v4, v5

    :goto_c
    if-eqz v4, :cond_17

    sget-object v2, LYI;->b:LAn;

    goto :goto_d

    :cond_17
    sget-object v2, LYI;->a:LAn;

    :goto_d
    and-int/lit8 v13, v0, 0xe

    if-eq v13, v1, :cond_19

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_18

    invoke-virtual {v12, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_e

    :cond_18
    move v1, v5

    goto :goto_f

    :cond_19
    :goto_e
    const/4 v1, 0x1

    :goto_f
    and-int/lit8 v0, v0, 0x70

    if-ne v0, v3, :cond_1a

    const/4 v0, 0x1

    goto :goto_10

    :cond_1a
    move v0, v5

    :goto_10
    or-int/2addr v0, v1

    invoke-virtual {v12, v4}, LfC;->g(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1b

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_1c

    :cond_1b
    new-instance v1, LLa;

    invoke-direct {v1, v6, v7, v4}, LLa;-><init>(Lwd1;ZZ)V

    invoke-virtual {v12, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1c
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v5, v1}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    sget-object v0, LTC;->s:LD02;

    invoke-virtual {v12, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LBn2;

    new-instance v0, LMa;

    move-wide/from16 v16, v14

    move-object v14, v2

    move-wide/from16 v2, v16

    invoke-direct/range {v0 .. v6}, LMa;-><init>(LBn2;JZLh11;Lwd1;)V

    const v1, 0x515e2041

    invoke-static {v1, v0, v12}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    or-int/lit16 v1, v13, 0x180

    invoke-static {v6, v14, v0, v12, v1}, LCg2;->c(Lwd1;Lp7;LwB;LXB;I)V

    goto :goto_11

    :cond_1d
    invoke-virtual {v12}, LfC;->R()V

    move-wide/from16 v2, p4

    :goto_11
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_1e

    new-instance v0, LNa;

    move-object v1, v6

    move v4, v9

    move v9, v11

    move-wide v5, v2

    move v2, v7

    move-object v3, v8

    move-object v8, v10

    move/from16 v7, p6

    invoke-direct/range {v0 .. v9}, LNa;-><init>(Lwd1;ZLIH1;ZJFLh11;I)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1e
    return-void
.end method

.method public static final e0(LeN0;LB82;Lvd1;)V
    .locals 11

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    :goto_0
    move-object v2, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    invoke-static {v1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    :try_start_0
    invoke-virtual {p0}, LeN0;->d()Lf92;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :cond_1
    :try_start_1
    iget-object v8, p0, LeN0;->e:LR82;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v8, :cond_2

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :cond_2
    :try_start_2
    invoke-virtual {p0}, LeN0;->c()LYI0;

    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v7, :cond_3

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :cond_3
    :try_start_3
    iget-object v5, p0, LeN0;->a:Ly72;

    iget-object v6, v0, Lf92;->a:Le92;

    invoke-virtual {p0}, LeN0;->b()Z

    move-result v9

    move-object v4, p1

    move-object v10, p2

    invoke-static/range {v4 .. v10}, Lfk0;->b0(LB82;Ly72;Le92;LYI0;LR82;ZLvd1;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    invoke-static {v1, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p0
.end method

.method public static final f(Lh11;Lte0;ZLXB;I)V
    .locals 4

    check-cast p3, LfC;

    const v0, 0x7ddd909a

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    invoke-virtual {p3, p2}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x100

    goto :goto_3

    :cond_3
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    const/4 v3, 0x1

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    and-int/2addr v0, v3

    invoke-virtual {p3, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    sget v0, LCP1;->a:F

    sget v1, LCP1;->b:F

    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v0

    new-instance v1, LHa;

    invoke-direct {v1, p1, p2}, LHa;-><init>(Lte0;Z)V

    invoke-static {v0, v1}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v0

    invoke-static {p3, v0}, LGz0;->q(LXB;Lh11;)V

    goto :goto_5

    :cond_5
    invoke-virtual {p3}, LfC;->R()V

    :goto_5
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_6

    new-instance v0, LFa;

    invoke-direct {v0, p0, p1, p2, p4}, LFa;-><init>(Lh11;Lte0;ZI)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final g(Lq82;ZLXB;I)V
    .locals 11

    check-cast p2, LfC;

    const v0, 0x25552d88

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p2, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    invoke-virtual {p2, p1}, LfC;->g(Z)Z

    move-result v1

    const/16 v2, 0x20

    if-eqz v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    and-int/lit8 v1, v0, 0x13

    const/16 v3, 0x12

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v1, v3, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    move v1, v5

    :goto_2
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {p2, v3, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_d

    if-eqz p1, :cond_c

    const v1, 0x5b336eec

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    iget-object v3, p0, Lq82;->d:LeN0;

    const/4 v6, 0x0

    if-eqz v3, :cond_4

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v3

    if-eqz v3, :cond_4

    iget-object v3, v3, Lf92;->a:Le92;

    iget-object v7, p0, Lq82;->d:LeN0;

    if-eqz v7, :cond_3

    iget-boolean v7, v7, LeN0;->p:Z

    goto :goto_3

    :cond_3
    move v7, v4

    :goto_3
    if-nez v7, :cond_4

    move-object v6, v3

    :cond_4
    if-nez v6, :cond_6

    const v0, 0x5b336eeb

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    :cond_5
    :goto_4
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto/16 :goto_a

    :cond_6
    invoke-virtual {p2, v1}, LfC;->Y(I)V

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v1

    iget-wide v7, v1, LB82;->b:J

    invoke-static {v7, v8}, Lv92;->c(J)Z

    move-result v1

    const v3, 0x7ae91d8e

    if-nez v1, :cond_9

    const v1, 0x7dc11ac6

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    iget-object v1, p0, Lq82;->b:Lvd1;

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v7

    iget-wide v7, v7, LB82;->b:J

    shr-long/2addr v7, v2

    long-to-int v2, v7

    invoke-interface {v1, v2}, Lvd1;->N(I)I

    move-result v1

    iget-object v2, p0, Lq82;->b:Lvd1;

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v7

    iget-wide v7, v7, LB82;->b:J

    const-wide v9, 0xffffffffL

    and-long/2addr v7, v9

    long-to-int v7, v7

    invoke-interface {v2, v7}, Lvd1;->N(I)I

    move-result v2

    invoke-virtual {v6, v1}, Le92;->a(I)LIH1;

    move-result-object v1

    sub-int/2addr v2, v4

    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {v6, v2}, Le92;->a(I)LIH1;

    move-result-object v2

    iget-object v6, p0, Lq82;->d:LeN0;

    if-eqz v6, :cond_7

    iget-object v6, v6, LeN0;->m:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-ne v6, v4, :cond_7

    const v6, 0x7dc77b9a

    invoke-virtual {p2, v6}, LfC;->Y(I)V

    shl-int/lit8 v6, v0, 0x6

    and-int/lit16 v6, v6, 0x380

    or-int/lit8 v6, v6, 0x6

    invoke-static {v4, v1, p0, p2, v6}, LY51;->b(ZLIH1;Lq82;LXB;I)V

    :goto_5
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_6

    :cond_7
    invoke-virtual {p2, v3}, LfC;->Y(I)V

    goto :goto_5

    :goto_6
    iget-object v1, p0, Lq82;->d:LeN0;

    if-eqz v1, :cond_8

    iget-object v1, v1, LeN0;->n:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-ne v1, v4, :cond_8

    const v1, 0x7dcccf7b

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    invoke-static {v5, v2, p0, p2, v0}, LY51;->b(ZLIH1;Lq82;LXB;I)V

    :goto_7
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_8

    :cond_8
    invoke-virtual {p2, v3}, LfC;->Y(I)V

    goto :goto_7

    :goto_8
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_9

    :cond_9
    invoke-virtual {p2, v3}, LfC;->Y(I)V

    goto :goto_8

    :goto_9
    iget-object v0, p0, Lq82;->d:LeN0;

    if-eqz v0, :cond_5

    iget-object v1, v0, LeN0;->l:LOl1;

    iget-object v2, p0, Lq82;->u:LB82;

    iget-object v2, v2, LB82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v3

    iget-object v3, v3, LB82;->a:Lwd;

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_a
    invoke-virtual {v0}, LeN0;->b()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p0}, Lq82;->r()V

    goto/16 :goto_4

    :cond_b
    invoke-virtual {p0}, Lq82;->o()V

    goto/16 :goto_4

    :goto_a
    invoke-virtual {p2, v5}, LfC;->p(Z)V

    goto :goto_b

    :cond_c
    const v0, 0x768ee72a

    invoke-virtual {p2, v0}, LfC;->Y(I)V

    invoke-virtual {p2, v5}, LfC;->p(Z)V

    invoke-virtual {p0}, Lq82;->o()V

    goto :goto_b

    :cond_d
    invoke-virtual {p2}, LfC;->R()V

    :goto_b
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_e

    new-instance v0, LhG;

    invoke-direct {v0, p0, p1, p3}, LhG;-><init>(Lq82;ZI)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final g0(LXj1;LRc0;)Ljava/util/ArrayList;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p0, p1, v0}, LCg2;->E(LXj1;LRc0;Ljava/util/ArrayList;)V

    return-object v0
.end method

.method public static final h(Lq82;LXB;I)V
    .locals 12

    move-object v4, p1

    check-cast v4, LfC;

    const p1, -0x5597ad88

    invoke-virtual {v4, p1}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    const/4 v6, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v6

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v0, p1, 0x3

    const/4 v1, 0x1

    const/4 v7, 0x0

    if-eq v0, v6, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    move v0, v7

    :goto_1
    and-int/2addr p1, v1

    invoke-virtual {v4, p1, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_c

    iget-object p1, p0, Lq82;->d:LeN0;

    if-eqz p1, :cond_b

    iget-object p1, p1, LeN0;->o:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-ne p1, v1, :cond_b

    invoke-virtual {p0}, Lq82;->m()Lwd;

    move-result-object p1

    if-eqz p1, :cond_b

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_b

    const p1, -0x7de7ecc8

    invoke-virtual {v4, p1}, LfC;->Y(I)V

    invoke-virtual {v4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-nez p1, :cond_2

    if-ne v0, v1, :cond_3

    :cond_2
    new-instance v0, Lj82;

    invoke-direct {v0, p0}, Lj82;-><init>(Lq82;)V

    invoke-virtual {v4, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, LB72;

    sget-object p1, LTC;->h:LD02;

    invoke-virtual {v4, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LcR;

    iget-object v2, p0, Lq82;->b:Lvd1;

    invoke-virtual {p0}, Lq82;->n()LB82;

    move-result-object v3

    iget-wide v8, v3, LB82;->b:J

    sget v3, Lv92;->c:I

    const/16 v3, 0x20

    shr-long/2addr v8, v3

    long-to-int v5, v8

    invoke-interface {v2, v5}, Lvd1;->N(I)I

    move-result v2

    iget-object v5, p0, Lq82;->d:LeN0;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, LeN0;->d()Lf92;

    move-result-object v5

    goto :goto_2

    :cond_4
    const/4 v5, 0x0

    :goto_2
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v5, Lf92;->a:Le92;

    iget-object v8, v5, Le92;->a:LZ82;

    iget-object v8, v8, LZ82;->a:Lwd;

    iget-object v8, v8, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    invoke-static {v2, v7, v8}, Lfk0;->r(III)I

    move-result v2

    invoke-virtual {v5, v2}, Le92;->c(I)LiE1;

    move-result-object v2

    iget v5, v2, LiE1;->a:F

    sget v8, LH72;->a:F

    invoke-interface {p1, v8}, LcR;->f0(F)F

    move-result p1

    int-to-float v8, v6

    div-float/2addr p1, v8

    add-float/2addr p1, v5

    iget v2, v2, LiE1;->d:F

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v8, p1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v10, p1

    shl-long v2, v8, v3

    const-wide v8, 0xffffffffL

    and-long/2addr v8, v10

    or-long/2addr v2, v8

    invoke-virtual {v4, v2, v3}, LfC;->e(J)Z

    move-result p1

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez p1, :cond_5

    if-ne v5, v1, :cond_6

    :cond_5
    new-instance v5, LqG;

    invoke-direct {v5, v2, v3}, LqG;-><init>(J)V

    invoke-virtual {v4, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast v5, Lwd1;

    invoke-virtual {v4, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr p1, v8

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez p1, :cond_7

    if-ne v8, v1, :cond_8

    :cond_7
    new-instance v8, LuG;

    invoke-direct {v8, v7, v0, p0}, LuG;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v8, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object p1, Le11;->a:Le11;

    invoke-static {p1, v0, v8}, LS32;->a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;

    move-result-object p1

    invoke-virtual {v4, v2, v3}, LfC;->e(J)Z

    move-result v0

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v0, :cond_9

    if-ne v8, v1, :cond_a

    :cond_9
    new-instance v8, La9;

    invoke-direct {v8, v2, v3, v6}, La9;-><init>(JI)V

    invoke-virtual {v4, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v7, v8}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    const-wide/16 v2, 0x0

    move-object v0, v5

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lb9;->a(Lwd1;Lh11;JLXB;I)V

    :goto_3
    invoke-virtual {v4, v7}, LfC;->p(Z)V

    goto :goto_4

    :cond_b
    const p1, 0x7f222faa

    invoke-virtual {v4, p1}, LfC;->Y(I)V

    goto :goto_3

    :cond_c
    invoke-virtual {v4}, LfC;->R()V

    :goto_4
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_d

    new-instance v0, Lca;

    invoke-direct {v0, p0, p2, v6}, Lca;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_d
    return-void
.end method

.method public static h0(Landroidx/media3/common/util/ParsableBitArray;III)I
    .locals 4

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/16 v1, 0x1f

    const/4 v2, 0x1

    if-gt v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    shl-int v0, v2, p1

    sub-int/2addr v0, v2

    shl-int v1, v2, p2

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, LR81;->q(II)I

    move-result v3

    shl-int/2addr v2, p3

    invoke-static {v3, v2}, LR81;->q(II)I

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v2

    if-ge v2, p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result p1

    if-ne p1, v0, :cond_4

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v0

    if-ge v0, p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result p2

    add-int/2addr p1, p2

    if-ne p2, v1, :cond_4

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result p2

    if-ge p2, p3, :cond_3

    :goto_1
    const/4 p0, -0x1

    return p0

    :cond_3
    invoke-virtual {p0, p3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result p0

    add-int/2addr p0, p1

    return p0

    :cond_4
    return p1
.end method

.method public static final i(LXx2;)V
    .locals 30

    move-object/from16 v0, p0

    iget-object v0, v0, LXx2;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    const/16 v1, 0x8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "borderColor"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    const-string v5, "borderLeftColor"

    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v12, 0x2

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v5, v4

    new-instance v4, Lkotlin/Pair;

    const-string v6, "borderRightColor"

    invoke-direct {v4, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v13, 0x1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v6, v5

    new-instance v5, Lkotlin/Pair;

    const-string v7, "borderTopColor"

    invoke-direct {v5, v7, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v14, 0x3

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v7, v6

    new-instance v6, Lkotlin/Pair;

    const-string v8, "borderBottomColor"

    invoke-direct {v6, v8, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v15, 0x4

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v8, v7

    new-instance v7, Lkotlin/Pair;

    const-string v9, "borderStartColor"

    invoke-direct {v7, v9, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v3, 0x5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v9, v8

    new-instance v8, Lkotlin/Pair;

    const-string v10, "borderEndColor"

    invoke-direct {v8, v10, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v3, 0x9

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object v10, v9

    new-instance v9, Lkotlin/Pair;

    const-string v11, "borderBlockColor"

    invoke-direct {v9, v11, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v3, 0xa

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    move/from16 v16, v3

    move-object v3, v10

    new-instance v10, Lkotlin/Pair;

    const-string v14, "borderBlockEndColor"

    invoke-direct {v10, v14, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v11, 0xb

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    new-instance v14, Lkotlin/Pair;

    const-string v15, "borderBlockStartColor"

    invoke-direct {v14, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v11, v14

    move/from16 v14, v16

    filled-new-array/range {v2 .. v11}, [Lkotlin/Pair;

    move-result-object v2

    new-instance v3, Llf0;

    invoke-direct {v3, v12}, Llf0;-><init>(I)V

    move v4, v1

    :goto_0
    const/4 v5, 0x0

    const-class v6, Ljava/lang/Integer;

    if-ge v4, v14, :cond_1

    aget-object v7, v2, v4

    iget-object v8, v7, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v7, v7, Lkotlin/Pair;->b:Ljava/lang/Object;

    new-instance v9, LBs;

    invoke-direct {v9, v1, v3, v7}, LBs;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, LbD;

    sget-object v10, Lme;->a:LGV0;

    new-instance v10, Lkotlin/Pair;

    sget-object v11, LIF1;->a:LJF1;

    invoke-virtual {v11, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v10, v12, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v12, Lme;->a:LGV0;

    invoke-virtual {v12, v10}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lje;

    if-nez v10, :cond_0

    sget-object v10, Lhh;->f:Lhh;

    new-instance v12, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v11, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v15, v6, v13, v10}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v15, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v10, v12

    :cond_0
    invoke-direct {v7, v8, v10, v9}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    const-string v23, "borderStartWidth"

    const-string v24, "borderEndWidth"

    const-string v18, "borderWidth"

    const-string v19, "borderLeftWidth"

    const-string v20, "borderRightWidth"

    const-string v21, "borderTopWidth"

    const-string v22, "borderBottomWidth"

    filled-new-array/range {v18 .. v24}, [Ljava/lang/String;

    move-result-object v2

    new-instance v3, Llf0;

    const/4 v4, 0x4

    invoke-direct {v3, v4}, Llf0;-><init>(I)V

    move v4, v1

    move v7, v4

    :goto_1
    const-class v8, Ljava/lang/Float;

    const/4 v9, 0x7

    if-ge v4, v9, :cond_3

    aget-object v9, v2, v4

    add-int/lit8 v10, v7, 0x1

    new-instance v11, LCs;

    invoke-direct {v11, v3, v7, v13}, LCs;-><init>(LHe0;II)V

    new-instance v7, LbD;

    sget-object v12, Lme;->a:LGV0;

    new-instance v12, Lkotlin/Pair;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v12, v15, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Lme;->a:LGV0;

    invoke-virtual {v1, v12}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lje;

    if-nez v1, :cond_2

    sget-object v1, Lhh;->i:Lhh;

    new-instance v12, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v14, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-direct {v15, v8, v13, v1}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v15, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v1, v12

    :cond_2
    invoke-direct {v7, v9, v1, v11}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    move v7, v10

    const/4 v1, 0x0

    goto :goto_1

    :cond_3
    const-string v28, "borderStartEndRadius"

    const-string v29, "borderStartStartRadius"

    const-string v17, "borderRadius"

    const-string v18, "borderTopLeftRadius"

    const-string v19, "borderTopRightRadius"

    const-string v20, "borderBottomRightRadius"

    const-string v21, "borderBottomLeftRadius"

    const-string v22, "borderTopStartRadius"

    const-string v23, "borderTopEndRadius"

    const-string v24, "borderBottomStartRadius"

    const-string v25, "borderBottomEndRadius"

    const-string v26, "borderEndEndRadius"

    const-string v27, "borderEndStartRadius"

    filled-new-array/range {v17 .. v29}, [Ljava/lang/String;

    move-result-object v1

    new-instance v2, Llf0;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, Llf0;-><init>(I)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_2
    const/16 v7, 0xd

    if-ge v3, v7, :cond_5

    aget-object v7, v1, v3

    add-int/lit8 v9, v4, 0x1

    new-instance v10, LCs;

    const/4 v11, 0x0

    invoke-direct {v10, v2, v4, v11}, LCs;-><init>(LHe0;II)V

    new-instance v4, LbD;

    sget-object v12, Lme;->a:LGV0;

    new-instance v12, Lkotlin/Pair;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v12, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v11, Lme;->a:LGV0;

    invoke-virtual {v11, v12}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lje;

    if-nez v11, :cond_4

    sget-object v11, Lhh;->g:Lhh;

    new-instance v12, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v14, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    invoke-direct {v15, v14, v13, v11}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v15, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v11, v12

    :cond_4
    invoke-direct {v4, v7, v11, v10}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    move v4, v9

    goto :goto_2

    :cond_5
    new-instance v1, LI;

    invoke-direct {v1, v7}, LI;-><init>(I)V

    new-instance v2, LbD;

    sget-object v3, Lme;->a:LGV0;

    new-instance v3, Lkotlin/Pair;

    sget-object v4, LIF1;->a:LJF1;

    const-class v7, Ljava/lang/String;

    invoke-virtual {v4, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v3, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v8, Lme;->a:LGV0;

    invoke-virtual {v8, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_6

    sget-object v3, Lhh;->h:Lhh;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-virtual {v4, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v11, v7, v13, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v10

    :cond_6
    const-string v7, "borderStyle"

    invoke-direct {v2, v7, v3, v1}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LI;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, LI;-><init>(I)V

    new-instance v2, LbD;

    new-instance v3, Lkotlin/Pair;

    invoke-virtual {v4, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v3, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_7

    sget-object v3, Lhh;->e:Lhh;

    new-instance v7, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v4, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v10, v6, v13, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v7, v10, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v7

    :cond_7
    const-string v6, "backgroundColor"

    invoke-direct {v2, v6, v3, v1}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LI;

    const/16 v2, 0xe

    invoke-direct {v1, v2}, LI;-><init>(I)V

    new-instance v2, LbD;

    new-instance v3, Lkotlin/Pair;

    const-class v6, Lcom/facebook/react/bridge/ReadableArray;

    invoke-virtual {v4, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v3, v7, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_8

    sget-object v3, Lhh;->j:Lhh;

    new-instance v7, Lje;

    new-instance v8, LqL0;

    invoke-virtual {v4, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v8, v4, v13, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v7, v8, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v7

    :cond_8
    const-string v4, "boxShadow"

    invoke-direct {v2, v4, v3, v1}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static i0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V
    .locals 11

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1}, LU2;->i(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-lt v0, v1, :cond_1

    invoke-static {p0, p1}, LU2;->i(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    return-void

    :cond_1
    iget v0, p0, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    iget v1, p0, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    if-le v0, v1, :cond_2

    move v2, v1

    goto :goto_0

    :cond_2
    move v2, v0

    :goto_0
    if-le v0, v1, :cond_3

    goto :goto_1

    :cond_3
    move v0, v1

    :goto_1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-ltz v2, :cond_c

    if-le v0, v1, :cond_4

    goto/16 :goto_5

    :cond_4
    iget v5, p0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit16 v5, v5, 0xfff

    const/16 v6, 0x81

    if-eq v5, v6, :cond_b

    const/16 v6, 0xe1

    if-eq v5, v6, :cond_b

    const/16 v6, 0x12

    if-ne v5, v6, :cond_5

    goto/16 :goto_4

    :cond_5
    const/16 v4, 0x800

    if-gt v1, v4, :cond_6

    invoke-static {p0, p1, v2, v0}, LCg2;->k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    return-void

    :cond_6
    sub-int v1, v0, v2

    const/16 v4, 0x400

    if-le v1, v4, :cond_7

    move v4, v3

    goto :goto_2

    :cond_7
    move v4, v1

    :goto_2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v5

    sub-int/2addr v5, v0

    rsub-int v6, v4, 0x800

    const-wide v7, 0x3fe999999999999aL    # 0.8

    int-to-double v9, v6

    mul-double/2addr v9, v7

    double-to-int v7, v9

    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    sub-int v7, v6, v7

    invoke-static {v5, v7}, Ljava/lang/Math;->min(II)I

    move-result v5

    sub-int/2addr v6, v5

    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v6

    sub-int/2addr v2, v6

    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v7

    invoke-static {v7}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result v7

    if-eqz v7, :cond_8

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v6, v6, -0x1

    :cond_8
    add-int v7, v0, v5

    const/4 v8, 0x1

    sub-int/2addr v7, v8

    invoke-interface {p1, v7}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v7

    invoke-static {v7}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result v7

    if-eqz v7, :cond_9

    add-int/lit8 v5, v5, -0x1

    :cond_9
    add-int v7, v6, v4

    add-int v9, v7, v5

    if-eq v4, v1, :cond_a

    add-int v1, v2, v6

    invoke-interface {p1, v2, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v1

    add-int/2addr v5, v0

    invoke-interface {p1, v0, v5}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/CharSequence;

    aput-object v1, v0, v3

    aput-object p1, v0, v8

    invoke-static {v0}, Landroid/text/TextUtils;->concat([Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_3

    :cond_a
    add-int/2addr v9, v2

    invoke-interface {p1, v2, v9}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    :goto_3
    invoke-static {p0, p1, v6, v7}, LCg2;->k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    return-void

    :cond_b
    :goto_4
    invoke-static {p0, v4, v3, v3}, LCg2;->k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    return-void

    :cond_c
    :goto_5
    invoke-static {p0, v4, v3, v3}, LCg2;->k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V

    return-void
.end method

.method public static final j(ILX31;)I
    .locals 5

    iget v0, p1, LX31;->c:I

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-ge v1, v0, :cond_3

    const/4 v2, 0x2

    invoke-static {v0, v1, v2, v1}, LLz;->d(IIII)I

    move-result v2

    iget-object v3, p1, LX31;->a:[Ljava/lang/Object;

    aget-object v4, v3, v2

    check-cast v4, LPy0;

    iget v4, v4, LPy0;->a:I

    if-ne v4, p0, :cond_1

    goto :goto_1

    :cond_1
    if-ge v4, p0, :cond_2

    add-int/lit8 v1, v2, 0x1

    aget-object v3, v3, v1

    check-cast v3, LPy0;

    iget v3, v3, LPy0;->a:I

    if-ge p0, v3, :cond_0

    :goto_1
    return v2

    :cond_2
    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_3
    return v1
.end method

.method public static j0(Landroid/view/inputmethod/EditorInfo;Z)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1}, LhZ;->b(Landroid/view/inputmethod/EditorInfo;Z)V

    :cond_0
    iget-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    if-nez v0, :cond_1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    :cond_1
    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    const-string v0, "androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED"

    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    return-void
.end method

.method public static k(Ljava/util/Collection;)Ljava/util/Collection;
    .locals 1

    instance-of v0, p0, LwE0;

    if-eqz v0, :cond_1

    instance-of v0, p0, LyE0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "kotlin.collections.MutableCollection"

    invoke-static {p0, v0}, LCg2;->o0(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    :goto_0
    :try_start_0
    check-cast p0, Ljava/util/Collection;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-class v0, LCg2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p0
.end method

.method public static k0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;II)V
    .locals 2

    iget-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    if-nez v0, :cond_0

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iput-object v0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    :cond_0
    if-eqz p1, :cond_1

    new-instance v0, Landroid/text/SpannableStringBuilder;

    invoke-direct {v0, p1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget-object p1, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    const-string v1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    iget-object p1, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    const-string v0, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD"

    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iget-object p0, p0, Landroid/view/inputmethod/EditorInfo;->extras:Landroid/os/Bundle;

    const-string p1, "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END"

    invoke-virtual {p0, p1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    return-void
.end method

.method public static l(Ljava/util/List;)Ljava/util/List;
    .locals 1

    instance-of v0, p0, LwE0;

    if-eqz v0, :cond_1

    instance-of v0, p0, LzE0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "kotlin.collections.MutableList"

    invoke-static {p0, v0}, LCg2;->o0(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    :goto_0
    :try_start_0
    check-cast p0, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-class v0, LCg2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p0
.end method

.method public static l0(Landroidx/media3/common/util/ParsableBitArray;)V
    .locals 2

    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v1

    if-eqz v0, :cond_0

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_0
    if-eqz v1, :cond_1

    const/4 v0, 0x6

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1
    return-void
.end method

.method public static m(Ljava/lang/Object;)Ljava/util/Map;
    .locals 1

    instance-of v0, p0, LwE0;

    if-eqz v0, :cond_1

    instance-of v0, p0, LBE0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "kotlin.collections.MutableMap"

    invoke-static {p0, v0}, LCg2;->o0(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    :goto_0
    :try_start_0
    check-cast p0, Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-class v0, LCg2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p0
.end method

.method public static m0(Landroidx/media3/common/util/ParsableBitArray;)V
    .locals 12

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v1

    const/4 v2, 0x6

    if-nez v1, :cond_0

    invoke-virtual {p0, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    return-void

    :cond_0
    const/16 v3, 0x10

    const/4 v4, 0x5

    const/16 v5, 0x8

    invoke-static {p0, v4, v5, v3}, LCg2;->h0(Landroidx/media3/common/util/ParsableBitArray;III)I

    move-result v3

    const/4 v6, 0x1

    add-int/2addr v3, v6

    const/4 v7, 0x7

    if-ne v1, v6, :cond_1

    mul-int/2addr v3, v7

    invoke-virtual {p0, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    return-void

    :cond_1
    if-ne v1, v0, :cond_9

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v1

    if-eqz v1, :cond_2

    move v8, v6

    goto :goto_0

    :cond_2
    move v8, v4

    :goto_0
    if-eqz v1, :cond_3

    move v4, v7

    :cond_3
    if-eqz v1, :cond_4

    move v2, v5

    :cond_4
    const/4 v1, 0x0

    move v5, v1

    :goto_1
    if-ge v5, v3, :cond_9

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    const/16 v10, 0xb4

    if-eqz v9, :cond_5

    invoke-virtual {p0, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    move v9, v1

    goto :goto_2

    :cond_5
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    const/4 v11, 0x3

    if-ne v9, v11, :cond_6

    invoke-virtual {p0, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    mul-int/2addr v9, v8

    if-eqz v9, :cond_6

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_6
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    mul-int/2addr v9, v8

    if-eqz v9, :cond_7

    if-eq v9, v10, :cond_7

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_7
    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :goto_2
    if-eqz v9, :cond_8

    if-eq v9, v10, :cond_8

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_8

    add-int/lit8 v5, v5, 0x1

    :cond_8
    add-int/2addr v5, v6

    goto :goto_1

    :cond_9
    return-void
.end method

.method public static n(Ljava/lang/Object;)Ljava/util/Set;
    .locals 1

    instance-of v0, p0, LwE0;

    if-eqz v0, :cond_1

    instance-of v0, p0, LOE0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "kotlin.collections.MutableSet"

    invoke-static {p0, v0}, LCg2;->o0(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    :goto_0
    :try_start_0
    check-cast p0, Ljava/util/Set;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    const-class v0, LCg2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p0
.end method

.method public static final n0(LO82;LeN0;LB82;LZr0;Lvd1;)V
    .locals 6

    iget-object v0, p1, LeN0;->d:Lgz2;

    iget-object v1, p1, LeN0;->v:LjG;

    iget-object v2, p1, LeN0;->w:LjG;

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, LIb;

    const/16 v5, 0xc

    invoke-direct {v4, v0, v1, v3, v5}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, p0, LO82;->a:LUo1;

    invoke-interface {v0, p2, p3, v4, v2}, LUo1;->a(LB82;LZr0;LIb;LjG;)V

    new-instance p3, LR82;

    invoke-direct {p3, p0, v0}, LR82;-><init>(LO82;LUo1;)V

    iget-object p0, p0, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0, p3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iput-object p3, v3, LYE1;->a:Ljava/lang/Object;

    iput-object p3, p1, LeN0;->e:LR82;

    invoke-static {p1, p2, p4}, LCg2;->e0(LeN0;LB82;Lvd1;)V

    return-void
.end method

.method public static o(IILjava/lang/String;)Ljava/lang/String;
    .locals 0

    if-gez p0, :cond_0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p2, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be negative"

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    if-ltz p1, :cond_1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p2, p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be greater than size (%s)"

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p2, "negative size: "

    invoke-static {p1, p2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static o0(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    if-nez p0, :cond_0

    const-string p0, "null"

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    :goto_0
    const-string v0, " cannot be cast to "

    invoke-static {p0, v0, p1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1, p0}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    const-class p0, LCg2;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0}, Lbz0;->W(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    throw p1
.end method

.method public static p(ILjava/lang/Object;)V
    .locals 2

    if-eqz p1, :cond_1

    invoke-static {p0, p1}, LCg2;->a0(ILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "kotlin.jvm.functions.Function"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0}, LCg2;->o0(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    :goto_0
    return-void
.end method

.method public static final p0(Ljava/io/File;)Lk70;
    .locals 4

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0}, LCg2;->S(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    const-string v3, "substring(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    sget-object p0, Ls00;->a:Ls00;

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    new-array v0, v0, [C

    sget-char v3, Ljava/io/File;->separatorChar:C

    aput-char v3, v0, v1

    invoke-static {p0, v0}, Lx12;->Y0(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    new-instance v3, Ljava/io/File;

    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    move-object p0, v0

    :goto_1
    new-instance v0, Lk70;

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1, p0}, Lk70;-><init>(Ljava/io/File;Ljava/util/List;)V

    return-object v0
.end method

.method public static final q(Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 1

    const-string v0, "possiblyPrimitiveType"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_1

    check-cast p0, LKD0;

    instance-of p1, p0, LJD0;

    if-eqz p1, :cond_1

    move-object p1, p0

    check-cast p1, LJD0;

    iget-object p1, p1, LJD0;->i:LnD0;

    if-eqz p1, :cond_1

    iget-object p0, p1, LnD0;->d:LRc0;

    if-eqz p0, :cond_0

    invoke-static {p0}, LYC0;->b(LRc0;)LYC0;

    move-result-object p0

    invoke-virtual {p0}, LYC0;->d()Ljava/lang/String;

    move-result-object p0

    const-string p1, "getInternalName(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LTA1;->i(Ljava/lang/String;)LID0;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 p0, 0xf

    invoke-static {p0}, LnD0;->a(I)V

    const/4 p0, 0x0

    throw p0

    :cond_1
    return-object p0
.end method

.method public static final q0(B)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    const-string p0, "quotation mark \'\"\'"

    return-object p0

    :cond_0
    const/4 v0, 0x2

    if-ne p0, v0, :cond_1

    const-string p0, "string escape sequence \'\\\'"

    return-object p0

    :cond_1
    const/4 v0, 0x4

    if-ne p0, v0, :cond_2

    const-string p0, "comma \',\'"

    return-object p0

    :cond_2
    const/4 v0, 0x5

    if-ne p0, v0, :cond_3

    const-string p0, "colon \':\'"

    return-object p0

    :cond_3
    const/4 v0, 0x6

    if-ne p0, v0, :cond_4

    const-string p0, "start of the object \'{\'"

    return-object p0

    :cond_4
    const/4 v0, 0x7

    if-ne p0, v0, :cond_5

    const-string p0, "end of the object \'}\'"

    return-object p0

    :cond_5
    const/16 v0, 0x8

    if-ne p0, v0, :cond_6

    const-string p0, "start of the array \'[\'"

    return-object p0

    :cond_6
    const/16 v0, 0x9

    if-ne p0, v0, :cond_7

    const-string p0, "end of the array \']\'"

    return-object p0

    :cond_7
    const/16 v0, 0xa

    if-ne p0, v0, :cond_8

    const-string p0, "end of the input"

    return-object p0

    :cond_8
    const/16 v0, 0x7f

    if-ne p0, v0, :cond_9

    const-string p0, "invalid token"

    return-object p0

    :cond_9
    const-string p0, "valid token"

    return-object p0
.end method

.method public static final r(C)B
    .locals 1

    const/16 v0, 0x7e

    if-ge p0, v0, :cond_0

    sget-object v0, LXv;->b:[B

    aget-byte p0, v0, p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final r0(I)I
    .locals 3

    const v0, 0x12492492

    and-int/2addr v0, p0

    const v1, 0x24924924

    and-int/2addr v1, p0

    const v2, -0x36db6db7

    and-int/2addr p0, v2

    shr-int/lit8 v2, v1, 0x1

    or-int/2addr v2, v0

    or-int/2addr p0, v2

    shl-int/lit8 v0, v0, 0x1

    and-int/2addr v0, v1

    or-int/2addr p0, v0

    return p0
.end method

.method public static s(JLjava/lang/String;Z)V
    .locals 0

    if-eqz p3, :cond_0

    return-void

    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p2, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p3, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public static final s0(LDM1;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LDM1;->getStackPresentation()LBM1;

    move-result-object p0

    sget-object v0, LBM1;->d:LBM1;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static t(Z)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static u(ZLjava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static v(ZLjava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static w(II)V
    .locals 2

    if-ltz p0, :cond_1

    if-lt p0, p1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index"

    if-ltz p0, :cond_3

    if-ltz p1, :cond_2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v1, p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must be less than size (%s)"

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "negative size: "

    invoke-static {p1, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {v1, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%s (%s) must not be negative"

    invoke-static {p1, p0}, LyB2;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    :goto_1
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static x(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    if-eqz p0, :cond_1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null value in entry: "

    const-string v1, "=null"

    invoke-static {p0, v0, v1}, LMm1;->q(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    const-string v0, "null key in entry: null="

    invoke-static {p1, v0}, Lvk;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static y(ILjava/lang/String;)V
    .locals 2

    if-ltz p0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " cannot be negative but was: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static z(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public abstract H(Ljm;Lvs1;)LI5;
.end method

.method public abstract K(LI5;LQz0;)V
.end method

.method public abstract P(LI5;I)Ljava/util/Map;
.end method

.method public abstract f0(LI5;)V
.end method
