.class public final LZc2;
.super LSf1;
.source "SourceFile"


# instance fields
.field public final e:LJi0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "track-purchase"

    invoke-direct {p0, v0}, LSf1;-><init>(Ljava/lang/String;)V

    .line 2
    sget-object v0, LJi0;->ALTER:LJi0;

    iput-object v0, p0, LZc2;->e:LJi0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/math/BigDecimal;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/math/BigDecimal;",
            "Ljava/util/List<",
            "Ljv1;",
            ">;)V"
        }
    .end annotation

    const-string v0, "appId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onesignalId"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "amountSpent"

    invoke-static {p5, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "purchases"

    invoke-static {p6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LZc2;-><init>()V

    const/16 v4, 0xc

    .line 4
    invoke-static {p0, v0, p1, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 5
    invoke-static {p0, v1, p2, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    invoke-virtual {p0, p3}, LSf1;->L(Ljava/lang/String;)V

    .line 7
    const-string p1, "treatNewAsExisting"

    invoke-static {p0, p1, p4, v4}, LQ01;->y(LQ01;Ljava/lang/String;ZI)V

    .line 8
    invoke-static {p0, v2, p5}, LQ01;->x(LQ01;Ljava/lang/String;Ljava/math/BigDecimal;)V

    .line 9
    invoke-static {p0, v3, p6, v4}, LQ01;->C(LQ01;Ljava/lang/String;Ljava/util/List;I)V

    return-void
.end method


# virtual methods
.method public final N(Ljava/util/Map;)V
    .locals 2

    const-string v0, "map"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Ljava/lang/String;

    const-string v0, "onesignalId"

    const/16 v1, 0xc

    invoke-static {p0, v0, p1, v1}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_0
    return-void
.end method

.method public final a(Ljava/lang/String;Lorg/json/JSONArray;)Ljava/util/List;
    .locals 5

    const-string v0, "jsonArray"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchases"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    new-instance v2, Ljv1;

    invoke-direct {v2}, Ljv1;-><init>()V

    invoke-virtual {p2, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "getJSONObject(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, LQ01;->t(Lorg/json/JSONObject;)V

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getAmountSpent()Ljava/math/BigDecimal;
    .locals 1

    const-string v0, "amountSpent"

    invoke-static {p0, v0}, LQ01;->e(LQ01;Ljava/lang/String;)Ljava/math/BigDecimal;

    move-result-object v0

    return-object v0
.end method

.method public final getAppId()Ljava/lang/String;
    .locals 2

    const-string v0, "appId"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getApplyToRecordId()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getCanStartExecute()Z
    .locals 2

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {p0}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public getCreateComparisonKey()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    return-object v0
.end method

.method public getGroupComparisonType()LJi0;
    .locals 1

    iget-object v0, p0, LZc2;->e:LJi0;

    return-object v0
.end method

.method public getModifyComparisonKey()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, LZc2;->getAppId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".User."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LZc2;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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

.method public final getPurchases()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljv1;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    const-string v1, "purchases"

    invoke-virtual {p0, v1, v0}, LQ01;->m(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<T of com.onesignal.common.modeling.Model.getListProperty>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getTreatNewAsExisting()Z
    .locals 2

    const-string v0, "treatNewAsExisting"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->f(Ljava/lang/String;Lte0;)Z

    move-result v0

    return v0
.end method
