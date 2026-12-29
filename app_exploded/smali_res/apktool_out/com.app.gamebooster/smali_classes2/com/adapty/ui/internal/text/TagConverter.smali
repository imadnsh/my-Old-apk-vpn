.class public abstract Lcom/adapty/ui/internal/text/TagConverter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/TagConverter$Companion;,
        Lcom/adapty/ui/internal/text/TagConverter$Percent;,
        Lcom/adapty/ui/internal/text/TagConverter$Number;,
        Lcom/adapty/ui/internal/text/TagConverter$DateTime;,
        Lcom/adapty/ui/internal/text/TagConverter$Timer;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00080\u0018\u0000 \u00082\u00020\u0001:\u0005\u0008\t\n\u000b\u000cB\u0007\u0008\u0004\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H&\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter;",
        "",
        "()V",
        "format",
        "",
        "value",
        "locale",
        "Ljava/util/Locale;",
        "Companion",
        "DateTime",
        "Number",
        "Percent",
        "Timer",
        "Lcom/adapty/ui/internal/text/TagConverter$DateTime;",
        "Lcom/adapty/ui/internal/text/TagConverter$Number;",
        "Lcom/adapty/ui/internal/text/TagConverter$Percent;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer;",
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
.field public static final Companion:Lcom/adapty/ui/internal/text/TagConverter$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverter;->Companion:Lcom/adapty/ui/internal/text/TagConverter$Companion;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/text/TagConverter;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract format(Ljava/lang/Object;Ljava/util/Locale;)Ljava/lang/String;
.end method
