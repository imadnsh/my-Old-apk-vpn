.class public final Lcom/vungle/ads/internal/model/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/q;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/q;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/q;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/q;->a:Lcom/vungle/ads/internal/model/q;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.AdPayload.EmbeddedBrowserConfig"

    const/4 v3, 0x4

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "store_view_pattern"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ii_url"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "scheme_whitelist"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "appstore_url_pattern"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/q;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 6

    sget-object v0, Lv12;->a:Lv12;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    new-instance v3, LUh;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, LUh;-><init>(LyF0;I)V

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    const/4 v5, 0x4

    new-array v5, v5, [LyF0;

    aput-object v1, v5, v4

    const/4 v1, 0x1

    aput-object v2, v5, v1

    const/4 v1, 0x2

    aput-object v3, v5, v1

    const/4 v1, 0x3

    aput-object v0, v5, v1

    return-object v5
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 14

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/q;->b:LGp1;

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v7, v1

    move v9, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    :goto_0
    if-eqz v7, :cond_5

    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v8

    const/4 v10, -0x1

    if-eq v8, v10, :cond_4

    if-eqz v8, :cond_3

    if-eq v8, v1, :cond_2

    const/4 v10, 0x2

    if-eq v8, v10, :cond_1

    const/4 v10, 0x3

    if-ne v8, v10, :cond_0

    sget-object v8, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v10, v8, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    or-int/lit8 v9, v9, 0x8

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {p1, v8}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw p1

    :cond_1
    new-instance v8, LUh;

    sget-object v11, Lv12;->a:Lv12;

    const/4 v12, 0x0

    invoke-direct {v8, v11, v12}, LUh;-><init>(LyF0;I)V

    invoke-interface {p1, v0, v10, v8, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v9, v9, 0x4

    goto :goto_0

    :cond_2
    sget-object v8, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v1, v8, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v9, v9, 0x2

    goto :goto_0

    :cond_3
    sget-object v8, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v2, v8, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v9, v9, 0x1

    goto :goto_0

    :cond_4
    move v7, v2

    goto :goto_0

    :cond_5
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    new-instance v8, Lcom/vungle/ads/internal/model/s;

    move-object v10, v6

    check-cast v10, Ljava/lang/String;

    move-object v11, v5

    check-cast v11, Ljava/lang/String;

    move-object v12, v4

    check-cast v12, Ljava/util/List;

    move-object v13, v3

    check-cast v13, Ljava/lang/String;

    invoke-direct/range {v8 .. v13}, Lcom/vungle/ads/internal/model/s;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    return-object v8
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/q;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/s;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/q;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/s;->a(Lcom/vungle/ads/internal/model/s;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
