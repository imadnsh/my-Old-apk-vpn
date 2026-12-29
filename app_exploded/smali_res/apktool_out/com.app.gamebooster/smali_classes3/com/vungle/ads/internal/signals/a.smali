.class public final Lcom/vungle/ads/internal/signals/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/signals/a;

.field public static final synthetic b:LGp1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/internal/signals/a;

    invoke-direct {v0}, Lcom/vungle/ads/internal/signals/a;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/signals/a;->a:Lcom/vungle/ads/internal/signals/a;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.internal.signals.SessionData"

    const/16 v3, 0xc

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "103"

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "101"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "100"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "106"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "102"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "104"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "105"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "112"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "113"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "114"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "115"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "116"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/internal/signals/a;->b:LGp1;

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

    new-instance v0, LUh;

    sget-object v1, Lcom/vungle/ads/internal/signals/k;->a:Lcom/vungle/ads/internal/signals/k;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LUh;-><init>(LyF0;I)V

    new-instance v1, LUh;

    sget-object v3, Lcom/vungle/ads/internal/model/d4;->a:Lcom/vungle/ads/internal/model/d4;

    invoke-direct {v1, v3, v2}, LUh;-><init>(LyF0;I)V

    const/16 v3, 0xc

    new-array v3, v3, [LyF0;

    sget-object v4, LEx0;->a:LEx0;

    aput-object v4, v3, v2

    sget-object v2, Lv12;->a:Lv12;

    const/4 v5, 0x1

    aput-object v2, v3, v5

    sget-object v2, LQT0;->a:LQT0;

    const/4 v5, 0x2

    aput-object v2, v3, v5

    const/4 v5, 0x3

    aput-object v0, v3, v5

    const/4 v0, 0x4

    aput-object v2, v3, v0

    const/4 v0, 0x5

    aput-object v4, v3, v0

    const/4 v0, 0x6

    aput-object v1, v3, v0

    const/4 v0, 0x7

    aput-object v4, v3, v0

    const/16 v0, 0x8

    aput-object v4, v3, v0

    const/16 v0, 0x9

    aput-object v4, v3, v0

    const/16 v0, 0xa

    aput-object v4, v3, v0

    const/16 v0, 0xb

    aput-object v4, v3, v0

    return-object v3
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lcom/vungle/ads/internal/signals/a;->b:LGp1;

    invoke-interface {v0, v1}, LGM;->c(LAQ1;)LkC;

    move-result-object v0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object v9, v4

    move-wide v10, v5

    move-wide v13, v10

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object v5, v9

    :goto_0
    if-eqz v6, :cond_0

    invoke-interface {v0, v1}, LkC;->x(LAQ1;)I

    move-result v12

    packed-switch v12, :pswitch_data_0

    new-instance v0, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {v0, v12}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v12, 0xb

    invoke-interface {v0, v1, v12}, LkC;->l(LAQ1;I)I

    move-result v21

    or-int/lit16 v7, v7, 0x800

    goto :goto_0

    :pswitch_1
    const/16 v12, 0xa

    invoke-interface {v0, v1, v12}, LkC;->l(LAQ1;I)I

    move-result v20

    or-int/lit16 v7, v7, 0x400

    goto :goto_0

    :pswitch_2
    const/16 v12, 0x9

    invoke-interface {v0, v1, v12}, LkC;->l(LAQ1;I)I

    move-result v19

    or-int/lit16 v7, v7, 0x200

    goto :goto_0

    :pswitch_3
    const/16 v12, 0x8

    invoke-interface {v0, v1, v12}, LkC;->l(LAQ1;I)I

    move-result v18

    or-int/lit16 v7, v7, 0x100

    goto :goto_0

    :pswitch_4
    const/4 v12, 0x7

    invoke-interface {v0, v1, v12}, LkC;->l(LAQ1;I)I

    move-result v17

    or-int/lit16 v7, v7, 0x80

    goto :goto_0

    :pswitch_5
    new-instance v12, LUh;

    sget-object v3, Lcom/vungle/ads/internal/model/d4;->a:Lcom/vungle/ads/internal/model/d4;

    const/4 v2, 0x0

    invoke-direct {v12, v3, v2}, LUh;-><init>(LyF0;I)V

    const/4 v2, 0x6

    invoke-interface {v0, v1, v2, v12, v4}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v7, v7, 0x40

    goto :goto_0

    :pswitch_6
    const/4 v2, 0x5

    invoke-interface {v0, v1, v2}, LkC;->l(LAQ1;I)I

    move-result v15

    or-int/lit8 v7, v7, 0x20

    goto :goto_0

    :pswitch_7
    const/4 v2, 0x4

    invoke-interface {v0, v1, v2}, LkC;->r(LAQ1;I)J

    move-result-wide v13

    or-int/lit8 v7, v7, 0x10

    goto :goto_0

    :pswitch_8
    new-instance v2, LUh;

    sget-object v3, Lcom/vungle/ads/internal/signals/k;->a:Lcom/vungle/ads/internal/signals/k;

    const/4 v12, 0x0

    invoke-direct {v2, v3, v12}, LUh;-><init>(LyF0;I)V

    const/4 v3, 0x3

    invoke-interface {v0, v1, v3, v2, v5}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v7, v7, 0x8

    goto :goto_0

    :pswitch_9
    const/4 v2, 0x2

    invoke-interface {v0, v1, v2}, LkC;->r(LAQ1;I)J

    move-result-wide v10

    or-int/lit8 v7, v7, 0x4

    goto :goto_0

    :pswitch_a
    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, LkC;->i(LAQ1;I)Ljava/lang/String;

    move-result-object v9

    or-int/lit8 v7, v7, 0x2

    goto :goto_0

    :pswitch_b
    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3}, LkC;->l(LAQ1;I)I

    move-result v8

    or-int/lit8 v7, v7, 0x1

    goto/16 :goto_0

    :pswitch_c
    const/4 v2, 0x1

    const/4 v3, 0x0

    move v6, v3

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, LkC;->b(LAQ1;)V

    new-instance v6, Lcom/vungle/ads/internal/signals/c;

    move-object v12, v5

    check-cast v12, Ljava/util/List;

    move-object/from16 v16, v4

    check-cast v16, Ljava/util/List;

    invoke-direct/range {v6 .. v21}, Lcom/vungle/ads/internal/signals/c;-><init>(IILjava/lang/String;JLjava/util/List;JILjava/util/List;IIIII)V

    return-object v6

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/signals/a;->b:LGp1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lcom/vungle/ads/internal/signals/c;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/signals/a;->b:LGp1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/internal/signals/c;->a(Lcom/vungle/ads/internal/signals/c;LlC;LGp1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public final typeParametersSerializers()[LyF0;
    .locals 1

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
