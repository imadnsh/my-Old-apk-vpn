.class public final Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;
.super Lcom/ironsource/adqualitysdk/sdk/i/Ϯ;
.source "SourceFile"


# static fields
.field public static final リ:Ljava/lang/String;

.field public static final ヮ:Ljava/lang/String;

.field public static final ヶ:Ljava/lang/String;

.field public static final 丫:Ljava/lang/String;

.field public static final 乁:Ljava/lang/String;

.field public static final 爫:Ljava/lang/String;

.field public static final ﬤ:Ljava/lang/String;

.field public static final טּ:Ljava/lang/String;

.field public static final סּ:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "iRfwZdRwggaeAchBxm2IKZ8A\n"

    const-string v1, "+nKEKLUZ7Uc=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->סּ:Ljava/lang/String;

    const-string v0, "o/p1G448tA==\n"

    const-string v1, "7pscdM9Yx9Q=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->טּ:Ljava/lang/String;

    const-string v0, "RPuyP9U1SL1n6a8x+jJe\n"

    const-string v1, "CZrbUJRRO/Q=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ﬤ:Ljava/lang/String;

    const-string v0, "trpvlbAkGfqSqHKfnyUY\n"

    const-string v1, "+9sG+vFAarY=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->爫:Ljava/lang/String;

    const-string v0, "rpvUzbrMxZGKicnHlc3ElI2O2NCdydW4\n"

    const-string v1, "4/q9ovuott0=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->乁:Ljava/lang/String;

    const-string v0, "IrHfbyYF2JsRsPx0CwrfkRW87WM=\n"

    const-string v1, "Y9WZGkppq/g=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->丫:Ljava/lang/String;

    const-string v0, "PkMgv2iJ0o4nV2X8aI7Z0jtaavxIhPvVOF99sXuF2M4VUHq7f4nJ2Q==\n"

    const-string v1, "VDMO0gngvaA=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ヶ:Ljava/lang/String;

    const-string v0, "o6YIn1EFxzSPkwGycBDdJ4KmHA==\n"

    const-string v1, "69Jl8xNktFE=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ヮ:Ljava/lang/String;

    const-string v0, "6EGGLLUCngbxVcNvtQWVWu1YzG+cH5xEwFDbJLAqlWnhRcE3vR+I\n"

    const-string v1, "gjGoQdRr8Sg=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->リ:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/Ϯ;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final ﻛ()Ljava/lang/String;
    .locals 1

    invoke-static {}, Ljp/maio/sdk/android/MaioAds;->getSdkVersion()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final ﾇ()Ljava/util/HashMap;
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v1, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->סּ:Ljava/lang/String;

    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/דּ;

    invoke-direct {v2, p0}, Lcom/ironsource/adqualitysdk/sdk/i/דּ;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;)V

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final ﾒ(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->リ:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_1

    :sswitch_1
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->丫:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_1

    :sswitch_2
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ヮ:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x3

    goto :goto_1

    :sswitch_3
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->爫:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x6

    goto :goto_1

    :sswitch_4
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ﬤ:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x5

    goto :goto_1

    :sswitch_5
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->乁:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x7

    goto :goto_1

    :sswitch_6
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->ヶ:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x2

    goto :goto_1

    :sswitch_7
    sget-object v0, Lcom/ironsource/adqualitysdk/sdk/i/ﬧ;->טּ:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    :goto_0
    const/4 p1, -0x1

    :goto_1
    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    const-class p1, Ljp/maio/sdk/android/MaioAdsListenerInterface;

    return-object p1

    :pswitch_1
    const-class p1, Ljp/maio/sdk/android/MaioAdsListener;

    return-object p1

    :pswitch_2
    const-class p1, Ljp/maio/sdk/android/MaioAdsInstance;

    return-object p1

    :pswitch_3
    const-class p1, Ljp/maio/sdk/android/HtmlBasedAdActivity;

    return-object p1

    :pswitch_4
    const-class p1, Ljp/maio/sdk/android/AdFullscreenActivity;

    return-object p1

    :pswitch_5
    const-class p1, Ljp/maio/sdk/android/MaioAds;

    return-object p1

    :sswitch_data_0
    .sparse-switch
        -0x6b3eff8a -> :sswitch_7
        -0x56bb8814 -> :sswitch_6
        -0x4db3b2f1 -> :sswitch_5
        -0x3fc2dcd5 -> :sswitch_4
        -0x109cacb6 -> :sswitch_3
        0x154d491a -> :sswitch_2
        0x6c71418d -> :sswitch_1
        0x721a4adb -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
