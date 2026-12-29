.class public final synthetic LdN0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/unity3d/ads/core/data/model/Listeners;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LdN0;->a:I

    iput-object p1, p0, LdN0;->b:Lcom/unity3d/ads/core/data/model/Listeners;

    iput-object p2, p0, LdN0;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LdN0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LdN0;->b:Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v1, p0, LdN0;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;->b(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LdN0;->b:Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v1, p0, LdN0;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;->a(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LdN0;->b:Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v1, p0, LdN0;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;->d(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;)LTi2;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LdN0;->b:Lcom/unity3d/ads/core/data/model/Listeners;

    iget-object v1, p0, LdN0;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/domain/LegacyShowUseCase;->c(Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;)LTi2;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
