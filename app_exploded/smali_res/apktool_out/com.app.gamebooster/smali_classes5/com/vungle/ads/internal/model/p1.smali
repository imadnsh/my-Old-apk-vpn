.class public final Lcom/vungle/ads/internal/model/p1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/p1;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/p1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/p1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.CommonRequestBody.RequestExt"

    const/4 v3, 0x3

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "config_extension"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "signals"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "config_last_validated_ts"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/p1;->b:LGp1;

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

    sget-object v0, Lv12;->a:Lv12;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v2, LQT0;->a:LQT0;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    const/4 v3, 0x3

    new-array v3, v3, [LyF0;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v1, 0x1

    aput-object v0, v3, v1

    const/4 v0, 0x2

    aput-object v2, v3, v0

    return-object v3
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 10

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/p1;->b:LGp1;

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v6, v1

    move v7, v2

    move-object v4, v3

    move-object v5, v4

    :goto_0
    if-eqz v6, :cond_4

    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_3

    if-eqz v8, :cond_2

    if-eq v8, v1, :cond_1

    const/4 v9, 0x2

    if-ne v8, v9, :cond_0

    sget-object v8, LQT0;->a:LQT0;

    invoke-interface {p1, v0, v9, v8, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    or-int/lit8 v7, v7, 0x4

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {p1, v8}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw p1

    :cond_1
    sget-object v8, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v1, v8, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v7, v7, 0x2

    goto :goto_0

    :cond_2
    sget-object v8, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v2, v8, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_3
    move v6, v2

    goto :goto_0

    :cond_4
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    new-instance p1, Lcom/vungle/ads/internal/model/r1;

    check-cast v5, Ljava/lang/String;

    check-cast v4, Ljava/lang/String;

    check-cast v3, Ljava/lang/Long;

    invoke-direct {p1, v7, v5, v4, v3}, Lcom/vungle/ads/internal/model/r1;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/p1;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/r1;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/p1;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/r1;->a(Lcom/vungle/ads/internal/model/r1;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
