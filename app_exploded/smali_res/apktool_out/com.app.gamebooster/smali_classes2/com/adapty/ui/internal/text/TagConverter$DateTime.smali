.class public final Lcom/adapty/ui/internal/text/TagConverter$DateTime;
.super Lcom/adapty/ui/internal/text/TagConverter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DateTime"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB!\u0008\u0002\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0012\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\u000c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter$DateTime;",
        "Lcom/adapty/ui/internal/text/TagConverter;",
        "pattern",
        "",
        "dateStyle",
        "",
        "timeStyle",
        "(Ljava/lang/String;II)V",
        "buildFormatter",
        "Ljava/text/DateFormat;",
        "locale",
        "Ljava/util/Locale;",
        "format",
        "value",
        "",
        "Factory",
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

.field public static final Factory:Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;

.field public static final STYLE_NONE:I = -0x1


# instance fields
.field private final dateStyle:I

.field private final pattern:Ljava/lang/String;

.field private final timeStyle:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->Factory:Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagConverter;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->pattern:Ljava/lang/String;

    .line 4
    iput p2, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->dateStyle:I

    .line 5
    iput p3, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->timeStyle:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/text/TagConverter$DateTime;-><init>(Ljava/lang/String;II)V

    return-void
.end method

.method private final buildFormatter(Ljava/util/Locale;)Ljava/text/DateFormat;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->pattern:Ljava/lang/String;

    if-eqz v0, :cond_1

    :try_start_0
    new-instance v0, Ljava/text/SimpleDateFormat;

    iget-object v1, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->pattern:Ljava/lang/String;

    invoke-direct {v0, v1, p1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of p1, v0, LiI1;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    :cond_0
    check-cast v0, Ljava/text/DateFormat;

    return-object v0

    :cond_1
    iget v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->dateStyle:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    iget v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->timeStyle:I

    invoke-static {v0, p1}, Ljava/text/DateFormat;->getTimeInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p1

    return-object p1

    :cond_2
    iget v2, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->timeStyle:I

    if-ne v2, v1, :cond_3

    invoke-static {v0, p1}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-static {v0, v2, p1}, Ljava/text/DateFormat;->getDateTimeInstance(IILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public format(Ljava/lang/Object;Ljava/util/Locale;)Ljava/lang/String;
    .locals 4

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Ljava/util/Date;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Date;

    goto :goto_0

    :cond_0
    instance-of v0, p1, Ljava/lang/Boolean;

    if-eqz v0, :cond_1

    return-object v1

    :cond_1
    instance-of v0, p1, Ljava/lang/Number;

    if-eqz v0, :cond_5

    new-instance v0, Ljava/util/Date;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-direct {v0, v2, v3}, Ljava/util/Date;-><init>(J)V

    move-object p1, v0

    :goto_0
    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->pattern:Ljava/lang/String;

    if-nez v0, :cond_2

    iget v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->dateStyle:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2

    iget v0, p0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->timeStyle:I

    if-ne v0, v2, :cond_2

    const-string p1, ""

    return-object p1

    :cond_2
    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->buildFormatter(Ljava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p2

    if-nez p2, :cond_3

    goto :goto_3

    :cond_3
    :try_start_0
    invoke-virtual {p2, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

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

    if-eqz p2, :cond_4

    goto :goto_2

    :cond_4
    move-object v1, p1

    :goto_2
    check-cast v1, Ljava/lang/String;

    :cond_5
    :goto_3
    return-object v1
.end method
