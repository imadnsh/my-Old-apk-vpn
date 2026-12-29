.class public final Lcom/vungle/ads/internal/model/u2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/u2;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/u2;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/u2;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/u2;->a:Lcom/vungle/ads/internal/model/u2;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.ConfigPayload.IlrdSettings"

    const/4 v3, 0x2

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "sources"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "batch"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/u2;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 5

    new-instance v0, LBj0;

    sget-object v1, Lv12;->a:Lv12;

    sget-object v2, Lcom/vungle/ads/internal/model/z2;->a:Lcom/vungle/ads/internal/model/z2;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/model/v2;->a:Lcom/vungle/ads/internal/model/v2;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LyF0;

    const/4 v4, 0x0

    aput-object v0, v2, v4

    aput-object v1, v2, v3

    return-object v2
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 11

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/u2;->b:LGp1;

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v1

    move v6, v2

    move-object v4, v3

    :goto_0
    if-eqz v5, :cond_3

    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v7

    const/4 v8, -0x1

    if-eq v7, v8, :cond_2

    if-eqz v7, :cond_1

    if-ne v7, v1, :cond_0

    sget-object v7, Lcom/vungle/ads/internal/model/v2;->a:Lcom/vungle/ads/internal/model/v2;

    invoke-interface {p1, v0, v1, v7, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    or-int/lit8 v6, v6, 0x2

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {p1, v7}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw p1

    :cond_1
    new-instance v7, LBj0;

    sget-object v8, Lv12;->a:Lv12;

    sget-object v9, Lcom/vungle/ads/internal/model/z2;->a:Lcom/vungle/ads/internal/model/z2;

    invoke-static {v9}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v9

    const/4 v10, 0x1

    invoke-direct {v7, v8, v9, v10}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-interface {p1, v0, v2, v7, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_2
    move v5, v2

    goto :goto_0

    :cond_3
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    new-instance p1, Lcom/vungle/ads/internal/model/c3;

    check-cast v4, Ljava/util/Map;

    check-cast v3, Lcom/vungle/ads/internal/model/x2;

    invoke-direct {p1, v6, v4, v3}, Lcom/vungle/ads/internal/model/c3;-><init>(ILjava/util/Map;Lcom/vungle/ads/internal/model/x2;)V

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/u2;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/c3;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/u2;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/c3;->a(Lcom/vungle/ads/internal/model/c3;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
