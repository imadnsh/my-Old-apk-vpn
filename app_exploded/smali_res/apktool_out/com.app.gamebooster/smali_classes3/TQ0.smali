.class public final LTQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZm0;


# instance fields
.field public final a:LWl0;

.field public final b:Lcn0;

.field public final c:Lqt1;

.field public final d:Lan0;

.field public e:Z


# direct methods
.method public constructor <init>(LWl0;Lkp0;Lcn0;Lqt1;Lan0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "_prefs"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "_propertiesModelStore"

    invoke-static {p4, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "_controller"

    invoke-static {p5, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTQ0;->a:LWl0;

    iput-object p3, p0, LTQ0;->b:Lcn0;

    iput-object p4, p0, LTQ0;->c:Lqt1;

    iput-object p5, p0, LTQ0;->d:Lan0;

    invoke-interface {p5, p0}, Lom0;->i(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/location/Location;)V
    .locals 7

    new-instance v0, LkR0;

    invoke-direct {v0}, LkR0;-><init>()V

    invoke-virtual {p1}, Landroid/location/Location;->getAccuracy()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iput-object v1, v0, LkR0;->c:Ljava/lang/Float;

    iget-object v1, p0, LTQ0;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v1}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v1

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, v0, LkR0;->e:Ljava/lang/Boolean;

    iget-boolean v1, p0, LTQ0;->e:Z

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :goto_0
    iput-object v1, v0, LkR0;->d:Ljava/lang/Integer;

    invoke-virtual {p1}, Landroid/location/Location;->getTime()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, LkR0;->f:Ljava/lang/Long;

    iget-boolean v1, p0, LTQ0;->e:Z

    if-eqz v1, :cond_1

    new-instance v1, Ljava/math/BigDecimal;

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    invoke-direct {v1, v4, v5}, Ljava/math/BigDecimal;-><init>(D)V

    sget-object v2, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    const/4 v4, 0x7

    invoke-virtual {v1, v4, v2}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object v1

    invoke-virtual {v1}, Ljava/math/BigDecimal;->doubleValue()D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, LkR0;->a:Ljava/lang/Double;

    new-instance v1, Ljava/math/BigDecimal;

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v5

    invoke-direct {v1, v5, v6}, Ljava/math/BigDecimal;-><init>(D)V

    invoke-virtual {v1, v4, v2}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigDecimal;->doubleValue()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, v0, LkR0;->b:Ljava/lang/Double;

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, v0, LkR0;->a:Ljava/lang/Double;

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, v0, LkR0;->b:Ljava/lang/Double;

    :goto_1
    iget-object p1, p0, LTQ0;->c:Lqt1;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, Lpt1;

    iget-object v1, v0, LkR0;->b:Ljava/lang/Double;

    const-string v2, "locationLongitude"

    invoke-static {p1, v2, v1}, LQ01;->H(Lpt1;Ljava/lang/String;Ljava/lang/Double;)V

    iget-object v1, v0, LkR0;->a:Ljava/lang/Double;

    const-string v2, "locationLatitude"

    invoke-static {p1, v2, v1}, LQ01;->H(Lpt1;Ljava/lang/String;Ljava/lang/Double;)V

    iget-object v1, v0, LkR0;->c:Ljava/lang/Float;

    const-string v2, "locationAccuracy"

    const-string v4, "NORMAL"

    invoke-virtual {p1, v2, v4, v1, v3}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    iget-object v1, v0, LkR0;->e:Ljava/lang/Boolean;

    const-string v2, "locationBackground"

    invoke-static {p1, v2, v1}, LQ01;->G(LQ01;Ljava/lang/String;Ljava/lang/Boolean;)V

    iget-object v1, v0, LkR0;->d:Ljava/lang/Integer;

    const-string v2, "locationType"

    invoke-virtual {p1, v2, v4, v1, v3}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    iget-object v0, v0, LkR0;->f:Ljava/lang/Long;

    const-string v1, "locationTimestamp"

    invoke-virtual {p1, v1, v4, v0, v3}, LQ01;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, LTQ0;->b:Lcn0;

    check-cast p1, LlR0;

    iget-object p1, p1, LlR0;->a:LCo0;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    check-cast p1, Llr1;

    const-string v1, "OneSignal"

    const-string v2, "OS_LAST_LOCATION_TIME"

    invoke-virtual {p1, v0, v1, v2}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final b(Landroid/location/Location;)V
    .locals 2

    const-string v0, "location"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LocationController fireCompleteForLocation with location: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0, p1}, LTQ0;->a(Landroid/location/Location;)V

    return-void
.end method
