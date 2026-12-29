.class public final Lcom/adapty/ui/internal/utils/ColorKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0010\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\u0008H\u0000\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\"\u0018\u0010\u0010\u001a\u00020\n*\u00020\r8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u0011"
    }
    d2 = {
        "",
        "",
        "parseColorInt",
        "(Ljava/lang/String;)I",
        "rgbaColorString",
        "rgbaToArgbStr",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "LPq;",
        "Lzz;",
        "color",
        "LRq;",
        "color-4WTKRHQ",
        "(LPq;J)LRq;",
        "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;",
        "getShader",
        "(Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;)LRq;",
        "shader",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final color-4WTKRHQ(LPq;J)LRq;
    .locals 2

    const-string v0, "$this$color"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p0, LRq;->Companion:LPq;

    new-instance v0, Lzz;

    invoke-direct {v0, p1, p2}, Lzz;-><init>(J)V

    new-instance v1, Lzz;

    invoke-direct {v1, p1, p2}, Lzz;-><init>(J)V

    filled-new-array {v0, v1}, [Lzz;

    move-result-object p1

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {p0, p1}, LPq;->c(LPq;Ljava/util/List;)LxO0;

    move-result-object p0

    return-object p0
.end method

.method public static final getShader(Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;)LRq;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LRq;->Companion:LPq;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lcom/adapty/ui/internal/utils/ColorKt;->color-4WTKRHQ(LPq;J)LRq;

    move-result-object p0

    return-object p0
.end method

.method public static final parseColorInt(Ljava/lang/String;)I
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x9

    if-ne v0, v1, :cond_0

    invoke-static {p0}, Lcom/adapty/ui/internal/utils/ColorKt;->rgbaToArgbStr(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :cond_0
    invoke-static {p0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception p0

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const-string v1, "color value should be a valid #RRGGBB or #RRGGBBAA"

    invoke-static {p0, v1, v0}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method private static final rgbaToArgbStr(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    const-string v0, "toCharArray(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x7

    aget-char v0, p0, v0

    const/16 v1, 0x8

    aget-char v2, p0, v1

    :goto_0
    const/4 v3, 0x2

    if-ge v3, v1, :cond_0

    add-int/lit8 v3, v1, -0x2

    aget-char v3, p0, v3

    aput-char v3, p0, v1

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    aput-char v0, p0, v1

    aput-char v2, p0, v3

    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([C)V

    return-object v0
.end method
