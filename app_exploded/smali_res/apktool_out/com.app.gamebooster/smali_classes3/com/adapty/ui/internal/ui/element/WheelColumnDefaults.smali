.class public final Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R \u0010\t\u001a\u00020\u00048\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0006\u001a\u0004\u0008\n\u0010\u0008R \u0010\u000b\u001a\u00020\u00048\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0006\u001a\u0004\u0008\u000c\u0010\u0008R\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u0082\u0002\u000f\n\u0002\u0008\u0019\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;",
        "",
        "<init>",
        "()V",
        "Lzz;",
        "TextColor",
        "J",
        "getTextColor-0d7_KjU",
        "()J",
        "SelectedTextColor",
        "getSelectedTextColor-0d7_KjU",
        "IndicatorColor",
        "getIndicatorColor-0d7_KjU",
        "",
        "FontSize",
        "F",
        "IndicatorCornerRadius",
        "ItemHeightDp",
        "",
        "VisibleItems",
        "I",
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
.field public static final FontSize:F = 16.0f

.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

.field private static final IndicatorColor:J

.field public static final IndicatorCornerRadius:F = 8.0f

.field public static final ItemHeightDp:F = 40.0f

.field private static final SelectedTextColor:J

.field private static final TextColor:J

.field public static final VisibleItems:I = 0x5


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->INSTANCE:Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;

    const-wide v0, 0xff999999L

    invoke-static {v0, v1}, LyB2;->f(J)J

    move-result-wide v0

    sput-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->TextColor:J

    sget-wide v0, Lzz;->b:J

    sput-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->SelectedTextColor:J

    const/high16 v0, 0x1a000000

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v0

    sput-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->IndicatorColor:J

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getIndicatorColor-0d7_KjU()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->IndicatorColor:J

    return-wide v0
.end method

.method public final getSelectedTextColor-0d7_KjU()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->SelectedTextColor:J

    return-wide v0
.end method

.method public final getTextColor-0d7_KjU()J
    .locals 2

    sget-wide v0, Lcom/adapty/ui/internal/ui/element/WheelColumnDefaults;->TextColor:J

    return-wide v0
.end method
