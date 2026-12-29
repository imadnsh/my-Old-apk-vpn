.class public final Lpt1;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;Lorg/json/JSONObject;)LQ01;
    .locals 4

    const-string v0, "jsonObject"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tags"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, LYV0;

    invoke-direct {p1, p0, v0}, LYV0;-><init>(LQ01;Ljava/lang/String;)V

    invoke-virtual {p2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "keys(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "getString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0xc

    invoke-static {p1, v1, v2, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getCountry()Ljava/lang/String;
    .locals 2

    const-string v0, "country"

    sget-object v1, Lpt1$a;->i:Lpt1$a;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getLanguage()Ljava/lang/String;
    .locals 1

    const-string v0, "language"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getLocationAccuracy()Ljava/lang/Float;
    .locals 2

    const-string v0, "locationAccuracy"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    instance-of v1, v0, Ljava/lang/Float;

    if-eqz v1, :cond_1

    check-cast v0, Ljava/lang/Float;

    return-object v0

    :cond_1
    instance-of v1, v0, Ljava/lang/Double;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :cond_2
    instance-of v1, v0, Ljava/lang/Integer;

    if-eqz v1, :cond_3

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    int-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :cond_3
    instance-of v1, v0, Ljava/lang/Long;

    if-eqz v1, :cond_4

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    long-to-float v0, v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :cond_4
    check-cast v0, Ljava/lang/Float;

    return-object v0
.end method

.method public final getLocationBackground()Ljava/lang/Boolean;
    .locals 1

    const-string v0, "locationBackground"

    invoke-static {p0, v0}, LQ01;->n(LQ01;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final getLocationLatitude()Ljava/lang/Double;
    .locals 1

    const-string v0, "locationLatitude"

    invoke-static {p0, v0}, LQ01;->o(Lpt1;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public final getLocationLongitude()Ljava/lang/Double;
    .locals 1

    const-string v0, "locationLongitude"

    invoke-static {p0, v0}, LQ01;->o(Lpt1;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public final getLocationTimestamp()Ljava/lang/Long;
    .locals 2

    const/4 v0, 0x0

    const-string v1, "locationTimestamp"

    invoke-virtual {p0, v1, v0}, LQ01;->q(Ljava/lang/String;Lte0;)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public final getLocationType()Ljava/lang/Integer;
    .locals 2

    const/4 v0, 0x0

    const-string v1, "locationType"

    invoke-virtual {p0, v1, v0}, LQ01;->p(Ljava/lang/String;Lte0;)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final getOnesignalId()Ljava/lang/String;
    .locals 2

    const-string v0, "onesignalId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getTags()LYV0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LYV0;"
        }
    .end annotation

    new-instance v0, Lpt1$b;

    invoke-direct {v0, p0}, Lpt1$b;-><init>(Lpt1;)V

    const-string v1, "tags"

    invoke-virtual {p0, v1, v0}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYV0;

    const-string v1, "null cannot be cast to non-null type com.onesignal.common.modeling.MapModel<T of com.onesignal.common.modeling.Model.getMapModelProperty>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getTimezone()Ljava/lang/String;
    .locals 1

    const-string v0, "timezone"

    invoke-static {p0, v0}, LQ01;->r(LQ01;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
