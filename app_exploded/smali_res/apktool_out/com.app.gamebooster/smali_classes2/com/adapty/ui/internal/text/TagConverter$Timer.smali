.class public abstract Lcom/adapty/ui/internal/text/TagConverter$Timer;
.super Lcom/adapty/ui/internal/text/TagConverter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Timer"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u00132\u00020\u0001:\r\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\u000f\u0008\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0010\u0010\r\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\u000fH$R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u0082\u0001\u000c\u001d\u001e\u001f !\"#$%&\'(\u00a8\u0006)"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter$Timer;",
        "Lcom/adapty/ui/internal/text/TagConverter;",
        "updatesPerSecond",
        "",
        "(I)V",
        "getUpdatesPerSecond",
        "()I",
        "format",
        "",
        "value",
        "",
        "locale",
        "Ljava/util/Locale;",
        "formatSeconds",
        "seconds",
        "",
        "Centiseconds",
        "Days",
        "Deciseconds",
        "Factory",
        "Hours",
        "Milliseconds",
        "Minutes",
        "Seconds",
        "TotalDays",
        "TotalHours",
        "TotalMilliseconds",
        "TotalMinutes",
        "TotalSeconds",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field public static final Factory:Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;

.field private static final SECONDS_PER_DAY:J = 0x15180L

.field private static final SECONDS_PER_HOUR:J = 0xe10L

.field private static final SECONDS_PER_MINUTE:J = 0x3cL


# instance fields
.field private final updatesPerSecond:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverter$Timer;->Factory:Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;

    return-void
.end method

.method private constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagConverter;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput p1, p0, Lcom/adapty/ui/internal/text/TagConverter$Timer;->updatesPerSecond:I

    return-void
.end method

.method public synthetic constructor <init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/text/TagConverter$Timer;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final format(Ljava/lang/Object;Ljava/util/Locale;)Ljava/lang/String;
    .locals 4

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p2, p1, Ljava/lang/Boolean;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    return-object v0

    :cond_0
    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_1

    check-cast p1, Ljava/lang/Number;

    goto :goto_0

    :cond_1
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide p1

    const-wide/16 v1, 0x0

    cmpg-double v3, p1, v1

    if-gez v3, :cond_2

    move-wide p1, v1

    :cond_2
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer;->formatSeconds(D)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_1
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    move-object v0, p1

    :goto_2
    check-cast v0, Ljava/lang/String;

    :cond_4
    return-object v0
.end method

.method public abstract formatSeconds(D)Ljava/lang/String;
.end method

.method public final getUpdatesPerSecond()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/text/TagConverter$Timer;->updatesPerSecond:I

    return v0
.end method
