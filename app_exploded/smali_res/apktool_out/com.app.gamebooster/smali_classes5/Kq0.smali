.class public final LKq0;
.super LYV0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LYV0;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Ljava/lang/String;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, Ljava/lang/String;

    invoke-super {p0, p1}, LYV0;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final getExternalId()Ljava/lang/String;
    .locals 1

    const-string v0, "external_id"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getOnesignalId()Ljava/lang/String;
    .locals 2

    const-string v0, "onesignal_id"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
