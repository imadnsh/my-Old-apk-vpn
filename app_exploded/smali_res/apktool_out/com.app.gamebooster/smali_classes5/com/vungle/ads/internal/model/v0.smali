.class public final Lcom/vungle/ads/internal/model/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/v0;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/v0;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/v0;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/v0;->a:Lcom/vungle/ads/internal/model/v0;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.CommonRequestBody"

    const/4 v3, 0x5

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "device"

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "app"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "user"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ext"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "request"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/v0;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 7

    sget-object v0, Lcom/vungle/ads/internal/model/o0;->a:Lcom/vungle/ads/internal/model/o0;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v2, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    sget-object v3, Lcom/vungle/ads/internal/model/s1;->a:Lcom/vungle/ads/internal/model/s1;

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    const/4 v4, 0x5

    new-array v4, v4, [LyF0;

    sget-object v5, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    const/4 v5, 0x1

    aput-object v0, v4, v5

    const/4 v0, 0x2

    aput-object v1, v4, v0

    const/4 v0, 0x3

    aput-object v2, v4, v0

    const/4 v0, 0x4

    aput-object v3, v4, v0

    return-object v4
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/v0;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v9, v2

    move v11, v3

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    :goto_0
    if-eqz v9, :cond_6

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v10

    const/4 v12, -0x1

    if-eq v10, v12, :cond_5

    if-eqz v10, :cond_4

    if-eq v10, v2, :cond_3

    const/4 v12, 0x2

    if-eq v10, v12, :cond_2

    const/4 v12, 0x3

    if-eq v10, v12, :cond_1

    const/4 v12, 0x4

    if-ne v10, v12, :cond_0

    sget-object v10, Lcom/vungle/ads/internal/model/s1;->a:Lcom/vungle/ads/internal/model/s1;

    invoke-interface {v0, v1, v12, v10, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v11, v11, 0x10

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v10}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :cond_1
    sget-object v10, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    invoke-interface {v0, v1, v12, v10, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v11, v11, 0x8

    goto :goto_0

    :cond_2
    sget-object v10, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    invoke-interface {v0, v1, v12, v10, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v11, v11, 0x4

    goto :goto_0

    :cond_3
    sget-object v10, Lcom/vungle/ads/internal/model/o0;->a:Lcom/vungle/ads/internal/model/o0;

    invoke-interface {v0, v1, v2, v10, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v11, v11, 0x2

    goto :goto_0

    :cond_4
    sget-object v10, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    invoke-interface {v0, v1, v3, v10, v8}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    or-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_5
    move v9, v3

    goto :goto_0

    :cond_6
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v10, Lcom/vungle/ads/internal/model/y1;

    move-object v12, v8

    check-cast v12, Lcom/vungle/ads/internal/model/p3;

    move-object v13, v7

    check-cast v13, Lcom/vungle/ads/internal/model/q0;

    move-object v14, v6

    check-cast v14, Lcom/vungle/ads/internal/model/x1;

    move-object v15, v5

    check-cast v15, Lcom/vungle/ads/internal/model/r1;

    move-object/from16 v16, v4

    check-cast v16, Lcom/vungle/ads/internal/model/u1;

    invoke-direct/range {v10 .. v16}, Lcom/vungle/ads/internal/model/y1;-><init>(ILcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/q0;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/u1;)V

    return-object v10
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/v0;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/y1;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/v0;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/y1;->a(Lcom/vungle/ads/internal/model/y1;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
