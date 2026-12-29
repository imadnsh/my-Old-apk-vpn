.class public final Lcom/vungle/ads/internal/model/a4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/model/a4;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/model/a4;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/a4;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/a4;->a:Lcom/vungle/ads/internal/model/a4;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.model.RtbToken"

    const/4 v3, 0x5

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "device"

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "user"

    const/4 v3, 0x1

    invoke-virtual {v1, v0, v3}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ext"

    invoke-virtual {v1, v0, v3}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "request"

    invoke-virtual {v1, v0, v3}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "ordinal_view"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/model/a4;->b:LGp1;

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

    sget-object v0, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v2, Lcom/vungle/ads/internal/model/x3;->a:Lcom/vungle/ads/internal/model/x3;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    const/4 v3, 0x5

    new-array v3, v3, [LyF0;

    sget-object v4, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const/4 v4, 0x1

    aput-object v0, v3, v4

    const/4 v0, 0x2

    aput-object v1, v3, v0

    const/4 v0, 0x3

    aput-object v2, v3, v0

    sget-object v0, LEx0;->a:LEx0;

    const/4 v1, 0x4

    aput-object v0, v3, v1

    return-object v3
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/model/a4;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move v8, v2

    move v10, v3

    move v15, v10

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    :goto_0
    if-eqz v8, :cond_6

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v9

    const/4 v11, -0x1

    if-eq v9, v11, :cond_5

    if-eqz v9, :cond_4

    if-eq v9, v2, :cond_3

    const/4 v11, 0x2

    if-eq v9, v11, :cond_2

    const/4 v11, 0x3

    if-eq v9, v11, :cond_1

    const/4 v11, 0x4

    if-ne v9, v11, :cond_0

    invoke-interface {v0, v1, v11}, LkC;->l(LAQ1;I)I

    move-result v15

    or-int/lit8 v10, v10, 0x10

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v9}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :cond_1
    sget-object v9, Lcom/vungle/ads/internal/model/x3;->a:Lcom/vungle/ads/internal/model/x3;

    invoke-interface {v0, v1, v11, v9, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v10, v10, 0x8

    goto :goto_0

    :cond_2
    sget-object v9, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    invoke-interface {v0, v1, v11, v9, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v10, v10, 0x4

    goto :goto_0

    :cond_3
    sget-object v9, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    invoke-interface {v0, v1, v2, v9, v6}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    or-int/lit8 v10, v10, 0x2

    goto :goto_0

    :cond_4
    sget-object v9, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    invoke-interface {v0, v1, v3, v9, v7}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v10, v10, 0x1

    goto :goto_0

    :cond_5
    move v8, v3

    goto :goto_0

    :cond_6
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v9, Lcom/vungle/ads/internal/model/c4;

    move-object v11, v7

    check-cast v11, Lcom/vungle/ads/internal/model/p3;

    move-object v12, v6

    check-cast v12, Lcom/vungle/ads/internal/model/x1;

    move-object v13, v5

    check-cast v13, Lcom/vungle/ads/internal/model/r1;

    move-object v14, v4

    check-cast v14, Lcom/vungle/ads/internal/model/z3;

    invoke-direct/range {v9 .. v15}, Lcom/vungle/ads/internal/model/c4;-><init>(ILcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/z3;I)V

    return-object v9
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/model/a4;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/model/c4;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/a4;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/model/c4;->a(Lcom/vungle/ads/internal/model/c4;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
