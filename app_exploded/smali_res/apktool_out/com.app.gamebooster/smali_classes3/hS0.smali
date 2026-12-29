.class public final LhS0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LhS0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LhS0;

    invoke-direct {v0}, LhS0;-><init>()V

    sput-object v0, LhS0;->a:LhS0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lhn0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LNS0;)Ljava/lang/Object;
    .locals 9

    new-instance v0, LGV0;

    invoke-direct {v0}, LGV0;-><init>()V

    const-string v1, "log.message"

    invoke-virtual {v0, v1, p2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "log.level"

    invoke-virtual {v0, v1, p1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p3, :cond_0

    const-string v1, "exception.type"

    invoke-virtual {v0, v1, p3}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    if-eqz p4, :cond_1

    const-string p3, "exception.message"

    invoke-virtual {v0, p3, p4}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    if-eqz p5, :cond_2

    const-string p3, "exception.stacktrace"

    invoke-virtual {v0, p3, p5}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {v0}, LGV0;->b()LGV0;

    move-result-object v4

    new-instance v1, LiS0;

    sget-object p3, LkS0;->Companion:LkS0$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p3, "level"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, p3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string p3, "toUpperCase(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p3

    sparse-switch p3, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string p3, "VERBOSE"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    sget-object p1, LkS0;->TRACE:LkS0;

    :goto_0
    move-object v2, p1

    goto :goto_2

    :sswitch_1
    const-string p3, "FATAL"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    sget-object p1, LkS0;->FATAL:LkS0;

    goto :goto_0

    :sswitch_2
    const-string p3, "ERROR"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    sget-object p1, LkS0;->ERROR:LkS0;

    goto :goto_0

    :sswitch_3
    const-string p3, "DEBUG"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_1

    :cond_6
    sget-object p1, LkS0;->DEBUG:LkS0;

    goto :goto_0

    :sswitch_4
    const-string p3, "WARN"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_1

    :cond_7
    sget-object p1, LkS0;->WARN:LkS0;

    goto :goto_0

    :sswitch_5
    const-string p3, "INFO"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    :goto_1
    sget-object p1, LkS0;->INFO:LkS0;

    goto :goto_0

    :cond_8
    sget-object p1, LkS0;->INFO:LkS0;

    goto :goto_0

    :goto_2
    const/16 v7, 0x18

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p2

    invoke-direct/range {v1 .. v8}, LiS0;-><init>(LkS0;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {p0, v1, p6}, Lhn0;->a(LiS0;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_9

    return-object p0

    :cond_9
    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        0x225cae -> :sswitch_5
        0x288a86 -> :sswitch_4
        0x3de9e33 -> :sswitch_3
        0x3f2d9e8 -> :sswitch_2
        0x3f93ce4 -> :sswitch_1
        0x3fb90562 -> :sswitch_0
    .end sparse-switch
.end method
