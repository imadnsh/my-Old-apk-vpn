.class public final Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;
.super Lcom/adapty/ui/internal/text/TagConverter$Timer;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagConverter$Timer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Milliseconds"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer;",
        "()V",
        "formatSeconds",
        "",
        "seconds",
        "",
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;

    invoke-direct {v0}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;->INSTANCE:Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    const/16 v0, 0x78

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/adapty/ui/internal/text/TagConverter$Timer;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public formatSeconds(D)Ljava/lang/String;
    .locals 3

    const/16 v0, 0x3e8

    int-to-double v1, v0

    mul-double/2addr p1, v1

    double-to-long p1, p1

    int-to-long v0, v0

    rem-long/2addr p1, v0

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    const-string p2, "%03d"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
