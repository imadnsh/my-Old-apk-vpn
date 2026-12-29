.class public final LPK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LMK;

.field public final synthetic j:LV31;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lgt;

.field public final synthetic m:LSK;

.field public final synthetic n:Ljava/util/Locale;

.field public final synthetic o:LV31;


# direct methods
.method public constructor <init>(LMK;LV31;Lkotlin/jvm/functions/Function1;Lgt;LSK;Ljava/util/Locale;LV31;)V
    .locals 0

    iput-object p1, p0, LPK;->i:LMK;

    iput-object p2, p0, LPK;->j:LV31;

    iput-object p3, p0, LPK;->k:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LPK;->l:Lgt;

    iput-object p5, p0, LPK;->m:LSK;

    iput-object p6, p0, LPK;->n:Ljava/util/Locale;

    iput-object p7, p0, LPK;->o:LV31;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    check-cast p1, LB82;

    iget-object v0, p1, LB82;->a:Lwd;

    iget-object v1, v0, Lwd;->b:Ljava/lang/String;

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iget-object v2, p0, LPK;->i:LMK;

    iget-object v2, v2, LMK;->c:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-gt v1, v3, :cond_9

    const/4 v1, 0x0

    move v3, v1

    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    move-result v4

    if-nez v4, :cond_0

    goto/16 :goto_4

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v3, p0, LPK;->o:LV31;

    invoke-interface {v3, p1}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-static {v0}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    iget-object v3, p0, LPK;->k:Lkotlin/jvm/functions/Function1;

    const-string v4, ""

    iget-object v5, p0, LPK;->j:LV31;

    const/4 v6, 0x0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v7

    if-ge v0, v7, :cond_3

    :goto_1
    invoke-interface {v5, v4}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {v3, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_4

    :cond_3
    iget-object v0, p0, LPK;->l:Lgt;

    check-cast v0, Lht;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    move-result-object v0

    :try_start_0
    invoke-static {p1, v0}, Ljava/time/LocalDate;->parse(Ljava/lang/CharSequence;Ljava/time/format/DateTimeFormatter;)Ljava/time/LocalDate;

    move-result-object p1

    new-instance v7, Let;

    invoke-virtual {p1}, Ljava/time/LocalDate;->getYear()I

    move-result v8

    invoke-virtual {p1}, Ljava/time/LocalDate;->getMonth()Ljava/time/Month;

    move-result-object v0

    invoke-virtual {v0}, Ljava/time/Month;->getValue()I

    move-result v9

    invoke-virtual {p1}, Ljava/time/LocalDate;->getDayOfMonth()I

    move-result v10

    sget-object v0, Ljava/time/LocalTime;->MIDNIGHT:Ljava/time/LocalTime;

    invoke-virtual {p1, v0}, Ljava/time/LocalDate;->atTime(Ljava/time/LocalTime;)Ljava/time/LocalDateTime;

    move-result-object p1

    sget-object v0, Lht;->d:Ljava/time/ZoneId;

    invoke-virtual {p1, v0}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    move-result-object p1

    invoke-interface {p1}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    move-result-object p1

    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    move-result-wide v11

    invoke-direct/range {v7 .. v12}, Let;-><init>(IIIJ)V
    :try_end_0
    .catch Ljava/time/format/DateTimeParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-object v7, v6

    :goto_2
    iget-object p1, p0, LPK;->m:LSK;

    iget-object v0, p1, LSK;->a:LBx0;

    const/4 v2, 0x1

    if-nez v7, :cond_4

    iget-object v0, p1, LSK;->e:Ljava/lang/String;

    iget-object p1, p1, LSK;->c:LMK;

    iget-object p1, p1, LMK;->a:Ljava/lang/String;

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "this as java.lang.String).toUpperCase(Locale.ROOT)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :cond_4
    iget v8, v7, Let;->a:I

    iget-wide v9, v7, Let;->d:J

    invoke-virtual {v0, v8}, LBx0;->h(I)Z

    move-result v11

    if-nez v11, :cond_5

    iget-object p1, p1, LSK;->f:Ljava/lang/String;

    iget v1, v0, Lzx0;->a:I

    const/4 v2, 0x7

    invoke-static {v1, v2}, Lft;->a(II)Ljava/lang/String;

    move-result-object v1

    iget v0, v0, Lzx0;->b:I

    invoke-static {v0, v2}, Lft;->a(II)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v1, v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :cond_5
    iget-object v0, p1, LSK;->b:LjP1;

    invoke-interface {v0, v8}, LjP1;->isSelectableYear(I)Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v0, v9, v10}, LjP1;->isSelectableDate(J)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    iget-object v0, p1, LSK;->g:Ljava/lang/String;

    iget-object p1, p1, LSK;->d:LbL;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iget-object v8, p0, LPK;->n:Ljava/util/Locale;

    invoke-virtual {p1, v4, v8, v1}, LbL;->a(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    :cond_7
    :goto_3
    invoke-interface {v5, v4}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/CharSequence;

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    if-nez p1, :cond_8

    if-eqz v7, :cond_8

    iget-wide v0, v7, Let;->d:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    :cond_8
    invoke-interface {v3, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
