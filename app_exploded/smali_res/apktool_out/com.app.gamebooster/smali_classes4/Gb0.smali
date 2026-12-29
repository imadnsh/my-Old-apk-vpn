.class public final LGb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final p:LGb0;


# instance fields
.field public final a:D

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:Lcom/facebook/react/bridge/ReadableMap;

.field public e:Ls92;

.field public f:I

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:I

.field public final j:I

.field public final k:Lu92;

.field public final l:D

.field public final m:D

.field public final n:D

.field public final o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LGb0;

    invoke-direct {v0}, LGb0;-><init>()V

    sput-object v0, LGb0;->p:LGb0;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LGb0;->d:Lcom/facebook/react/bridge/ReadableMap;

    .line 3
    const-string v0, ""

    iput-object v0, p0, LGb0;->b:Ljava/lang/String;

    const/4 v1, 0x1

    .line 4
    iput v1, p0, LGb0;->c:I

    .line 5
    sget-object v2, Ls92;->b:Ls92;

    iput-object v2, p0, LGb0;->e:Ls92;

    const/16 v2, 0x190

    .line 6
    iput v2, p0, LGb0;->f:I

    .line 7
    iput-object v0, p0, LGb0;->g:Ljava/lang/String;

    .line 8
    iput-object v0, p0, LGb0;->h:Ljava/lang/String;

    .line 9
    iput v1, p0, LGb0;->i:I

    .line 10
    iput v1, p0, LGb0;->j:I

    .line 11
    sget-object v0, Lu92;->b:Lu92;

    iput-object v0, p0, LGb0;->k:Lu92;

    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LGb0;->o:Z

    const-wide/16 v0, 0x0

    .line 13
    iput-wide v0, p0, LGb0;->l:D

    const-wide/high16 v2, 0x4028000000000000L    # 12.0

    .line 14
    iput-wide v2, p0, LGb0;->a:D

    .line 15
    iput-wide v0, p0, LGb0;->m:D

    .line 16
    iput-wide v0, p0, LGb0;->n:D

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;LGb0;D)V
    .locals 11

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iget-wide v4, p2, LGb0;->a:D

    .line 19
    const-string v0, "fontSize"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 20
    const-string v1, "fontSize"

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    move-wide v6, v4

    move-object v0, p1

    invoke-static/range {v0 .. v7}, LGb0;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;DDD)D

    move-result-wide v1

    move-object v3, v0

    iput-wide v1, p0, LGb0;->a:D

    goto :goto_0

    :cond_0
    move-object v3, p1

    .line 21
    iput-wide v4, p0, LGb0;->a:D

    .line 22
    :goto_0
    const-string p1, "fontWeight"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_c

    .line 23
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    .line 24
    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v1, :cond_1

    .line 25
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-virtual {p0, p2, v0, v1}, LGb0;->a(LGb0;D)V

    goto/16 :goto_4

    .line 26
    :cond_1
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 27
    sget-object v0, Ls92;->m:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 28
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls92;

    .line 29
    sget-object v0, LFb0;->a:[Ls92;

    .line 30
    sget-object v0, Ls92;->k:Ls92;

    const/16 v1, 0x2bc

    const/16 v2, 0x226

    const/16 v4, 0x190

    if-ne p1, v0, :cond_5

    .line 31
    iget p1, p2, LGb0;->f:I

    const/16 v0, 0x15e

    if-ge p1, v0, :cond_2

    :goto_1
    move v1, v4

    goto :goto_3

    :cond_2
    if-ge p1, v2, :cond_3

    goto :goto_3

    :cond_3
    const/16 v1, 0x384

    if-ge p1, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_2
    move v1, p1

    goto :goto_3

    .line 32
    :cond_5
    sget-object v0, Ls92;->l:Ls92;

    if-ne p1, v0, :cond_8

    .line 33
    iget p1, p2, LGb0;->f:I

    const/16 v0, 0x64

    if-ge p1, v0, :cond_6

    goto :goto_2

    :cond_6
    if-ge p1, v2, :cond_7

    move v1, v0

    goto :goto_3

    :cond_7
    const/16 v0, 0x2ee

    if-ge p1, v0, :cond_9

    goto :goto_1

    .line 34
    :cond_8
    sget-object v0, LFb0;->b:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget v1, v0, p1

    .line 35
    :cond_9
    :goto_3
    iput v1, p0, LGb0;->f:I

    .line 36
    sget-object p1, LFb0;->a:[Ls92;

    int-to-float v0, v1

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    aget-object p1, p1, v0

    .line 37
    iput-object p1, p0, LGb0;->e:Ls92;

    goto :goto_4

    :cond_a
    if-eqz p1, :cond_b

    .line 38
    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-virtual {p0, p2, v0, v1}, LGb0;->a(LGb0;D)V

    goto :goto_4

    .line 39
    :cond_b
    iget p1, p2, LGb0;->f:I

    iput p1, p0, LGb0;->f:I

    .line 40
    iget-object p1, p2, LGb0;->e:Ls92;

    iput-object p1, p0, LGb0;->e:Ls92;

    goto :goto_4

    .line 41
    :cond_c
    iget p1, p2, LGb0;->f:I

    iput p1, p0, LGb0;->f:I

    .line 42
    iget-object p1, p2, LGb0;->e:Ls92;

    iput-object p1, p0, LGb0;->e:Ls92;

    .line 43
    :goto_4
    const-string p1, "fontData"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    goto :goto_5

    :cond_d
    iget-object p1, p2, LGb0;->d:Lcom/facebook/react/bridge/ReadableMap;

    :goto_5
    iput-object p1, p0, LGb0;->d:Lcom/facebook/react/bridge/ReadableMap;

    .line 44
    const-string p1, "fontFamily"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_6

    :cond_e
    iget-object p1, p2, LGb0;->b:Ljava/lang/String;

    :goto_6
    iput-object p1, p0, LGb0;->b:Ljava/lang/String;

    .line 45
    const-string p1, "fontStyle"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x3

    const-string v2, "normal"

    const-string v4, "Name is null"

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v0, :cond_13

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_12

    .line 46
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    move p1, v6

    goto :goto_7

    :cond_f
    const-string v0, "italic"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    move p1, v5

    goto :goto_7

    :cond_10
    const-string v0, "oblique"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    move p1, v1

    goto :goto_7

    :cond_11
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "No enum constant com.horcrux.svg.TextProperties.FontStyle."

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_12
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 47
    :cond_13
    iget p1, p2, LGb0;->c:I

    :goto_7
    iput p1, p0, LGb0;->c:I

    .line 48
    const-string p1, "fontFeatureSettings"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_14

    .line 49
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_8

    .line 50
    :cond_14
    iget-object p1, p2, LGb0;->g:Ljava/lang/String;

    :goto_8
    iput-object p1, p0, LGb0;->g:Ljava/lang/String;

    .line 51
    const-string p1, "fontVariationSettings"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_15

    .line 52
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_9

    .line 53
    :cond_15
    iget-object p1, p2, LGb0;->h:Ljava/lang/String;

    :goto_9
    iput-object p1, p0, LGb0;->h:Ljava/lang/String;

    .line 54
    const-string p1, "fontVariantLigatures"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_19

    .line 55
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_18

    .line 56
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    move p1, v6

    goto :goto_a

    :cond_16
    const-string v0, "none"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    move p1, v5

    goto :goto_a

    :cond_17
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "No enum constant com.horcrux.svg.TextProperties.FontVariantLigatures."

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_18
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 57
    :cond_19
    iget p1, p2, LGb0;->i:I

    :goto_a
    iput p1, p0, LGb0;->i:I

    .line 58
    const-string p1, "textAnchor"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 59
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1d

    .line 60
    const-string v0, "start"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    move v1, v6

    goto :goto_b

    :cond_1a
    const-string v0, "middle"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    move v1, v5

    goto :goto_b

    :cond_1b
    const-string v0, "end"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    goto :goto_b

    :cond_1c
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "No enum constant com.horcrux.svg.TextProperties.TextAnchor."

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1d
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 61
    :cond_1e
    iget v1, p2, LGb0;->j:I

    :goto_b
    iput v1, p0, LGb0;->j:I

    .line 62
    const-string p1, "textDecoration"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_20

    .line 63
    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 64
    sget-object v0, Lu92;->c:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f

    .line 65
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu92;

    goto :goto_c

    .line 66
    :cond_1f
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "Unknown String Value: "

    .line 67
    invoke-static {p3, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 68
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 69
    :cond_20
    iget-object p1, p2, LGb0;->k:Lu92;

    :goto_c
    iput-object p1, p0, LGb0;->k:Lu92;

    .line 70
    const-string p1, "kerning"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_22

    .line 71
    iget-boolean v0, p2, LGb0;->o:Z

    if-eqz v0, :cond_21

    goto :goto_d

    :cond_21
    const/4 v6, 0x0

    :cond_22
    :goto_d
    iput-boolean v6, p0, LGb0;->o:Z

    if-eqz p1, :cond_23

    .line 72
    iget-wide v7, p0, LGb0;->a:D

    const-wide/16 v9, 0x0

    const-string v4, "kerning"

    move-wide v5, p3

    invoke-static/range {v3 .. v10}, LGb0;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;DDD)D

    move-result-wide p3

    goto :goto_e

    :cond_23
    move-wide v5, p3

    iget-wide p3, p2, LGb0;->l:D

    :goto_e
    iput-wide p3, p0, LGb0;->l:D

    .line 73
    const-string p1, "wordSpacing"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_24

    .line 74
    iget-wide v7, p0, LGb0;->a:D

    const-wide/16 v9, 0x0

    const-string v4, "wordSpacing"

    invoke-static/range {v3 .. v10}, LGb0;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;DDD)D

    move-result-wide p3

    goto :goto_f

    .line 75
    :cond_24
    iget-wide p3, p2, LGb0;->m:D

    :goto_f
    iput-wide p3, p0, LGb0;->m:D

    .line 76
    const-string p1, "letterSpacing"

    invoke-interface {v3, p1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_25

    .line 77
    iget-wide v7, p0, LGb0;->a:D

    const-wide/16 v9, 0x0

    const-string v4, "letterSpacing"

    invoke-static/range {v3 .. v10}, LGb0;->b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;DDD)D

    move-result-wide p1

    goto :goto_10

    .line 78
    :cond_25
    iget-wide p1, p2, LGb0;->n:D

    :goto_10
    iput-wide p1, p0, LGb0;->n:D

    return-void
.end method

.method public static b(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;DDD)D
    .locals 7

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v1, :cond_0

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide p0

    mul-double/2addr p0, p2

    return-wide p0

    :cond_0
    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-wide v2, p2

    move-wide v4, p4

    move-wide v0, p6

    invoke-static/range {v0 .. v6}, LeM;->E(DDDLjava/lang/String;)D

    move-result-wide p0

    return-wide p0
.end method


# virtual methods
.method public final a(LGb0;D)V
    .locals 2

    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    move-result-wide p2

    const-wide/16 v0, 0x1

    cmp-long v0, p2, v0

    if-ltz v0, :cond_0

    const-wide/16 v0, 0x3e8

    cmp-long v0, p2, v0

    if-gtz v0, :cond_0

    long-to-int p1, p2

    iput p1, p0, LGb0;->f:I

    sget-object p2, LFb0;->a:[Ls92;

    int-to-float p1, p1

    const/high16 p3, 0x42c80000    # 100.0f

    div-float/2addr p1, p3

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    aget-object p1, p2, p1

    iput-object p1, p0, LGb0;->e:Ls92;

    return-void

    :cond_0
    iget p2, p1, LGb0;->f:I

    iput p2, p0, LGb0;->f:I

    iget-object p1, p1, LGb0;->e:Ls92;

    iput-object p1, p0, LGb0;->e:Ls92;

    return-void
.end method
