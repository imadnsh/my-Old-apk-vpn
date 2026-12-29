.class public final Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a$\u0010\u0004\u001a\u00020\u0005*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0001H\u0002\u001a\u0016\u0010\t\u001a\u0004\u0018\u00010\n*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0006H\u0002\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u000cH\u0000\u001a\u001e\u0010\r\u001a\u0004\u0018\u00010\n*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0002\u00a8\u0006\u000f"
    }
    d2 = {
        "parseTimeZone",
        "Ljava/util/TimeZone;",
        "value",
        "",
        "applyIntervalComponents",
        "",
        "",
        "baseMs",
        "timeZone",
        "toDateComponentsDateTime",
        "Lcom/adapty/ui/internal/ui/attributes/DateTime;",
        "toDateTime",
        "",
        "toRelativeDateTime",
        "anchorStr",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final applyIntervalComponents(Ljava/util/Map;JLjava/util/TimeZone;)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;J",
            "Ljava/util/TimeZone;",
            ")J"
        }
    .end annotation

    invoke-static {p3}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const-string p1, "year"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Number;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    check-cast p1, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 p2, 0x1

    invoke-virtual {p3, p2, p1}, Ljava/util/Calendar;->add(II)V

    :cond_2
    const-string p1, "month"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_3

    check-cast p1, Ljava/lang/Number;

    goto :goto_2

    :cond_3
    move-object p1, v0

    :goto_2
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-eqz p2, :cond_4

    goto :goto_3

    :cond_4
    move-object p1, v0

    :goto_3
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 p2, 0x2

    invoke-virtual {p3, p2, p1}, Ljava/util/Calendar;->add(II)V

    :cond_5
    const-string p1, "day"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_6

    check-cast p1, Ljava/lang/Number;

    goto :goto_4

    :cond_6
    move-object p1, v0

    :goto_4
    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-eqz p2, :cond_7

    goto :goto_5

    :cond_7
    move-object p1, v0

    :goto_5
    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 p2, 0x5

    invoke-virtual {p3, p2, p1}, Ljava/util/Calendar;->add(II)V

    :cond_8
    const-string p1, "hour"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_9

    check-cast p1, Ljava/lang/Number;

    goto :goto_6

    :cond_9
    move-object p1, v0

    :goto_6
    if-eqz p1, :cond_b

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-eqz p2, :cond_a

    goto :goto_7

    :cond_a
    move-object p1, v0

    :goto_7
    if-eqz p1, :cond_b

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/16 p2, 0xb

    invoke-virtual {p3, p2, p1}, Ljava/util/Calendar;->add(II)V

    :cond_b
    const-string p1, "minute"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_c

    check-cast p1, Ljava/lang/Number;

    goto :goto_8

    :cond_c
    move-object p1, v0

    :goto_8
    if-eqz p1, :cond_e

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-eqz p2, :cond_d

    goto :goto_9

    :cond_d
    move-object p1, v0

    :goto_9
    if-eqz p1, :cond_e

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/16 p2, 0xc

    invoke-virtual {p3, p2, p1}, Ljava/util/Calendar;->add(II)V

    :cond_e
    const-string p1, "second"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Ljava/lang/Number;

    if-eqz p1, :cond_f

    check-cast p0, Ljava/lang/Number;

    goto :goto_a

    :cond_f
    move-object p0, v0

    :goto_a
    if-eqz p0, :cond_11

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p1

    if-eqz p1, :cond_10

    move-object v0, p0

    :cond_10
    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result p0

    const/16 p1, 0xd

    invoke-virtual {p3, p1, p0}, Ljava/util/Calendar;->add(II)V

    :cond_11
    invoke-virtual {p3}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static final parseTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;
    .locals 3

    const-string v0, "value"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "UTC"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p0

    const-string v0, "getTimeZone(\"UTC\")"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x2b

    if-eq v1, v2, :cond_1

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2d

    if-ne v0, v1, :cond_2

    :cond_1
    const-string v0, "GMT"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p0

    const-string v0, "getTimeZone(\"GMT$value\")"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_2
    invoke-static {p0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p0

    const-string v0, "getTimeZone(value)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method private static final toDateComponentsDateTime(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/DateTime;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/attributes/DateTime;"
        }
    .end annotation

    const-string v0, "year"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Number;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    const-string v1, "month"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Ljava/lang/Number;

    if-eqz v3, :cond_1

    check-cast v1, Ljava/lang/Number;

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const-string v3, "day"

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Number;

    if-eqz v4, :cond_2

    check-cast v3, Ljava/lang/Number;

    goto :goto_2

    :cond_2
    move-object v3, v2

    :goto_2
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "hour"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Number;

    if-eqz v5, :cond_3

    check-cast v4, Ljava/lang/Number;

    goto :goto_3

    :cond_3
    move-object v4, v2

    :goto_3
    const/4 v5, 0x0

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    goto :goto_4

    :cond_4
    move v4, v5

    :goto_4
    const-string v6, "minute"

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    instance-of v7, v6, Ljava/lang/Number;

    if-eqz v7, :cond_5

    check-cast v6, Ljava/lang/Number;

    goto :goto_5

    :cond_5
    move-object v6, v2

    :goto_5
    if-eqz v6, :cond_6

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    goto :goto_6

    :cond_6
    move v6, v5

    :goto_6
    const-string v7, "second"

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/Number;

    if-eqz v8, :cond_7

    check-cast v7, Ljava/lang/Number;

    goto :goto_7

    :cond_7
    move-object v7, v2

    :goto_7
    if-eqz v7, :cond_8

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    goto :goto_8

    :cond_8
    move v7, v5

    :goto_8
    const-string v8, "time_zone"

    invoke-interface {p0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v8, p0, Ljava/lang/String;

    if-eqz v8, :cond_9

    move-object v2, p0

    check-cast v2, Ljava/lang/String;

    :cond_9
    if-eqz v2, :cond_a

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->parseTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p0

    if-nez p0, :cond_b

    :cond_a
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object p0

    :cond_b
    invoke-static {p0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p0

    const/4 v2, 0x1

    invoke-virtual {p0, v2, v0}, Ljava/util/Calendar;->set(II)V

    const/4 v0, 0x2

    sub-int/2addr v1, v2

    invoke-virtual {p0, v0, v1}, Ljava/util/Calendar;->set(II)V

    const/4 v0, 0x5

    invoke-virtual {p0, v0, v3}, Ljava/util/Calendar;->set(II)V

    const/16 v0, 0xb

    invoke-virtual {p0, v0, v4}, Ljava/util/Calendar;->set(II)V

    const/16 v0, 0xc

    invoke-virtual {p0, v0, v6}, Ljava/util/Calendar;->set(II)V

    const/16 v0, 0xd

    invoke-virtual {p0, v0, v7}, Ljava/util/Calendar;->set(II)V

    const/16 v0, 0xe

    invoke-virtual {p0, v0, v5}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    new-instance p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    invoke-direct {p0, v0, v1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object p0

    :cond_c
    return-object v2
.end method

.method public static final toDateTime(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DateTime;
    .locals 3

    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_0

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object v0

    :cond_0
    instance-of v0, p0, Ljava/util/Map;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    :cond_1
    check-cast p0, Ljava/util/Map;

    const-string v0, "anchor"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_2

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    :cond_2
    if-nez v1, :cond_3

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->toDateComponentsDateTime(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object p0

    return-object p0

    :cond_3
    invoke-static {p0, v1}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->toRelativeDateTime(Ljava/util/Map;Ljava/lang/String;)Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object p0

    return-object p0
.end method

.method private static final toRelativeDateTime(Ljava/util/Map;Ljava/lang/String;)Lcom/adapty/ui/internal/ui/attributes/DateTime;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/ui/internal/ui/attributes/DateTime;"
        }
    .end annotation

    const-string v0, "start"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "anchor_time_zone"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v2, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    if-eqz v2, :cond_1

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->parseTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v2

    goto :goto_1

    :cond_1
    move-object v2, v4

    :goto_1
    if-nez v2, :cond_2

    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v2

    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v5, 0x1

    const/4 v6, 0x5

    const/4 v7, 0x2

    const/16 v8, 0xe

    const/16 v9, 0xd

    const/16 v10, 0xc

    const/16 v11, 0xb

    const/4 v12, 0x0

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    const-string v0, "start_of_month"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto/16 :goto_2

    :cond_3
    invoke-static {v2}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    invoke-virtual {p1, v6, v5}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v11, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v10, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v9, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v8, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v5

    goto/16 :goto_3

    :sswitch_1
    const-string v0, "start_of_year"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {v2}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    invoke-virtual {p1, v7, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v6, v5}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v11, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v10, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v9, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v8, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v5

    goto :goto_3

    :sswitch_2
    const-string v0, "start_of_week"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_2

    :cond_5
    invoke-static {v2}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    invoke-virtual {p1, v7}, Ljava/util/Calendar;->setFirstDayOfWeek(I)V

    const/4 v0, 0x7

    invoke-virtual {p1, v0, v7}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v11, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v10, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v9, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v8, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v5

    goto :goto_3

    :sswitch_3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    goto :goto_3

    :sswitch_4
    const-string v0, "start_of_day"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    :cond_6
    :goto_2
    return-object v4

    :cond_7
    invoke-static {v2}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    invoke-virtual {p1, v11, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v10, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v9, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1, v8, v12}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v5

    :goto_3
    const-string p1, "offset"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_9

    if-eqz v1, :cond_8

    new-instance p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;

    const-wide/16 v0, 0x0

    invoke-direct {p0, v0, v1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;-><init>(J)V

    return-object p0

    :cond_8
    new-instance p0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    invoke-direct {p0, v5, v6}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object p0

    :cond_9
    instance-of p1, p0, Ljava/lang/Number;

    if-eqz p1, :cond_b

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    move-result-wide p0

    if-eqz v1, :cond_a

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;-><init>(J)V

    return-object v0

    :cond_a
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    add-long/2addr v5, p0

    invoke-direct {v0, v5, v6}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object v0

    :cond_b
    instance-of p1, p0, Ljava/util/Map;

    if-eqz p1, :cond_d

    check-cast p0, Ljava/util/Map;

    const-string p1, "tz"

    invoke-static {v2, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v5, v6, v2}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->applyIntervalComponents(Ljava/util/Map;JLjava/util/TimeZone;)J

    move-result-wide p0

    if-eqz v1, :cond_c

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;

    sub-long/2addr p0, v5

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;-><init>(J)V

    return-object v0

    :cond_c
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;-><init>(J)V

    return-object v0

    :cond_d
    return-object v4

    :sswitch_data_0
    .sparse-switch
        -0x6981c4f -> :sswitch_4
        0x68ac462 -> :sswitch_3
        0x339d427f -> :sswitch_2
        0x339e2ac8 -> :sswitch_1
        0x3f82d155 -> :sswitch_0
    .end sparse-switch
.end method
