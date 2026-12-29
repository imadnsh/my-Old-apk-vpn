.class public final LW81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNl2;
.implements LGG;
.implements Lpo1;
.implements LW01;
.implements LKh;
.implements Lps;
.implements LRy;
.implements LPc1;
.implements Lt40;
.implements LFX0;


# static fields
.field public static b:LW81;

.field public static final c:LTd;

.field public static final d:LW81;

.field public static final e:LW81;

.field public static final f:LW81;

.field public static final synthetic g:LW81;

.field public static final h:LW81;

.field public static final i:LW81;

.field public static final synthetic j:LW81;

.field public static final k:LsC;

.field public static final l:LW81;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LTd;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LW81;->c:LTd;

    new-instance v0, LW81;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->d:LW81;

    new-instance v0, LW81;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->e:LW81;

    new-instance v0, LW81;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->f:LW81;

    new-instance v0, LW81;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->g:LW81;

    new-instance v0, LW81;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->h:LW81;

    new-instance v0, LW81;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->i:LW81;

    new-instance v0, LW81;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->j:LW81;

    new-instance v0, LsC;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LW81;->k:LsC;

    new-instance v0, LW81;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LW81;->l:LW81;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LW81;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final j(F[F[F)F
    .locals 7

    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    move-result v1

    invoke-static {p1, v0}, Ljava/util/Arrays;->binarySearch([FF)I

    move-result v2

    if-ltz v2, :cond_0

    aget p0, p2, v2

    mul-float/2addr v1, p0

    return v1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    neg-int v2, v2

    add-int/lit8 v3, v2, -0x1

    array-length v4, p1

    add-int/lit8 v4, v4, -0x1

    const/4 v5, 0x0

    if-lt v3, v4, :cond_2

    array-length v0, p1

    add-int/lit8 v0, v0, -0x1

    aget v0, p1, v0

    array-length p1, p1

    add-int/lit8 p1, p1, -0x1

    aget p1, p2, p1

    cmpg-float p2, v0, v5

    if-nez p2, :cond_1

    return v5

    :cond_1
    div-float/2addr p1, v0

    mul-float/2addr p1, p0

    return p1

    :cond_2
    const/4 p0, -0x1

    if-ne v3, p0, :cond_3

    const/4 p0, 0x0

    aget p1, p1, p0

    aget p0, p2, p0

    move p2, p1

    move p1, v5

    move v3, p1

    goto :goto_0

    :cond_3
    aget p0, p1, v3

    aget p1, p1, v2

    aget v3, p2, v3

    aget p2, p2, v2

    move v6, p1

    move p1, p0

    move p0, p2

    move p2, v6

    :goto_0
    cmpg-float v2, p1, p2

    if-nez v2, :cond_4

    move v0, v5

    goto :goto_1

    :cond_4
    sub-float/2addr v0, p1

    sub-float/2addr p2, p1

    div-float/2addr v0, p2

    :goto_1
    const/high16 p1, 0x3f800000    # 1.0f

    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    sub-float/2addr p0, v3

    mul-float/2addr p0, p1

    add-float/2addr p0, v3

    mul-float/2addr p0, v1

    return p0
.end method

.method public static k(LKQ1;LT41;Ljava/util/List;LSG;Lte0;I)LAK;
    .locals 2

    and-int/lit8 v0, p5, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p1, v1

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    sget-object p2, Ls00;->a:Ls00;

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    sget-object p3, LJU;->a:LAP;

    sget-object p3, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p5

    invoke-virtual {p3, p5}, Lr0;->plus(LHG;)LHG;

    move-result-object p3

    invoke-static {p3}, LZI;->b(LHG;)LuF;

    move-result-object p3

    :cond_2
    const-string p5, "serializer"

    invoke-static {p0, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "scope"

    invoke-static {p3, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p5, Lq70;

    invoke-direct {p5, p0, p4}, Lq70;-><init>(LKQ1;Lte0;)V

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    new-instance p1, Lbz2;

    const/16 p0, 0x1d

    invoke-direct {p1, p0}, Lbz2;-><init>(I)V

    :goto_0
    new-instance p0, LCJ;

    invoke-direct {p0, p2, v1}, LCJ;-><init>(Ljava/util/List;LyF;)V

    invoke-static {p0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    new-instance p2, LAK;

    invoke-direct {p2, p5, p0, p1, p3}, LAK;-><init>(Lq70;Ljava/util/List;LZG;LSG;)V

    return-object p2
.end method

.method public static l(Ljava/lang/String;)LGp;
    .locals 2

    const-string v0, "borderStyle"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x4fcea04f

    if-eq v0, v1, :cond_4

    const v1, -0x4f08b5d6

    if-eq v0, v1, :cond_2

    const v1, 0x688a6ab

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "solid"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, LGp;->b:LGp;

    return-object p0

    :cond_2
    const-string v0, "dotted"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    sget-object p0, LGp;->d:LGp;

    return-object p0

    :cond_4
    const-string v0, "dashed"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_5
    sget-object p0, LGp;->c:LGp;

    return-object p0
.end method

.method public static n(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "unknown:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, p2}, Landroid/util/Log;->println(ILjava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static o(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "unknown:"

    invoke-static {v0, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0xa

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    if-nez p3, :cond_0

    const-string p2, ""

    goto :goto_0

    :cond_0
    invoke-static {p3}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    :goto_0
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p0, p2}, Landroid/util/Log;->println(ILjava/lang/String;Ljava/lang/String;)I

    return-void
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 0

    sget-object p1, LUi2;->b:LUi2;

    return-object p1
.end method

.method public a()V
    .locals 0

    return-void
.end method

.method public b(I[BI)[B
    .locals 0

    add-int/2addr p3, p1

    invoke-static {p2, p1, p3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object p1

    return-object p1
.end method

.method public c()J
    .locals 1

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public close()V
    .locals 0

    return-void
.end method

.method public e()J
    .locals 1

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public f(LcR;I[I[I)V
    .locals 0

    const/4 p1, 0x0

    invoke-static {p3, p4, p1}, LLh;->b([I[IZ)V

    return-void
.end method

.method public g()V
    .locals 0

    return-void
.end method

.method public h(Ldx;LkS;)Z
    .locals 0

    const-string p2, "classDescriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public i(LqC0;F)Ljava/lang/Object;
    .locals 0

    invoke-static {p1}, LGC0;->d(LqC0;)F

    move-result p1

    mul-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public m(I)Z
    .locals 1

    const/4 v0, 0x5

    if-gt v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public next()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LW81;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [F

    if-eqz p1, :cond_0

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->R([FLX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, Landroid/net/Uri;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "toString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LW81;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "Arrangement#Top"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_0
    .end packed-switch
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    return-object v0
.end method
