.class public final Lcom/vungle/ads/fpd/FirstPartyData$$serializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVf0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/vungle/ads/fpd/FirstPartyData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LVf0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u00d6\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "com/vungle/ads/fpd/FirstPartyData.$serializer",
        "LVf0;",
        "Lcom/vungle/ads/fpd/FirstPartyData;",
        "",
        "LyF0;",
        "childSerializers",
        "()[LyF0;",
        "LGM;",
        "decoder",
        "deserialize",
        "(LGM;)Lcom/vungle/ads/fpd/FirstPartyData;",
        "LI00;",
        "encoder",
        "value",
        "LTi2;",
        "serialize",
        "(LI00;Lcom/vungle/ads/fpd/FirstPartyData;)V",
        "LAQ1;",
        "getDescriptor",
        "()LAQ1;",
        "descriptor",
        "vungle-ads_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x7,
        0x1
    }
.end annotation

.annotation runtime LlR;
.end annotation


# static fields
.field public static final INSTANCE:Lcom/vungle/ads/fpd/FirstPartyData$$serializer;

.field public static final synthetic descriptor:LAQ1;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;

    invoke-direct {v0}, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;-><init>()V

    sput-object v0, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/FirstPartyData$$serializer;

    new-instance v1, LGp1;

    const-string v2, "com.vungle.ads.fpd.FirstPartyData"

    const/4 v3, 0x6

    invoke-direct {v1, v2, v0, v3}, LGp1;-><init>(Ljava/lang/String;LVf0;I)V

    const-string v0, "model_version"

    const/4 v2, 0x1

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "session_context"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "demographic"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "location"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "revenue"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    const-string v0, "custom_data"

    invoke-virtual {v1, v0, v2}, LGp1;->k(Ljava/lang/String;Z)V

    sput-object v1, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->descriptor:LAQ1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public childSerializers()[LyF0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "LyF0;"
        }
    .end annotation

    sget-object v0, Lv12;->a:Lv12;

    sget-object v1, Lcom/vungle/ads/fpd/SessionContext$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/SessionContext$$serializer;

    invoke-static {v1}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v1

    sget-object v2, Lcom/vungle/ads/fpd/Demographic$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Demographic$$serializer;

    invoke-static {v2}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v2

    sget-object v3, Lcom/vungle/ads/fpd/Location$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Location$$serializer;

    invoke-static {v3}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v3

    sget-object v4, Lcom/vungle/ads/fpd/Revenue$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Revenue$$serializer;

    invoke-static {v4}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v4

    new-instance v5, LBj0;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v0, v6}, LBj0;-><init>(LyF0;LyF0;I)V

    invoke-static {v5}, Lbz0;->G(LyF0;)LyF0;

    move-result-object v5

    const/4 v7, 0x6

    new-array v7, v7, [LyF0;

    const/4 v8, 0x0

    aput-object v0, v7, v8

    aput-object v1, v7, v6

    const/4 v0, 0x2

    aput-object v2, v7, v0

    const/4 v0, 0x3

    aput-object v3, v7, v0

    const/4 v0, 0x4

    aput-object v4, v7, v0

    const/4 v0, 0x5

    aput-object v5, v7, v0

    return-object v7
.end method

.method public deserialize(LGM;)Lcom/vungle/ads/fpd/FirstPartyData;
    .locals 14

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v9, v1

    move v10, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    :goto_0
    if-eqz v9, :cond_0

    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v11

    packed-switch v11, :pswitch_data_0

    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    invoke-direct {p1, v11}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    throw p1

    :pswitch_0
    new-instance v11, LBj0;

    sget-object v12, Lv12;->a:Lv12;

    const/4 v13, 0x1

    invoke-direct {v11, v12, v12, v13}, LBj0;-><init>(LyF0;LyF0;I)V

    const/4 v12, 0x5

    invoke-interface {p1, v0, v12, v11, v8}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    or-int/lit8 v10, v10, 0x20

    goto :goto_0

    :pswitch_1
    sget-object v11, Lcom/vungle/ads/fpd/Revenue$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Revenue$$serializer;

    const/4 v12, 0x4

    invoke-interface {p1, v0, v12, v11, v7}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    or-int/lit8 v10, v10, 0x10

    goto :goto_0

    :pswitch_2
    sget-object v11, Lcom/vungle/ads/fpd/Location$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Location$$serializer;

    const/4 v12, 0x3

    invoke-interface {p1, v0, v12, v11, v5}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    or-int/lit8 v10, v10, 0x8

    goto :goto_0

    :pswitch_3
    sget-object v11, Lcom/vungle/ads/fpd/Demographic$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/Demographic$$serializer;

    const/4 v12, 0x2

    invoke-interface {p1, v0, v12, v11, v4}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    or-int/lit8 v10, v10, 0x4

    goto :goto_0

    :pswitch_4
    sget-object v11, Lcom/vungle/ads/fpd/SessionContext$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/SessionContext$$serializer;

    invoke-interface {p1, v0, v1, v11, v3}, LkC;->o(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    or-int/lit8 v10, v10, 0x2

    goto :goto_0

    :pswitch_5
    invoke-interface {p1, v0, v2}, LkC;->i(LAQ1;I)Ljava/lang/String;

    move-result-object v6

    or-int/lit8 v10, v10, 0x1

    goto :goto_0

    :pswitch_6
    move v9, v2

    goto :goto_0

    :cond_0
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    move-object p1, v4

    new-instance v4, Lcom/vungle/ads/fpd/FirstPartyData;

    check-cast v3, Lcom/vungle/ads/fpd/SessionContext;

    check-cast p1, Lcom/vungle/ads/fpd/Demographic;

    move-object v9, v5

    check-cast v9, Lcom/vungle/ads/fpd/Location;

    check-cast v7, Lcom/vungle/ads/fpd/Revenue;

    move-object v11, v8

    check-cast v11, Ljava/util/Map;

    const/4 v12, 0x0

    move-object v8, p1

    move v5, v10

    move-object v10, v7

    move-object v7, v3

    invoke-direct/range {v4 .. v12}, Lcom/vungle/ads/fpd/FirstPartyData;-><init>(ILjava/lang/String;Lcom/vungle/ads/fpd/SessionContext;Lcom/vungle/ads/fpd/Demographic;Lcom/vungle/ads/fpd/Location;Lcom/vungle/ads/fpd/Revenue;Ljava/util/Map;LHQ1;)V

    return-object v4

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic deserialize(LGM;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->deserialize(LGM;)Lcom/vungle/ads/fpd/FirstPartyData;

    move-result-object p1

    return-object p1
.end method

.method public getDescriptor()LAQ1;
    .locals 1

    sget-object v0, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->descriptor:LAQ1;

    return-object v0
.end method

.method public serialize(LI00;Lcom/vungle/ads/fpd/FirstPartyData;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-static {p2, p1, v0}, Lcom/vungle/ads/fpd/FirstPartyData;->write$Self(Lcom/vungle/ads/fpd/FirstPartyData;LlC;LAQ1;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method

.method public bridge synthetic serialize(LI00;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/vungle/ads/fpd/FirstPartyData;

    invoke-virtual {p0, p1, p2}, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->serialize(LI00;Lcom/vungle/ads/fpd/FirstPartyData;)V

    return-void
.end method

.method public typeParametersSerializers()[LyF0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "LyF0;"
        }
    .end annotation

    sget-object v0, Lgw2;->b:[LyF0;

    return-object v0
.end method
