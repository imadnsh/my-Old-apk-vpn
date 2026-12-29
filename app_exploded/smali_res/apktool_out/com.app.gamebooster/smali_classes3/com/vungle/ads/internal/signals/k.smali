.class public final Lcom/vungle/ads/internal/signals/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/signals/k;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/signals/k;

    invoke-direct {v0}, Lcom/vungle/ads/internal/signals/k;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/signals/k;->a:Lcom/vungle/ads/internal/signals/k;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.signals.SignaledAd"

    const/4 v3, 0x5

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "500"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "109"

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v3}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "107"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "110"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "108"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/signals/k;->b:LGp1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final childSerializers()[LyF0;
    .locals 4

    sget-object v0, Lv12;->a:Lv12;

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    invoke-static {v0}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v0

    const/4 v2, 0x5

    new-array v2, v2, [LyF0;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    sget-object v1, LQT0;->a:LQT0;

    const/4 v3, 0x1

    aput-object v1, v2, v3

    const/4 v3, 0x2

    aput-object v0, v2, v3

    const/4 v0, 0x3

    aput-object v1, v2, v0

    sget-object v0, LEx0;->a:LEx0;

    const/4 v1, 0x4

    aput-object v0, v2, v1

    return-object v2
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 14

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/signals/k;->b:LGp1;

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    move v6, v2

    move v13, v6

    move-wide v8, v4

    move-wide v11, v8

    move v5, v1

    move-object v4, v3

    :goto_0
    if-eqz v5, :cond_6

    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v7

    const/4 v10, -0x1

    if-eq v7, v10, :cond_5

    if-eqz v7, :cond_4

    if-eq v7, v1, :cond_3

    const/4 v10, 0x2

    if-eq v7, v10, :cond_2

    const/4 v10, 0x3

    if-eq v7, v10, :cond_1

    const/4 v10, 0x4

    if-ne v7, v10, :cond_0

    invoke-interface {p1, v0, v10}, LkC;->l(LAQ1;I)I

    move-result v13

    or-int/lit8 v6, v6, 0x10

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {p1, v7}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw p1

    :cond_1
    invoke-interface {p1, v0, v10}, LkC;->r(LAQ1;I)J

    move-result-wide v11

    or-int/lit8 v6, v6, 0x8

    goto :goto_0

    :cond_2
    sget-object v7, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v10, v7, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    or-int/lit8 v6, v6, 0x4

    goto :goto_0

    :cond_3
    invoke-interface {p1, v0, v1}, LkC;->r(LAQ1;I)J

    move-result-wide v8

    or-int/lit8 v6, v6, 0x2

    goto :goto_0

    :cond_4
    sget-object v7, Lv12;->a:Lv12;

    invoke-interface {p1, v0, v2, v7, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_5
    move v5, v2

    goto :goto_0

    :cond_6
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    new-instance v5, Lcom/vungle/ads/internal/signals/m;

    move-object v7, v4

    check-cast v7, Ljava/lang/String;

    move-object v10, v3

    check-cast v10, Ljava/lang/String;

    invoke-direct/range {v5 .. v13}, Lcom/vungle/ads/internal/signals/m;-><init>(ILjava/lang/String;JLjava/lang/String;JI)V

    return-object v5
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/signals/k;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/signals/m;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/signals/k;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/signals/m;->a(Lcom/vungle/ads/internal/signals/m;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
